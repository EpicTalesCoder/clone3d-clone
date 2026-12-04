import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import { Clone3DSim } from '../clone3d-sim.js';
import { collectVisibleSectors, renderScene3D } from '../clone3d-raster.js';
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
