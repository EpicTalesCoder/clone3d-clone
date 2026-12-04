// Port of x.java (MIDI + WAV manager) & r.java:H, B audio cues
// SMF Type 0/1 parser + Web Audio synth + 1..5.wav decoded SoundFX buffers.

export function parseStandardMidi(bytes) {
  const u8 = bytes instanceof Uint8Array ? bytes : new Uint8Array(bytes);
  if (u8.length < 14) return { events: [], durationSec: 0 };
  const view = new DataView(u8.buffer, u8.byteOffset, u8.byteLength);
  let pos = 0;
  const readStr = (n) => {
    let s = '';
    for (let i = 0; i < n && pos < u8.length; i += 1) s += String.fromCharCode(u8[pos++]);
    return s;
  };
  const readU32 = () => {
    const v = view.getUint32(pos, false);
    pos += 4;
    return v;
  };
  const readU16 = () => {
    const v = view.getUint16(pos, false);
    pos += 2;
    return v;
  };
  const readVarLen = (end) => {
    let val = 0;
    while (pos < end) {
      const b = u8[pos++];
      val = (val << 7) | (b & 0x7f);
      if (!(b & 0x80)) break;
    }
    return val;
  };

  if (readStr(4) !== 'MThd') return { events: [], durationSec: 0 };
  const hdrLen = readU32();
  const format = readU16();
  const nTracks = readU16();
  const division = readU16();
  pos = 8 + hdrLen;
  const tpq = (division & 0x7fff) || 120;

  const rawMsgs = [];
  for (let t = 0; t < nTracks && pos + 8 <= u8.length; t += 1) {
    const id = readStr(4);
    const len = readU32();
    const trackEnd = Math.min(u8.length, pos + len);
    if (id !== 'MTrk') {
      pos = trackEnd;
      continue;
    }
    let tick = 0;
    let runningStatus = 0;
    while (pos < trackEnd) {
      tick += readVarLen(trackEnd);
      if (pos >= trackEnd) break;
      let status = u8[pos];
      if (status < 0x80) {
        status = runningStatus;
      } else {
        pos += 1;
        if (status < 0xf0) runningStatus = status;
      }
      const cmd = status & 0xf0;
      const ch = status & 0x0f;
      if (status === 0xff) {
        const metaType = u8[pos++];
        const mLen = readVarLen(trackEnd);
        if (metaType === 0x51 && mLen === 3 && pos + 3 <= trackEnd) {
          const usPerBeat = (u8[pos] << 16) | (u8[pos + 1] << 8) | u8[pos + 2];
          rawMsgs.push({ tick, type: 'tempo', usPerBeat });
        }
        pos += mLen;
      } else if (status === 0xf0 || status === 0xf7) {
        pos += readVarLen(trackEnd);
      } else if (cmd === 0xc0 || cmd === 0xd0) {
        const d1 = u8[pos++];
        if (cmd === 0xc0) rawMsgs.push({ tick, type: 'prog', channel: ch, program: d1 });
      } else {
        const d1 = u8[pos++];
        const d2 = pos < trackEnd ? u8[pos++] : 0;
        if (cmd === 0x90 && d2 > 0) {
          rawMsgs.push({ tick, type: 'on', channel: ch, note: d1, velocity: d2 });
        } else if (cmd === 0x80 || (cmd === 0x90 && d2 === 0)) {
          rawMsgs.push({ tick, type: 'off', channel: ch, note: d1 });
        }
      }
    }
    pos = trackEnd;
  }

  rawMsgs.sort((a, b) => a.tick - b.tick);
  let usPerBeat = 500000;
  let lastTick = 0;
  let timeSec = 0;
  const chanProg = new Array(16).fill(0);
  const openNotes = new Map();
  const noteEvents = [];

  for (const m of rawMsgs) {
    if (m.tick > lastTick) {
      timeSec += ((m.tick - lastTick) / tpq) * (usPerBeat / 1_000_000);
      lastTick = m.tick;
    }
    if (m.type === 'tempo') {
      usPerBeat = m.usPerBeat;
    } else if (m.type === 'prog') {
      chanProg[m.channel] = m.program;
    } else if (m.type === 'on') {
      const key = `${m.channel}:${m.note}`;
      const ev = {
        timeSec,
        durSec: 0.25,
        channel: m.channel,
        note: m.note,
        velocity: m.velocity,
        program: chanProg[m.channel],
      };
      openNotes.set(key, ev);
      noteEvents.push(ev);
    } else if (m.type === 'off') {
      const key = `${m.channel}:${m.note}`;
      const prev = openNotes.get(key);
      if (prev) {
        prev.durSec = Math.max(0.05, timeSec - prev.timeSec);
        openNotes.delete(key);
      }
    }
  }

  return { format, events: noteEvents, durationSec: timeSec + 0.25 };
}

export class Clone3DAudio {
  constructor() {
    this.ctx = null;
    this.musicEnabled = true;
    this.sfxEnabled = true;
    this.volumeLevel = 60; // x.c in 0..100
    this.midiBuffers = {};
    this.parsedMidis = {};
    this.wavBuffers = {}; // raw Uint8Array
    this.decodedWavs = {}; // AudioBuffer
    this.activeTrack = null;
    this.schedulerTimer = null;
    this.activeNotes = new Set();
  }

  setAssets(midiBuffers = {}, wavBuffers = {}) {
    this.midiBuffers = midiBuffers;
    this.wavBuffers = wavBuffers;
  }

  ensureContext() {
    if (this.ctx) {
      if (this.ctx.state === 'suspended') this.ctx.resume().catch(() => {});
      return this.ctx;
    }
    const AC = typeof window !== 'undefined' && (window.AudioContext || window.webkitAudioContext);
    if (!AC) return null;
    try {
      this.ctx = new AC();
      if (this.ctx.state === 'suspended') this.ctx.resume().catch(() => {});
      this._decodeAllWavs();
      return this.ctx;
    } catch {
      return null;
    }
  }

  _decodeAllWavs() {
    if (!this.ctx) return;
    for (const [id, bytes] of Object.entries(this.wavBuffers)) {
      if (this.decodedWavs[id] || !bytes || !bytes.byteLength) continue;
      const copy = bytes.slice().buffer;
      this.ctx.decodeAudioData(copy).then((buf) => {
        this.decodedWavs[id] = buf;
      }).catch(() => {});
    }
  }

  unlock() {
    const ctx = this.ensureContext();
    if (ctx && this.activeTrack && !this.schedulerTimer && this.musicEnabled) {
      const tr = this.activeTrack;
      this.activeTrack = null;
      this.playMidi(tr);
    }
  }

  stopMidi() {
    this.activeTrack = null;
    if (this.schedulerTimer) {
      clearInterval(this.schedulerTimer);
      this.schedulerTimer = null;
    }
    for (const n of this.activeNotes) {
      try { n.stop(); n.disconnect(); } catch {}
    }
    this.activeNotes.clear();
  }

  playMidi(trackName) {
    if (!trackName || !this.musicEnabled || this.volumeLevel <= 0) {
      this.stopMidi();
      this.activeTrack = trackName;
      return;
    }
    if (this.activeTrack === trackName && this.schedulerTimer) return;
    this.stopMidi();
    this.activeTrack = trackName;

    const bytes = this.midiBuffers[trackName];
    if (!bytes || !bytes.length) return;
    const ctx = this.ensureContext();
    if (!ctx) return;

    if (!this.parsedMidis[trackName]) {
      try {
        this.parsedMidis[trackName] = parseStandardMidi(bytes);
      } catch {
        return;
      }
    }
    const midi = this.parsedMidis[trackName];
    if (!midi || midi.events.length === 0) return;

    let cursor = 0;
    let songElapsed = 0;
    let lastClock = ctx.currentTime;
    const scheduleAhead = 0.25;

    const pump = () => {
      if (!this.ctx || !this.musicEnabled || this.volumeLevel <= 0) return;
      if (this.ctx.state !== 'running') return;
      const now = this.ctx.currentTime;
      const dt = Math.min(0.25, Math.max(0, now - lastClock));
      lastClock = now;
      songElapsed += dt;

      if (songElapsed >= midi.durationSec) {
        songElapsed %= midi.durationSec;
        cursor = 0;
      }

      const horizon = songElapsed + scheduleAhead;
      while (cursor < midi.events.length && midi.events[cursor].timeSec <= horizon) {
        const ev = midi.events[cursor++];
        const when = now + Math.max(0, ev.timeSec - songElapsed);
        this._triggerNote(ev, when);
      }
    };

    pump();
    this.schedulerTimer = setInterval(pump, 75);
  }

  _triggerNote(ev, when) {
    const ctx = this.ctx;
    if (!ctx) return;
    const master = (this.volumeLevel / 100) * 0.14;
    const vel = (ev.velocity / 127) * master;
    if (vel <= 0.0005) return;

    try {
      if (ev.channel === 9) {
        const osc = ctx.createOscillator();
        const gain = ctx.createGain();
        osc.type = ev.note < 40 ? 'sine' : 'triangle';
        osc.frequency.setValueAtTime(ev.note < 40 ? 110 : 420, when);
        osc.frequency.exponentialRampToValueAtTime(36, when + 0.08);
        gain.gain.setValueAtTime(vel * 0.75, when);
        gain.gain.exponentialRampToValueAtTime(0.0005, when + 0.09);
        osc.connect(gain).connect(ctx.destination);
        this.activeNotes.add(osc);
        osc.onended = () => this.activeNotes.delete(osc);
        osc.start(when);
        osc.stop(when + 0.1);
        return;
      }

      const freq = 440 * Math.pow(2, (ev.note - 69) / 12);
      const osc = ctx.createOscillator();
      const gain = ctx.createGain();
      const prog = ev.program || 0;
      osc.type = prog >= 80 ? 'square' : prog >= 24 && prog < 40 ? 'sawtooth' : 'triangle';
      osc.frequency.setValueAtTime(freq, when);
      const dur = Math.min(0.8, Math.max(0.05, ev.durSec));
      gain.gain.setValueAtTime(0.0005, when);
      gain.gain.linearRampToValueAtTime(vel, when + 0.01);
      gain.gain.exponentialRampToValueAtTime(0.0005, when + dur);
      osc.connect(gain).connect(ctx.destination);
      this.activeNotes.add(osc);
      osc.onended = () => this.activeNotes.delete(osc);
      osc.start(when);
      osc.stop(when + dur + 0.02);
    } catch {}
  }

  // Port of x.a(slot) / r.H weapon SFX (slot 1..5 WAVs + procedural UI/impact fallback)
  playWavSlot(slot) {
    if (!this.sfxEnabled || this.volumeLevel <= 0) return;
    const ctx = this.ensureContext();
    if (!ctx || ctx.state !== 'running') return;
    const buf = this.decodedWavs[String(slot)];
    if (buf) {
      try {
        const src = ctx.createBufferSource();
        src.buffer = buf;
        const g = ctx.createGain();
        g.gain.value = Math.min(1, (this.volumeLevel / 100) * 0.75);
        src.connect(g).connect(ctx.destination);
        src.start();
        return;
      } catch {}
    }
    this.playSfx(slot === 1 ? 'pistol' : slot === 2 ? 'shotgun' : slot === 3 ? 'smg' : slot === 4 ? 'explosion' : 'laser');
  }

  playSfx(name) {
    if (!this.sfxEnabled || this.volumeLevel <= 0) return;
    const ctx = this.ensureContext();
    if (!ctx || ctx.state !== 'running') return;
    const t = ctx.currentTime;
    const vol = (this.volumeLevel / 100) * 0.16;

    const tone = (type, f0, f1, dur, mul = 1) => {
      try {
        const o = ctx.createOscillator();
        const g = ctx.createGain();
        o.type = type;
        o.frequency.setValueAtTime(f0, t);
        if (f1 !== f0) o.frequency.exponentialRampToValueAtTime(Math.max(20, f1), t + dur);
        g.gain.setValueAtTime(vol * mul, t);
        g.gain.exponentialRampToValueAtTime(0.001, t + dur);
        o.connect(g).connect(ctx.destination);
        o.start(t);
        o.stop(t + dur + 0.01);
      } catch {}
    };

    switch (name) {
      case 'menu_move': tone('square', 460, 580, 0.035, 0.35); break;
      case 'menu_ok': tone('triangle', 540, 880, 0.07, 0.55); break;
      case 'pickup': tone('sine', 660, 1220, 0.11, 0.6); break;
      case 'pain': tone('sawtooth', 260, 110, 0.12, 0.65); break;
      case 'pistol': tone('sawtooth', 320, 85, 0.09, 0.75); break;
      case 'shotgun': tone('sawtooth', 180, 48, 0.18, 0.9); break;
      case 'smg': tone('square', 280, 95, 0.06, 0.6); break;
      case 'laser': tone('sine', 920, 220, 0.14, 0.7); break;
      case 'door': tone('triangle', 140, 210, 0.2, 0.45); break;
      case 'explosion': tone('sawtooth', 140, 34, 0.28, 1.0); break;
      default: tone('triangle', 400, 520, 0.04, 0.35); break;
    }
  }
}
