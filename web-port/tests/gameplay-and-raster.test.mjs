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

  for (const lvl of [1, 2, 4, 6, 10, 12]) {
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
