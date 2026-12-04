/**
 * Real-Time Multiplayer Room & Authoritative Sync Engine for Clone 3D (2-4 Players, Co-op & PvP).
 * Quad Transport (cross-network & Discord Activity ready):
 *  1) BroadcastChannel (instant <5ms multi-tab play locally / offline)
 *  2) SameOriginHttpRelay (/api/mp on Vercel / Discord Activity "/" root)
 *  3) NtfyHttpsRelay (Port-443 HTTPS/WSS firewall bypass)
 *  4) MqttWssRelay (MQTT-over-WSS cross-instance sync)
 *  + Optional PeerJS WebRTC P2P when window.Peer is present
 */

const PEER_CONFIG = {
  debug: 0,
  config: {
    iceServers: [
      { urls: 'stun:stun.l.google.com:19302' },
      { urls: 'stun:stun1.l.google.com:19302' },
    ],
  },
};

const WSS_BROKERS = [
  'wss://broker.emqx.io:8084/mqtt',
  'wss://broker.hivemq.com:8884/mqtt',
];

function isDiscordActivity() {
  if (typeof window === 'undefined' || !window.location) return false;
  const host = window.location.hostname || '';
  return host.endsWith('.discordsays.com') || (window.location.search || '').includes('frame_id=');
}

function getMqttBrokers() {
  if (isDiscordActivity()) {
    const host = window.location.host;
    return [
      `wss://${host}/emqx/mqtt`,
      `wss://${host}/.proxy/emqx/mqtt`,
      `wss://${host}/hivemq/mqtt`,
    ];
  }
  return WSS_BROKERS;
}

function getNtfyEndpoints() {
  if (isDiscordActivity()) {
    return {
      httpBase: `${window.location.origin}/ntfy`,
      wsBase: `wss://${window.location.host}/ntfy`,
      discordProxy: true,
    };
  }
  return { httpBase: 'https://ntfy.sh', wsBase: 'wss://ntfy.sh', discordProxy: false };
}

function mqttEncodeRemLen(len) {
  const out = [];
  do {
    let b = len % 128;
    len = Math.floor(len / 128);
    if (len > 0) b |= 0x80;
    out.push(b);
  } while (len > 0);
  return out;
}

function mqttEncodeStr(str) {
  const bytes = new TextEncoder().encode(str);
  return [(bytes.length >> 8) & 0xff, bytes.length & 0xff, ...bytes];
}

function mqttConnectPacket(clientId) {
  const vh = [...mqttEncodeStr('MQTT'), 4, 0x02, 0, 45];
  const pl = mqttEncodeStr(clientId);
  return new Uint8Array([0x10, ...mqttEncodeRemLen(vh.length + pl.length), ...vh, ...pl]);
}

function mqttSubscribePacket(pid, topic) {
  const vh = [(pid >> 8) & 0xff, pid & 0xff];
  const pl = [...mqttEncodeStr(topic), 0];
  return new Uint8Array([0x82, ...mqttEncodeRemLen(vh.length + pl.length), ...vh, ...pl]);
}

function mqttPublishPacket(topic, text) {
  const t = mqttEncodeStr(topic);
  const p = Array.from(new TextEncoder().encode(text));
  return new Uint8Array([0x30, ...mqttEncodeRemLen(t.length + p.length), ...t, ...p]);
}

class MqttSingleBroker {
  constructor(url, subTopic, pubTopic, { onReady, onMessage } = {}) {
    this.url = url;
    this.subTopic = subTopic;
    this.pubTopic = pubTopic;
    this.onReady = onReady;
    this.onMessage = onMessage;
    this.ws = null;
    this.ready = false;
    this.closed = false;
    this.pingTimer = null;
    this.retryTimer = null;
    this.pid = 1;
    if (typeof window !== 'undefined' && typeof WebSocket !== 'undefined') this._connect();
  }

  _connect() {
    if (this.closed) return;
    try {
      this.ws = new WebSocket(this.url, 'mqtt');
      this.ws.binaryType = 'arraybuffer';
    } catch {
      this._scheduleRetry();
      return;
    }

    this.ws.onopen = () => {
      if (this.closed) return;
      try {
        this.ws.send(mqttConnectPacket(`c3d_${Math.random().toString(36).slice(2, 10)}`));
      } catch {}
    };

    this.ws.onmessage = (ev) => {
      if (this.closed) return;
      const buf = new Uint8Array(ev.data);
      let i = 0;
      while (i < buf.length) {
        const hdr = buf[i++];
        let remLen = 0;
        let mult = 1;
        while (i < buf.length) {
          const b = buf[i++];
          remLen += (b & 0x7f) * mult;
          mult *= 128;
          if (!(b & 0x80)) break;
        }
        const pktEnd = Math.min(buf.length, i + remLen);
        const pktType = hdr >> 4;
        if (pktType === 2 && remLen >= 2 && buf[i + 1] === 0) {
          this.ws.send(mqttSubscribePacket(this.pid++, this.subTopic));
          this.ready = true;
          this.onReady?.();
          if (this.pingTimer) clearInterval(this.pingTimer);
          this.pingTimer = setInterval(() => {
            if (this.ws?.readyState === 1) {
              try { this.ws.send(new Uint8Array([0xc0, 0x00])); } catch {}
            }
          }, 20000);
        } else if (pktType === 3 && pktEnd > i + 2) {
          const tLen = (buf[i] << 8) | buf[i + 1];
          const pStart = i + 2 + tLen + ((hdr & 0x06) ? 2 : 0);
          if (pStart < pktEnd) {
            try {
              const txt = new TextDecoder().decode(buf.subarray(pStart, pktEnd));
              this.onMessage?.(JSON.parse(txt));
            } catch {}
          }
        }
        i = pktEnd;
      }
    };

    this.ws.onclose = () => {
      this.ready = false;
      if (this.pingTimer) { clearInterval(this.pingTimer); this.pingTimer = null; }
      this._scheduleRetry();
    };
    this.ws.onerror = () => {};
  }

  _scheduleRetry() {
    if (this.closed || this.retryTimer) return;
    this.retryTimer = setTimeout(() => {
      this.retryTimer = null;
      if (!this.closed) this._connect();
    }, 3500);
  }

  send(packet) {
    if (!this.ready || !this.ws || this.ws.readyState !== 1) return false;
    try {
      this.ws.send(mqttPublishPacket(this.pubTopic, JSON.stringify(packet)));
      return true;
    } catch { return false; }
  }

  close() {
    this.closed = true;
    this.ready = false;
    if (this.pingTimer) { clearInterval(this.pingTimer); this.pingTimer = null; }
    if (this.retryTimer) { clearTimeout(this.retryTimer); this.retryTimer = null; }
    try { this.ws?.close(); } catch {}
  }
}

class MqttWssRelay {
  constructor(subTopic, pubTopic, { onReady, onMessage } = {}) {
    this.onMessage = onMessage;
    this.onReady = onReady;
    this.ready = false;
    this.seen = new Set();
    this.brokers = getMqttBrokers().map((url) => new MqttSingleBroker(url, subTopic, pubTopic, {
      onReady: () => {
        if (!this.ready) { this.ready = true; this.onReady?.(); }
      },
      onMessage: (pkt) => {
        const key = `${pkt?._from || ''}:${pkt?._seq || ''}`;
        if (this.seen.has(key)) return;
        this.seen.add(key);
        if (this.seen.size > 400) {
          const it = this.seen.values();
          for (let k = 0; k < 200; k += 1) this.seen.delete(it.next().value);
        }
        this.onMessage?.(pkt);
      },
    }));
  }

  send(packet) {
    let sent = false;
    for (const b of this.brokers) if (b.send(packet)) sent = true;
    return sent;
  }

  close() {
    this.ready = false;
    for (const b of this.brokers) b.close();
  }
}

class NtfyHttpsRelay {
  constructor(subTopic, pubTopic, { onReady, onMessage } = {}) {
    this.subTopic = subTopic;
    this.pubTopic = pubTopic;
    this.onReady = onReady;
    this.onMessage = onMessage;
    this.ready = false;
    this.closed = false;
    this.ws = null;
    if (typeof window !== 'undefined' && typeof WebSocket !== 'undefined') this._connect();
  }

  _connect() {
    if (this.closed) return;
    const ep = getNtfyEndpoints();
    try {
      this.ws = new WebSocket(`${ep.wsBase}/${this.subTopic}/ws?since=5s`);
      this.ws.onopen = () => {
        this.ready = true;
        this.onReady?.();
      };
      this.ws.onmessage = (ev) => {
        try {
          const rec = JSON.parse(ev.data);
          if (rec?.event === 'message' && typeof rec.message === 'string') {
            this.onMessage?.(JSON.parse(rec.message));
          }
        } catch {}
      };
      this.ws.onclose = () => {
        this.ready = false;
        if (!this.closed) setTimeout(() => this._connect(), 4000);
      };
    } catch {}
  }

  send(packet) {
    if (this.closed || typeof fetch === 'undefined') return false;
    const ep = getNtfyEndpoints();
    try {
      fetch(`${ep.httpBase}/${this.pubTopic}`, { method: 'POST', body: JSON.stringify(packet) }).catch(() => {});
      return true;
    } catch { return false; }
  }

  close() {
    this.closed = true;
    this.ready = false;
    try { this.ws?.close(); } catch {}
  }
}

class SameOriginHttpRelay {
  constructor(roomCode, subDir, pubDir, clientId, { onReady, onMessage } = {}) {
    this.roomCode = roomCode;
    this.subDir = subDir;
    this.pubDir = pubDir;
    this.clientId = clientId;
    this.onReady = onReady;
    this.onMessage = onMessage;
    this.ready = false;
    this.closed = false;
    this.afterSeq = 0;
    this.afterSnapSeq = 0;
    this.pollTimer = null;
    this.endpoints = typeof window !== 'undefined' && window.location?.origin
      ? [`${window.location.origin}/api/mp`]
      : [];
    this.endpoint = this.endpoints[0] || '';
    if (this.endpoint && typeof fetch !== 'undefined') this._poll();
  }

  async _poll() {
    if (this.closed || !this.endpoint) return;
    let nextDelay = 300;
    try {
      const url = `${this.endpoint}?room=${encodeURIComponent(this.roomCode)}&dir=${this.subDir}&after=${this.afterSeq}&afterSnap=${this.afterSnapSeq}`;
      const res = await fetch(url);
      if (res.ok) {
        const data = await res.json();
        if (data?.ok) {
          if (!this.ready) { this.ready = true; this.onReady?.(); }
          if (typeof data.seq === 'number' && data.seq > this.afterSeq) this.afterSeq = data.seq;
          if (typeof data.snapSeq === 'number' && data.snapSeq > this.afterSnapSeq) this.afterSnapSeq = data.snapSeq;
          if (Array.isArray(data.msgs)) {
            for (const m of data.msgs) if (m?.packet) this.onMessage?.(m.packet);
          }
          if (data.snap?.packet) this.onMessage?.(data.snap.packet);
          nextDelay = data.snap ? 90 : 120;
        }
      } else if (res.status === 404 && !this.ready) {
        this.close();
        return;
      } else {
        nextDelay = 5000;
      }
    } catch {
      nextDelay = 2500;
    }
    if (!this.closed) this.pollTimer = setTimeout(() => this._poll(), nextDelay);
  }

  send(packet) {
    if (this.closed || !this.endpoint || !this.ready || typeof fetch === 'undefined') return false;
    try {
      fetch(this.endpoint, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ room: this.roomCode, dir: this.pubDir, from: this.clientId, packet }),
      }).catch(() => {});
      return true;
    } catch { return false; }
  }

  close() {
    this.closed = true;
    this.ready = false;
    if (this.pollTimer) { clearTimeout(this.pollTimer); this.pollTimer = null; }
  }
}

export function normalizeRoomCode(raw) {
  const clean = String(raw || '').trim().toUpperCase().replace(/[^0-9A-Z]/g, '');
  if (!clean) return '';
  if (/^[0-9]{4}$/.test(clean)) return `C3${clean}`;
  return clean.slice(0, 6);
}

export function generateRoomCode() {
  return `C3${Math.floor(1000 + Math.random() * 9000)}`;
}

// OR-latch helper for remote discrete triggers (interact / weapon cycle / fire)
export function mergeRemoteInput(prev, next) {
  return {
    forward: Boolean(next?.forward),
    backward: Boolean(next?.backward),
    turnLeft: Boolean(next?.turnLeft),
    turnRight: Boolean(next?.turnRight),
    lookUp: Boolean(next?.lookUp),
    lookDown: Boolean(next?.lookDown),
    strafeLeft: Boolean(next?.strafeLeft),
    strafeRight: Boolean(next?.strafeRight),
    fire: Boolean(prev?.fire || next?.fire),
    interact: Boolean(prev?.interact || next?.interact),
    weaponCycle: Boolean(prev?.weaponCycle || next?.weaponCycle),
  };
}

export class MultiplayerClient {
  constructor(callbacks = {}) {
    this.callbacks = callbacks;
    this.clientId = `c3_${Math.random().toString(36).slice(2, 10)}`;
    this.role = null;
    this.roomCode = '';
    this.peer = null;
    this.conn = null;
    this.conns = new Map();
    this.bc = null;
    this.relay = null;
    this.ntfyRelay = null;
    this.apiRelay = null;
    this.connected = false;
    this.transport = '';
    this.statusNote = '';
    this.countdownTimer = null;
    this._joinRetryTimer = null;
    this._hostBeaconTimer = null;
    this._joinAttempts = 0;
    this._lastRelaySnapAt = 0;
    this._lastApiSnapAt = 0;
    this._lastNtfySnapAt = 0;
    this._seqOut = 0;
    this._seenSeq = new Set();

    this.lobby = {
      roomCode: '',
      mode: 0, // 0 = Co-op Campaign, 1 = PvP Deathmatch
      levelIndex: 0, // 0..10 -> lvl1..11
      targetLimit: 10,
      players: [], // up to 4: [{ clientId, name, character: 0|1, slot: 0..3, ready: bool, isHost: bool }]
      status: 'idle',
      countdown: 0,
    };
  }

  getMyPlayer() {
    return (this.lobby.players || []).find((p) => p.clientId === this.clientId) || null;
  }

  emitLobby() {
    this.callbacks.onLobbyUpdate?.({
      ...this.lobby,
      players: (this.lobby.players || []).map((p) => ({ ...p })),
      role: this.role,
      clientId: this.clientId,
      myCharacter: this.getMyPlayer()?.character ?? 0,
      connected: this.connected,
      transport: this.transport,
      statusNote: this.statusNote,
    });
  }

  sendRaw(msg) {
    const packet = { ...msg, _from: this.clientId, _role: this.role, _seq: ++this._seqOut };
    let sent = false;

    if (this.role === 'host' && this.conns.size > 0) {
      for (const c of this.conns.values()) {
        if (c?.open) {
          try { c.send(packet); sent = true; } catch {}
        }
      }
    } else if (this.conn?.open) {
      try { this.conn.send(packet); sent = true; } catch {}
    }

    if (this.bc) {
      try { this.bc.postMessage(packet); sent = true; } catch {}
    }

    if (this.relay?.ready) {
      if (msg.type === 'snap') {
        const now = Date.now();
        if (now - this._lastRelaySnapAt >= 75) {
          this._lastRelaySnapAt = now;
          if (this.relay.send(packet)) sent = true;
        }
      } else if (this.relay.send(packet)) sent = true;
    }

    if (this.apiRelay?.ready) {
      if (msg.type === 'snap') {
        const now = Date.now();
        if (now - this._lastApiSnapAt >= 90) {
          this._lastApiSnapAt = now;
          if (this.apiRelay.send(packet)) sent = true;
        }
      } else if (this.apiRelay.send(packet)) sent = true;
    }

    if (this.ntfyRelay && !this.ntfyRelay.closed) {
      if (msg.type === 'snap') {
        const now = Date.now();
        if (now - this._lastNtfySnapAt >= 180) {
          this._lastNtfySnapAt = now;
          if (this.ntfyRelay.send(packet)) sent = true;
        }
      } else if (this.ntfyRelay.send(packet)) sent = true;
    }
    return sent;
  }

  _wireRelays(code, isHost, onPacketReady, onJoinBeacon) {
    const subDir = isHost ? 'c2h' : 'h2c';
    const pubDir = isHost ? 'h2c' : 'c2h';
    const inDiscord = isDiscordActivity();

    const acceptMsg = (msg, transportLabel) => {
      if (!msg || msg._from === this.clientId) return;
      if (!isHost && msg._role !== 'host') return;
      if (!isHost && msg.type === 'hostBeacon') {
        if (!this.connected) onJoinBeacon?.();
        return;
      }
      if (!this.connected) {
        this.connected = true;
        this.transport = this.transport === 'Local Tab' ? 'Local Tab' : transportLabel;
        this.statusNote = '';
        this._clearJoinRetry();
      }
      this.handleMessage(msg);
    };

    if (typeof BroadcastChannel !== 'undefined') {
      this.bc = new BroadcastChannel(`c3d-mp-room-${code}`);
      this.bc.onmessage = (ev) => acceptMsg(ev.data, 'Local Tab');
    }

    const apiLabel = inDiscord ? 'Discord API' : 'Cloud API';
    this.apiRelay = new SameOriginHttpRelay(code, subDir, pubDir, this.clientId, {
      onReady: () => { this.transport = this.transport || apiLabel; onPacketReady?.(); },
      onMessage: (msg) => acceptMsg(msg, apiLabel),
    });

    const ntfyLabel = inDiscord ? 'Discord Proxy' : 'Cloud HTTPS';
    this.ntfyRelay = new NtfyHttpsRelay(`c3d_v1_${code}_${subDir}`, `c3d_v1_${code}_${pubDir}`, {
      onReady: () => { this.transport = this.transport || ntfyLabel; onPacketReady?.(); },
      onMessage: (msg) => acceptMsg(msg, ntfyLabel),
    });

    const mqttLabel = inDiscord ? 'Discord WSS' : 'Cloud WSS';
    this.relay = new MqttWssRelay(`clone3d/mp/v1/${code}/${subDir}`, `clone3d/mp/v1/${code}/${pubDir}`, {
      onReady: () => {
        if (!this.transport || this.transport === ntfyLabel) this.transport = mqttLabel;
        onPacketReady?.();
      },
      onMessage: (msg) => acceptMsg(msg, mqttLabel),
    });

    if (!inDiscord && typeof window !== 'undefined' && window.Peer) {
      try {
        if (isHost) {
          this.peer = new window.Peer(`c3d-v1-room-${code}`, PEER_CONFIG);
          this.peer.on('open', () => { this.transport = this.transport || 'WebRTC P2P'; this.emitLobby(); });
          this.peer.on('connection', (conn) => {
            this.conns.set(conn.peer, conn);
            conn.on('open', () => {
              this.connected = true;
              this.transport = 'WebRTC P2P';
              this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
              this.emitLobby();
            });
            conn.on('data', (msg) => this.handleMessage(msg));
            conn.on('close', () => { this.conns.delete(conn.peer); this.handlePeerDisconnect(); });
          });
        } else {
          this.peer = new window.Peer(undefined, PEER_CONFIG);
          this.peer.on('open', () => {
            const conn = this.peer.connect(`c3d-v1-room-${code}`, { reliable: true, serialization: 'json' });
            this.conn = conn;
            conn.on('open', () => {
              this.connected = true;
              this.transport = 'WebRTC P2P';
              this.statusNote = '';
              this._clearJoinRetry();
              onJoinBeacon?.();
              this.emitLobby();
            });
            conn.on('data', (msg) => this.handleMessage(msg));
            conn.on('close', () => this.handlePeerDisconnect());
          });
        }
      } catch {}
    }
  }

  _clearJoinRetry() {
    if (this._joinRetryTimer) { clearInterval(this._joinRetryTimer); this._joinRetryTimer = null; }
  }

  _clearHostBeacon() {
    if (this._hostBeaconTimer) { clearInterval(this._hostBeaconTimer); this._hostBeaconTimer = null; }
  }

  createRoom(hostName = 'Clone 01', config = {}) {
    this.leaveRoom();
    const code = generateRoomCode();
    const cleanName = String(hostName || '').trim().slice(0, 12) || 'Clone 01';
    const mode = Math.max(0, Math.min(1, config.mode ?? 0));
    const levelIndex = Math.max(0, Math.min(10, config.levelIndex ?? 0));

    this.role = 'host';
    this.roomCode = code;
    this.statusNote = '';
    this.lobby = {
      roomCode: code,
      mode,
      levelIndex,
      targetLimit: Math.max(1, Math.min(50, config.targetLimit ?? 10)),
      players: [{ clientId: this.clientId, name: cleanName, character: config.character === 1 ? 1 : 0, slot: 0, ready: false, isHost: true }],
      status: 'lobby',
      countdown: 0,
    };

    this._wireRelays(code, true, () => {
      this.sendRaw({ type: 'hostBeacon', roomCode: code });
      if (this.connected) this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
      this.emitLobby();
    });

    this._clearHostBeacon();
    this._hostBeaconTimer = setInterval(() => {
      if (this.role !== 'host' || this.lobby.status !== 'lobby') return;
      this.sendRaw({ type: 'hostBeacon', roomCode: code });
    }, 1800);

    this.emitLobby();
    return code;
  }

  joinRoom(codeInput, guestName = 'Clone 02', character = 0) {
    this.leaveRoom();
    const cleanCode = normalizeRoomCode(codeInput);
    if (!cleanCode) return false;
    const cleanName = String(guestName || '').trim().slice(0, 12) || 'Clone 02';

    this.role = 'guest';
    this.roomCode = cleanCode;
    this.statusNote = `#${cleanCode}...`;
    this._joinAttempts = 0;
    this.lobby = {
      roomCode: cleanCode,
      mode: 0,
      levelIndex: 0,
      targetLimit: 10,
      players: [],
      status: 'lobby',
      countdown: 0,
    };

    const announceJoin = () => {
      if (this.role !== 'guest' || this.connected) return;
      this.sendRaw({ type: 'guestJoin', clientId: this.clientId, guestName: cleanName, character, ready: false });
    };

    this._wireRelays(cleanCode, false, announceJoin, announceJoin);
    setTimeout(announceJoin, 50);

    this._clearJoinRetry();
    this._joinRetryTimer = setInterval(() => {
      if (this.connected || this.role !== 'guest') { this._clearJoinRetry(); return; }
      this._joinAttempts += 1;
      announceJoin();
      if (this._joinAttempts >= 12) {
        this.statusNote = `#${cleanCode} timeout`;
        this.emitLobby();
      }
    }, 900);

    this.emitLobby();
    return true;
  }

  handlePeerDisconnect(force = false) {
    if (!force && ((this.bc && this.transport === 'Local Tab') || this.apiRelay?.ready || this.relay?.ready || this.ntfyRelay?.ready)) return;
    if (this.role === 'host') {
      this.connected = false;
      this.cancelCountdown();
      this.emitLobby();
      this.callbacks.onDisconnect?.('peer_left');
    } else {
      this.connected = false;
      this.emitLobby();
      this.callbacks.onDisconnect?.('host_lost');
    }
  }

  setReady(ready) {
    const val = Boolean(ready);
    const me = this.getMyPlayer();
    if (me) me.ready = val;
    if (this.role === 'host') {
      if (!val) this.cancelCountdown();
      this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
      this.emitLobby();
      this.checkStartCountdown();
    } else if (this.role === 'guest') {
      this.sendRaw({ type: 'guestReady', clientId: this.clientId, ready: val });
      this.emitLobby();
    }
  }

  selectCharacter(charId) {
    const want = charId === 1 ? 1 : 0;
    if (this.lobby.status === 'playing' || this.lobby.status === 'countdown') return false;
    if (this.role === 'host') {
      const me = this.getMyPlayer();
      if (!me) return false;
      me.character = want;
      me.ready = false;
      this.cancelCountdown();
      this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
      this.emitLobby();
      return true;
    }
    if (this.role === 'guest') {
      const me = this.getMyPlayer();
      if (me) { me.character = want; me.ready = false; }
      this.sendRaw({ type: 'selectCharacter', clientId: this.clientId, character: want });
      this.emitLobby();
      return true;
    }
    return false;
  }

  updateConfig(patch = {}) {
    if (this.role !== 'host' || this.lobby.status === 'playing') return;
    if (typeof patch.mode === 'number') this.lobby.mode = Math.max(0, Math.min(1, patch.mode | 0));
    if (typeof patch.levelIndex === 'number') this.lobby.levelIndex = Math.max(0, Math.min(10, patch.levelIndex | 0));
    if (typeof patch.targetLimit === 'number') this.lobby.targetLimit = Math.max(1, Math.min(50, patch.targetLimit | 0));
    for (const p of this.lobby.players || []) p.ready = false;
    this.cancelCountdown();
    this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
    this.emitLobby();
  }

  cancelCountdown() {
    if (this.countdownTimer) { clearInterval(this.countdownTimer); this.countdownTimer = null; }
    if (this.lobby.status === 'countdown') { this.lobby.status = 'lobby'; this.lobby.countdown = 0; }
  }

  checkStartCountdown() {
    if (this.role !== 'host') return;
    const list = this.lobby.players || [];
    const allReady = list.length >= 2 && list.every((p) => p.ready);
    if (allReady && this.lobby.status === 'lobby') {
      this.lobby.status = 'countdown';
      this.lobby.countdown = 3;
      this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
      this.emitLobby();
      this.countdownTimer = setInterval(() => {
        const curList = this.lobby.players || [];
        if (curList.length < 2 || !curList.every((p) => p.ready)) {
          this.cancelCountdown();
          this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
          this.emitLobby();
          return;
        }
        this.lobby.countdown -= 1;
        if (this.lobby.countdown <= 0) {
          this.cancelCountdown();
          this.lobby.status = 'playing';
          const cfg = {
            mode: this.lobby.mode,
            levelIndex: this.lobby.levelIndex,
            targetLimit: this.lobby.targetLimit,
            players: curList.map((p) => ({ ...p })),
          };
          this.sendRaw({ type: 'startMatch', lobby: this.lobby, config: cfg });
          this.emitLobby();
          this.callbacks.onStartMatch?.(cfg);
        } else {
          this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
          this.emitLobby();
        }
      }, 650);
    }
  }

  sendInput(input) {
    if (this.role !== 'guest') return;
    this.sendRaw({ type: 'input', clientId: this.clientId, input });
  }

  sendSnapshot(snap) {
    if (this.role !== 'host') return;
    this.sendRaw({ type: 'snap', snap });
  }

  returnToLobby() {
    if (this.role !== 'host') return;
    for (const p of this.lobby.players || []) p.ready = false;
    this.lobby.status = 'lobby';
    this.lobby.countdown = 0;
    this.sendRaw({ type: 'returnLobby', lobby: this.lobby });
    this.emitLobby();
    this.callbacks.onReturnLobby?.();
  }

  handleMessage(msg) {
    if (!msg || !msg.type || msg._from === this.clientId) return;
    const dedupeKey = msg._from && msg._seq ? `${msg._from}:${msg._seq}` : '';
    if (dedupeKey) {
      if (this._seenSeq.has(dedupeKey)) return;
      this._seenSeq.add(dedupeKey);
      if (this._seenSeq.size > 400) {
        const it = this._seenSeq.values();
        for (let k = 0; k < 200; k += 1) this._seenSeq.delete(it.next().value);
      }
    }

    if (this.role === 'host') {
      const cid = msg.clientId || msg._from;
      const list = this.lobby.players || [];
      if (msg.type === 'guestJoin') {
        let player = list.find((p) => p.clientId === cid);
        if (!player) {
          if (list.length >= 4) {
            this.sendRaw({ type: 'roomFull', targetClientId: cid });
            return;
          }
          const usedSlots = new Set(list.map((p) => p.slot));
          let slot = 0;
          while (usedSlots.has(slot)) slot += 1;
          player = {
            clientId: cid,
            name: String(msg.guestName || `Clone 0${slot + 1}`).slice(0, 12),
            character: msg.character === 1 ? 1 : 0,
            slot,
            ready: Boolean(msg.ready),
            isHost: false,
          };
          list.push(player);
        } else {
          if (msg.guestName) player.name = String(msg.guestName).slice(0, 12);
          if (msg.ready) player.ready = true;
        }
        this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
        this.emitLobby();
        this.checkStartCountdown();
      } else if (msg.type === 'selectCharacter') {
        const player = list.find((p) => p.clientId === cid);
        if (player) {
          player.character = msg.character === 1 ? 1 : 0;
          player.ready = false;
          this.cancelCountdown();
          this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
          this.emitLobby();
        }
      } else if (msg.type === 'guestReady') {
        const player = list.find((p) => p.clientId === cid);
        if (player) {
          player.ready = Boolean(msg.ready);
          if (!player.ready) this.cancelCountdown();
          this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
          this.emitLobby();
          this.checkStartCountdown();
        }
      } else if (msg.type === 'input' && msg.input) {
        this.callbacks.onGuestInput?.(cid, msg.input);
      } else if (msg.type === 'peerLeave') {
        const idx = list.findIndex((p) => p.clientId === cid && !p.isHost);
        if (idx >= 0) {
          const left = list.splice(idx, 1)[0];
          this.cancelCountdown();
          if (list.length <= 1) this.connected = false;
          this.sendRaw({ type: 'lobbySync', lobby: this.lobby });
          this.emitLobby();
          this.callbacks.onGuestLeave?.(cid, left.name);
        }
      }
      return;
    }

    if (this.role === 'guest') {
      if (msg.type === 'roomFull' && msg.targetClientId === this.clientId) {
        this.statusNote = 'FULL (4/4)';
        this._clearJoinRetry();
        this.emitLobby();
      } else if (msg.type === 'lobbySync' && msg.lobby) {
        this.connected = true;
        this.statusNote = '';
        this._clearJoinRetry();
        this.lobby = { ...this.lobby, ...msg.lobby };
        this.emitLobby();
      } else if (msg.type === 'startMatch' && msg.config) {
        if (this.lobby.status === 'playing') return;
        this.lobby = { ...this.lobby, ...(msg.lobby || {}), status: 'playing' };
        this.emitLobby();
        this.callbacks.onStartMatch?.(msg.config);
      } else if (msg.type === 'snap' && msg.snap) {
        this.callbacks.onSnapshot?.(msg.snap);
      } else if (msg.type === 'returnLobby' && msg.lobby) {
        this.lobby = { ...this.lobby, ...msg.lobby, status: 'lobby' };
        this.emitLobby();
        this.callbacks.onReturnLobby?.();
      } else if (msg.type === 'peerLeave' && msg._role === 'host') {
        this.handlePeerDisconnect(true);
      }
    }
  }

  leaveRoom() {
    if (this.role && this.connected) {
      try { this.sendRaw({ type: 'peerLeave', clientId: this.clientId }); } catch {}
    }
    this.cancelCountdown();
    this._clearJoinRetry();
    this._clearHostBeacon();
    for (const c of this.conns.values()) { try { c?.close(); } catch {} }
    this.conns.clear();
    try { this.conn?.close(); } catch {}
    try { this.peer?.destroy(); } catch {}
    try { this.relay?.close(); } catch {}
    try { this.ntfyRelay?.close(); } catch {}
    try { this.apiRelay?.close(); } catch {}
    try { this.bc?.close(); } catch {}
    this.conn = null;
    this.peer = null;
    this.relay = null;
    this.ntfyRelay = null;
    this.apiRelay = null;
    this.bc = null;
    this.connected = false;
    this.role = null;
    this.roomCode = '';
    this.transport = '';
    this.statusNote = '';
    this.lobby.status = 'idle';
    this.lobby.players = [];
  }
}
