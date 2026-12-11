import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import { Clone3DSim } from '../clone3d-sim.js';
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
  for (let i = 0; i <= 58; i += 1) { const b = readOpt(`o/o${i}.png`); if (b) props[i] = b; }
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

test('repro (a): AI bots actively move over simulation ticks across lvl1, lvl3, lvl5', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'vi' });

  for (const lvl of [1, 3, 5]) {
    sim.startNewGame(lvl, false);
    sim.skipCutscene();
    const st = sim.state;

    const livingBefore = st.i
      .slice(1, st.ah)
      .filter((u) => u && !u.k && u.N && u.M < 3)
      .map((u) => ({ idx: u.n, K: u.K, w: u.w >> 16, x: u.x >> 16 }));
    assert.ok(livingBefore.length >= 2, `lvl${lvl} must have >=2 living AI bots`);

    for (let t = 0; t < 80; t += 1) sim.stepTick({});

    let movedBots = 0;
    for (const prev of livingBefore) {
      const u = st.i[prev.idx];
      const dist = Math.hypot((u.w >> 16) - prev.w, (u.x >> 16) - prev.x);
      if (dist > 20) movedBots += 1;
    }
    assert.ok(movedBots >= 2, `lvl${lvl}: expected >=2 bots to actively move (>20 units) in 80 ticks, got ${movedBots}`);
  }

  // Also verify lvl1 clone ally near spawn moves when player steps into sec 6 and issues Follow Me
  sim.startNewGame(1, false);
  sim.skipCutscene();
  const st = sim.state;
  const p0 = st.i[0];
  const ally = st.i[1];
  assert.ok(ally && !ally.k && ally.K < 3, 'lvl1 unit 1 should be a living clone ally');
  // Place player in sec 6 away from ally (>400 units) and issue Follow Me (* -> 1)
  p0.B = 6;
  p0.w = ally.w;
  p0.x = ally.x - (500 << 16);
  p0.y = ally.y;
  sim._syncCameraToPlayer();
  sim.stepTick({ squadPopup: true });
  sim.stepTick({ digit1: true });
  const aStart = { w: ally.w >> 16, x: ally.x >> 16 };
  for (let t = 0; t < 35; t += 1) sim.stepTick({});
  const aDist = Math.hypot((ally.w >> 16) - aStart.w, (ally.x >> 16) - aStart.x);
  assert.ok(aDist > 30, `lvl1 clone ally must move toward player on Follow Me (moved ${aDist.toFixed(1)})`);
});

test('repro (b): aiming and firing at an enemy bot reduces HP and kills cleanly (u.k === true, u.s <= 0)', () => {
  const assets = loadAssetsNode();
  const sim = new Clone3DSim(assets, createTextPack(assets.rawTexts), null, { lang: 'en' });

  for (const [lvl, weaponSlot] of [[1, 1], [3, 3], [5, 2]]) {
    sim.startNewGame(lvl, false);
    sim.skipCutscene();
    const st = sim.state;
    const p0 = st.i[0];
    const enemy = st.i.find((u, idx) => idx > 0 && u && !u.k && u.K > 2 && u.M === 1);
    assert.ok(enemy, `lvl${lvl} must have a living enemy guard`);

    // Position player inside the sector center-left/right away from chamfered corners
    const sec = st.g[enemy.B];
    const secCx = (sec.g + sec.d) >> 1;
    p0.B = enemy.B;
    p0.y = enemy.y;
    p0.w = enemy.w > secCx ? enemy.w - (180 << 16) : enemy.w + (180 << 16);
    p0.x = enemy.x;
    p0.g[0] = 0; p0.g[1] = 0; p0.g[2] = 0;
    p0.c = false;

    const aimAtEnemy = () => {
      const dx = (enemy.w - p0.w) >> 16;
      const dy = (enemy.x - p0.x) >> 16;
      p0.D = Math.round(((Math.atan2(-dx, -dy) * 180) / Math.PI + 360) % 360);
      p0.C = 270;
      sim._syncCameraToPlayer();
    };
    aimAtEnemy();

    st.by[weaponSlot] = 1;
    st.aj = weaponSlot;
    st.l[weaponSlot] = 30;
    st.k[weaponSlot] = 120;

    const killsBefore = sim.kills;
    const scoreBefore = sim.score;
    const hp0 = enemy.s;
    let damaged = false;
    for (let t = 0; t < 35 && !enemy.k; t += 1) {
      aimAtEnemy();
      st.bt = 0;
      sim.stepTick({ fire: true });
      if (enemy.s < hp0) damaged = true;
    }

    assert.equal(damaged, true, `lvl${lvl} weapon ${weaponSlot}: enemy HP must decrease on hit`);
    assert.equal(enemy.k, true, `lvl${lvl} weapon ${weaponSlot}: enemy must die (u.k === true), hp left=${enemy.s}`);
    assert.ok(enemy.s <= 0, `lvl${lvl} weapon ${weaponSlot}: dead enemy HP must be <= 0, got ${enemy.s}`);
    assert.ok([6, 7, 8].includes(enemy.L), `dead enemy must enter death anim L (got ${enemy.L})`);
    assert.ok(sim.kills > killsBefore, 'sim.kills must increment on enemy kill');
    assert.ok(sim.score > scoreBefore, 'sim.score must increment on enemy kill');
  }
});

test('repro (c): lvl1 s1 opening cutscene VM, tg dialogue, and lvl1->lvl2 progression follow u.java/f.java', () => {
  const assets = loadAssetsNode();
  const textPack = createTextPack(assets.rawTexts);
  const sim = new Clone3DSim(assets, textPack, null, { lang: 'vi' });

  sim.startNewGame(1, false);
  assert.equal(sim.cutsceneActive, true);
  assert.equal(sim.scriptCmds.length, 66, 's1.png must decode all 66 opcodes');

  let sawSubtitle = false;
  let finishedAt = -1;
  for (let t = 0; t < 700; t += 1) {
    sim.stepTick({});
    if (sim.subtitleActive && sim.cutsceneLines.length > 0) {
      sawSubtitle = true;
    }
    if (!sim.cutsceneActive) {
      finishedAt = t;
      break;
    }
  }

  assert.equal(sawSubtitle, true, 's1 cutscene must trigger tg[0] dialogue subtitles via opcode p');
  assert.ok(finishedAt > 50 && finishedAt < 700, `s1 cutscene must finish naturally (finishedAt=${finishedAt})`);
  assert.equal(sim.state.i[0].B, 8, 'after s1 cutscene player starts in prison cell sector 8');

  // Verify exit trigger advances lvl1 -> lvl2
  const st = sim.state;
  assert.ok(st.bg && st.bg.length > 0, 'lvl1 must have exit sector bg[0]');
  st.X = st.bg[0];
  st.i[0].B = st.bg[0];
  const exited = sim._checkLevelExit(st, false);
  assert.equal(exited, true, 'reaching exit sector bg[0] must trigger level exit');
  assert.equal(sim.currentLevel, 2, 'exiting lvl1 must advance to lvl2');
});
