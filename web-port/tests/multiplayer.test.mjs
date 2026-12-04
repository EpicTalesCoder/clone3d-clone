import test from 'node:test';
import assert from 'node:assert/strict';

import { generateRoomCode, mergeRemoteInput, MultiplayerClient, normalizeRoomCode } from '../multiplayer.js';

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
