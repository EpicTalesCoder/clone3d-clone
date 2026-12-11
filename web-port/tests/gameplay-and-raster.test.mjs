import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import { Clone3DSim } from '../clone3d-sim.js';
import { collectVisibleSectors, renderScene3D } from '../clone3d-raster.js';
import { projectPoint, transformPointToCamera } from '../clone3d-math.js';
import { createTextPack } from '../storage-i18n.js';

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..', 'assets');
const readOpt = (rel) => {
  const full = path.join(ROOT, rel);
  return fs.existsSync(full) ? new Uint8Array(fs.readFileSync(full)) : null;
};

function loadAssetsNode() {
  const textures = {};
  for (let i = 1; i <= 56; i += 1) { const b = readOpt(`w/w${i}.png`); if (b) textures[i] = b; }
  const props = {};
  for (let i = 0; i <= 44; i += 1) { const b = readOpt(`o/o${i}.png`); if (b) props[i] = b; }
  const fp = {};
  for (let i = 1; i <= 11; i += 1) { if (i !== 8) { const b = readOpt(`fp${i}.png`); if (b) fp[i] = b; } }
  const levels = {}, scripts = {};
  for (let i = 1; i <= 12; i += 1) {
    levels[i] = readOpt(`lvl${i}.png`);
    scripts[i] = readOpt(`s${i}.png`);
  }
  return {
    u0: readOpt('u0.png'),
    cu: readOpt('cu.png'),
    ccc: readOpt('ccc.png'),
    oi: readOpt('oi.png'),
    rawTexts: {
      tm: readOpt('tm.png'),
      he: readOpt('he.png'),
      hh: readOpt('hh.png'),
      ab: readOpt('ab.png'),
      tg: readOpt('tg.png'),
    },
    textures,
    props,
    fp,
    levels,
    scripts,
    units: { 1: readOpt('un1.png'), 2: readOpt('un2.png'), 3: readOpt('un3.png'), 4: readOpt('un4.png') },
  };
}

test('3D software rasterizer produces richly textured non-black pixels across campaign levels', () => {
  const assets = loadAssetsNode();
  const textPack = createTextPack(assets.rawTexts);
  const sim = new Clone3DSim(assets, textPack, null, { lang: 'vi' });

  for (let lvl = 1; lvl <= 12; lvl += 1) {
    sim.startNewGame(lvl, false);
    if (sim.cutsceneActive) sim.skipCutscene();
    sim.stepTick({});
    collectVisibleSectors([126, 127, 120, 121], sim.state.X, sim.state);
    renderScene3D(sim.state);

    let nonBlack = 0;
    const uniqueColors = new Set();
    for (let i = 0; i < 60000; i += 1) {
      const rgb = sim.state.s[i];
      if ((rgb & 0xffffff) !== 0) {
        nonBlack += 1;
        if (uniqueColors.size < 256) uniqueColors.add(rgb & 0xffffff);
      }
    }
    const coverage = nonBlack / 60000;
    assert.ok(coverage > 0.5, `lvl${lvl} pixel coverage too low: ${(coverage * 100).toFixed(1)}%`);
    assert.ok(uniqueColors.size >= 20, `lvl${lvl} too few colors: ${uniqueColors.size}`);
  }
});

test('gameplay firing, cheats, cutscene skip, and Space Invaders mini-game', () => {
  const assets = loadAssetsNode();
  const textPack = createTextPack(assets.rawTexts);
  const sim = new Clone3DSim(assets, textPack, null, { lang: 'en' });

  sim.startNewGame(1, false);
  assert.equal(sim.cutsceneActive, true);
  sim.skipCutscene();
  assert.equal(sim.cutsceneActive, false);

  const w = sim.state.aj;
  const clipBefore = sim.state.l[w];
  sim.stepTick({ fire: true });
  assert.equal(sim.state.l[w], clipBefore - 1, 'firing consumes ammo');
  assert.equal(sim.state.v, true, 'muzzle flash flag toggles on shot');

  // Cheat code #8885 on pause menu
  sim.screenMode = 'menu';
  sim.menuId = 9;
  for (const ch of ['#', '8', '8', '8', '5']) {
    sim.handleMenuInput({ cheatChar: ch });
  }
  assert.equal(sim.state.by[5], 1, '#8885 unlocks all weapons');

  // Space Invaders mini-game ticks cleanly
  sim.invaders.reset(false);
  sim.invaders.mode = 1;
  sim.invaders.fireOrConfirm();
  assert.ok(sim.invaders.bullets.length >= 1);
  sim.invaders.step({ left: true, fire: false });
  assert.ok(sim.invaders.playerX < 120);
});

test('camera mouse-look, turning, pitch, and strafe project stationary target in non-inverted direction', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'vi' });
  sim.startNewGame(1, false);
  sim.skipCutscene();

  const p0 = sim.state.i[0];
  const measureTarget = () => {
    const pt = { j: 0, k: -200 << 16, l: 0, a: 0, b: 0, c: 0, d: 0, e: 0 };
    const testState = {
      ab: [0, 0, 0],
      aa: p0.D,
      Z: p0.C,
    };
    transformPointToCamera(pt, testState);
    projectPoint(pt, 240 << 16);
    // Use camera-space offset directly matching drawPerspectiveLitTriangle
    const screenX = (0x780000n + (BigInt(pt.a) * BigInt(0xf00000)) / BigInt(pt.c || 1)) >> 16n;
    const screenY = (0x7e0000n - (BigInt(pt.b) * BigInt(0xf00000)) / BigInt(pt.c || 1)) >> 16n;
    return { x: Number(screenX), y: Number(screenY) };
  };

  const resetCam = () => {
    p0.w = 0; p0.x = 0; p0.y = 0;
    p0.D = 0; p0.C = 270;
    sim.state.aa = 0; sim.state.Z = 270;
  };

  resetCam();
  assert.deepEqual(measureTarget(), { x: 120, y: 126 });

  // Mouse right -> target shifts left on screen (camera rotated right)
  sim.stepTick({ mouseDeltaYaw: 10 });
  assert.ok(measureTarget().x < 120, 'mouseDeltaYaw > 0 must turn camera right (world shifts left)');

  // Mouse left -> target shifts right on screen (camera rotated left)
  resetCam();
  sim.stepTick({ mouseDeltaYaw: -10 });
  assert.ok(measureTarget().x > 120, 'mouseDeltaYaw < 0 must turn camera left (world shifts right)');

  // Mouse up (movementY < 0 -> mouseDeltaPitch < 0) -> target shifts down on screen (camera looked up)
  resetCam();
  sim.stepTick({ mouseDeltaPitch: -10 });
  assert.ok(measureTarget().y > 126, 'mouseDeltaPitch < 0 must tilt camera up (world shifts down)');

  // Mouse down (movementY > 0 -> mouseDeltaPitch > 0) -> target shifts up on screen (camera looked down)
  resetCam();
  sim.stepTick({ mouseDeltaPitch: 10 });
  assert.ok(measureTarget().y < 126, 'mouseDeltaPitch > 0 must tilt camera down (world shifts up)');

  // Keyboard turnRight/turnLeft & lookUp/lookDown
  resetCam();
  sim.stepTick({ turnRight: true });
  assert.ok(measureTarget().x < 120, 'turnRight must turn right');
  resetCam();
  sim.stepTick({ turnLeft: true });
  assert.ok(measureTarget().x > 120, 'turnLeft must turn left');
  resetCam();
  sim.stepTick({ lookUp: true });
  assert.ok(measureTarget().y > 126, 'lookUp must look up');
  resetCam();
  sim.stepTick({ lookDown: true });
  assert.ok(measureTarget().y < 126, 'lookDown must look down');
});

test('walking out of spawn across sectors keeps valid AABB, grounded Z, and >75% 3D pixel coverage', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'vi' });

  for (const lvl of [1, 2, 4, 6]) {
    sim.startNewGame(lvl, false);
    sim.skipCutscene();
    const visited = new Set([sim.state.X]);
    for (let step = 0; step < 120; step += 1) {
      const inp =
        step < 35
          ? { forward: true }
          : step < 50
            ? { forward: true, turnLeft: true }
            : step < 90
              ? { forward: true }
              : { forward: true, turnRight: true };
      sim.stepTick(inp);

      const p0 = sim.state.i[0];
      const sec = sim.state.g[p0.B];
      assert.ok(sec, `lvl${lvl} tick ${step}: sector ${p0.B} missing`);
      assert.ok(p0.w >= sec.g && p0.w <= sec.d, `lvl${lvl} tick ${step}: X out of sector bounds`);
      assert.ok(p0.x >= sec.h && p0.x <= sec.e, `lvl${lvl} tick ${step}: Y out of sector bounds`);
      assert.ok(Math.abs(p0.y >> 16) < 3000, `lvl${lvl} tick ${step}: Z escaped ceiling/floor (${p0.y >> 16})`);
      visited.add(sim.state.X);

      collectVisibleSectors([126, 127, 120, 121], sim.state.X, sim.state);
      renderScene3D(sim.state);
      let nonBlack = 0;
      for (let i = 0; i < 60000; i += 1) {
        if ((sim.state.s[i] & 0xffffff) !== 0) nonBlack += 1;
      }
      const cov = nonBlack / 60000;
      assert.ok(cov > 0.75, `lvl${lvl} tick ${step} dark frame in sector ${sim.state.X}: ${(cov * 100).toFixed(1)}%`);
    }
    assert.ok(visited.size >= 2, `lvl${lvl} must cross into neighboring sector(s), only saw ${[...visited]}`);
  }
});

test('wall-occluded raycasting blocks shots behind solid walls and allows clear LOS hits', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'en' });
  sim.startNewGame(1, false);
  sim.skipCutscene();

  const st = sim.state;
  const p0 = st.i[0];
  // Unlock rifle (weapon 3) with plenty of ammo
  st.by[3] = 1;
  st.aj = 3;
  st.l[3] = 30;
  st.k[3] = 120;

  // Find a living enemy in a DIFFERENT sector from p0 that has no LOS to p0
  const occluded = st.i.find((u, idx) => idx > 0 && u && !u.k && u.K > 2 && u.B !== p0.B && !sim._hasLineOfSight(p0, u));
  assert.ok(occluded, 'lvl1 should have an enemy occluded behind walls from spawn');

  const dx = (occluded.w - p0.w) >> 16;
  const dy = (occluded.x - p0.x) >> 16;
  const yaw = ((Math.atan2(-dx, -dy) * 180) / Math.PI + 360) % 360;
  p0.D = Math.round(yaw);
  p0.C = 270;
  sim._syncCameraToPlayer();

  const hpBefore = occluded.s;
  for (let t = 0; t < 15; t += 1) {
    sim.stepTick({ fire: t % 3 === 0 });
  }
  assert.equal(occluded.s, hpBefore, 'enemy behind solid wall must NOT take damage from occluded shot');

  // Now move an enemy right in front of player in the same sector with clear LOS and shoot
  const target = occluded;
  const rad = (p0.D * Math.PI) / 180;
  target.w = p0.w - Math.round(Math.sin(rad) * 160 * 65536);
  target.x = p0.x - Math.round(Math.cos(rad) * 160 * 65536);
  target.y = p0.y;
  target.B = p0.B;
  target.N = true;
  target.s = 100;
  assert.equal(sim._hasLineOfSight(p0, target), true, 'unit placed directly ahead in same sector must have LOS');

  st.bt = 0;
  st.l[3] = 30;
  for (let t = 0; t < 10; t += 1) {
    sim.stepTick({ fire: true });
  }
  assert.ok(target.s < 100 || target.k, 'enemy in clear LOS must take damage or die when shot');
});

test('friendly clone allies obey squad commands, never shoot player, and enemy guards have K > 2', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'en' });
  sim.startNewGame(1, false);
  sim.skipCutscene();

  const allies = sim.state.i.filter((u, idx) => idx > 0 && u && u.K < 3);
  const enemies = sim.state.i.filter((u, idx) => idx > 0 && u && u.K > 2);
  assert.ok(allies.length >= 1, 'lvl1 should contain friendly clone allies (K < 3)');
  assert.ok(enemies.length >= 1, 'lvl1 should contain enemy guards (K > 2)');

  const p0 = sim.state.i[0];
  p0.s = 100;
  // Place an ally near player and run ticks; player HP must stay 100 (allies never attack player)
  const ally = allies[0];
  ally.w = p0.w + (80 << 16);
  ally.x = p0.x;
  ally.y = p0.y;
  ally.B = p0.B;
  ally.N = true;
  for (let t = 0; t < 20; t += 1) sim.stepTick({});
  assert.equal(p0.s, 100, 'friendly clone ally must never damage the player');

  // Squad popup commands (* -> 1 Follow / 2 Hold)
  sim.stepTick({ squadPopup: true });
  assert.equal(sim.squadPopupOpen, true, 'squadPopup input opens * command popup');
  sim.stepTick({ digit2: true });
  assert.equal(sim.squadPopupOpen, false);
  assert.equal(sim.squadHold, true, 'digit2 sets squadHold=true');
  sim.stepTick({ squadPopup: true });
  sim.stepTick({ digit1: true });
  assert.equal(sim.squadHold, false, 'digit1 sets squadHold=false (Follow)');
});

test('doors open near player, pickups grant weapons/ammo, cutscenes step VM, and Space Invaders progresses', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'en' });

  // Cutscene VM steps before skip
  sim.startNewGame(1, false);
  assert.equal(sim.cutsceneActive, true);
  assert.ok(sim.scriptCmds.length > 0);
  for (let t = 0; t < 5; t += 1) sim.stepTick({});
  sim.skipCutscene();
  assert.equal(sim.cutsceneActive, false);

  // Doors: load lvl2 which has sliding split-panel doors, move p0 near a door, step _stepDoors, verify Q[sec] opens (0)
  sim.startNewGame(2, false);
  sim.skipCutscene();
  const st = sim.state;
  let doorSecIdx = -1;
  for (let s = 0; s < st.Y; s += 1) {
    const sec = st.g[s];
    if (sec && sec.c - sec.o === 2 && st.Q[s] >= 0 && st.Q[s] !== 10) {
      const pFirst = st.e[sec.o];
      if (pFirst && ((pFirst.s > 2 && pFirst.s < 7) || (pFirst.s > 33 && pFirst.s < 38))) {
        doorSecIdx = s;
        break;
      }
    }
  }
  assert.ok(doorSecIdx >= 0, 'lvl2 should have at least one sliding door sector');
  const dSec = st.g[doorSecIdx];
  const p0 = st.i[0];
  p0.w = (dSec.g + dSec.d) >> 1;
  p0.x = (dSec.h + dSec.e) >> 1;
  for (let t = 0; t < 15; t += 1) sim._stepDoors();
  assert.equal(st.Q[doorSecIdx], 0, 'door sector Q[sec] must open (0) when player is nearby');

  // Pickups: place a weapon pickup prop (s=53 -> weapon 2 Shotgun) on player and step pickups
  const weaponPickup = st.e.find((pr) => pr && pr.s >= 52 && pr.s <= 55) || (() => {
    const pr = { l: p0.w, m: p0.x, n: p0.y, q: p0.B, s: 53, t: true };
    st.e[st.N++] = pr;
    return pr;
  })();
  weaponPickup.l = p0.w;
  weaponPickup.m = p0.x;
  weaponPickup.n = p0.y;
  weaponPickup.t = true;
  const wIdx = weaponPickup.s - 51;
  st.by[wIdx] = 0;
  sim._stepPickups(p0);
  assert.equal(st.by[wIdx], 1, 'pickup unlocks corresponding weapon');
  assert.equal(weaponPickup.t, false, 'pickup becomes inactive after collection');

  // Space Invaders: verify b.java WIDTHS, alien killing, and score increase
  sim.invaders.reset(true);
  assert.deepEqual(sim.invaders.WIDTHS, [11, 9, 9, 9, 5, 1]);
  assert.equal(sim.invaders.aliens.length, 20);
  sim.invaders.mode = 1;
  const targetAlien = sim.invaders.aliens[15];
  sim.invaders.playerX = targetAlien.x;
  sim.invaders.fireOrConfirm();
  for (let t = 0; t < 50; t += 1) sim.invaders.step({});
  assert.ok(sim.invaders.score > 0 || sim.invaders.aliens.some((a) => a.alive <= 0), 'Space Invaders shot hits alien');
});

test('clipped unit and prop fan triangulation does not read stale state.x vertices on lvl1 spawn', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'vi' });
  sim.startNewGame(1, false);
  sim.skipCutscene();
  sim.stepTick({});
  const st = sim.state;

  // Render full lvl1 spawn scene, then isolate unit 1 only with sector geometry enabled
  for (let i = 1; i < st.ah; i += 1) {
    if (st.i[i]) st.i[i].N = i === 1;
  }
  collectVisibleSectors([126, 127, 120, 121], st.X, st);
  renderScene3D(st);

  // Unit 1 is off to the right in sector 6 (X >= 120); no orange unit pixels may streak into X < 100
  let orangeLeftHalf = 0;
  for (let y = 0; y < 250; y += 1) {
    for (let x = 0; x < 100; x += 1) {
      const c = st.s[y * 240 + x];
      const r = (c >> 16) & 0xff;
      const g = (c >> 8) & 0xff;
      const b = c & 0xff;
      if (r > 130 && r > g + 35 && g > b + 20) orangeLeftHalf += 1;
    }
  }
  assert.equal(orangeLeftHalf, 0, `clipped unit 1 must not streak into X < 100 (found ${orangeLeftHalf} px)`);
});
