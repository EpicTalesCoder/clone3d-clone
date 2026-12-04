// Entry point for Clone 3D 1:1 Web Port (240x320 MIDP Engine + 3D Software Rasterizer + Quad-Transport MP)
import { mountPhaserRuntime } from './phaser-engine.js';
import { createOriginalFont } from './font-original.js';
import { parseCccTable } from './clone3d-io.js';
import { Clone3DSim } from './clone3d-sim.js';
import { OriginalRenderer } from './render-original.js';
import { Clone3DAudio } from './clone3d-audio.js';
import { MultiplayerClient, mergeRemoteInput } from './multiplayer.js';
import { createTextPack, LANG_ORDER, loadPersistentData, savePersistentData } from './storage-i18n.js';

async function fetchBytes(url) {
  try {
    const res = await fetch(url);
    if (!res.ok) return null;
    return new Uint8Array(await res.arrayBuffer());
  } catch {
    return null;
  }
}

function loadImage(url) {
  return new Promise((resolve) => {
    const img = new Image();
    img.onload = () => resolve(img);
    img.onerror = () => resolve(null);
    img.src = url;
  });
}

async function loadAllAssets() {
  const fetchTexPromises = {};
  for (let i = 1; i <= 56; i += 1) {
    fetchTexPromises[i] = fetchBytes(`assets/w/w${i}.png`);
  }
  const fetchPropPromises = {};
  for (let i = 0; i <= 44; i += 1) {
    fetchPropPromises[i] = fetchBytes(`assets/o/o${i}.png`);
  }
  const fetchFpPromises = {};
  for (let i = 1; i <= 11; i += 1) {
    if (i !== 8) fetchFpPromises[i] = fetchBytes(`assets/fp${i}.png`);
  }
  const fetchLvlPromises = {};
  const fetchScriptPromises = {};
  for (let i = 1; i <= 12; i += 1) {
    fetchLvlPromises[i] = fetchBytes(`assets/lvl${i}.png`);
    fetchScriptPromises[i] = fetchBytes(`assets/s${i}.png`);
  }

  const resolveObj = async (map) => {
    const keys = Object.keys(map);
    const vals = await Promise.all(keys.map((k) => map[k]));
    const out = {};
    keys.forEach((k, idx) => {
      if (vals[idx]) out[k] = vals[idx];
    });
    return out;
  };

  const [
    fntImg, lzImg, nlImg, orImg, orFImg, bImg, ccuImg,
    cfBytes, u0Bytes, cuBytes, cccBytes, oiBytes,
    tmBytes, heBytes, hhBytes, abBytes, tgBytes,
    textures, props, fp, levels, scripts,
    un1, un2, un3, un4,
    mm, mm0, mm1, mm2,
    w1, w2, w3, w4, w5,
  ] = await Promise.all([
    loadImage('assets/fnt.png'),
    loadImage('assets/lz.png'),
    loadImage('assets/nl.png'),
    loadImage('assets/or.png'),
    loadImage('assets/or_f.png'),
    loadImage('assets/b.png'),
    loadImage('assets/ccu.png'),
    fetchBytes('assets/cf.png'),
    fetchBytes('assets/u0.png'),
    fetchBytes('assets/cu.png'),
    fetchBytes('assets/ccc.png'),
    fetchBytes('assets/oi.png'),
    fetchBytes('assets/tm.png'),
    fetchBytes('assets/he.png'),
    fetchBytes('assets/hh.png'),
    fetchBytes('assets/ab.png'),
    fetchBytes('assets/tg.png'),
    resolveObj(fetchTexPromises),
    resolveObj(fetchPropPromises),
    resolveObj(fetchFpPromises),
    resolveObj(fetchLvlPromises),
    resolveObj(fetchScriptPromises),
    fetchBytes('assets/un1.png'),
    fetchBytes('assets/un2.png'),
    fetchBytes('assets/un3.png'),
    fetchBytes('assets/un4.png'),
    fetchBytes('assets/mm.mid'),
    fetchBytes('assets/mm0.mid'),
    fetchBytes('assets/mm1.mid'),
    fetchBytes('assets/mm2.mid'),
    fetchBytes('assets/1.wav'),
    fetchBytes('assets/2.wav'),
    fetchBytes('assets/3.wav'),
    fetchBytes('assets/4.wav'),
    fetchBytes('assets/5.wav'),
  ]);

  return {
    images: { fnt: fntImg, lz: lzImg, nl: nlImg, or: orImg, or_f: orFImg, b: bImg, ccu: ccuImg },
    cf: cfBytes,
    u0: u0Bytes,
    cu: cuBytes,
    ccc: cccBytes,
    oi: oiBytes,
    rawTexts: { tm: tmBytes, he: heBytes, hh: hhBytes, ab: abBytes, tg: tgBytes },
    textures,
    props,
    fp,
    levels,
    scripts,
    units: { 1: un1, 2: un2, 3: un3, 4: un4 },
    midi: { mm, mm0, mm1, mm2 },
    wavs: { 1: w1, 2: w2, 3: w3, 4: w4, 5: w5 },
  };
}

async function bootstrap() {
  const canvas = document.getElementById('game');
  const fpsCounter = document.getElementById('fps-counter');
  const assets = await loadAllAssets();
  const saved = loadPersistentData();
  const params = new URLSearchParams(window.location.search);
  const urlLang = params.get('lang');
  if (LANG_ORDER.includes(urlLang)) saved.lang = urlLang;

  const font = createOriginalFont(assets.images.fnt, assets.cf);
  const textPack = createTextPack(assets.rawTexts);
  const audio = new Clone3DAudio();
  audio.setAssets(assets.midi, assets.wavs);
  audio.sfxEnabled = saved.saveBytes?.[1] !== 0;
  audio.musicEnabled = saved.saveBytes?.[16] !== 0;

  const sim = new Clone3DSim(assets, textPack, audio, saved);
  const renderer = new OriginalRenderer({
    font,
    images: assets.images,
    textPack,
    cccTable: assets.ccc ? parseCccTable(assets.ccc) : [],
  });

  // Multiplayer DOM & Client wiring
  const mpLobby = document.getElementById('mp-lobby');
  const mpHomeView = document.getElementById('mp-home-view');
  const mpRoomView = document.getElementById('mp-room-view');
  const mpNameInput = document.getElementById('mp-name-input');
  const mpCodeInput = document.getElementById('mp-code-input');
  const mpHomeError = document.getElementById('mp-home-error');
  const mpRoomCodeEl = document.getElementById('mp-room-code');
  const mpTransportBadge = document.getElementById('mp-transport-badge');
  const mpModeSelect = document.getElementById('mp-mode-select');
  const mpLevelSelect = document.getElementById('mp-level-select');
  const mpLimitInput = document.getElementById('mp-limit-input');
  const mpChar0 = document.getElementById('mp-char-0');
  const mpChar1 = document.getElementById('mp-char-1');
  const mpPlayersList = document.getElementById('mp-players-list');
  const mpCountdown = document.getElementById('mp-countdown');
  const btnMpReady = document.getElementById('btn-mp-ready');
  const btnMpLobby = document.getElementById('btn-mp-lobby');
  const btnLang = document.getElementById('btn-lang');
  const btnSound = document.getElementById('btn-sound');
  const btnFullscreen = document.getElementById('btn-fullscreen');

  const guestInputs = new Map();

  function refreshDomLocalization() {
    const ui = textPack.getUi(sim.lang);
    const G = textPack.getG(sim.lang);
    btnMpLobby.textContent = ui.mpToolbarMp;
    btnLang.textContent = ui.mpToolbarLang;
    btnSound.textContent = `${ui.mpToolbarSound}${sim.soundEnabled ? ' ON' : ' OFF'}`;
    btnFullscreen.textContent = ui.mpToolbarFull;

    document.getElementById('mp-title').textContent = ui.mpTitle;
    document.getElementById('mp-subtitle').textContent = ui.mpSubtitle;
    document.getElementById('mp-name-label').textContent = ui.mpNameLabel;
    document.getElementById('btn-mp-create').textContent = ui.mpCreate;
    document.getElementById('mp-or-label').textContent = ui.mpOr;
    document.getElementById('btn-mp-join').textContent = ui.mpJoin;
    mpCodeInput.placeholder = ui.mpJoinPlaceholder;
    document.getElementById('mp-code-label').textContent = ui.mpCodeLabel;
    document.getElementById('btn-mp-copy').textContent = ui.mpCopy;
    document.getElementById('btn-mp-tab2').textContent = ui.mpTab2;
    document.getElementById('mp-mode-label').textContent = ui.mpModeLabel;
    document.getElementById('mp-level-label').textContent = ui.mpLevelLabel;
    document.getElementById('mp-limit-label').textContent = ui.mpLimitLabel;
    document.getElementById('mp-char0-name').textContent = ui.mpFaction0;
    document.getElementById('mp-char0-team').textContent = ui.mpFaction0Sub;
    document.getElementById('mp-char1-name').textContent = ui.mpFaction1;
    document.getElementById('mp-char1-team').textContent = ui.mpFaction1Sub;
    document.getElementById('btn-mp-leave').textContent = ui.mpLeave;
    mpModeSelect.options[0].textContent = ui.mpModeCoop;
    mpModeSelect.options[1].textContent = ui.mpModePvp;

    const prevLvl = mpLevelSelect.value;
    mpLevelSelect.innerHTML = '';
    for (let i = 0; i < 11; i += 1) {
      const opt = document.createElement('option');
      opt.value = String(i);
      opt.textContent = G[i === 10 ? 60 : 31 + i] || `Level ${i + 1}`;
      mpLevelSelect.appendChild(opt);
    }
    if (prevLvl) mpLevelSelect.value = prevLvl;
  }

  let mp = null;
  function renderLobbyView(lobby) {
    const ui = textPack.getUi(sim.lang);
    const inRoom = Boolean(lobby && lobby.roomCode);
    mpHomeView.hidden = inRoom;
    mpRoomView.hidden = !inRoom;
    if (!inRoom) return;

    mpRoomCodeEl.textContent = lobby.roomCode;
    mpTransportBadge.textContent = lobby.statusNote || lobby.transport || 'Local Tab';
    const isHost = lobby.role === 'host';
    mpModeSelect.value = String(lobby.mode ?? 0);
    mpLevelSelect.value = String(lobby.levelIndex ?? 0);
    mpLimitInput.value = String(lobby.targetLimit ?? 10);
    mpModeSelect.disabled = !isHost;
    mpLevelSelect.disabled = !isHost;
    mpLimitInput.disabled = !isHost;

    mpChar0.classList.toggle('active', lobby.myCharacter === 0);
    mpChar1.classList.toggle('active', lobby.myCharacter === 1);

    const me = (lobby.players || []).find((p) => p.clientId === mp.clientId);
    btnMpReady.textContent = me?.ready ? `✓ ${ui.mpReady}` : ui.mpUnready;
    btnMpReady.classList.toggle('is-ready', Boolean(me?.ready));

    if (lobby.status === 'countdown' && lobby.countdown > 0) {
      mpCountdown.hidden = false;
      mpCountdown.textContent = `${ui.mpStartWait} ${lobby.countdown}s...`;
    } else {
      mpCountdown.hidden = true;
    }

    mpPlayersList.innerHTML = '';
    for (let s = 0; s < 4; s += 1) {
      const pl = (lobby.players || []).find((p) => p.slot === s);
      const row = document.createElement('div');
      row.className = `mp-slot${pl ? '' : ' is-empty'}`;
      row.innerHTML = pl
        ? `<span><strong>${pl.name}</strong> ${pl.isHost ? '(HOST)' : ''} · ${pl.character === 1 ? 'GUARD' : 'CLONE'}</span>
           <span class="mp-ready-pill${pl.ready ? ' ready' : ''}">${pl.ready ? ui.mpReady : ui.mpUnready}</span>`
        : `<span>Slot ${s + 1}</span><span>---</span>`;
      mpPlayersList.appendChild(row);
    }
  }

  mp = new MultiplayerClient({
    onLobbyUpdate: (lobby) => renderLobbyView(lobby),
    onStartMatch: (cfg) => {
      mpLobby.hidden = true;
      sim.mpActive = true;
      sim.mpRole = mp.role;
      sim.mpMode = cfg.mode ?? 0;
      sim.mpTargetLimit = cfg.targetLimit ?? 10;
      const myPl = cfg.players.find((p) => p.clientId === mp.clientId);
      sim.mpSlot = myPl ? myPl.slot : 0;
      sim.mpPlayers = cfg.players.map((p) => ({
        slot: p.slot, clientId: p.clientId, name: p.name, character: p.character,
        x: 0, y: 0, z: 0, yaw: 0, pitch: 270, hp: 100, weapon: 1, kills: 0, deaths: 0,
      }));
      sim.startNewGame((cfg.levelIndex ?? 0) + 1, true);
      canvas.focus();
    },
    onGuestInput: (clientId, input) => {
      const prev = guestInputs.get(clientId);
      guestInputs.set(clientId, mergeRemoteInput(prev, input));
    },
    onSnapshot: (snap) => {
      if (mp.role === 'guest') sim.applyMpSnapshot(snap);
    },
    onReturnLobby: () => {
      sim.mpActive = false;
      mpLobby.hidden = false;
    },
  });

  function openMpLobby() {
    mpLobby.hidden = false;
    renderLobbyView({ ...mp.lobby, role: mp.role, clientId: mp.clientId, myCharacter: mp.getMyPlayer()?.character ?? 0, transport: mp.transport, statusNote: mp.statusNote });
  }

  sim.onOpenMpLobby = openMpLobby;
  sim.onLangChange = () => refreshDomLocalization();
  refreshDomLocalization();

  // Bind Lobby & Toolbar buttons
  btnMpLobby.addEventListener('click', (e) => { e.currentTarget.blur(); openMpLobby(); });
  document.getElementById('btn-mp-close').addEventListener('click', () => { mpLobby.hidden = true; canvas.focus(); });
  document.getElementById('btn-mp-create').addEventListener('click', () => {
    mpHomeError.hidden = true;
    mp.createRoom(mpNameInput.value || 'Clone 01', {
      mode: Number(mpModeSelect.value) || 0,
      levelIndex: Number(mpLevelSelect.value) || 0,
      targetLimit: Number(mpLimitInput.value) || 10,
    });
  });
  document.getElementById('btn-mp-join').addEventListener('click', () => {
    mpHomeError.hidden = true;
    if (!mp.joinRoom(mpCodeInput.value, mpNameInput.value || 'Clone 02', 0)) {
      mpHomeError.hidden = false;
      mpHomeError.textContent = 'Invalid room code';
    }
  });
  document.getElementById('btn-mp-copy').addEventListener('click', async () => {
    const u = new URL(window.location.href);
    u.searchParams.set('mp', mp.roomCode);
    try { await navigator.clipboard.writeText(u.toString()); } catch {}
    document.getElementById('btn-mp-copy').textContent = textPack.getUi(sim.lang).mpCopied;
    setTimeout(() => { document.getElementById('btn-mp-copy').textContent = textPack.getUi(sim.lang).mpCopy; }, 1200);
  });
  document.getElementById('btn-mp-tab2').addEventListener('click', () => {
    const u = new URL(window.location.href);
    u.searchParams.set('mp', mp.roomCode);
    window.open(u.toString(), '_blank', 'noopener');
  });
  mpModeSelect.addEventListener('change', () => mp.updateConfig({ mode: Number(mpModeSelect.value) }));
  mpLevelSelect.addEventListener('change', () => mp.updateConfig({ levelIndex: Number(mpLevelSelect.value) }));
  mpLimitInput.addEventListener('change', () => mp.updateConfig({ targetLimit: Number(mpLimitInput.value) }));
  mpChar0.addEventListener('click', () => mp.selectCharacter(0));
  mpChar1.addEventListener('click', () => mp.selectCharacter(1));
  btnMpReady.addEventListener('click', () => {
    const me = mp.getMyPlayer();
    mp.setReady(!(me?.ready));
  });
  document.getElementById('btn-mp-leave').addEventListener('click', () => {
    mp.leaveRoom();
    sim.mpActive = false;
    mpHomeView.hidden = false;
    mpRoomView.hidden = true;
  });

  btnLang.addEventListener('click', (e) => {
    e.currentTarget.blur();
    const next = LANG_ORDER[(LANG_ORDER.indexOf(sim.lang) + 1) % LANG_ORDER.length];
    sim.lang = next;
    refreshDomLocalization();
    savePersistentData({ lang: next, saveBytes: Array.from(sim.saveBytes), records: sim.records });
    canvas.focus();
  });
  btnSound.addEventListener('click', (e) => {
    e.currentTarget.blur();
    audio.unlock();
    sim.soundEnabled = !sim.soundEnabled;
    audio.sfxEnabled = sim.soundEnabled;
    audio.musicEnabled = sim.soundEnabled && sim.musicEnabled;
    if (!audio.musicEnabled) audio.stopMidi();
    else sim._playLevelMusic();
    refreshDomLocalization();
    canvas.focus();
  });
  btnFullscreen.addEventListener('click', (e) => {
    e.currentTarget.blur();
    const stage = document.getElementById('viewport-stage');
    if (!document.fullscreenElement) stage?.requestFullscreen?.().catch(() => {});
    else document.exitFullscreen?.().catch(() => {});
    canvas.focus();
  });

  // Keyboard + Pointer Input State (event.code Telex/IME safe)
  const keys = new Set();
  let pendingMenuClicks = [];
  let pendingDiscrete = { fire: false, interact: false, weaponCycle: false, crouchToggle: false, squadPopup: false, digit1: false, digit2: false, hash: false };
  let pendingMouseYaw = 0;
  let pendingMousePitch = 0;

  window.addEventListener('keydown', (ev) => {
    if (['INPUT', 'TEXTAREA', 'SELECT'].includes(ev.target?.tagName)) return;
    audio.unlock();
    const code = ev.code;
    keys.add(code);

    if (sim.screenMode !== 'game') {
      ev.preventDefault();
      sim.handleMenuInput({
        up: code === 'ArrowUp' || code === 'KeyW' || code === 'Numpad8' || code === 'Digit2',
        down: code === 'ArrowDown' || code === 'KeyS' || code === 'Numpad2' || code === 'Digit8',
        left: code === 'ArrowLeft' || code === 'KeyA' || code === 'Numpad4' || code === 'Digit4',
        right: code === 'ArrowRight' || code === 'KeyD' || code === 'Numpad6' || code === 'Digit6',
        ok: code === 'Enter' || code === 'Space' || code === 'Digit5' || code === 'Numpad5' || code === 'KeyF',
        fire: code === 'Space' || code === 'Digit5',
        back: code === 'Escape' || code === 'Backspace' || code === 'KeyM',
        hash: ev.key === '#' || code === 'Escape' || code === 'Backspace',
        cheatChar: ev.key === '#' || /^[0-9]$/.test(ev.key) ? ev.key : '',
      });
      return;
    }

    if (code === 'Escape' || ev.key === '#') {
      ev.preventDefault();
      if (sim.cutsceneActive) sim.skipCutscene();
      else { sim.screenMode = 'menu'; sim.menuId = 9; sim.menuCursor = 0; }
      return;
    }
    if (code === 'Digit0' || code === 'Numpad0' || code === 'KeyR' || code === 'KeyE') {
      if (code === 'Digit0' || code === 'Numpad0' || code === 'KeyR') pendingDiscrete.interact = true;
    }
    if (code === 'KeyF' || code === 'Space' || code === 'Enter' || code === 'Digit5' || code === 'Numpad5') {
      pendingDiscrete.fire = true;
    }
    if (code === 'KeyC' || code === 'ControlLeft') pendingDiscrete.crouchToggle = true;
    if (ev.key === '*' || code === 'NumpadMultiply') pendingDiscrete.squadPopup = true;
    if (code === 'Digit1') pendingDiscrete.digit1 = true;
    if (code === 'Digit2') pendingDiscrete.digit2 = true;
    if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', 'Space'].includes(code)) ev.preventDefault();
  });

  window.addEventListener('keyup', (ev) => {
    keys.delete(ev.code);
  });

  canvas.addEventListener('click', (ev) => {
    audio.unlock();
    canvas.focus();
    const rect = canvas.getBoundingClientRect();
    const x = Math.trunc(((ev.clientX - rect.left) * 240) / Math.max(1, rect.width));
    const y = Math.trunc(((ev.clientY - rect.top) * 320) / Math.max(1, rect.height));
    if (sim.screenMode !== 'game') {
      if (y >= 290 && x > 140 && sim.menuId > 1) {
        sim.handleMenuInput({ back: true });
      } else {
        pendingMenuClicks.push({ x, y });
        sim.handleMenuInput({ ok: true, fire: true });
      }
    } else {
      pendingDiscrete.fire = true;
      canvas.requestPointerLock?.();
    }
  });

  window.addEventListener('mousemove', (ev) => {
    if (document.pointerLockElement === canvas && sim.screenMode === 'game') {
      pendingMouseYaw += ev.movementX * 0.35;
      pendingMousePitch += ev.movementY * 0.25;
    }
  });

  function readLocalInput() {
    const dyaw = Math.trunc(pendingMouseYaw);
    const dpitch = Math.trunc(pendingMousePitch);
    pendingMouseYaw -= dyaw;
    pendingMousePitch -= dpitch;

    const input = {
      forward: keys.has('KeyW') || keys.has('ArrowUp') || keys.has('Digit2') || keys.has('Numpad8'),
      backward: keys.has('KeyS') || keys.has('ArrowDown') || keys.has('Digit8') || keys.has('Numpad2'),
      turnLeft: keys.has('ArrowLeft') || keys.has('KeyQ') || keys.has('Digit4') || keys.has('Numpad4'),
      turnRight: keys.has('ArrowRight') || keys.has('KeyE') || keys.has('Digit6') || keys.has('Numpad6'),
      strafeLeft: keys.has('KeyA') || keys.has('KeyZ') || keys.has('Digit7'),
      strafeRight: keys.has('KeyD') || keys.has('KeyX') || keys.has('Digit9'),
      lookUp: keys.has('Digit3') || keys.has('Numpad9'),
      lookDown: keys.has('Digit1') || keys.has('Numpad7'),
      fire: pendingDiscrete.fire || keys.has('Space') || keys.has('Digit5'),
      interact: pendingDiscrete.interact,
      weaponCycle: false,
      crouchToggle: pendingDiscrete.crouchToggle,
      squadPopup: pendingDiscrete.squadPopup,
      digit1: pendingDiscrete.digit1,
      digit2: pendingDiscrete.digit2,
      hash: pendingDiscrete.hash,
      mouseDeltaYaw: dyaw,
      mouseDeltaPitch: dpitch,
    };
    pendingDiscrete = { fire: false, interact: false, weaponCycle: false, crouchToggle: false, squadPopup: false, digit1: false, digit2: false, hash: false };
    return input;
  }

  // Handle URL launch shortcuts (?mp=C3xxxx or ?screen=game&level=N)
  const mpCodeParam = params.get('mp');
  const screenParam = params.get('screen');
  const levelParam = Number(params.get('level') || 1);
  if (mpCodeParam) {
    openMpLobby();
    mpCodeInput.value = mpCodeParam;
    mp.joinRoom(mpCodeParam, mpNameInput.value || 'Clone 02', 0);
  } else if (screenParam === 'game') {
    sim.startNewGame(Math.max(1, Math.min(12, levelParam || 1)), false);
  } else if (screenParam === 'invaders') {
    sim.invaders.reset(false);
    sim.invaders.mode = 1;
    sim.menuId = 28;
    sim.screenMode = 'invaders';
  }

  // Expose automation / QA debug handle
  window.__C3D_APP__ = { sim, renderer, audio, mp, openMpLobby, guestInputs };

  mountPhaserRuntime({
    canvas,
    width: 240,
    height: 320,
    tickMs: 77,
    onStepSimulation() {
      const inp = readLocalInput();
      if (sim.mpActive && mp.role === 'guest') {
        mp.sendInput(inp);
        // Client predicts smooth look/move on local slot while snapshots correct
        sim.stepTick(inp);
      } else {
        // Apply buffered remote guest inputs on host
        if (sim.mpActive && mp.role === 'host') {
          for (const pl of sim.mpPlayers) {
            if (pl.slot === 0) continue;
            const gInp = guestInputs.get(pl.clientId);
            if (gInp) {
              const u = sim.state.i.find((e) => e && e.mpSlot === pl.slot);
              if (u) {
                if (gInp.turnLeft) u.D = (u.D + 350) % 360;
                if (gInp.turnRight) u.D = (u.D + 10) % 360;
                if (gInp.forward) {
                  u.w -= Math.round(Math.sin((u.D * Math.PI) / 180) * 65536 * 14);
                  u.x -= Math.round(Math.cos((u.D * Math.PI) / 180) * 65536 * 14);
                }
                if (gInp.backward) {
                  u.w += Math.round(Math.sin((u.D * Math.PI) / 180) * 65536 * 12);
                  u.x += Math.round(Math.cos((u.D * Math.PI) / 180) * 65536 * 12);
                }
                pl.x = u.w; pl.y = u.x; pl.z = u.y; pl.yaw = u.D; pl.firePulse = gInp.fire ? 1 : 0;
              }
              guestInputs.delete(pl.clientId);
            }
          }
        }
        sim.stepTick(inp);
        if (sim.mpActive && mp.role === 'host') {
          mp.sendSnapshot(sim.packMpSnapshot());
        }
      }
    },
    onFrameInterpolate() {
      return true;
    },
    onRenderFrame(ctx) {
      renderer.render(ctx, sim);
    },
    onFpsUpdate(fps) {
      if (fpsCounter) fpsCounter.textContent = `${fps} FPS`;
    },
  });
}

bootstrap();
