import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import { generateRoomCode, mergeRemoteInput, MultiplayerClient, normalizeRoomCode } from '../multiplayer.js';
import { Clone3DSim } from '../clone3d-sim.js';
import { createTextPack } from '../storage-i18n.js';

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..', 'assets');
const readOpt = (rel) => {
  const full = path.join(ROOT, rel);
  return fs.existsSync(full) ? new Uint8Array(fs.readFileSync(full)) : null;
};

function loadAssetsMinimal() {
  const textures = {};
  for (let i = 1; i <= 56; i += 1) { const b = readOpt(`w/w${i}.png`); if (b) textures[i] = b; }
  const props = {};
  for (let i = 0; i <= 58; i += 1) { const b = readOpt(`o/o${i}.png`); if (b) props[i] = b; }
  const fp = {};
  for (let i = 1; i <= 11; i += 1) { if (i !== 8) { const b = readOpt(`fp${i}.png`); if (b) fp[i] = b; } }
  const levels = { 1: readOpt('lvl1.png'), 2: readOpt('lvl2.png') };
  const scripts = { 1: readOpt('s1.png'), 2: readOpt('s2.png') };
  return {
    u0: readOpt('u0.png'), cu: readOpt('cu.png'), ccc: readOpt('ccc.png'), oi: readOpt('oi.png'),
    rawTexts: { tm: readOpt('tm.png'), he: readOpt('he.png'), hh: readOpt('hh.png'), ab: readOpt('ab.png'), tg: readOpt('tg.png') },
    textures, props, fp, levels, scripts,
    units: { 1: readOpt('un1.png'), 2: readOpt('un2.png'), 3: readOpt('un3.png'), 4: readOpt('un4.png') },
  };
}

test('C3 room code generation and normalization isolate room namespace', () => {
  const code = generateRoomCode();
  assert.match(code, /^C3[0-9]{4}$/);
  assert.equal(normalizeRoomCode('4829'), 'C34829');
  assert.equal(normalizeRoomCode(' c3-9911 '), 'C39911');
});

test('mergeRemoteInput OR-latches discrete actions across missed ticks', () => {
  const first = mergeRemoteInput(null, { forward: true, fire: true, interact: false });
  const second = mergeRemoteInput(first, { forward: false, fire: false, interact: true });
  assert.equal(second.forward, false);
  assert.equal(second.fire, true);
  assert.equal(second.interact, true);
});

test('host-guest lobby handshake, character selection, and snapshot delivery', () => {
  const hostEvents = [];
  const guestEvents = [];

  const host = new MultiplayerClient({
    onLobbyUpdate: (l) => hostEvents.push(l),
  });
  const guest = new MultiplayerClient({
    onLobbyUpdate: (l) => guestEvents.push(l),
  });

  // Wire direct in-memory loopback transport
  host.sendRaw = (msg) => {
    const pkt = { ...msg, _from: host.clientId, _role: 'host', _seq: ++host._seqOut };
    guest.handleMessage(pkt);
    return true;
  };
  guest.sendRaw = (msg) => {
    const pkt = { ...msg, _from: guest.clientId, _role: 'guest', _seq: ++guest._seqOut };
    host.handleMessage(pkt);
    return true;
  };

  const room = host.createRoom('CloneAlpha', { mode: 0, levelIndex: 2, targetLimit: 10 });
  guest.role = 'guest';
  guest.roomCode = room;
  guest.sendRaw({ type: 'guestJoin', clientId: guest.clientId, guestName: 'GuardBeta', character: 1, ready: false });

  assert.equal(host.lobby.players.length, 2);
  assert.equal(guest.lobby.players.length, 2);
  assert.equal(guest.lobby.levelIndex, 2);

  guest.selectCharacter(1);
  assert.equal(host.lobby.players[1].character, 1);

  host.setReady(true);
  guest.setReady(true);
  assert.equal(host.lobby.status, 'countdown');

  host.leaveRoom();
  guest.leaveRoom();
});

test('2-4P Co-op and PvP match unit spawning and host->guest snapshot state sync', () => {
  const assets = loadAssetsMinimal();
  const textPack = createTextPack(assets.rawTexts);
  const hostSim = new Clone3DSim(assets, textPack, null, { lang: 'en' });
  const guestSim = new Clone3DSim(assets, textPack, null, { lang: 'en' });

  const players4 = [
    { slot: 0, clientId: 'p0', name: 'Host', character: 0, ready: true },
    { slot: 1, clientId: 'p1', name: 'Guest1', character: 0, ready: true },
    { slot: 2, clientId: 'p2', name: 'Guest2', character: 1, ready: true },
    { slot: 3, clientId: 'p3', name: 'Guest3', character: 1, ready: true },
  ];

  const startMatch = (sim, role, mySlot, mode, levelNum, players) => {
    sim.mpActive = true;
    sim.mpRole = role;
    sim.mpMode = mode;
    sim.mpTargetLimit = 10;
    sim.mpSlot = mySlot;
    sim.mpPlayers = players.map((p) => ({
      slot: p.slot, clientId: p.clientId, name: p.name, character: p.character,
      x: 0, y: 0, z: 0, yaw: 0, pitch: 270, hp: 100, weapon: 1, kills: 0, deaths: 0,
    }));
    sim.startNewGame(levelNum, true);
  };

  // Co-op 4P start
  startMatch(hostSim, 'host', 0, 0, 1, players4);
  startMatch(guestSim, 'guest', 1, 0, 1, players4);

  assert.equal(hostSim.mpActive, true);
  assert.equal(hostSim.mpPlayers.length, 4);
  const remoteOnHost = hostSim.state.i.filter((u) => u && u.mpSlot != null);
  assert.equal(remoteOnHost.length, 3, 'host should spawn 3 remote player units for 4P match');

  // Move host forward and sync snapshot to guest
  for (let t = 0; t < 10; t += 1) hostSim.stepTick({ forward: true, turnRight: true });
  const snap = hostSim.packMpSnapshot();
  assert.equal(snap.players.length, 4);
  guestSim.applyMpSnapshot(snap);

  const hostUnitOnGuest = guestSim.state.i.find((u) => u && u.mpSlot === 0);
  assert.ok(hostUnitOnGuest, 'guest must have host remote unit');
  assert.equal(hostUnitOnGuest.w, hostSim.state.i[0].w);
  assert.equal(hostUnitOnGuest.x, hostSim.state.i[0].x);
  assert.equal(hostUnitOnGuest.D, hostSim.state.i[0].D);

  // PvP 2P start
  const players2 = players4.slice(0, 2);
  startMatch(hostSim, 'host', 0, 1, 2, players2);
  assert.equal(hostSim.mpMode, 1);
  assert.equal(hostSim.mpPlayers.length, 2);
});
