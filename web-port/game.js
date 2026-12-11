// Entry point for Clone 3D 1:1 Web Port (240x320 MIDP Engine + 3D Software Rasterizer + Quad-Transport MP)
import { mountPhaserRuntime } from './phaser-engine.js';
import { createOriginalFont } from './font-original.js';
import { parseCccTable } from './clone3d-io.js';
import { Clone3DSim } from './clone3d-sim.js';
import { getMenuHitTest, getSquadPopupHitTest, OriginalRenderer } from './render-original.js';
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
  for (let i = 0; i <= 58; i += 1) {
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
  audio.setVolume(saved.saveBytes?.[0] ?? 60);
  audio.setSoundEnabled(saved.saveBytes?.[1] !== 0);
  audio.setMusicEnabled(saved.saveBytes?.[16] !== 0);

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
  let lastSoundUiState = null;
  let lastEndMenuRecorded = false;

  function refreshDomLocalization() {
    const ui = textPack.getUi(sim.lang);
    const G = textPack.getG(sim.lang);
    btnMpLobby.textContent = ui.mpToolbarMp;
    btnLang.textContent = ui.mpToolbarLang;
    btnSound.textContent = `${ui.mpToolbarSound}${sim.soundEnabled ? ' ON' : ' OFF'}`;
    lastSoundUiState = sim.soundEnabled;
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
    sim.saveBytes[1] = sim.soundEnabled ? 1 : 0;
    audio.setSoundEnabled(sim.soundEnabled);
    audio.setMusicEnabled(sim.soundEnabled && sim.musicEnabled);
    if (!sim.soundEnabled || !sim.musicEnabled) audio.stopMidi();
    else sim._playLevelMusic();
    refreshDomLocalization();
    savePersistentData({ lang: sim.lang, saveBytes: Array.from(sim.saveBytes), records: sim.records });
    canvas.focus();
  });
  btnFullscreen.addEventListener('click', (e) => {
    e.currentTarget.blur();
    const stage = document.getElementById('viewport-stage');
    if (!document.fullscreenElement) stage?.requestFullscreen?.().catch(() => {});
    else document.exitFullscreen?.().catch(() => {});
    canvas.focus();
  });

  // Keyboard + Pointer Input State (Telex/IME-safe via event.code)
  const keys = new Set();
  let pendingDiscrete = { fire: false, interact: false, weaponCycle: false, crouchToggle: false, squadPopup: false, digit1: false, digit2: false, hash: false };
  let pendingMouseYaw = 0;
  let pendingMousePitch = 0;
  let inertiaYawVel = 0;

  let dragActive = false;
  let dragLastX = 0;
  let dragLastY = 0;
  let dragDistance = 0;

  function canvasCoords(ev) {
    const rect = canvas.getBoundingClientRect();
    return {
      x: Math.trunc(((ev.clientX - rect.left) * 240) / Math.max(1, rect.width)),
      y: Math.trunc(((ev.clientY - rect.top) * 320) / Math.max(1, rect.height)),
    };
  }

  function extractCheatChar(ev) {
    if (ev.key === '#' || (ev.shiftKey && ev.code === 'Digit3')) return '#';
    if (/^Digit([0-9])$/.test(ev.code) && !ev.shiftKey) return ev.code.slice(5);
    if (/^Numpad([0-9])$/.test(ev.code)) return ev.code.slice(6);
    if (/^[0-9]$/.test(ev.key)) return ev.key;
    return '';
  }

  window.addEventListener('keydown', (ev) => {
    if (['INPUT', 'TEXTAREA', 'SELECT'].includes(ev.target?.tagName)) return;
    audio.unlock();
    const code = ev.code;
    keys.add(code);

    if (sim.screenMode !== 'game') {
      ev.preventDefault();
      const isHash = ev.key === '#' || (ev.shiftKey && code === 'Digit3');
      sim.handleMenuInput({
        up: code === 'ArrowUp' || code === 'KeyW' || code === 'Numpad8' || code === 'Digit2',
        down: code === 'ArrowDown' || code === 'KeyS' || code === 'Numpad2' || code === 'Digit8',
        left: code === 'ArrowLeft' || code === 'KeyA' || code === 'Numpad4' || code === 'Digit4',
        right: code === 'ArrowRight' || code === 'KeyD' || code === 'Numpad6' || code === 'Digit6',
        ok: code === 'Enter' || code === 'Space' || code === 'Digit5' || code === 'Numpad5' || code === 'KeyF',
        fire: code === 'Space' || code === 'Digit5' || code === 'Numpad5' || code === 'KeyF' || code === 'Enter',
        back: code === 'Escape' || code === 'Backspace' || code === 'KeyM',
        hash: isHash || code === 'Escape' || code === 'Backspace',
        cheatChar: extractCheatChar(ev),
      });
      return;
    }

    if (code === 'Escape' || ev.key === '#' || (ev.shiftKey && code === 'Digit3')) {
      ev.preventDefault();
      if (sim.cutsceneActive) sim.skipCutscene();
      else if (sim.squadPopupOpen) sim.squadPopupOpen = false;
      else {
        sim.screenMode = 'menu';
        sim.menuId = 9;
        sim.menuCursor = 0;
        sim._playLevelMusic?.();
      }
      return;
    }
    if (code === 'Digit0' || code === 'Numpad0' || code === 'KeyR') {
      if (sim.squadPopupOpen) sim.squadPopupOpen = false;
      else pendingDiscrete.interact = true;
    }
    if (code === 'Tab') {
      ev.preventDefault();
      pendingDiscrete.weaponCycle = true;
    }
    if (code === 'KeyF' || code === 'Space' || code === 'Enter' || code === 'Digit5' || code === 'Numpad5') {
      pendingDiscrete.fire = true;
    }
    if (code === 'KeyC' || code === 'ControlLeft') pendingDiscrete.crouchToggle = true;
    if (ev.key === '*' || code === 'NumpadMultiply' || (ev.shiftKey && code === 'Digit8')) {
      pendingDiscrete.squadPopup = true;
    }
    if (code === 'Digit1') pendingDiscrete.digit1 = true;
    if (code === 'Digit2') pendingDiscrete.digit2 = true;
    if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', 'Space'].includes(code)) ev.preventDefault();
  });

  window.addEventListener('keyup', (ev) => {
    keys.delete(ev.code);
  });

  window.addEventListener('blur', () => {
    keys.clear();
    dragActive = false;
  });

  canvas.addEventListener('contextmenu', (ev) => ev.preventDefault());

  canvas.addEventListener('mousedown', (ev) => {
    audio.unlock();
    canvas.focus();
    if (sim.screenMode === 'game' && ev.button === 0) {
      dragActive = true;
      dragLastX = ev.clientX;
      dragLastY = ev.clientY;
      dragDistance = 0;
    }
  });

  window.addEventListener('mouseup', () => {
    dragActive = false;
  });

  canvas.addEventListener('wheel', (ev) => {
    if (sim.screenMode === 'menu') {
      ev.preventDefault();
      sim.handleMenuInput(ev.deltaY < 0 ? { up: true } : { down: true });
    } else if (sim.screenMode === 'game' && !sim.cutsceneActive) {
      ev.preventDefault();
      pendingDiscrete.weaponCycle = true;
    }
  }, { passive: false });

  canvas.addEventListener('click', (ev) => {
    audio.unlock();
    canvas.focus();
    const { x, y } = canvasCoords(ev);

    if (sim.screenMode === 'splash') {
      sim.handleMenuInput({ ok: true });
      return;
    }

    if (sim.screenMode === 'invaders' || sim.menuId === 28) {
      if (y >= 286 && x >= 130) {
        sim.handleMenuInput({ back: true, hash: true });
      } else {
        sim.handleMenuInput({ ok: true, fire: true });
      }
      return;
    }

    if (sim.screenMode !== 'game') {
      const hit = getMenuHitTest(sim, textPack, font, x, y);
      if (!hit) {
        if (sim.menuId === 0) sim.handleMenuInput({ ok: true });
        return;
      }
      if (hit.zone === 'title' || hit.zone === 'softkey_left') {
        sim.handleMenuInput({ ok: true, fire: true });
      } else if (hit.zone === 'softkey_right') {
        sim.handleMenuInput({ back: true });
      } else if (hit.zone === 'scroll_up' || hit.zone === 'arrow_up') {
        sim.handleMenuInput({ up: true });
      } else if (hit.zone === 'scroll_down' || hit.zone === 'arrow_down') {
        sim.handleMenuInput({ down: true });
      } else if (hit.zone === 'row') {
        sim.menuCursor = hit.index;
        sim.handleMenuInput({ ok: true, fire: true });
      }
      return;
    }

    // Active 3D game click
    if (dragDistance > 6) return;
    if (sim.cutsceneActive) {
      sim.skipCutscene();
      return;
    }
    if (sim.squadPopupOpen) {
      const sqHit = getSquadPopupHitTest(font, textPack.getG(sim.lang), x, y);
      if (sqHit) {
        if (sqHit.row === 0) sim.squadPopupOpen = false;
        else if (sqHit.row === 1) pendingDiscrete.digit1 = true;
        else if (sqHit.row === 2) pendingDiscrete.digit2 = true;
        return;
      }
    }

    pendingDiscrete.fire = true;
    try {
      const p = canvas.requestPointerLock?.();
      if (p && typeof p.catch === 'function') p.catch(() => {});
    } catch {}
  });

  window.addEventListener('mousemove', (ev) => {
    const sensMul = 0.25 + ((sim.sensitivity || 10) / 20) * 0.45;
    if (document.pointerLockElement === canvas && sim.screenMode === 'game') {
      // Non-inverted mouse look: +X turns right, -Y looks up
      pendingMouseYaw += ev.movementX * sensMul;
      pendingMousePitch += ev.movementY * (sensMul * 0.72);
    } else if (dragActive && sim.screenMode === 'game') {
      const dx = ev.clientX - dragLastX;
      const dy = ev.clientY - dragLastY;
      dragLastX = ev.clientX;
      dragLastY = ev.clientY;
      dragDistance += Math.abs(dx) + Math.abs(dy);
      const rect = canvas.getBoundingClientRect();
      const scale = 240 / Math.max(120, rect.width);
      pendingMouseYaw += dx * scale * sensMul * 1.45;
      pendingMousePitch += dy * scale * sensMul * 1.05;
    } else if (sim.screenMode === 'menu' && sim.menuId > 0 && ev.target === canvas) {
      const { x, y } = canvasCoords(ev);
      const hit = getMenuHitTest(sim, textPack, font, x, y);
      if (hit?.zone === 'row') {
        sim.menuCursor = hit.index;
      }
    }
  });

  function readLocalInput() {
    const layoutB = sim.controlLayout === 1;
    const rawTurnLeft = keys.has('ArrowLeft') || keys.has('KeyQ') || keys.has('Digit4') || keys.has('Numpad4');
    const rawTurnRight = keys.has('ArrowRight') || keys.has('KeyE') || keys.has('Digit6') || keys.has('Numpad6');
    const suppressDigitsForSquad = sim.squadPopupOpen && (pendingDiscrete.digit1 || pendingDiscrete.digit2);

    let mouseYaw = pendingMouseYaw;
    pendingMouseYaw = 0;
    const dpitch = Math.trunc(pendingMousePitch);
    pendingMousePitch -= dpitch;

    if (sim.inertiaEnabled) {
      inertiaYawVel = inertiaYawVel * 0.58 + mouseYaw * 0.42;
      if (Math.abs(inertiaYawVel) < 0.15) inertiaYawVel = 0;
      mouseYaw = inertiaYawVel;
    } else {
      inertiaYawVel = 0;
    }
    const dyaw = Math.trunc(mouseYaw);
    if (!sim.inertiaEnabled) pendingMouseYaw += mouseYaw - dyaw;

    const input = {
      forward: keys.has('KeyW') || keys.has('ArrowUp') || keys.has('Numpad8') || (!suppressDigitsForSquad && keys.has('Digit2')),
      backward: keys.has('KeyS') || keys.has('ArrowDown') || keys.has('Numpad2') || keys.has('Digit8'),
      turnLeft: rawTurnLeft,
      turnRight: rawTurnRight,
      strafeLeft: keys.has('KeyA') || keys.has('KeyZ') || (!layoutB && keys.has('Digit7')) || (layoutB && !suppressDigitsForSquad && keys.has('Digit1')),
      strafeRight: keys.has('KeyD') || keys.has('KeyX') || (!layoutB && keys.has('Digit9')) || (layoutB && keys.has('Digit3')),
      lookUp: keys.has('Numpad9') || (!layoutB && keys.has('Digit3')) || (layoutB && keys.has('Digit9')),
      lookDown: keys.has('Numpad7') || (!layoutB && !suppressDigitsForSquad && keys.has('Digit1')) || (layoutB && keys.has('Digit7')),
      fire: pendingDiscrete.fire || keys.has('Space') || keys.has('Digit5') || keys.has('Numpad5') || keys.has('KeyF'),
      interact: pendingDiscrete.interact,
      weaponCycle: pendingDiscrete.weaponCycle,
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
        sim.stepTick(inp);
      } else {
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

      // Sync toolbar sound label & volume/records cleanly
      if (lastSoundUiState !== sim.soundEnabled) {
        audio.setSoundEnabled(sim.soundEnabled);
        audio.setMusicEnabled(sim.soundEnabled && sim.musicEnabled);
        refreshDomLocalization();
      }
      if (sim.screenMode === 'game') {
        lastEndMenuRecorded = false;
      } else if (!sim.mpActive && sim.screenMode === 'menu' && (sim.menuId === 29 || sim.menuId === 30) && !lastEndMenuRecorded) {
        lastEndMenuRecorded = true;
        if (sim.score > 0) {
          const name = (mpNameInput.value || 'CLONE-01').trim().slice(0, 10) || 'CLONE-01';
          const nextRecs = [...(sim.records || []), { name, score: sim.score, level: sim.currentLevel }]
            .sort((a, b) => (b.score || 0) - (a.score || 0))
            .slice(0, 10);
          sim.records = nextRecs;
          savePersistentData({ lang: sim.lang, saveBytes: Array.from(sim.saveBytes), records: nextRecs });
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
