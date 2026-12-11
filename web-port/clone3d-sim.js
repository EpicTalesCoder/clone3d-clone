// Exact port of y.java (unit animation), q.java (AI & turrets), u.java (cutscene VM),
// b.java (Invaders mini-game), and f.java / v.java / r.java simulation
import {
  COS_TABLE,
  SIN_TABLE,
  UNIT_RADII_FP,
  UNIT_RADII_SQ,
  dirFromAngles,
  raycastPortals,
  raycastPropAabb,
  raycastSectorWalls,
  raycastUnitHit,
  separateUnits,
  stepUnitPhysics,
  updateCameraSector,
  updateParticleSector,
  updatePropSector,
  updateUnitSector,
} from './clone3d-math.js';
import {
  applyOiMetadata,
  decodeBipMeta,
  decodeBipPalette,
  decodeBipPixels,
  parseCccTable,
  parseCuTable,
  parseLevel,
  parseLevelScript,
  parsePropMesh,
  parseUnitModel,
} from './clone3d-io.js';

// Port of f.java weapon & offset tables
export const WEAPON_FIRE_COOLDOWN = new Int8Array([6, 4, 9, 2, 20, 4, 5]); // f.java:79 r[]
export const WEAPON_CLIP_CAP = new Int16Array([0, 9, 5, 30, 5, 10, 0]); // f.java:159 aQ[]
export const WEAPON_MAX_RESERVE = new Int16Array([0, 72, 50, 120, 30, 50, 0]); // f.java:158 aP[]
export const WEAPON_RELOAD_TICKS = new Int16Array([2, 8, 7, 6, 70, 8, 2]); // f.java:343 bx[] (projectile flight life)
export const WEAPON_DAMAGE = new Int16Array([20, 20, 30, 20, 120, 60, 127]); // f.java:340 bu[]
export const WEAPON_SPEED_SHIFT = new Int8Array([8, 10, 10, 11, 8, 10, 8]); // f.java:342 bw[]
export const WEAPON_SPREAD_INC = new Int8Array([0, 7, 11, 4, 6, 7, 0]); // f.java:227 bh[]
export const WEAPON_MUZZLE_SPRITE = new Int8Array([2, 6, 6, 9, 9, 6, 6, 2, 2]); // f.java:341 bv[]
export const WEAPON_MAX_HP_TABLE = new Int16Array([100, 100, 100, 1024, 80, 2000, 100, 2500]); // f.java:100 H[]
export const PROJ_HIT_SPRITES = [
  [3, 2, 1, 0], [6, 6], [4], [5], [8, 7], [9], [10], [11], [12], [13], [8, 8, 7, 7],
]; // f.java:11 ar[]
export const UNIT_HEAD_HEIGHT = [0, 70, 70, 0, 0, 0, 0, 0]; // f.java:28 az[]
export const WEAPON_AIM_BOB = [128, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256]; // f.java:347 bA[]
export const SHOTGUN_OFFSETS_AX = [0, 2, 2, 2, 1]; // f.java:26 ax[]
export const SHOTGUN_POS_AY = [128, 256, 64, 200, 0, 256, 230, 256, 256, 256]; // f.java:27 ay[]

// f.java:106 aM[] (lvl11 elevator switch coordinates)
const LVL11_ELEV_SWITCHES = new Int16Array([
  3290, -1650, 135, 1050, 4790, 3430, 1050, -1190, 4642, 1050, 2390, 5857, 3590, 300, 7049,
  750, 2690, 9142, -750, 2690, 9142, -2690, 750, 9142, -750, -2690, 9125, 1050, -2955, 9137,
  2840, -1200, 9149, 750, 2690, 10055, -750, 2690, 10055, -2690, 750, 10055, -750, -2690, 10038,
  1050, -2955, 10050,
]);

// y.java:2-105 skeletal animation frame sequences and [len, offset] tables for M=0..4
const ANIM_FRAMES_Y = [
  [26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 22, 23, 24, 25, 20, 25],
  [26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 22, 23, 24, 25, 20, 25],
  [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 34],
  [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
  [0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 3],
];
const ANIM_RANGES_Y = [
  [1, 0, 8, 1, 6, 10, 1, 17, 6, 18, 1, 25, 6, 26, 5, 33, 4, 38, 1, 42, 1, 43],
  [1, 0, 8, 1, 6, 10, 1, 17, 6, 18, 1, 25, 6, 26, 5, 33, 4, 38, 1, 42, 1, 43],
  [1, 0, 8, 1, 1, 10, 8, 11, 1, 20, 8, 21, 5, 30, 1, 35],
  [1, 0, 8, 1, 1, 10, 1, 11],
  [1, 0, 11, 0, 1, 11],
];

function wrapDeg(d) {
  let a = (d | 0) % 360;
  if (a < 0) a += 360;
  return a;
}

function intSqrt(n) {
  let rem = n | 0;
  let bit = 0x40000000;
  let root = 0;
  while (bit !== 0) {
    const trial = root | bit;
    root >>= 1;
    if (rem >= trial) {
      rem -= trial;
      root |= bit;
    }
    bit >>= 2;
  }
  return root;
}

function clampFrame(unit, frame) {
  if (!unit.e || unit.e.length === 0) return 0;
  const f = Math.max(0, Math.min(unit.e.length - 1, frame));
  return unit.e[f] ? f : 0;
}

// Port of y.java:107-256 (unit skeletal frame progression for M=0..4)
export function stepUnitAnimation(unit) {
  if (!unit || !unit.i) return false;
  const m = unit.M;
  const moving = unit.b && (unit.b[0] !== 0 || unit.b[1] !== 0 || unit.b[2] !== 0);

  if (m === 0 || m === 1) {
    if (unit.L < 7) {
      unit.L = 0;
      if (unit.P) {
        if (unit.O === 1) unit.L = 3;
        else if (unit.O > 1) unit.L = 5;
      }
      if (moving) {
        if (unit.F >= 2 && unit.O === 0) {
          unit.L = 1;
        } else {
          unit.L = 1 + unit.F;
          if (unit.P) {
            if (unit.O === 1) { unit.L = 4; unit.F = 1; }
            else if (unit.O > 1) { unit.L = 6; unit.F = 1; }
          }
        }
      }
    }
    const ranges = ANIM_RANGES_Y[m];
    const rIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    unit.j += 1;
    if (unit.j >= ranges[rIdx]) {
      unit.j = 0;
      if (unit.k) {
        unit.L = unit.L === 7 ? 9 : 10;
        unit.i = false;
      }
    }
    const finalIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    const seqIdx = Math.min(ANIM_FRAMES_Y[m].length - 1, ranges[finalIdx + 1] + unit.j);
    unit.h = clampFrame(unit, ANIM_FRAMES_Y[m][seqIdx]);
    return !unit.i;
  }

  if (m === 2) {
    if (unit.L < 6) {
      unit.L = 0;
      if (unit.P) {
        if (unit.O === 1) unit.L = 2;
        else if (unit.O > 1) unit.L = 4;
      }
      if (moving) {
        if (unit.F >= 2 && unit.O === 0) {
          unit.L = 1;
        } else {
          unit.L = 1 + unit.F;
          if (unit.O === 1) { unit.L = 3; unit.F = 1; }
          else if (unit.O > 1) { unit.L = 5; unit.F = 1; }
        }
      }
    }
    const ranges = ANIM_RANGES_Y[2];
    const rIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    unit.j += 1;
    if (unit.j >= ranges[rIdx]) {
      unit.j = 0;
      if (unit.k) {
        unit.L = 7;
        unit.i = false;
      }
    }
    const finalIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    const seqIdx = Math.min(ANIM_FRAMES_Y[2].length - 1, ranges[finalIdx + 1] + unit.j);
    unit.h = clampFrame(unit, ANIM_FRAMES_Y[2][seqIdx]);
    return !unit.i;
  }

  if (m === 3) {
    if (!unit.k) {
      if (unit.L < 2) unit.L = 0;
      if (moving) unit.L = 1;
    }
    const ranges = ANIM_RANGES_Y[3];
    const rIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    unit.j += 1;
    if (unit.j >= ranges[rIdx]) {
      unit.j = 0;
      if (unit.L > 1) unit.L = 0;
      if (unit.k) {
        unit.L = 7;
        unit.i = false;
        return true;
      }
    }
    const finalIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    const seqIdx = Math.min(ANIM_FRAMES_Y[3].length - 1, ranges[finalIdx + 1] + unit.j);
    unit.h = clampFrame(unit, ANIM_FRAMES_Y[3][seqIdx]);
    return false;
  }

  if (m === 4) {
    const ranges = ANIM_RANGES_Y[4];
    const rIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    unit.j += 1;
    if (unit.j >= ranges[rIdx]) {
      unit.j = 0;
      if (unit.k) {
        unit.L = 2;
        unit.i = false;
      }
    }
    const finalIdx = Math.min((ranges.length >> 1) - 1, Math.max(0, unit.L)) << 1;
    const seqIdx = Math.min(ANIM_FRAMES_Y[4].length - 1, ranges[finalIdx + 1] + unit.j);
    unit.h = clampFrame(unit, ANIM_FRAMES_Y[4][seqIdx]);
    return !unit.i;
  }

  unit.h = 0;
  return false;
}

// Port of b.java:1-611 (Space Invaders mini-game on security terminals)
export class InvadersMiniGame {
  constructor() {
    // Exact b.java:14-278 bitmaps and b.java:295 widths
    this.SPRITES = [
      new Int8Array([
        1,1,0,1,1,1,1,1,0,1,1,
        0,0,1,0,0,1,0,0,1,0,0,
        0,0,0,0,1,1,1,1,1,1,1,
        0,0,0,1,0,1,1,1,1,1,0,
        1,0,1,0,0,1,0,0,0,1,0,
      ]), // 0: alien frame A (w=11, 55 bytes)
      new Int8Array([
        1,0,0,0,0,0,0,0,1,
        1,0,1,1,1,1,1,0,1,
        0,1,0,0,1,0,0,1,0,
        0,1,1,1,1,1,1,1,0,
        1,0,1,1,1,1,1,0,1,
        1,0,1,0,0,0,1,0,1,
      ]), // 1: alien frame B (w=9, 54 bytes)
      new Int8Array([
        0,0,0,0,1,0,0,0,0,
        0,0,0,0,1,0,0,0,0,
        0,0,0,0,1,0,0,0,0,
        0,0,1,1,1,1,1,0,0,
        0,1,1,1,1,1,1,1,0,
        1,1,0,1,1,1,0,1,1,
        1,1,1,1,0,1,1,1,1,
      ]), // 2: player ship (w=9, 63 bytes)
      new Int8Array([
        0,0,0,0,1,0,0,0,0,
        0,1,0,0,1,0,0,1,0,
        0,0,1,0,0,0,1,0,0,
        0,0,0,0,0,0,0,0,0,
        1,1,0,0,0,0,0,1,1,
        0,0,0,0,0,0,0,0,0,
        0,0,1,0,0,0,1,0,0,
        0,1,0,0,1,0,0,1,0,
      ]), // 3: explosion 1 (w=9, 72 bytes)
      new Int8Array([
        1,0,0,0,1,
        0,1,0,1,0,
        0,0,0,0,0,
        0,1,0,1,0,
        1,0,0,0,1,
      ]), // 4: explosion 2 (w=5, 25 bytes)
      new Int8Array([1, 1]), // 5: laser shot (w=1, 2 bytes)
    ];
    this.WIDTHS = [11, 9, 9, 9, 5, 1];
    this.cellW = 3;
    this.cellH = 3;
    this.reset(true);
  }

  reset(full = false) {
    this.mode = 0; // b.java:291 c: 0=ready, 1=playing, 2=stageClear, 3=gameOver
    this.lives = 3; // b.java:280 b
    if (full) {
      this.score = 0;
      this.level = 1; // b.java:279 a + 1
      this.won = false;
    }
    this.playerX = 120; // b.java:8 h
    this.playerY = 236;
    this.playerAlive = 1; // b.java:281 o (>0 alive, -30..0 dying)
    this.shootCd = 0; // b.java:286 t
    this.enemyShootCd = 0; // b.java:287 u
    this.invDir = -1; // b.java:289 w
    this.marchRow = 0; // b.java:282 p (0..3)
    this.marchOffset = 0; // b.java:283 q
    this.animFrame = 0; // b.java:292 y (0/1)

    const alienW = this.WIDTHS[0] * this.cellW;
    const alienH = Math.trunc(this.SPRITES[0].length / this.WIDTHS[0]) * this.cellH;
    const gapX = alienW >> 2;
    const stepX = gapX + alienW;
    const gridW = stepX * 5;
    const marginX = (240 - gridW) >> 1;
    this.stepX = stepX;
    this.marginX = marginX;
    this.alienHalfW = (this.WIDTHS[0] * this.cellW) >> 1;
    this.alienHalfH = alienH >> 1;

    this.aliens = [];
    let row = 0;
    for (let idx = 0; idx < 20; idx += 1) {
      this.aliens.push({
        x: marginX + (idx % 5) * stepX + (stepX >> 1),
        y: 12 + row * (alienH * 2) + alienH,
        alive: 1, // >0 alive, -3..-1 explosion countdown, 0 dead
        kind: 0,
      });
      if ((idx + 1) % 5 === 0) row += 1;
    }
    this.bullets = []; // b.java:288 v[] { x, y, dx, dy, isEnemy }
    this.tickCounter = 0;
  }

  fireOrConfirm() {
    if (this.mode !== 1) {
      if (this.mode === 3) this.reset(true);
      else if (this.mode === 2) {
        if (this.won) this.reset(true);
        else { this.level += 1; this.reset(false); }
      }
      this.mode = 1;
      return;
    }
    if (this.playerAlive > 0 && this.shootCd <= 0 && this.bullets.length < 10) {
      this.bullets.push({ x: this.playerX, y: this.playerY - 12, dx: 0, dy: -8, isEnemy: false });
      this.shootCd = 10; // b.java:389 t = 10
    }
  }

  step(input) {
    if (this.mode !== 1) return;
    this.tickCounter += 1;
    if (this.shootCd > 0) this.shootCd -= 1;
    if (this.enemyShootCd > 0) this.enemyShootCd -= 1;

    if (this.playerAlive > 0) {
      const bound = this.WIDTHS[2] * this.cellW;
      if (input.left) this.playerX = Math.max(bound, this.playerX - 10);
      if (input.right) this.playerX = Math.min(240 - bound, this.playerX + 10);
      if (input.fire) this.fireOrConfirm();
    } else if (this.playerAlive < 0) {
      this.playerAlive += 1;
      if (this.playerAlive === 0) {
        if (this.lives <= 0) {
          this.mode = 3;
          return;
        }
        this.playerAlive = 1;
      }
    }

    // b.java:472-524 row-by-row march
    if (this.marchRow >= 4) {
      this.marchRow = 0;
      if (Math.abs(Math.trunc(this.marchOffset / 4)) >= 7) {
        this.invDir = -this.invDir;
      }
    }

    // Alien firing check (b.java:482-508)
    let deadCount = 0;
    for (let i = 19; i >= 0; i -= 1) {
      const a = this.aliens[i];
      if (a.alive === 0) deadCount += 1;
      else if (a.alive < 0) {
        a.alive += 1;
        if (a.alive === 0) deadCount += 1;
      }
    }

    if (this.enemyShootCd === 0 && this.playerAlive === 1) {
      for (let i = 19; i >= 0; i -= 1) {
        const a = this.aliens[i];
        if (a.alive > 0 && Math.abs(this.playerX - a.x) < this.alienHalfW) {
          let blockedBelow = false;
          for (let below = i + 5; below < 20; below += 5) {
            if (this.aliens[below].alive > 0) { blockedBelow = true; break; }
          }
          if (!blockedBelow && this.bullets.length < 10) {
            this.bullets.push({ x: this.playerX, y: a.y + this.alienHalfH, dx: 0, dy: 8, isEnemy: true });
            this.enemyShootCd = Math.max(2, 20 - (this.level - 1));
            break;
          }
        }
      }
    }

    if (deadCount === 20) {
      if (this.level >= 21) this.won = true;
      this.mode = 2;
      return;
    }

    // Shift current row horizontally (b.java:518-524)
    const rowStart = this.marchRow * 5;
    for (let c = 0; c < 5; c += 1) {
      const al = this.aliens[rowStart + c];
      al.x = this.marginX + this.stepX * c + (this.stepX >> 1) + (Math.trunc(this.marchOffset / 4) * this.marginX >> 3);
    }
    this.marchRow += 1;
    this.marchOffset += this.invDir;

    // Advance bullets & collisions (b.java:527-559)
    const nextBullets = [];
    for (const b of this.bullets) {
      b.x += b.dx;
      b.y += b.dy;
      if (b.y < 8 || b.y > 246) continue;
      if (!b.isEnemy) {
        let hit = false;
        for (const a of this.aliens) {
          if (
            a.alive > 0 &&
            Math.abs(b.x - a.x) < this.alienHalfW &&
            Math.abs(b.y - a.y) <= this.alienHalfH
          ) {
            a.alive = -3;
            this.score += 100;
            hit = true;
            break;
          }
        }
        if (hit) continue;
      } else if (this.playerAlive > 0) {
        const pHalfW = (this.WIDTHS[2] * this.cellW) >> 1;
        if (Math.abs(b.x - this.playerX) < pHalfW && b.y >= this.playerY - 12 && b.y <= this.playerY + 8) {
          this.playerAlive = -30;
          this.lives -= 1;
          continue;
        }
      }
      nextBullets.push(b);
    }
    this.bullets = nextBullets;

    // Toggle alien animation frame 0/1 (b.java:561-563)
    this.animFrame = (this.animFrame + 1) & 1;
    for (const a of this.aliens) a.kind = this.animFrame;
  }
}

export class Clone3DSim {
  constructor(assets = {}, textPack = null, audio = null, initialSave = null) {
    this.assets = assets;
    this.textPack = textPack;
    this.audio = audio;

    this.difficulty = 1; // q.a: 0 easy, 1 normal, 2 hard
    this.maxUnlockedLevel = 11; // SMS paywall stripped: all 11 levels + lvl12 ending unlocked
    this.currentLevel = 1;
    this.lang = initialSave?.lang || 'vi';
    this.saveBytes = new Uint8Array(initialSave?.saveBytes || 400);
    if (!initialSave?.saveBytes) {
      this.saveBytes[0] = 60;
      this.saveBytes[1] = 1;
      this.saveBytes[2] = 0;
      this.saveBytes[11] = 10;
      this.saveBytes[12] = 0;
      this.saveBytes[13] = 1;
      this.saveBytes[15] = 0;
      this.saveBytes[16] = 1;
      this.saveBytes[17] = 1;
      this.saveBytes[18] = 1;
      this.saveBytes[19] = 11;
      this.saveBytes[20] = 1;
      this.saveBytes[21] = 1;
    } else if (this.saveBytes[19] < 11) {
      this.saveBytes[19] = 11;
    }
    this.records = Array.isArray(initialSave?.records) ? [...initialSave.records] : [];

    // Audio / Control settings mirroring r.java
    this.soundEnabled = this.saveBytes[1] !== 0;
    this.musicEnabled = this.saveBytes[16] !== 0;
    this.vibroEnabled = this.saveBytes[2] === 0;
    this.controlLayout = this.saveBytes[12] === 1 ? 1 : 0;
    this.sensitivity = this.saveBytes[11] || 10;
    this.inertiaEnabled = this.saveBytes[15] !== 0;
    this.autoAimEnabled = this.saveBytes[13] !== 0;
    this.godMode = false;
    this.cheatBuffer = '';

    // Screen & menu state (r.java + v.java)
    this.screenMode = 'splash';
    this.splashTimer = 28;
    this.menuId = 0;
    this.menuCursor = 0;
    this.menuScroll = 0;
    this.menuHistory = [];
    this.squadPopupOpen = false;
    this.squadHold = false;
    this.squadCmdIdx = 0; // v.o: 0 advance, 1 follow, 2 hold
    this.activeTerminalId = 0;
    this.activeDocIdx = 12;
    this.loadingProgress = 0;
    this.loadingHint = '';
    this.bannerAlpha = 0;

    // Cutscene VM state (u.java + v.c)
    this.cutsceneLines = [];
    this.cutsceneLineIdx = 0;
    this.cutsceneCharPos = 0;
    this.cutsceneActive = false;
    this.subtitleActive = false; // v.p
    this.scriptCmds = [];
    this.uA = false;
    this.uB = false;
    this.uC = 0;
    this.uD = 0;
    this.uE = 0;
    this.uF = -1;
    this.uH = 0;

    // Level runtime counters (f.java)
    this.waveSectors = new Int8Array(0); // f.m
    this.waveCursorEnemy = 1; // f.a
    this.waveCursorAlly = 0; // f.an
    this.waveRespawnCd = 0; // f.w
    this.fanSpeed = 0; // f.b (lvl9 fan & lvl11 switch bitmask)
    this.healthRegenAcc = 0; // f.aq
    this.crouchActive = false;
    this.headbobDir = 4; // f.bL
    this.explosionChain = new Int16Array(4).fill(-1); // f.C
    this.turretTickParity = 0; // q.b
    this.gibCounter = 0; // f.aW
    this.shardCounter = 0; // f.aX

    this.state = this._createInitialRasterState();
    this.invaders = new InvadersMiniGame();

    // Multiplayer session tracking (Co-op Campaign & PvP Arena)
    this.mpActive = false;
    this.mpRole = null;
    this.mpMode = 0;
    this.mpSlot = 0;
    this.mpTargetLimit = 10;
    this.mpMatchOver = false;
    this.mpWinnerSlot = -1;
    this.mpPlayers = [];
    this.score = 0;
    this.kills = 0;
    this.tickCount = 0;

    this._initSharedTables();
  }

  _createInitialRasterState() {
    const o = new Int32Array(641);
    o[0] = 0; // f.java:3951
    for (let i = 1; i <= 640; i += 1) o[i] = Math.trunc(65536 / i);

    const t = new Int32Array(33600);
    t[0] = 0;
    for (let i = 1; i < 33600; i += 1) t[i] = Math.trunc(262144 / i);

    const scratchVerts = () => Array.from({ length: 16 }, () => ({ a: 0, b: 0, c: 0, d: 0, e: 0, f: 0, h: 0, j: 0, k: 0, l: 0 }));

    return {
      s: new Int32Array(60960),
      o,
      t,
      u: new Int32Array(4096),
      aF: 0,
      be: [[0, 0, 240], [0, -240, 126], [0, 240, 127], [240, 0, 120], [-240, 0, 121]],
      aH: scratchVerts(),
      x: scratchVerts(),
      ab: [0, 0, 0],
      b: [0, 0, 0],
      X: 0,
      Y: 0,
      aa: 0,
      N: 0,
      Z: 0,
      g: [],
      f: [],
      e: [],
      i: [],
      h: new Array(10).fill(null),
      d: new Array(64).fill(null),
      ah: 0,
      V: new Int8Array(0),
      W: new Int16Array(0),
      c: new Int32Array(0),
      K: new Int32Array(8192),
      B: new Int32Array(2048),
      y: new Int32Array(2048),
      ai: new Int32Array(3),
      aI: new Int32Array(512),
      aG: new Int32Array(512),
      ac: Array.from({ length: 50 }, () => new Int32Array(13)), // f.java:5063 50x13
      ad: 0,
      ba: { a: null, b: null, l: 0, m: 0, n: 0, o: 0, p: 0, s: 0 },
      R: new Array(57).fill(null),
      af: new Array(57).fill(null),
      S: new Int32Array(256),
      ag: new Array(96).fill(null),
      q: [],
      Q: new Int8Array(0),
      bb: new Int16Array(0),
      I: new Int16Array(0),
      bG: new Int16Array(0),
      bN: 0,
      bO: 0,
      aZ: 0,
      j: 200,
      fireLight: 0,
      bE: Array.from({ length: 15 }, () => new Int32Array(6)), // f.java:5064 15x6
      bF: 0,
      ap: new Array(14).fill(null),
      ao: new Array(14).fill(null),
      bc: new Int32Array(256),
      bM: new Array(14).fill(null),
      by: new Uint8Array([1, 1, 0, 0, 0, 0, 0]),
      k: new Int16Array([0, 36, 0, 0, 0, 0, 0]),
      l: new Int16Array([0, 9, 0, 0, 0, 0, 0]),
      aj: 1,
      aD: 1, // pending weapon switch target
      bz: 1, // weapon cycle cursor
      bt: 0, // fire cooldown ticks
      bi: 0, // reload ticks remaining
      bB: 0, // recoil X
      bC: 0, // recoil Y
      bK: 0, // walk bob Z
      bk: 0, // walk bob phase
      aC: 0, // weapon switch/reload drop ticks
      aY: 0, // visor / hit tint
      ak: 255, // brightness fade
      al: 0,
      am: 0,
      v: false,
      n: 0, // f.java switch/button/fan prompt ID
      nearInteractable: null,
      z: -1, // remote-controlled turret prop index (-1 none)
      cutsceneActive: false,
      rasterHits: 0,
      aA: new Int8Array(64),
      levelNum: 1,
      ar: PROJ_HIT_SPRITES,
      az: UNIT_HEAD_HEIGHT,
      bA: WEAPON_AIM_BOB,
      bv: WEAPON_MUZZLE_SPRITE,
      ax: SHOTGUN_OFFSETS_AX,
      ay: SHOTGUN_POS_AY,
      bd: [70,0,70,0,70,0,90,40,100,80,150,255,150,255,150,255,200,255,200,255,200,255,200,255,200,255,150,255,150,255,150,200,150,150,90,80,80,0,70,0],
      aB: [120,10,120,20,120,30,140,40,160,80,150,255,150,255,150,255,200,255,200,255,200,255,200,255,200,255,150,255,150,255,170,200,170,150,160,80,140,10,120,10],
      bp: [119,176,119,174,119,176,123,176,120,178,123,178,126,178,122,178],
      br: [66,183,69,182,71,181,74,177,68,183,72,180,74,179,66,182],
      bo: [51,176,55,177,59,176,62,175,56,178,59,177,64,175,55,178],
      bq: [56,12124160,59,12124160,62,12058624,65,11993088,58,12124160,62,11993088,65,11927552,59,12124160],
      aS: [110,-5,110,-5,109,-7,109,-9,109,-8,111,-4,111,-2,111,-2,111,-2,111,-5],
      aU: [85,-15,75,-15,74,-15,73,-17,73,-18,73,-18,75,-18,78,-16,81,-15,82,-13],
      aR: [67,-14,57,-14,54,-14,54,-16,53,-17,53,-18,54,-16,55,-15,56,-13,57,-12],
      aT: [53,53,50,48,46,46,48,52,56,58],
      bg: new Int8Array(0),
    };
  }

  _initSharedTables() {
    if (this.assets.cu && this.assets.u0) {
      this.state.q = parseCuTable(this.assets.cu);
      this.state.S = decodeBipPalette(this.assets.u0);
      for (let i = 0; i < this.state.q.length; i += 1) {
        const [sx, sy, sw, sh] = this.state.q[i];
        this.state.ag[i] = decodeBipPixels(this.assets.u0, true, sx, sy, sw, sh);
      }
    }
    this.cccTable = this.assets.ccc ? parseCccTable(this.assets.ccc) : [];
    for (let fp = 1; fp <= 11; fp += 1) {
      if (fp === 8) continue;
      const bytes = this.assets.fp?.[fp];
      if (!bytes) continue;
      const meta = decodeBipMeta(bytes);
      this.state.ao[fp] = decodeBipPalette(bytes);
      this.state.ap[fp] = decodeBipPixels(bytes);
      this.state.bM[fp] = [meta.width, meta.height];
    }
  }

  startNewGame(levelNum = 1, isMp = false) {
    this.currentLevel = Math.max(1, Math.min(12, levelNum | 0));
    this.mpMatchOver = false;
    this.mpWinnerSlot = -1;
    this.kills = 0;
    this.score = 0;
    this.squadPopupOpen = false;
    this.squadHold = false;
    this.squadCmdIdx = 0;
    this.state.by = new Uint8Array([1, 1, 0, 0, 0, 0, 0]);
    this.state.l = new Int16Array([0, 9, 0, 0, 0, 0, 0]);
    this.state.k = new Int16Array([0, 36, 0, 0, 0, 0, 0]);
    if (this.currentLevel > 1 || isMp) {
      this.state.by[2] = 1; this.state.l[2] = 5; this.state.k[2] = 30;
      this.state.by[3] = 1; this.state.l[3] = 30; this.state.k[3] = 90;
    }
    this.state.aj = this.state.by[3] ? 3 : 1;
    this.state.bz = this.state.aj;
    this.state.aD = this.state.aj;
    this.loadLevel(this.currentLevel, isMp);
  }

  loadLevel(levelNum, isMp = this.mpActive) {
    const lvlBytes = this.assets.levels?.[levelNum];
    if (!lvlBytes) return false;
    this.currentLevel = levelNum;
    const parsed = parseLevel(lvlBytes, levelNum, SIN_TABLE, COS_TABLE, WEAPON_MAX_HP_TABLE, isMp);

    const st = this.state;
    st.levelNum = levelNum;
    st.g = parsed.sectors;
    st.f = parsed.portals;
    st.e = parsed.props;
    st.i = parsed.units;
    st.ah = parsed.ah;
    st.aZ = parsed.ah;
    st.V = parsed.V;
    st.W = parsed.W;
    st.c = parsed.normals;
    st.bG = parsed.uvs;
    st.K = new Int32Array(Math.max(8192, (parsed.bn || 1024) * 3 + 512));
    st.aI = new Int32Array(Math.max(256, 65 + st.ah + parsed.N));
    st.aG = new Int32Array(Math.max(256, 65 + st.ah + parsed.N));
    st.aA = new Int8Array(Math.max(64, st.ah));
    st.Q = parsed.doorState;
    st.bb = parsed.doorHeightBase;
    st.N = parsed.N;
    st.Z = parsed.Z;
    st.aa = parsed.aa;
    st.Y = parsed.Y;
    st.aJ = parsed.aJ;
    st.aK = parsed.aK;
    st.bg = parsed.bg;
    st.X = 0;
    st.aF = 0;
    st.ak = 255;
    st.z = -1;
    st.bt = 0;
    st.bi = 0;
    st.aC = 0;
    st.bB = 0;
    st.bC = 0;
    st.bK = 0;
    st.bk = 0;
    st.aY = 0;
    st.n = 0;
    st.nearInteractable = null;
    st.bF = 0;
    st.ad = 0;
    for (const b of st.bE) b.fill(0);
    for (const p of st.ac) p.fill(0);

    this.waveSectors = parsed.waveSectors || new Int8Array(0);
    this.waveCursorEnemy = 1;
    this.waveCursorAlly = 0;
    this.waveRespawnCd = 0;
    this.fanSpeed = parsed.b || 0;
    this.healthRegenAcc = 0;
    this.crouchActive = false;
    this.explosionChain.fill(-1);

    // Load required wall textures (1..56)
    for (let texId = 1; texId <= 56; texId += 1) {
      if (!st.R[texId] && this.assets.textures?.[texId]) {
        const bytes = this.assets.textures[texId];
        st.R[texId] = decodeBipPalette(bytes);
        st.af[texId] = decodeBipPixels(bytes);
      }
    }

    // Load all prop meshes (o0..o58) including gibs (o44..51), weapons (o52..55), debris (o56..58)
    for (let o = 0; o <= 58; o += 1) {
      if (!st.d[o] && this.assets.props?.[o]) {
        st.d[o] = parsePropMesh(this.assets.props[o], o, parsed.neededTextures);
      }
    }
    st.I = this.assets.oi ? applyOiMetadata(st.e, this.assets.oi, st.d) : new Int16Array(0);
    for (const p of st.e) {
      if (!this.assets.oi) {
        const m = st.d[p.s];
        if (m) {
          p.a = m.a;
          p.b = new Int16Array(m.b);
          p.e = m.e; p.f = m.f; p.g = m.g;
          p.h = m.h; p.i = m.i; p.j = m.j;
        }
      }
      updatePropSector(p, st);
    }

    // Load unit models un1..4 (f.java:3977-4140: M=0->1, M=1..4->M)
    for (let u = 1; u <= 4; u += 1) {
      if (!st.h[u] && this.assets.units?.[u]) {
        st.h[u] = parseUnitModel(this.assets.units[u], u, parsed.neededTextures);
      }
    }
    st.ai.fill(0);
    for (let idx = 0; idx < st.i.length; idx += 1) {
      const unit = st.i[idx];
      if (!unit) continue;
      const mdlIdx = unit.M === 0 ? 1 : (unit.M >= 1 && unit.M <= 4 ? unit.M : 1);
      const mdl = st.h[mdlIdx];
      if (mdl) {
        unit.e = mdl.a.map((fr) => (fr ? new Int16Array(fr) : null));
        unit.f = new Int16Array(mdl.b);
        unit.v = mdl.c;
      }
      unit.b = [0, 0, 0];
      unit.g = [0, 0, 0];
      unit.a = 0;
      unit.d = 20;
      unit.l = -1;
      unit.m = -1;
      unit.o = 0;
      unit.p = 0;
      unit.q = 0;
      unit.r = 0;
      unit.u = 0;
      unit.P = false;
      unit.i = true;
      unit.j = 0;
      unit.h = 0;
      updateUnitSector(unit, st);
    }

    // Ensure player 0 initialized cleanly from level header (f.java:3903-3913)
    const p0 = st.i[0];
    if (p0) {
      p0.s = Math.max(100, WEAPON_MAX_HP_TABLE[0]);
      p0.t = 220;
      p0.N = true;
      p0.k = false;
      p0.c = false;
      p0.F = 1;
      p0.K = 1;
      p0.m = -1;
      p0.z = 4;
      p0.D = parsed.aa;
      p0.C = parsed.Z || 270;
      dirFromAngles(p0.E, p0.C, p0.D);
      st.ai.fill(0);
      updateUnitSector(p0, st);
      st.ab[0] = p0.w;
      st.ab[1] = p0.x;
      st.ab[2] = p0.y + 4587520;
      st.aa = p0.D;
      st.Z = p0.C;
      st.X = p0.B;
    }

    // Initialize u.java cutscene VM for s1..s12
    const sBytes = this.assets.scripts?.[levelNum];
    this.scriptCmds = sBytes ? parseLevelScript(sBytes) : [];
    this.uF = -1;
    this.uH = 0;
    this.uD = 0;
    this.uC = 0;
    this.uB = false;
    this.subtitleActive = false;
    this.cutsceneLines = [];
    this.cutsceneLineIdx = 0;
    this.cutsceneCharPos = 0;

    if (this.scriptCmds.length > 0) {
      this.uA = true;
      this.cutsceneActive = true;
      st.cutsceneActive = true;
      if (isMp) {
        // f.java:4117-4118 in MP fast-forward script setup (locks doors, opens cells)
        this.skipCutscene();
      } else if (levelNum >= 8) {
        // s8..s12 are 1-3 instant setup opcodes (w/s/l), execute immediately so level is playable
        this._stepCutsceneVm();
        if (!this.uA) {
          this.cutsceneActive = false;
          st.cutsceneActive = false;
          this._syncCameraToPlayer();
        }
      }
    } else {
      this.uA = false;
      this.cutsceneActive = false;
      st.cutsceneActive = false;
    }

    this.screenMode = 'game';
    this.menuId = 0;
    if (levelNum > this.maxUnlockedLevel) this.maxUnlockedLevel = levelNum;
    if (levelNum > (this.saveBytes[19] || 1)) this.saveBytes[19] = Math.min(15, levelNum);
    this.saveBytes[20] = levelNum;
    this._persistSave();
    this._playLevelMusic();

    if (isMp) this._setupMpMatchUnits();
    return true;
  }

  _playLevelMusic() {
    if (!this.audio) return;
    if (!this.musicEnabled || !this.soundEnabled) {
      this.audio.stopMidi();
      return;
    }
    if (this.screenMode === 'menu') this.audio.playMidi('mm');
    else this.audio.playMidi(`mm${(this.currentLevel - 1) % 3}`);
  }

  _triggerCutsceneText(tgIdx) {
    if (!this.textPack) return;
    const rows = this.textPack.getTgRow(this.lang, tgIdx);
    const clean = Array.isArray(rows) ? rows.filter((r) => r && r.trim() !== 'x' && r.trim() !== 'x1') : [];
    this.cutsceneLines = clean;
    this.cutsceneLineIdx = 0;
    this.cutsceneCharPos = 0;
  }

  _syncCameraToPlayer() {
    const st = this.state;
    const p0 = st.i[0];
    if (!p0) return;
    const target = p0.m >= 0 && st.i[p0.m] ? st.i[p0.m] : p0;
    p0.w = target.w; p0.x = target.x; p0.y = target.y; p0.B = target.B;
    const crouchZ = this.crouchActive ? (40 << 16) : 0;
    st.ab[0] = p0.w;
    st.ab[1] = p0.x;
    st.ab[2] = p0.y + 4587520 - crouchZ + (st.bK << 16);
    st.aa = p0.D;
    st.Z = p0.C;
    st.X = p0.B;
    updateCameraSector(st);
  }

  // Port of u.java:632-658 (u.e fast-forward script & simulation until cutscene ends)
  skipCutscene() {
    if (!this.cutsceneActive && !this.uA) return;
    let guard = 0;
    while (this.uA && guard < 3000) {
      guard += 1;
      this._stepCutsceneWait();
      this._stepCutsceneVm();
      this._stepElevators();
      this._stepWaveSpawner();
      for (let idx = 0; idx < this.state.ah; idx += 1) {
        const u = this.state.i[idx];
        if (u && u.M !== 5) stepUnitPhysics(u, this.state);
      }
      for (let idx = 0; idx < this.state.ah; idx += 1) {
        const u = this.state.i[idx];
        if (u) stepUnitAnimation(u);
      }
      for (let idx = 0; idx < this.state.ah; idx += 1) {
        const u = this.state.i[idx];
        if (u && u.b) { u.b[0] = 0; u.b[1] = 0; u.b[2] = 0; }
      }
      this._stepProjectilesAndParticles();
      this._stepWeaponTimers();
      this._stepDoors();
      this._stepFxSprites();
    }
    this.uA = false;
    this.cutsceneActive = false;
    this.subtitleActive = false;
    this.state.cutsceneActive = false;
    this.state.ak = 255;
    this.cutsceneLines = [];
    this.uH = this.scriptCmds.length;
    const p0 = this.state.i[0];
    if (p0 && !p0.k) {
      p0.b[0] = 0; p0.b[1] = 0; p0.b[2] = 0;
      p0.g[0] = 0; p0.g[1] = 0; p0.g[2] = 0;
      p0.c = false;
      stepUnitPhysics(p0, this.state);
      p0.c = false;
    }
    this._syncCameraToPlayer();
  }

  _setupMpMatchUnits() {
    const p0 = this.state.i[0];
    const baseSec = this.state.g[p0?.B || 0];
    const mdl = this.state.h[1];
    for (const pl of this.mpPlayers) {
      if (pl.slot === this.mpSlot) {
        pl.unitIdx = 0;
        pl.x = p0.w; pl.y = p0.x; pl.z = p0.y; pl.sector = p0.B;
        pl.yaw = p0.D; pl.pitch = p0.C; pl.hp = p0.s;
        continue;
      }
      const offX = (pl.slot & 1 ? 1 : -1) * 90;
      const offY = (pl.slot & 2 ? 1 : -1) * 90;
      const uIdx = this.state.i.length;
      const u = {
        a: uIdx, b: [0, 0, 0], c: false, d: 20,
        e: mdl ? mdl.a.map((f) => (f ? new Int16Array(f) : null)) : null,
        f: mdl ? new Int16Array(mdl.b) : null, g: [0, 0, 0], h: 0, i: true, j: 0, k: false, l: -1, m: -1,
        n: uIdx, o: 0, p: 0, q: 0, r: 0, s: 100, t: 0, u: 0, v: mdl ? mdl.c : null,
        w: (p0 ? p0.w : 0) + (offX << 16),
        x: (p0 ? p0.x : 0) + (offY << 16),
        y: p0 ? p0.y : 0,
        z: 0,
        A: 0, B: p0 ? p0.B : 0, C: 270, D: 0, E: [0, 0, 0], F: 0, G: 0, H: 0, I: 0, J: 0,
        K: pl.character === 1 ? 13 : 1, L: 0, M: 1, N: true, O: pl.slot === 0 ? 1 : 2, P: true,
        mpName: pl.name, mpSlot: pl.slot,
      };
      dirFromAngles(u.E, u.C, u.D);
      updateUnitSector(u, this.state);
      if (baseSec && u.B < 0) u.B = p0?.B || 0;
      this.state.i.push(u);
      this.state.ah = this.state.i.length;
      this.state.aZ = this.state.ah;
      pl.unitIdx = uIdx;
      pl.x = u.w; pl.y = u.x; pl.z = u.y; pl.sector = u.B;
    }
  }

  _persistSave() {
    import('./storage-i18n.js').then(({ savePersistentData }) => {
      savePersistentData({
        lang: this.lang,
        saveBytes: Array.from(this.saveBytes),
        records: this.records,
      });
    }).catch(() => {});
  }

  _recordScore() {
    if (this.mpActive || this.score <= 0) return;
    this.records.push({ name: 'Clone', score: this.score, level: this.currentLevel });
    this.records.sort((a, b) => b.score - a.score);
    this.records = this.records.slice(0, 10);
    this._persistSave();
  }

  // Menu navigation handler matching v.java:a(...)
  handleMenuInput(evt) {
    const G = this.textPack ? this.textPack.getG(this.lang) : [];
    const playMove = () => this.audio?.playSfx('menu_move');
    const playOk = () => this.audio?.playSfx('menu_ok');

    if (this.screenMode === 'splash') {
      if (evt.ok || evt.fire || evt.back) {
        this.screenMode = 'menu';
        this.menuId = 0;
        this._playLevelMusic();
      }
      return;
    }

    if (this.menuId === 28) {
      if (evt.back || evt.hash) {
        this.menuId = 25;
        this.screenMode = 'menu';
        return;
      }
      if (evt.ok || evt.fire) {
        this.invaders.fireOrConfirm();
        return;
      }
      this.invaders.step({ left: evt.left, right: evt.right, fire: evt.ok || evt.fire });
      return;
    }

    if (this.menuId === 0) {
      if (evt.ok || evt.fire) {
        playOk();
        this.menuId = 1;
        this.menuCursor = 0;
        this._playLevelMusic();
      }
      return;
    }

    // Cheat codes on Pause menu (v.java + r.java:1514-1525)
    if (this.menuId === 9 && evt.cheatChar) {
      this.cheatBuffer = (this.cheatBuffer + evt.cheatChar).slice(-8);
      if (this.cheatBuffer.endsWith('#2225')) {
        this.maxUnlockedLevel = 11;
        this.saveBytes[19] = 15;
        this._persistSave();
        playOk();
      } else if (this.cheatBuffer.endsWith('#7775')) {
        this.godMode = !this.godMode;
        if (this.state.i[0]) this.state.i[0].s = 999;
        playOk();
      } else if (this.cheatBuffer.endsWith('#8885')) {
        this.state.by.fill(1);
        this.state.l.set([0, 9, 5, 30, 5, 10, 0]);
        this.state.k.set([0, 72, 50, 120, 30, 50, 0]);
        playOk();
      }
    }

    const items = this.getCurrentMenuItems(G);
    const maxScroll = this.getMaxTextScroll();

    if (evt.up) {
      playMove();
      if (maxScroll > 0) this.menuScroll = Math.max(0, this.menuScroll - 1);
      else if (items.length > 0) this.menuCursor = (this.menuCursor - 1 + items.length) % items.length;
    }
    if (evt.down) {
      playMove();
      if (maxScroll > 0) this.menuScroll = Math.min(maxScroll, this.menuScroll + 1);
      else if (items.length > 0) this.menuCursor = (this.menuCursor + 1) % items.length;
    }
    if ((evt.left || evt.right) && this.menuId === 3) {
      const item = items[this.menuCursor];
      if (item) this._activateMenuItem(item, evt.left ? -1 : 1);
    }
    if (evt.ok || evt.fire) {
      playOk();
      const item = items[this.menuCursor];
      if (item) this._activateMenuItem(item, 1);
    }
    if (evt.back || evt.hash) {
      playMove();
      if (this.menuId === 9 || this.menuId === 25) {
        this.screenMode = 'game';
        this.menuId = 0;
      } else if (this.menuId === 26 || this.menuId === 27) {
        this.menuId = 25;
        this.menuCursor = 0;
      } else if (this.menuHistory.length > 0) {
        this.menuId = this.menuHistory.pop();
        this.menuCursor = 0;
        this.menuScroll = 0;
      } else if (this.menuId !== 1) {
        this.menuId = 1;
        this.menuCursor = 0;
        this.menuScroll = 0;
      }
    }
  }

  getMaxTextScroll() {
    if (this.menuId === 5) return 20;
    if (this.menuId === 6) return 14;
    if (this.menuId === 27) return 10;
    return 0;
  }

  getCurrentMenuItems(G) {
    const loc = (i) => G[31 + i] || `${i + 1}`;
    switch (this.menuId) {
      case 1:
        return [
          { id: 'continue', label: G[3] || 'Continue' },
          { id: 'new_game', label: G[2] || 'New Game' },
          { id: 'locations', label: G[6] || 'Locations' },
          { id: 'multiplayer', label: G[50] || 'Multiplayer' },
          { id: 'options', label: G[7] || 'Options' },
          { id: 'records', label: G[68] || 'Records' },
          { id: 'help', label: G[8] || 'Help' },
          { id: 'about', label: G[9] || 'About' },
        ];
      case 2: {
        const list = [];
        for (let i = 0; i < 10; i += 1) list.push({ id: 'start_lvl', lvl: i + 1, label: loc(i) });
        list.push({ id: 'start_lvl', lvl: 11, label: G[60] || '11. Exit' });
        list.push({ id: 'start_lvl', lvl: 12, label: '12. Epilogue' });
        return list;
      }
      case 3: {
        const diffName = G[19 + this.difficulty] || 'Normal';
        return [
          { id: 'opt_diff', label: `${G[22]}: ${diffName}` },
          { id: 'opt_sound', label: `${G[16]}${this.soundEnabled ? G[11] : G[12]}` },
          { id: 'opt_music', label: `${G[46]}: ${this.musicEnabled ? G[11] : G[12]}` },
          { id: 'opt_ctrl', label: `${G[58]} ${this.controlLayout === 0 ? 'A' : 'B'}` },
          { id: 'opt_sens', label: `${G[41]}${this.sensitivity}` },
          { id: 'opt_inertia', label: `${G[61]} ${this.inertiaEnabled ? G[11] : G[12]}` },
          { id: 'opt_aim', label: `${G[67]} ${this.autoAimEnabled ? G[11] : G[12]}` },
          { id: 'opt_lang', label: `Lang: ${this.lang.toUpperCase()}` },
          { id: 'opt_reset', label: G[42] || 'Reset' },
        ];
      }
      case 9:
        return [
          { id: 'resume', label: G[3] || 'Resume' },
          { id: 'restart', label: G[24] || 'Restart' },
          { id: 'opt_sound', label: `${G[16]}${this.soundEnabled ? G[11] : G[12]}` },
          { id: 'help_pause', label: G[8] || 'Help' },
          { id: 'to_menu', label: G[25] || 'Main Menu' },
        ];
      case 25:
        return [
          { id: 'term_sec', label: G[53] || 'Security' },
          { id: 'term_docs', label: G[54] || 'Documents' },
          { id: 'term_games', label: G[55] || 'Games' },
          { id: 'term_exit', label: G[23] || 'Back' },
        ];
      case 26: {
        // Real turrets from state.V (5 bytes per turret: [propIdx, sectorIdx, timer, state, enabled])
        const V = this.state.V;
        const count = Math.floor(V.length / 5);
        const list = [];
        for (let t = 0; t < count; t += 1) {
          const propIdx = V[t * 5];
          const enabled = V[t * 5 + 4] !== 0;
          list.push({
            id: 'turret_toggle',
            turretSlot: t,
            propIdx,
            label: `${G[57] || 'Turret'} ${t + 1}: ${enabled ? G[11] : G[12]}`,
          });
          list.push({
            id: 'turret_control',
            turretSlot: t,
            propIdx,
            label: `> ${G[58] || 'Control'} ${G[57] || 'Turret'} ${t + 1}`,
          });
        }
        list.push({ id: 'term_back', label: G[23] || 'Back' });
        return list;
      }
      case 29:
      case 30:
        return [
          { id: 'restart', label: G[24] || 'Restart' },
          { id: 'to_menu', label: G[25] || 'Main Menu' },
        ];
      default:
        return [{ id: 'back', label: G[23] || 'Back' }];
    }
  }

  _activateMenuItem(item, dir = 1) {
    const pushMenu = (nextId) => {
      this.menuHistory.push(this.menuId);
      this.menuId = nextId;
      this.menuCursor = 0;
      this.menuScroll = 0;
    };
    switch (item.id) {
      case 'continue': this.startNewGame(this.saveBytes[20] || 1, false); break;
      case 'new_game': this.startNewGame(1, false); break;
      case 'locations': pushMenu(2); break;
      case 'multiplayer': this.onOpenMpLobby?.(); break;
      case 'options': pushMenu(3); break;
      case 'records': pushMenu(10); break;
      case 'help': case 'help_pause': pushMenu(5); break;
      case 'about': pushMenu(6); break;
      case 'start_lvl': this.startNewGame(item.lvl, false); break;
      case 'opt_diff': this.difficulty = (this.difficulty + dir + 3) % 3; this.saveBytes[18] = this.difficulty; this._persistSave(); break;
      case 'opt_sound':
        this.soundEnabled = !this.soundEnabled;
        if (this.audio) this.audio.sfxEnabled = this.soundEnabled;
        this.saveBytes[1] = this.soundEnabled ? 1 : 0;
        this._playLevelMusic();
        this._persistSave();
        break;
      case 'opt_music':
        this.musicEnabled = !this.musicEnabled;
        if (this.audio) this.audio.musicEnabled = this.musicEnabled;
        this.saveBytes[16] = this.musicEnabled ? 1 : 0;
        this._playLevelMusic();
        this._persistSave();
        break;
      case 'opt_ctrl': this.controlLayout = 1 - this.controlLayout; this.saveBytes[12] = this.controlLayout; this._persistSave(); break;
      case 'opt_sens': this.sensitivity = Math.max(4, Math.min(20, this.sensitivity + dir * 2)); this.saveBytes[11] = this.sensitivity; this._persistSave(); break;
      case 'opt_inertia': this.inertiaEnabled = !this.inertiaEnabled; this.saveBytes[15] = this.inertiaEnabled ? 1 : 0; this._persistSave(); break;
      case 'opt_aim': this.autoAimEnabled = !this.autoAimEnabled; this.saveBytes[13] = this.autoAimEnabled ? 1 : 0; this._persistSave(); break;
      case 'opt_lang': {
        const order = ['vi', 'en', 'ru'];
        this.lang = order[(order.indexOf(this.lang) + dir + 3) % 3];
        this._persistSave();
        this.onLangChange?.(this.lang);
        break;
      }
      case 'opt_reset':
        this.saveBytes.fill(0);
        this.saveBytes[19] = 11;
        this.saveBytes[20] = 1;
        this.saveBytes[11] = 10;
        this.saveBytes[1] = 1;
        this.saveBytes[16] = 1;
        this.records = [];
        this._persistSave();
        break;
      case 'resume': this.screenMode = 'game'; this.menuId = 0; break;
      case 'restart': this.startNewGame(this.currentLevel, this.mpActive); break;
      case 'to_menu':
        this.screenMode = 'menu';
        this.menuId = 1;
        this.menuCursor = 0;
        this.menuHistory = [];
        this._playLevelMusic();
        break;
      case 'term_sec': pushMenu(26); break;
      case 'term_docs':
        this.activeDocIdx = 12 + ((this.currentLevel - 1) % 7);
        pushMenu(27);
        break;
      case 'term_games':
        this.invaders.reset(false);
        this.invaders.mode = 1;
        this.menuId = 28;
        this.screenMode = 'invaders';
        break;
      case 'term_exit': this.screenMode = 'game'; this.menuId = 0; break;
      case 'turret_toggle': {
        const off = item.turretSlot * 5 + 4;
        if (off < this.state.V.length) {
          this.state.V[off] = this.state.V[off] ? 0 : 1;
        }
        break;
      }
      case 'turret_control': {
        const propIdx = item.propIdx;
        if (propIdx >= 0 && this.state.e[propIdx]) {
          this.state.z = propIdx;
          this.state.e[propIdx].t = false; // v.java:1032 hide turret mesh from own camera
          this.state.V[item.turretSlot * 5 + 3] = 1;
          this.state.Z = 270;
          this.state.aa = wrapDeg(359 - this.state.e[propIdx].p);
          this.screenMode = 'game';
          this.menuId = 0;
        }
        break;
      }
      case 'term_back': this.menuId = 25; this.menuCursor = 0; break;
      case 'back':
        this.menuId = this.menuHistory.pop() ?? 1;
        this.menuCursor = 0;
        break;
    }
  }

  // Main 77ms simulation tick (r.java:91-586 + f.java)
  stepTick(input = {}) {
    this.tickCount += 1;

    if (this.screenMode === 'splash') {
      this.splashTimer -= 1;
      if (this.splashTimer <= 0) {
        this.screenMode = 'menu';
        this.menuId = 0;
        this._playLevelMusic();
      }
      return;
    }

    if (this.screenMode === 'invaders' || this.menuId === 28) {
      this.invaders.step({ left: input.left || input.strafeLeft, right: input.right || input.strafeRight, fire: input.fire });
      return;
    }

    if (this.screenMode !== 'game') return;

    const st = this.state;
    const p0 = st.i[0];
    if (!p0) return;

    if (st.v) st.v = false;
    if (st.fireLight > 0) st.fireLight = Math.max(0, st.fireLight - 40);

    // 1. Cutscene VM progression (u.java:492-630 + r.java:91-586)
    if (this.cutsceneActive) {
      if (input.fire || input.use || input.hash) {
        this.skipCutscene();
        return;
      }
      this._stepCutsceneWait();
      this._stepCutsceneVm();
      if (this.subtitleActive && this.cutsceneLines.length > 0) {
        this.cutsceneCharPos += 2;
        const curLine = this.cutsceneLines[this.cutsceneLineIdx] || '';
        if (this.cutsceneCharPos > curLine.length + 18) {
          if (this.cutsceneLineIdx + 1 < this.cutsceneLines.length) {
            this.cutsceneLineIdx += 1;
            this.cutsceneCharPos = 0;
          }
        }
      }
      for (let idx = 0; idx < st.ah; idx += 1) {
        const u = st.i[idx];
        if (!u) continue;
        if (u.A > 0) u.A -= 1;
        if (idx !== 0 && !u.k && u.N) separateUnits(u, 0, st);
        stepUnitPhysics(u, st);
        if (!u.k) separateUnits(u, idx, st);
        this._stepCorpseTimer(u);
        if (u.z > 0) u.z -= 1;
        stepUnitAnimation(u);
      }
      for (let idx = 0; idx < st.ah; idx += 1) {
        const u = st.i[idx];
        if (u && u.b) { u.b[0] = 0; u.b[1] = 0; u.b[2] = 0; }
      }
      this._stepProjectilesAndParticles();
      this._stepWeaponTimers();
      this._stepDoors();
      this._stepFxSprites();
      if (!this.uA) {
        this.cutsceneActive = false;
        this.subtitleActive = false;
        st.cutsceneActive = false;
        this._syncCameraToPlayer();
      }
      return;
    }

    // 2. Check campaign exit trigger (f.java:4789-4816 u())
    if (this._checkLevelExit(st)) return;

    // 3. Level switches, proximity & weapon lighting (f.java:4537 s(), 3211 n())
    this._scanSwitchesAndInteractables(p0);
    this._stepWeaponAmbientLight(p0);

    // 4. Player / Turret / Mech camera & movement (f.java:1005-1263 c(), 4489-4535)
    const turnSpeed = Math.max(4, Math.min(18, Math.round(this.sensitivity * 0.7)));
    if (st.z >= 0 && st.e[st.z]) {
      const tur = st.e[st.z];
      let yaw = wrapDeg(359 - tur.p);
      if (input.mouseDeltaYaw) yaw = wrapDeg(yaw + Math.round(input.mouseDeltaYaw));
      if (input.turnLeft) yaw = wrapDeg(yaw - turnSpeed);
      if (input.turnRight) yaw = wrapDeg(yaw + turnSpeed);
      if (input.mouseDeltaPitch) st.Z = Math.max(210, Math.min(329, st.Z + Math.round(input.mouseDeltaPitch)));
      if (input.lookUp) st.Z = Math.max(210, st.Z - 4);
      if (input.lookDown) st.Z = Math.min(329, st.Z + 4);
      tur.p = wrapDeg(359 - yaw);
      st.aa = yaw;
      st.ab[0] = tur.l;
      st.ab[1] = tur.m;
      st.ab[2] = tur.n;
      st.X = tur.q;
      updateCameraSector(st);

      if (input.interact) {
        tur.t = true;
        st.z = -1;
        st.aY = 0;
        this._syncCameraToPlayer();
      } else if (input.fire && !p0.k) {
        this._fireTurretRemote(tur);
      }
    } else {
      if (input.mouseDeltaYaw) {
        p0.D = wrapDeg(p0.D + Math.round(input.mouseDeltaYaw));
      }
      if (input.mouseDeltaPitch) {
        p0.C = Math.max(210, Math.min(330, p0.C + Math.round(input.mouseDeltaPitch)));
      }
      if (input.turnLeft) p0.D = wrapDeg(p0.D - turnSpeed);
      if (input.turnRight) p0.D = wrapDeg(p0.D + turnSpeed);
      if (input.lookUp) p0.C = Math.max(215, p0.C - 4);
      if (input.lookDown) p0.C = Math.min(325, p0.C + 4);

      const moveUnit = p0.m >= 0 && st.i[p0.m] ? st.i[p0.m] : p0;
      let bx = 0;
      let by = 0;
      const sinD = SIN_TABLE[p0.D];
      const cosD = COS_TABLE[p0.D];
      if (input.forward) { bx -= sinD; by -= cosD; }
      if (input.backward) { bx += sinD; by += cosD; }
      if (input.strafeLeft) { bx += cosD; by -= sinD; }
      if (input.strafeRight) { bx -= cosD; by += sinD; }
      if ((input.forward || input.backward) && (input.strafeLeft || input.strafeRight)) {
        bx = Math.trunc((bx * 46341) / 65536);
        by = Math.trunc((by * 46341) / 65536);
      }
      const isMoving = bx !== 0 || by !== 0;

      moveUnit.b[0] = bx;
      moveUnit.b[1] = by;
      moveUnit.b[2] = 0;
      moveUnit.F = 1;
      moveUnit.D = p0.D;
      moveUnit.C = p0.C;
      dirFromAngles(moveUnit.E, moveUnit.C, moveUnit.D);
      if (!this.inertiaEnabled && !isMoving) {
        moveUnit.g[0] = Math.trunc(moveUnit.g[0] * 0.4);
        moveUnit.g[1] = Math.trunc(moveUnit.g[1] * 0.4);
      }
      stepUnitPhysics(moveUnit, st);

      if (p0.m >= 0 && moveUnit !== p0) {
        p0.w = moveUnit.w; p0.x = moveUnit.x; p0.y = moveUnit.y; p0.B = moveUnit.B;
      }

      // Headbob (f.java:1130-1152)
      if (!isMoving) {
        if (this.headbobDir < 0) this.headbobDir = -this.headbobDir;
        if (st.bK > 0) st.bK = Math.max(0, st.bK - this.headbobDir);
      } else {
        st.bK += this.headbobDir;
        if (st.bK >= 16 || st.bK <= 0) {
          this.headbobDir = -this.headbobDir;
          st.bK = Math.max(0, Math.min(16, st.bK + (this.headbobDir << 1)));
        }
      }
      if (p0.G > 4) st.bk = (st.bk + 16) % 360;
      if (input.crouchToggle && p0.m === -1) this.crouchActive = !this.crouchActive;

      // Auto-aim pitch assist (f.java:1153-1194) when enabled and no explicit mouse pitch
      if (this.autoAimEnabled && !input.mouseDeltaPitch && !input.lookUp && !input.lookDown) {
        let bestDist = Infinity;
        let aimDir = 0;
        for (let u = 1; u < st.ah; u += 1) {
          const target = st.i[u];
          if (!target || target.k || target.K <= 2 || st.aA[u] <= 0) continue;
          const d = Math.abs(target.w - p0.w) + Math.abs(target.x - p0.x) + Math.abs(target.y - p0.y);
          if (d < bestDist) { bestDist = d; aimDir = st.aA[u]; }
        }
        for (let u = 1; u < st.ah; u += 1) st.aA[u] = 0;
        if (aimDir === 1) p0.C = Math.min(325, p0.C + 1);
        else if (aimDir === 2) p0.C = Math.max(215, p0.C - 1);
      }

      dirFromAngles(p0.E, p0.C, p0.D);
      p0.P = true;
      p0.O = st.aj;
      this._syncCameraToPlayer();
      st.b[0] = 0;
      st.b[1] = p0.C;
      st.b[2] = p0.D;

      // Actions: interact ('0'), weapon cycle ('R'), reload, squad commands ('*'), fire
      if (input.interact) {
        if (st.n !== 0) {
          this._triggerLevelSwitch();
        } else if (this._tryOpenTerminal(p0)) {
          // terminal opened
        } else if (p0.m >= 0) {
          this._exitMech(p0);
        } else if ((this.currentLevel === 6 || this.currentLevel === 7) && this._tryBoardMech(p0)) {
          // mech boarded
        } else {
          this.cycleWeapon();
        }
      }
      if (input.weaponCycle) {
        this.cycleWeapon();
      }
      if (input.weaponSlot >= 1 && input.weaponSlot <= 6 && st.by[input.weaponSlot]) {
        if (st.aj !== input.weaponSlot && st.bi === 0) {
          st.aD = input.weaponSlot;
          st.bz = input.weaponSlot;
          st.aC = 8;
        }
      }
      if (input.reload) {
        this._reloadWeapon(st.aj);
      }
      if (input.squadPopup) {
        this.squadPopupOpen = !this.squadPopupOpen;
      }
      if (this.squadPopupOpen) {
        if (input.digit1) { this._issueSquadOrder(1); this.squadPopupOpen = false; }
        else if (input.digit2) { this._issueSquadOrder(2); this.squadPopupOpen = false; }
      }
      if (input.fire && !p0.k) {
        this._firePlayerWeapon(p0);
      }
    }

    // 5. Units AI, separation, physics, corpse fade, spread decay, animation (r.java:107-130)
    for (let uIdx = 0; uIdx < st.ah; uIdx += 1) {
      const u = st.i[uIdx];
      if (!u) continue;
      if (uIdx > 0) {
        if (u.mpSlot != null) {
          updateUnitSector(u, st);
          stepUnitAnimation(u);
          continue;
        }
        this._stepAiUnit(u);
        if (!u.k && u.N) {
          separateUnits(u, 0, st);
          for (let other = 1; other < st.ah; other += 1) {
            if (other !== uIdx && st.i[other] && !st.i[other].k && st.i[other].N) {
              separateUnits(u, other, st);
            }
          }
        }
        stepUnitPhysics(u, st);
      } else {
        if (!u.k) {
          for (let other = 1; other < st.ah; other += 1) {
            if (st.i[other] && !st.i[other].k && st.i[other].N) {
              separateUnits(u, other, st);
            }
          }
        }
      }
      if (u.N) this._stepCorpseTimer(u);
      if (u.z > 0) u.z -= 1;
      stepUnitAnimation(u);
    }
    // Clear AI move intent after physics step (g.c())
    for (let uIdx = 1; uIdx < st.ah; uIdx += 1) {
      const u = st.i[uIdx];
      if (u && u.b && u.mpSlot == null) { u.b[0] = 0; u.b[1] = 0; u.b[2] = 0; }
    }

    // 6. Elevators, wave respawns, turrets, projectiles/raycasts, weapon timers, fan, pickups, health regen, doors, FX
    this._stepElevators();
    if (!this.mpActive || this.mpRole === 'host') {
      this._stepWaveSpawner();
    }
    this._stepTurrets();
    this._stepProjectilesAndParticles();
    this._stepWeaponTimers();
    if (this.fanSpeed !== 0) this._stepFanAndWind();
    this._stepPickups(p0);
    this._stepHealthRegen(p0);
    this._stepDoors();
    this._stepFxSprites();

    // 7. Player death check
    if (p0.s <= 0 && !this.godMode) {
      if (this.mpActive) {
        p0.s = 100;
        p0.k = false;
        p0.w = this.mpPlayers[0]?.spawnX ?? p0.w;
        p0.x = this.mpPlayers[0]?.spawnY ?? p0.x;
      } else {
        p0.s = 0;
        p0.k = true;
        st.z = -1;
        this._recordScore();
        this.screenMode = 'menu';
        this.menuId = 30;
        this.menuCursor = 0;
      }
    }

    // 8. Sync local player back into mpPlayers[mpSlot]
    if (this.mpActive && this.mpPlayers[this.mpSlot]) {
      const me = this.mpPlayers[this.mpSlot];
      me.x = p0.w; me.y = p0.x; me.z = p0.y; me.sector = p0.B;
      me.yaw = p0.D; me.pitch = p0.C;
      me.hp = p0.s;
      me.weapon = st.aj;
      me.firePulse = st.bt > 0 ? 1 : 0;
    }
  }

  // ==================== CUTSCENE VM (u.java) ====================

  _stepCutsceneWait() {
    if (this.uF < 0) return;
    const st = this.state;
    const p0 = st.i[0];
    const props = st.e;
    const units = st.i;
    let done = false;
    switch (this.uF) {
      case 0: done = st.X === this.uE; break;
      case 1:
        if (units[this.uE]?.k) {
          done = true;
          for (const pr of props) {
            if (pr && pr.s >= 120) {
              pr.l = units[this.uE].w;
              pr.m = units[this.uE].x;
              pr.n = units[this.uE].y;
              pr.q = units[this.uE].B;
              break;
            }
          }
        }
        break;
      case 2: this.uE -= 1; done = this.uE <= 0; break;
      case 3: done = props[this.uE] ? !props[this.uE].t : true; break;
      case 4: done = p0 ? p0.x < (this.uE << 16) : true; break;
      case 5: done = p0 ? p0.x > (this.uE << 16) : true; break;
      case 6: done = p0 ? p0.y > (this.uE << 16) : true; break;
      case 7: done = this.uE === 0; break;
      case 8: done = p0 ? p0.w > (this.uE << 16) : true; break;
    }
    if (done) {
      this.uA = true;
      this.uF = -1;
    }
  }

  _stepCutsceneVm() {
    if (!this.uA || !this.scriptCmds || this.scriptCmds.length === 0) return;
    const total = this.scriptCmds.length;
    if (this.uD < 0) {
      this.uD = 0;
      const cur = this.scriptCmds[this.uH];
      this.uH += (cur ? cur[2] : 0) + 1;
      this.uB = false;
    }
    if (!this.uB) {
      while (this.uH < total) {
        const cmd = this.scriptCmds[this.uH];
        if (!this._execScriptOp(cmd[0], cmd)) return;
        if (this.uB) break;
        if (this.uF >= 0) { this.uH += 1; break; }
        this.uH += 1;
      }
    } else {
      for (let k = this.uH + 1; k <= this.uC && k < total; k += 1) {
        const cmd = this.scriptCmds[k];
        this._execScriptOp(cmd[0], cmd);
      }
      this.uD -= 1;
    }
    if (this.uH >= total - 1 && !this.uB && this.uF < 0) {
      this.uA = false;
    }
    updateCameraSector(this.state);
  }

  _execScriptOp(op, cmd) {
    const st = this.state;
    const p0 = st.i[0];
    switch (op) {
      case 97: // 'a': set camera pos & angles
        st.ab[0] = cmd[1] << 16;
        st.ab[1] = cmd[2] << 16;
        st.ab[2] = cmd[3] << 16;
        st.Z = wrapDeg(cmd[4]);
        st.aa = wrapDeg(cmd[5]);
        updateCameraSector(st);
        break;
      case 98: { // 'b': teleport unit
        const u = st.i[cmd[1]];
        if (u) {
          u.w = cmd[2] << 16;
          u.x = cmd[3] << 16;
          u.y = cmd[4] << 16;
          st.ai.fill(0);
          u.g[0] = 0; u.g[1] = 0; u.g[2] = 0;
          updateUnitSector(u, st);
        }
        break;
      }
      case 99: // 'c': translate props of type cmd[1]
        for (const pr of st.e) {
          if (pr && pr.s === cmd[1]) {
            if (cmd[2] === 0) pr.l += cmd[3] << 16;
            else if (cmd[2] === 1) pr.m += cmd[3] << 16;
            else if (cmd[2] === 2) pr.n += cmd[3] << 16;
          }
        }
        break;
      case 100: // 'd': advance level
        this._checkLevelExit(st, true);
        return false;
      case 101: { // 'e': revive unit
        const u = st.i[cmd[1]];
        if (u) {
          u.k = false;
          u.N = true;
          u.s = WEAPON_MAX_HP_TABLE[u.M] ?? 100;
          u.L = 0;
          u.i = true;
        }
        break;
      }
      case 102: // 'f': camera orbit (unused outside special ending)
        break;
      case 103: // 'g': spawn billboard FX
        this._spawnHitSprite(cmd[1] << 16, cmd[2] << 16, cmd[3] << 16, cmd[4], cmd[5]);
        break;
      case 104: { // 'h': hide props in sector
        const sec = st.g[cmd[1]];
        if (sec) {
          for (let k = sec.o; k < sec.c; k += 1) {
            if (st.e[k] && st.e[k].s === cmd[2]) st.e[k].t = false;
          }
        }
        break;
      }
      case 105: // 'i': hide all props of type
        for (const pr of st.e) {
          if (pr && pr.s === cmd[1]) pr.t = false;
        }
        break;
      case 106: // 'j': start loop
        this.uB = true;
        this.uD = cmd[1];
        this.uC = cmd[2] + this.uH;
        break;
      case 107: // 'k': rotate camera
        if (cmd[1] === 0) st.Z = wrapDeg(st.Z + cmd[2]);
        else {
          st.aa = wrapDeg(st.aa + cmd[2]);
          if (p0) {
            p0.E[0] = -SIN_TABLE[st.aa];
            p0.E[1] = -COS_TABLE[st.aa];
          }
        }
        break;
      case 108: { // 'l': move camera
        const d = cmd[2];
        switch (cmd[1]) {
          case 0:
            st.ab[0] += Math.trunc((-SIN_TABLE[st.aa] * -SIN_TABLE[st.Z]) / 65536) * d;
            st.ab[1] += Math.trunc((-COS_TABLE[st.aa] * -SIN_TABLE[st.Z]) / 65536) * d;
            st.ab[2] += -COS_TABLE[st.Z] * d;
            return true;
          case 1:
            st.ab[0] -= COS_TABLE[st.aa] * d;
            st.ab[1] -= SIN_TABLE[st.aa] * d;
            return true;
          case 2:
          case 5:
            st.ab[2] += d << 16;
            return true;
          case 3:
            st.ab[0] += d << 16;
            return true;
          case 4:
            st.ab[1] += d << 16;
            return true;
        }
        break;
      }
      case 109: // 'm': shift unit X by sector & type
        for (let idx = 0; idx < st.ah; idx += 1) {
          const u = st.i[idx];
          if (u && u.B === cmd[1] && u.M === cmd[2]) u.w += cmd[3] << 16;
        }
        break;
      case 110: // 'n': global brightness nudge
        break;
      case 111: { // 'o': steer unit to XY
        const u = st.i[cmd[1]];
        if (u) {
          this._steerTowards(u, cmd[2] << 16, cmd[3] << 16, 45, 0);
          if (u.M === 4) u.c = false;
        }
        break;
      }
      case 112: // 'p': trigger subtitle box (only initialize once per cutscene)
        if (!this.subtitleActive) {
          this.subtitleActive = true;
          this._triggerCutsceneText(this.currentLevel - 1);
        }
        break;
      case 113: // 'q': brightness fade ak
        st.ak = cmd[1] === 0 ? cmd[2] : st.ak + cmd[2];
        st.ak = Math.max(0, Math.min(255, st.ak));
        break;
      case 114: // 'r': wait for condition
        this.uF = cmd[1];
        this.uE = cmd[2];
        this.uA = false;
        break;
      case 115: // 's': clear particles & FX
        for (const p of st.ac) p.fill(0);
        for (const f of st.bE) f.fill(0);
        st.ad = 0;
        st.bF = 0;
        break;
      case 116: // 't': show/hide all non-dead units
        for (let idx = 1; idx < st.ah; idx += 1) {
          if (st.i[idx] && !st.i[idx].k) st.i[idx].N = cmd[1] > 0;
        }
        break;
      case 117: // 'u': show/hide specific unit
        if (st.i[cmd[1]]) st.i[cmd[1]].N = cmd[2] > 0;
        break;
      case 118: { // 'v': toggle props in sector
        const sec = st.g[cmd[1]];
        if (sec) {
          for (let k = sec.o; k < sec.c; k += 1) {
            if (st.e[k]) st.e[k].t = !st.e[k].t;
          }
        }
        break;
      }
      case 119: { // 'w': lock/unlock door sector & shift panels (u.java:244-254)
        const secIdx = cmd[1];
        if (secIdx >= 0 && secIdx < st.Q.length) {
          st.Q[secIdx] = cmd[3];
          const sec = st.g[secIdx];
          if (sec) {
            for (let k = sec.o; k < sec.c; k += 1) {
              const pr = st.e[k];
              if (!pr) continue;
              if (pr.s === 3) pr.n += cmd[2] << 16;
              else pr.n -= cmd[2] << 16;
            }
          }
        }
        break;
      }
      case 120: { // 'x': actor choreography (u.java:255-380)
        const mode = cmd[1];
        if (mode === -40) {
          const team = Math.abs(cmd[2]);
          let sign = 1;
          for (let idx = 1; idx < st.ah; idx += 1) {
            const u = st.i[idx];
            if (!u || u.k || u.K !== team) continue;
            let turn = false;
            if (cmd[3] === 0 && u.w > (cmd[4] << 16)) turn = true;
            if (cmd[3] === 1 && u.x > (cmd[4] << 16)) turn = true;
            if (cmd[3] === 2 && u.y > (cmd[4] << 16)) turn = true;
            if (turn) {
              sign = -sign;
              u.D = wrapDeg(u.D + sign * 9);
              u.E[0] = -SIN_TABLE[u.D];
              u.E[1] = -COS_TABLE[u.D];
            }
          }
        } else if (mode === -30) {
          const team = Math.abs(cmd[2]);
          for (let idx = 1; idx < st.ah; idx += 1) {
            const u = st.i[idx];
            if (!u || u.k || u.K !== team) continue;
            let walk = false;
            if (cmd[3] === 0 && u.w > (cmd[4] << 16)) walk = true;
            if (cmd[3] === 1 && u.w < (cmd[4] << 16)) walk = true;
            if (cmd[3] === 2 && u.x > (cmd[4] << 16)) walk = true;
            if (cmd[3] === 3 && u.x < (cmd[4] << 16)) walk = true;
            if (walk) {
              u.b[0] = -SIN_TABLE[u.D];
              u.b[1] = -COS_TABLE[u.D];
            }
          }
        } else if (mode === -20) {
          if (cmd[2] < 0) {
            const team = Math.abs(cmd[2]);
            for (let idx = 1; idx < st.ah; idx += 1) {
              const u = st.i[idx];
              if (!u || u.k || u.K !== team) continue;
              if (cmd[4] === 0) {
                u.b[0] = -SIN_TABLE[u.D] * cmd[3];
                u.b[1] = -COS_TABLE[u.D] * cmd[3];
              } else {
                u.b[0] = -COS_TABLE[u.D] * cmd[4];
                u.b[1] = SIN_TABLE[u.D] * cmd[4];
              }
            }
          } else if (st.i[cmd[2]]) {
            this._fireUnitWeapon(st.i[cmd[2]]);
          }
        } else if (mode === -10) {
          if (cmd[2] < 0) {
            const team = Math.abs(cmd[2]);
            for (let idx = 1; idx < st.ah; idx += 1) {
              const u = st.i[idx];
              if (!u || u.k || u.K !== team) continue;
              if (cmd[4] >= 0 || u.B === Math.abs(cmd[4])) {
                u.P = true;
                if (u.A === 0) {
                  this._fireUnitWeapon(u);
                  u.A = WEAPON_FIRE_COOLDOWN[u.O] || 4;
                }
              }
            }
          } else if (st.i[cmd[2]]) {
            this._fireUnitWeapon(st.i[cmd[2]]);
          }
        } else if (mode < 0) {
          if (cmd[2] < 0) {
            const team = Math.abs(cmd[2]);
            for (let idx = 1; idx < st.ah; idx += 1) {
              if (st.i[idx] && st.i[idx].K === team) this._scriptKillUnit(st.i[idx], cmd[3], cmd[4]);
            }
          } else if (st.i[cmd[2]]) {
            this._scriptKillUnit(st.i[cmd[2]], cmd[3], cmd[4]);
          }
        } else {
          if (cmd[2] < 0) {
            const team = Math.abs(cmd[2]);
            for (let idx = 1; idx < st.ah; idx += 1) {
              const u = st.i[idx];
              if (u && u.K === team && u.B === mode) this._scriptKillUnit(u, cmd[3], cmd[4]);
            }
          } else if (st.i[cmd[2]]) {
            this._scriptKillUnit(st.i[cmd[2]], cmd[3], cmd[4]);
          }
        }
        break;
      }
      case 121: // 'y': repaint
        break;
      case 122: // 'z': end cutscene
        this.uH += 1;
        this.uA = false;
        return false;
    }
    return true;
  }

  _scriptKillUnit(unit, animHint, gibFlag) {
    if (!unit || unit.k) return;
    this._spawnHitSprite(unit.w, unit.x, unit.y, 0, unit.B);
    unit.k = true;
    unit.L = unit.M === 2 ? 7 : 7 + (animHint & 1);
    unit.j = 0;
    if ((gibFlag & 1) === 1) {
      unit.s = -120;
      this._dropUnitLoot(unit, true);
      return;
    }
    for (let k = 0; k < 4; k += 1) this._spawnBloodParticle(unit.w, unit.x, unit.y, unit.B);
  }

  // ==================== WEAPONS, 3D RAYCASTING & PROJECTILES (f.java) ====================

  cycleWeapon() {
    const st = this.state;
    if (st.bi > 0 || st.aC > 0) return;
    const maxSlot = this.godMode || st.by[5] || st.by[6] ? 6 : 4;
    let tries = 0;
    let cand = st.bz || st.aj;
    do {
      cand += 1;
      if (cand > maxSlot) cand = 0;
      tries += 1;
    } while ((st.by[cand] !== 1 || cand === 0) && tries < 10);
    if (st.by[cand] === 1 && cand !== 0) {
      st.bz = cand;
      st.aD = cand;
      st.aC = 8;
      this.audio?.playSfx('menu_move');
    }
  }

  _reloadWeapon(w) {
    const st = this.state;
    if (w <= 0 || w > 5 || st.bi > 0) return false;
    const cap = WEAPON_CLIP_CAP[w];
    if (st.k[w] <= 0 || st.l[w] >= cap) return false;
    const need = cap - st.l[w];
    const take = Math.min(need, st.k[w]);
    st.l[w] += take;
    st.k[w] -= take;
    st.bi = 20; // f.java:5268
    return true;
  }

  _stepWeaponTimers() {
    const st = this.state;
    if (st.bt > 0) st.bt -= 1; // f.B()
    if (st.aC > 0 && st.bi === 0) { // f.E()
      st.aC -= 1;
      if (st.aC === 4) {
        st.aj = st.aD;
      }
    }
    if (st.bi > 0) { // f.y()
      st.bi -= 1;
      if (st.aC < 4) st.aC += 1;
      if (st.aj === 1 && st.ap[5]) st.aC = 0;
      if (st.aj === 3 && st.ap[7]) st.aC = 0;
    }
    // f.D() recoil recovery
    if (st.bB > 0) st.bB = Math.max(0, st.bB - 5);
    else if (st.bB < 0) st.bB = Math.min(0, st.bB + 5);
    if (st.bC > 0) st.bC = Math.max(0, st.bC - 5);
    else if (st.bC < 0) st.bC = Math.min(0, st.bC + 5);
  }

  _stepWeaponAmbientLight(p0) {
    const st = this.state;
    if (st.v) { p0.t = 255; return; }
    const count = st.aJ * 3;
    const aK = st.aK;
    const px = p0.w >> 16;
    const py = p0.x >> 16;
    const pz = p0.y >> 16;
    let lum = 0;
    for (let i = 0; i < count && i + 2 < aK.length; i += 3) {
      const dx = px - aK[i];
      const dy = py - aK[i + 1];
      const dz = pz - aK[i + 2];
      const falloff = Math.min(255, Number((65536n * BigInt(dx * dx + dy * dy + dz * dz)) >> 30n));
      lum += 255 - falloff;
      if (lum > 255) { lum = 255; break; }
    }
    if (this.currentLevel === 4 && st.e[0] && st.e[13]) {
      for (const lamp of [st.e[0], st.e[13]]) {
        const dx = px - (lamp.l >> 16);
        const dy = py - (lamp.m >> 16);
        const falloff = Math.min(255, Number((65536n * BigInt(dx * dx + dy * dy)) >> 28n));
        lum = Math.min(255, lum + (255 - falloff));
      }
    }
    p0.t = Math.max(30, Math.min(255, lum));
  }

  _randAngleJitter(angle, spread) {
    if (!spread) return wrapDeg(angle);
    return wrapDeg(angle + (spread >> 1) - Math.floor(Math.random() * spread));
  }

  _allocParticleSlot(origin, dir, params, preferRecycle = true) {
    const ac = this.state.ac;
    const shift = params[2] & 0xff;
    const fillSlot = (slot) => {
      slot[0] = origin[0];
      slot[1] = origin[1];
      slot[2] = origin[2];
      slot[3] = dir[0] << shift;
      slot[4] = dir[1] << shift;
      slot[5] = dir[2] << shift;
      slot[6] = params[3];
      slot[7] = params[1];
      slot[8] = params[2];
      slot[9] = params[0];
      slot[10] = params[4];
      slot[11] = params[5];
      slot[12] = params[6] || 0;
    };
    for (let i = ac.length - 1; i >= 0; i -= 1) {
      if (ac[i][6] === 0) {
        fillSlot(ac[i]);
        this.state.ad += 1;
        return;
      }
    }
    if (preferRecycle) {
      for (let i = ac.length - 1; i >= 0; i -= 1) {
        if (ac[i][9] <= -2000 && ac[i][6] !== 0) {
          fillSlot(ac[i]);
          return;
        }
      }
    }
  }

  _allocDebrisSlot(origin, dir, params) {
    const ac = this.state.ac;
    const fillSlot = (slot) => {
      slot[0] = origin[0];
      slot[1] = origin[1];
      slot[2] = origin[2];
      slot[3] = dir[0];
      slot[4] = dir[1];
      slot[5] = dir[2];
      slot[6] = params[3];
      slot[7] = params[1];
      slot[8] = params[2];
      slot[9] = params[0];
      slot[10] = params[4];
      slot[11] = params[5];
      slot[12] = params[6] || 0;
    };
    for (let i = ac.length - 1; i >= 0; i -= 1) {
      if (ac[i][6] === 0) {
        fillSlot(ac[i]);
        this.state.ad += 1;
        return;
      }
    }
    for (let i = 0; i < ac.length; i += 1) {
      if (ac[i][9] <= -2000 && ac[i][6] !== 0) {
        fillSlot(ac[i]);
        return;
      }
    }
  }

  _spawnHitSprite(x, y, z, spriteType, sector) {
    if (this.state.bF >= 15) return;
    const bE = this.state.bE;
    for (let i = 0; i < bE.length; i += 1) {
      if (bE[i][4] <= 0) {
        bE[i][0] = x;
        bE[i][1] = y;
        bE[i][2] = z;
        bE[i][3] = spriteType;
        bE[i][4] = (PROJ_HIT_SPRITES[spriteType]?.length || 1) + 1;
        bE[i][5] = sector;
        this.state.bF += 1;
        return;
      }
    }
  }

  _stepFxSprites() {
    const bE = this.state.bE;
    for (let i = 0; i < bE.length; i += 1) {
      if (bE[i][4] > 0) {
        bE[i][4] -= 1;
        if (bE[i][4] <= 0) this.state.bF = Math.max(0, this.state.bF - 1);
      }
    }
  }

  _spawnBloodParticle(x, y, z, sector) {
    const d = [0, 0, 0];
    dirFromAngles(d, 180 + Math.floor(Math.random() * 91), Math.floor(Math.random() * 360));
    const r = Math.min(240, 70 + Math.floor(Math.random() * 256));
    this._allocParticleSlot([x, y, z], d, [2, sector, 4 + Math.floor(Math.random() * 2), 5, 3, r << 16, 0]);
  }

  _spawnSparkParticle(x, y, z, sector) {
    const d = [0, 0, 0];
    dirFromAngles(d, 180 + Math.floor(Math.random() * 91), Math.floor(Math.random() * 360));
    const g = Math.min(255, 100 + Math.floor(Math.random() * 256));
    this._allocParticleSlot([x, y, z], d, [2, sector, 4 + Math.floor(Math.random() * 2), 10, 2, 0xff0000 | (g << 8), 0]);
  }

  _spawnDebris(x, y, z, sector, kind) {
    const st = this.state;
    const d = [0, 0, 0];
    let propOrSprite = 58;
    let extraTex = 0;
    if (kind === 0) {
      propOrSprite = 9 + (this.gibCounter & 3); // u0.png explosion puffs 9..12
      this.gibCounter += 1;
      dirFromAngles(d, 270, Math.floor(Math.random() * 360));
    } else {
      let k = kind;
      if (k > 10) {
        extraTex = k - 10;
        k = 1;
      }
      if (k === 1) {
        propOrSprite = 44 + (this.shardCounter & 7);
        this.shardCounter += 1;
        dirFromAngles(d, 180 + Math.floor(Math.random() * 91), Math.floor(Math.random() * 360));
        if (!st.d[propOrSprite]) { this._spawnBloodParticle(x, y, z, sector); return; }
      } else if (k === 3) {
        this.gibCounter += 1;
        propOrSprite = 59 + (this.gibCounter & 1);
        dirFromAngles(d, 180 + Math.floor(Math.random() * 91), Math.floor(Math.random() * 360));
        if (!st.d[propOrSprite - 49]) { this._spawnSparkParticle(x, y, z, sector); return; }
      } else {
        propOrSprite = 58;
        if (!st.d[58]) return;
      }
    }
    const speed = propOrSprite >= 20 && propOrSprite <= 57 ? 100 : 50;
    const life = propOrSprite < 20 ? 250 : 400;
    this._allocDebrisSlot(
      [x, y, z],
      d,
      [
        -2000 - propOrSprite,
        sector,
        propOrSprite === 58 ? 0 : speed,
        life,
        Math.floor(Math.random() * 359),
        Math.floor(Math.random() * 359),
        extraTex,
      ],
    );
  }

  _firePlayerWeapon(p0) {
    const st = this.state;
    let w = st.aj;
    if (w === 0 && p0.m === -1) return;
    if (st.bt > 0 || st.aC > 0 || st.bi > 0) return;

    let shooter = p0;
    if (p0.m === -1) {
      if (w !== 0 && w !== 6) {
        if (st.l[w] <= 0) {
          if (st.k[w] > 0) {
            this._reloadWeapon(w);
          } else {
            this.cycleWeapon();
          }
          return;
        }
        st.l[w] -= 1;
      }
    } else {
      shooter = st.i[p0.m] || p0;
      w = 3; // Mech twin autocannon (f.java:5286)
    }

    this.audio?.playWavSlot(Math.min(5, Math.max(1, w)));
    st.bt = WEAPON_FIRE_COOLDOWN[w] || 4;
    st.bN = shooter.w;
    st.bO = shooter.x;
    st.fireLight = 220;
    st.v = true;
    st.al = 120;
    st.am = 126;

    // Recoil (f.java:5293-5312)
    st.bC = Math.max(-40, Math.min(40, st.bC - Math.floor(Math.random() * 16) - 16));
    const hSign = w !== 4 && (Math.random() < 0.5) ? -1 : 1;
    st.bB = Math.max(-70, Math.min(70, st.bB + hSign * (Math.floor(Math.random() * 16) + 16)));

    const shift = WEAPON_SPEED_SHIFT[w] ?? 10;
    const life = WEAPON_RELOAD_TICKS[w] ?? 8;
    const dmg = WEAPON_DAMAGE[w] ?? 20;
    const spriteTag = w === 5 ? 4 : 3;
    const projType = w === 4 ? 1 : 0; // rocket/plasma vs hitscan step ray

    const fireRay = (spread) => {
      const pitch = this._randAngleJitter(st.Z, spread);
      const yaw = this._randAngleJitter(st.aa, spread);
      const dir = [0, 0, 0];
      dirFromAngles(dir, pitch, yaw);
      this._allocParticleSlot(
        st.ab,
        dir,
        [
          projType,
          p0.B,
          (shooter.n << 8) | shift,
          life,
          (dmg << 8) | spriteTag,
          (st.Z << 16) | st.aa,
          0,
        ],
      );
    };

    fireRay(p0.z);
    if (w === 2) {
      // Shotgun fires 3 pellets (f.java:5327-5331)
      fireRay(p0.z + 3);
      fireRay(p0.z + 3);
    }
    this._increaseSpread(p0, w);
  }

  _fireUnitWeapon(unit) {
    if (!unit || unit.k || !unit.N) return;
    const st = this.state;
    const w = Math.max(1, Math.min(4, unit.O || 1));
    const shift = WEAPON_SPEED_SHIFT[w] ?? 10;
    const life = WEAPON_RELOAD_TICKS[w] ?? 8;
    const dmg = WEAPON_DAMAGE[w] ?? 20;
    const spriteTag = w === 5 ? 4 : 3;

    const dir = [0, 0, 0];
    const pitch = this._randAngleJitter(unit.C, unit.z);
    const yaw = this._randAngleJitter(unit.D, unit.z);
    dirFromAngles(dir, pitch, yaw);
    this._increaseSpread(unit, w);

    if (unit.M === 3) {
      unit.j = -1;
      unit.L = 2 + (unit.u & 1);
    }

    const ox = unit.w + dir[0];
    const oy = unit.x + dir[1];
    const oz = unit.y + 2293760 + dir[2];
    const params = [
      w === 4 ? 1 : 0,
      unit.B,
      (unit.n << 8) | shift,
      life,
      (dmg << 8) | spriteTag,
      (unit.C << 16) | unit.D,
      0,
    ];
    this._allocParticleSlot([ox, oy, oz], dir, params);
    if (w === 2) {
      dirFromAngles(dir, this._randAngleJitter(unit.C, unit.z + 3), this._randAngleJitter(unit.D, unit.z + 3));
      this._allocParticleSlot([ox, oy, oz], dir, params);
      dirFromAngles(dir, this._randAngleJitter(unit.C, unit.z + 3), this._randAngleJitter(unit.D, unit.z + 3));
      this._allocParticleSlot([ox, oy, oz], dir, params);
    }
    this._spawnUnitMuzzleFx(unit);
  }

  _spawnUnitMuzzleFx(unit) {
    const sinD = SIN_TABLE[unit.D];
    const cosD = COS_TABLE[unit.D];
    const zBase = unit.y - UNIT_RADII_FP[unit.M];
    if (unit.M < 2) {
      if (unit.O === 1) this._spawnHitSprite(unit.w + 146 * -sinD - cosD, unit.x + 146 * -cosD + sinD, zBase + 12713984, 3, unit.B);
      else if (unit.O === 2) this._spawnHitSprite(unit.w + 131 * -sinD - 26 * cosD, unit.x + 131 * -cosD + 26 * sinD, zBase + 12648448, 3, unit.B);
      else if (unit.O === 3) this._spawnHitSprite(unit.w + 120 * -sinD - 26 * cosD, unit.x + 120 * -cosD + 26 * sinD, zBase + 12779520, 3, unit.B);
      else if (unit.O === 4) this._spawnHitSprite(unit.w + 135 * -sinD - 37 * cosD, unit.x + 135 * -cosD + 37 * sinD, zBase + 13107200, 9, unit.B);
    } else if (unit.M === 2) {
      if (unit.O === 1) this._spawnHitSprite(unit.w + 135 * -sinD - 5 * cosD, unit.x + 135 * -cosD + 5 * sinD, zBase + 12779520, 3, unit.B);
      else if (unit.O === 2) this._spawnHitSprite(unit.w + 147 * -sinD - 13 * cosD, unit.x + 147 * -cosD + 13 * sinD, zBase + 12582912, 3, unit.B);
      else if (unit.O === 3) this._spawnHitSprite(unit.w + 122 * -sinD - 12 * cosD, unit.x + 122 * -cosD + 12 * sinD, zBase + 12517376, 3, unit.B);
      else if (unit.O === 4) this._spawnHitSprite(unit.w + 133 * -sinD - 26 * cosD, unit.x + 133 * -cosD + 26 * sinD, zBase + 13107200, 9, unit.B);
    } else {
      const side = unit.L === 3 ? 130 : -130;
      this._spawnHitSprite(unit.w + 100 * -sinD + side * cosD, unit.x + 100 * -cosD - side * sinD, zBase + 19595264, 9, unit.B);
    }
  }

  _fireTurretRemote(tur) {
    const st = this.state;
    if (st.bt > 0) return;
    st.bt = WEAPON_FIRE_COOLDOWN[3];
    st.fireLight = 200;
    st.v = true;
    this.audio?.playWavSlot(3);
    this._fireTurretProp(tur, st.Z, st.aa, st.X);
  }

  _fireTurretProp(turProp, pitch, yaw, sector) {
    const dir = [0, 0, 0];
    dirFromAngles(dir, this._randAngleJitter(pitch, 10), this._randAngleJitter(yaw, 10));
    this._allocParticleSlot(
      [turProp.l + dir[0], turProp.m + dir[1], turProp.n + dir[2]],
      dir,
      [
        0,
        sector,
        (127 << 8) | WEAPON_SPEED_SHIFT[1],
        WEAPON_RELOAD_TICKS[1],
        (WEAPON_DAMAGE[1] << 8) | 3,
        (pitch << 16) | yaw,
        0,
      ],
    );
  }

  _increaseSpread(unit, w) {
    const inc = WEAPON_SPREAD_INC[w] || 4;
    unit.z = Math.min(15, unit.z + (unit.m === -1 ? inc : WEAPON_SPREAD_INC[3]));
  }

  // Port of f.java:428-975 (3D portal-crossing raycasting, debris physics, barrel explosions, drops)
  _stepProjectilesAndParticles() {
    const st = this.state;
    const ac = st.ac;

    for (let idx = 49; idx >= 0; idx -= 1) {
      const part = ac[idx];
      if (part[6] === 0) continue;
      part[6] -= 1;
      if (part[6] === 0) {
        st.ad = Math.max(0, st.ad - 1);
        continue;
      }

      if (part[9] <= -2000) {
        // 3D tumbling debris physics (f.java:437-550)
        if (part[8] !== 0) {
          let vx = part[3] * part[8];
          let vy = part[4] * part[8];
          let vz = part[5] * part[8] - 1048576;
          part[10] = (part[10] + 20) % 360;
          part[11] = (part[11] + 20) % 360;
          const speed = Math.min(100, intSqrt((vx >> 16) ** 2 + (vy >> 16) ** 2 + (vz >> 16) ** 2));
          const inv = st.o[speed] || 0;
          part[3] = Math.trunc((vx * inv) / 65536);
          part[4] = Math.trunc((vy * inv) / 65536);
          part[5] = Math.trunc((vz * inv) / 65536);
          part[8] = speed;
          let nx = part[0] + part[3] * speed;
          let ny = part[1] + part[4] * speed;
          let nz = part[2] + part[5] * speed;
          const sec = st.g[part[7]];
          if (sec) {
            const planes = sec.j;
            const verts = sec.a;
            const normals = st.c;
            for (let pl = planes.length - 2; pl >= 0; pl -= 2) {
              const ni = planes[pl];
              const vi = planes[pl + 1];
              const d =
                ((nx >> 16) - verts[vi]) * normals[ni] +
                ((ny >> 16) - verts[vi + 1]) * normals[ni + 1] +
                ((nz >> 16) - verts[vi + 2]) * normals[ni + 2];
              if (d < 0) {
                const dShift = d >> 16;
                nx -= dShift * normals[ni];
                ny -= dShift * normals[ni + 1];
                nz -= dShift * normals[ni + 2];
                const vn = ((normals[ni] * part[3] + normals[ni + 1] * part[4] + normals[ni + 2] * part[5]) >> 16) << 1;
                part[3] -= (normals[ni] * vn) >> 16;
                part[4] -= (normals[ni + 1] * vn) >> 16;
                part[5] -= (normals[ni + 2] * vn) >> 16;
                if (part[9] > -2020) part[8] = 0;
                else part[8] >>= 1;
              }
            }
          }
          if (part[8] >= 3) {
            part[0] = nx; part[1] = ny; part[2] = nz;
          } else {
            updateParticleSector(part, st);
            part[8] = 0;
          }
        }
        continue;
      }

      if (part[9] > 1) {
        // Blood / spark square particle (f.java:556-592)
        if (part[9] === 2) {
          const r = Math.max(0, ((part[11] >> 16) & 0xff) - 20);
          const g = Math.max(0, ((part[11] >> 8) & 0xff) - 20);
          part[11] = (r << 16) | (g << 8);
          part[5] -= 524288;
        }
        part[5] -= 524288;
        part[0] += part[3];
        part[1] += part[4];
        part[2] += part[5];
        const sec = st.g[part[7]];
        if (sec) {
          const planes = sec.j;
          const verts = sec.a;
          const normals = st.c;
          for (let pl = planes.length - 2; pl >= 0; pl -= 2) {
            const ni = planes[pl];
            const vi = planes[pl + 1];
            const d =
              ((part[0] >> 16) - verts[vi]) * normals[ni] +
              ((part[1] >> 16) - verts[vi + 1]) * normals[ni + 1] +
              ((part[2] >> 16) - verts[vi + 2]) * normals[ni + 2];
            if (d <= 0) {
              part[0] += (-d * normals[ni]) >> 16;
              part[1] += (-d * normals[ni + 1]) >> 16;
              part[2] += (-d * normals[ni + 2]) >> 16;
            }
          }
        }
        continue;
      }

      // Projectile ray segment [part[0..2] -> part[0..2] + part[3..5]] (f.java:594-941)
      this._stepBulletRay(part);

      // Advance active projectile position
      if (part[6] > 0) {
        if (part[9] === 1) {
          // Rocket / plasma missile velocity advance
          part[0] += part[3];
          part[1] += part[4];
          part[2] += part[5];
        } else {
          part[0] += part[3];
          part[1] += part[4];
          part[2] += part[5];
        }
      }
    }

    // Drain any queued barrel/glass explosion chain reactions (f.java:1338-1370)
    this._drainExplosionChain();
  }

  _stepBulletRay(part) {
    const st = this.state;
    const speedShift = part[8] & 0xff;
    const shooterIdx = (part[8] >> 8) & 0xff;
    const stepLen = part[9] === -2 ? speedShift : (1 << speedShift);

    const dirX = part[3] >> speedShift;
    const dirY = part[4] >> speedShift;
    const dirZ = part[5] >> speedShift;

    const segA = { j: part[0], k: part[1], l: part[2] };
    const segB = { j: part[0] + part[3], k: part[1] + part[4], l: part[2] + part[5] };

    let curSec = part[7];
    let ignorePortal = -1;
    let hops = 0;

    while (hops < 24 && curSec >= 0 && curSec < st.Y) {
      hops += 1;

      // 1. Check whether segment exits curSec via a portal
      const porStart = { j: segA.j, k: segA.k, l: segA.l };
      const porEnd = { j: segB.j, k: segB.k, l: segB.l };
      const porIdx = raycastPortals(curSec, porStart, porEnd, ignorePortal, st);
      let nextSec = -1;
      let portalBlocked = false;
      if (porIdx >= 0) {
        const por = st.f[porIdx];
        nextSec = por.c === curSec ? por.d : por.c;
        if (nextSec < 0 || nextSec >= st.Y || st.Q[nextSec] === 1 || st.Q[nextSec] === 10 || st.Q[nextSec] < 0) {
          portalBlocked = true;
        }
      }

      // Clip segment end to solid walls or blocked portals BEFORE testing units/props;
      // for open portals, keep portal boundary separate so units straddling a portal edge aren't skipped!
      const stepEnd = { j: segB.j, k: segB.k, l: segB.l };
      let hitWall = false;
      let portalDist = stepLen;
      if (porIdx >= 0) {
        const pdx = (porStart.j - segA.j) >> 16;
        const pdy = (porStart.k - segA.k) >> 16;
        const pdz = (porStart.l - segA.l) >> 16;
        portalDist = Math.max(1, Math.min(stepLen, intSqrt(pdx * pdx + pdy * pdy + pdz * pdz)));
        if (portalBlocked) {
          stepEnd.j = porStart.j;
          stepEnd.k = porStart.k;
          stepEnd.l = porStart.l;
        }
      } else {
        const wallRes = raycastSectorWalls(curSec, segA, stepEnd, st);
        if (wallRes !== -1) hitWall = true;
      }

      // 2. Test props in curSec (and closed door sector if portalBlocked)
      const propHitTmp = { j: stepEnd.j, k: stepEnd.k, l: stepEnd.l };
      const propEndTmp = { j: stepEnd.j, k: stepEnd.k, l: stepEnd.l };
      let hitPropIdx = -1;
      for (let pIdx = 0; pIdx < st.N; pIdx += 1) {
        const pr = st.e[pIdx];
        if (!pr || !pr.t || pr.s === 31) continue;
        if (pr.q !== curSec && !(portalBlocked && pr.q === nextSec)) continue;
        if (!pr.k && pr.s !== 0 && pr.s !== 9 && !(pr.s > 2 && pr.s < 7) && !(pr.s > 33 && pr.s < 38)) continue;
        if (raycastPropAabb(propHitTmp, segA, propEndTmp, pr, st) !== -1) {
          hitPropIdx = pIdx;
        }
      }
      if (hitPropIdx >= 0) {
        stepEnd.j = propHitTmp.j;
        stepEnd.k = propHitTmp.k;
        stepEnd.l = propHitTmp.l;
        hitWall = false;
      }

      // 3. Test units in curSec along clipped segment (include portal-straddling edge up to +48u when open)
      const segDx = (stepEnd.j - segA.j) >> 16;
      const segDy = (stepEnd.k - segA.k) >> 16;
      const segDz = (stepEnd.l - segA.l) >> 16;
      const solidSegDist = Math.max(1, Math.min(stepLen, intSqrt(segDx * segDx + segDy * segDy + segDz * segDz)));
      const maxSegDist = (porIdx >= 0 && !portalBlocked && hitPropIdx < 0)
        ? Math.min(solidSegDist, portalDist + 48)
        : solidSegDist;

      const rayStartInt = { j: segA.j >> 16, k: segA.k >> 16, l: segA.l >> 16, a: dirX, b: dirY, c: dirZ };
      const rayEndInt = { j: stepEnd.j >> 16, k: stepEnd.k >> 16, l: stepEnd.l >> 16, a: 0, b: 0, c: 0, g: 0 };
      const unitProbe = { j: 0, k: 0, l: 0, m: maxSegDist };
      let hitUnitIdx = -1;

      for (let uIdx = 0; uIdx < st.ah; uIdx += 1) {
        const u = st.i[uIdx];
        if (!u || u.B !== curSec || u.k || uIdx === shooterIdx) continue;
        if (!u.N && u.m !== 0) continue;
        if (this.mpActive && this.mpMode === 0 && shooterIdx === 0 && u.mpSlot != null) continue;
        unitProbe.j = u.w >> 16;
        unitProbe.k = u.x >> 16;
        unitProbe.l = u.y >> 16;
        if (raycastUnitHit(unitProbe, UNIT_RADII_SQ[u.M] ?? 15625, rayStartInt, rayEndInt)) {
          hitUnitIdx = uIdx;
          unitProbe.m = Math.max(0, rayEndInt.g);
        }
      }

      // 4. Resolve hit priority: Unit (closest along [segA, stepEnd]) -> Prop -> Wall -> Portal
      if (hitUnitIdx >= 0) {
        const hx = rayEndInt.j << 16;
        const hy = rayEndInt.k << 16;
        const hz = rayEndInt.l << 16;
        const target = st.i[hitUnitIdx];
        if (target.M !== 3) {
          for (let k = 0; k < 4; k += 1) this._spawnBloodParticle(hx, hy, hz, curSec);
        } else {
          for (let k = 0; k < 4; k += 1) this._spawnSparkParticle(hx, hy, hz, curSec);
        }
        if (part[9] === 1) {
          this._spawnHitSprite(hx, hy, hz, 0, curSec);
          this._triggerExplosion({ j: hx, k: hy, l: hz }, curSec);
        } else {
          if ((part[10] & 0xff) === 4) this._spawnHitSprite(hx, hy, hz, 0, curSec);
          if (hitUnitIdx === 0) this._spawnHitSprite(hx, hy, hz, 4, curSec);
        }
        st.ad = Math.max(0, st.ad - 1);
        part[6] = 0;
        this._applyUnitHit(target, shooterIdx, part, hx, hy, hz);
        return;
      }

      if (hitPropIdx >= 0) {
        const pr = st.e[hitPropIdx];
        const hx = stepEnd.j;
        const hy = stepEnd.k;
        const hz = stepEnd.l;
        if (pr.s === 0 && !this.cutsceneActive) {
          this._spawnHitSprite(hx, hy, hz, 0, pr.q);
          pr.t = false;
          this._triggerExplosion({ j: hx, k: hy, l: hz }, pr.q);
          this._queueExplosionChain(hitPropIdx);
        } else if (pr.s !== 9) {
          for (let k = 0; k < 4; k += 1) this._spawnSparkParticle(hx, hy, hz, pr.q);
          this._spawnHitSprite(hx, hy, hz, (part[10] & 0xff) === 4 ? 0 : 1, pr.q);
          if (part[9] === 1) {
            this._spawnHitSprite(hx, hy, hz, 0, pr.q);
            this._triggerExplosion({ j: hx, k: hy, l: hz }, pr.q);
          }
        } else {
          // Breakable glass/grate (s === 9)
          this._queueExplosionChain(hitPropIdx);
          pr.t = false;
          this._spawnDebris(hx, hy, hz, pr.q, 3);
          this._spawnDebris(hx + 3276800, hy + 1310720, hz, pr.q, 3);
          this._spawnDebris(hx - 3276800, hy + 2621440, hz, pr.q, 3);
          this._spawnDebris(hx - 1966080, hy + 5242880, hz, pr.q, 3);
        }
        st.ad = Math.max(0, st.ad - 1);
        part[6] = 0;
        return;
      }

      if (portalBlocked || hitWall) {
        const hx = stepEnd.j;
        const hy = stepEnd.k;
        const hz = stepEnd.l;
        for (let k = 0; k < 4; k += 1) this._spawnSparkParticle(hx, hy, hz, curSec);
        this._spawnHitSprite(hx, hy, hz, (part[10] & 0xff) === 4 ? 0 : 1, curSec);
        if (part[9] === 1) {
          this._spawnHitSprite(hx, hy, hz, 0, curSec);
          this._triggerExplosion({ j: hx, k: hy, l: hz }, curSec);
        }
        st.ad = Math.max(0, st.ad - 1);
        part[6] = 0;
        return;
      }

      if (porIdx >= 0 && nextSec >= 0) {
        // Cross open portal into nextSec and continue!
        segA.j = porStart.j;
        segA.k = porStart.k;
        segA.l = porStart.l;
        curSec = nextSec;
        ignorePortal = porIdx;
        part[7] = curSec;
        continue;
      }

      // No hit this tick; projectile keeps flying in curSec
      part[7] = curSec;
      return;
    }
  }

  _applyUnitHit(target, shooterIdx, part, hx, hy, hz) {
    if (target.k || this.cutsceneActive) return;
    const st = this.state;
    let dmg = (part[10] >> 8) & 0xff;
    if (this.difficulty === 2 && target.M !== 0) dmg += 5;
    else if (target.M !== 0) dmg += 1 + Math.floor(Math.random() * 16);

    const shooter = shooterIdx !== 127 ? st.i[shooterIdx] : null;
    if (shooter) {
      if (!shooter.k) shooter.u -= 1;
      if ((target.n === 0 && shooter.M === 1 && shooter.K < 3) || (shooter.K === target.K)) {
        // Friendly fire: clone allies never kill player or teammates
        shooter.u += 1;
        dmg >>= 2;
        if (target.n === 0 && shooter.K < 3) return;
      }
      if (target.M === shooter.M && target.K === shooter.K) {
        shooter.u += 1;
      }
    }

    if (target.M === 0) {
      if (this.godMode) return;
      dmg = this.difficulty === 0 ? (dmg >> 2) : (dmg >> 1);
      if (hz - target.y > 6225920) dmg <<= 1; // headshot on player
      target.s -= dmg;
      st.aY = 4;
      this.audio?.playSfx('pain');
      if (target.s <= 0) {
        target.k = true;
        target.L = 7;
        target.j = 0;
        st.z = -1;
      }
      return;
    }

    if (target.M === 1 || target.M === 2) {
      const headshot = hz - target.y > 6225920;
      if (headshot) {
        if (shooterIdx === 0) this.score += 300 * (this.difficulty + 1) >> 2;
        target.s = -1;
        this._spawnHitSprite(hx, hy, hz, target.B, 0);
        this._spawnHitSprite(hx, hy, hz, target.B, 0);
      } else {
        target.s -= dmg;
      }
      if (shooterIdx === 0 && target.K > 2) {
        this.score += Math.max(10, (dmg * (this.difficulty + 1)) >> 2);
      }
      this._spawnHitSprite(hx, hy, hz, 0, target.B);

      if (target.s <= 0) {
        this._killTargetUnit(target, hx, hy, shooterIdx, (part[10] & 0xff) === 20);
      } else if (shooterIdx !== 127 && shooter && target.K !== shooter.K) {
        if (target.l === -1 || Math.abs(shooter.w - target.w) + Math.abs(shooter.x - target.x) <= Math.abs((st.i[target.l]?.w ?? 0) - target.w) + Math.abs((st.i[target.l]?.x ?? 0) - target.x)) {
          target.a = 2;
          target.l = shooterIdx;
          target.d = 30;
        }
      }
      return;
    }

    if (target.M === 3) {
      // Combat Mech armor
      dmg = target.m !== -1 && st.i[target.m]?.n !== 0 ? (dmg << 3) : (dmg >> 1);
      target.s -= dmg;
      if (target.s <= 0) {
        target.k = true;
        target.N = true;
        if (target.m !== -1 && st.i[target.m]) {
          const pilot = st.i[target.m];
          pilot.m = -1;
          pilot.N = true;
          pilot.k = true;
          pilot.s = 0;
          pilot.L = 7;
          pilot.j = 0;
        }
        this._spawnHitSprite(target.w, target.x, target.y, 0, target.B);
        target.m = -1;
        const wrecked = st.h[4];
        if (wrecked) {
          target.f = new Int16Array(wrecked.b);
          target.e = wrecked.a.map((f) => (f ? new Int16Array(f) : null));
          target.v = wrecked.c;
        }
        target.M = 4;
        target.L = 1;
        target.j = -1;
        target.h = 0;
        this.kills += 1;
        this.score += 300;
      }
    }
  }

  _killTargetUnit(target, hx, hy, killerIdx, noDrop = false) {
    target.k = true;
    target.L = target.M === 2 ? 6 : (((((hx - target.w) >> 16) * target.E[0] + ((hy - target.x) >> 16) * target.E[1]) < 0) ? 8 : 7);
    target.j = 0;
    this.kills += 1;
    this.score += 150;
    if (!noDrop) this._dropUnitLoot(target, true);
    this._dropUnitWeaponProp(target);

    if (target.mpSlot != null && this.mpPlayers[target.mpSlot]) {
      this.mpPlayers[target.mpSlot].deaths += 1;
      if (this.mpPlayers[this.mpSlot]) {
        this.mpPlayers[this.mpSlot].kills += 1;
        if (this.mpMode === 1 && this.mpPlayers[this.mpSlot].kills >= this.mpTargetLimit) {
          this.mpMatchOver = true;
          this.mpWinnerSlot = this.mpSlot;
        }
      }
    }
    void killerIdx;
  }

  _dropUnitWeaponProp(unit) {
    const props = this.state.e;
    for (let i = 0; i < this.state.N; i += 1) {
      const pr = props[i];
      if (pr && !pr.t && pr.s - 51 === unit.O) {
        pr.t = true;
        pr.l = unit.w;
        pr.m = unit.x;
        pr.n = unit.y - 6553600;
        pr.q = unit.B;
        return;
      }
    }
  }

  _dropUnitLoot(unit, withGibs = false) {
    if (!withGibs || unit.M > 2 || unit.s >= -30) return;
    unit.N = false;
    for (let k = 0; k < 8; k += 1) this._spawnDebris(unit.w, unit.x, unit.y, unit.B, 10 + unit.K);
    for (let k = 0; k < 7; k += 1) this._spawnDebris(unit.w, unit.x, unit.y, unit.B, 0);
    this._spawnHitSprite(unit.w, unit.x, unit.y - 4194304, 10, unit.B);
    this._spawnHitSprite(unit.w, unit.x, unit.y, 10, unit.B);
    this._spawnDebris(unit.w, unit.x, unit.y - 8388608, unit.B, 2);
  }

  _queueExplosionChain(propIdx) {
    for (let k = 2; k >= 0; k -= 1) this.explosionChain[k + 1] = this.explosionChain[k];
    this.explosionChain[0] = propIdx;
  }

  _drainExplosionChain() {
    for (let k = 0; k < 4; k += 1) {
      const idx = this.explosionChain[k];
      if (idx < 0) continue;
      const pr = this.state.e[idx];
      if (pr && pr.t) {
        if (pr.s === 9) {
          pr.t = false;
          const z = pr.n + (pr.g >> 1);
          this._spawnDebris(pr.l, pr.m, z, pr.q, 3);
          this._spawnDebris(pr.l + 3276800, pr.m + 1310720, z, pr.q, 3);
          this._spawnDebris(pr.l - 3276800, pr.m + 2621440, z, pr.q, 3);
          this._spawnDebris(pr.l - 1966080, pr.m + 5242880, z, pr.q, 3);
        } else if (pr.s === 0) {
          this._spawnDebris(pr.l, pr.m, pr.n, pr.q, 0);
          pr.t = false;
          this._triggerExplosion({ j: pr.l, k: pr.m, l: pr.n + (pr.g >> 1) }, pr.q);
        }
      }
      this.explosionChain[k] = -1;
    }
  }

  // Port of f.java:381-407 (explosion splash + chain reaction)
  _triggerExplosion(pos, sector) {
    const st = this.state;
    this.audio?.playSfx('explosion');
    st.fireLight = 255;
    st.bN = pos.j;
    st.bO = pos.k;
    for (let k = 0; k < 4; k += 1) this._spawnDebris(pos.j, pos.k, pos.l, sector, 0);
    this._spawnDebris(pos.j, pos.k, pos.l, sector, 2);

    // Chain-react nearby explosive barrels
    for (let pIdx = 0; pIdx < st.N; pIdx += 1) {
      const pr = st.e[pIdx];
      if (!pr || !pr.t || pr.s !== 0) continue;
      const dx = (pr.l - pos.j) >> 16;
      const dy = (pr.m - pos.k) >> 16;
      const dz = (pr.n - pos.l) >> 16;
      if (dx * dx + dy * dy + dz * dz < 220000) {
        this._queueExplosionChain(pIdx);
      }
    }

    const startIdx = this.godMode ? 1 : 0;
    for (let uIdx = startIdx; uIdx < st.ah; uIdx += 1) {
      const u = st.i[uIdx];
      if (!u || !u.N || u.k || u.M > 2) continue;
      const dx = (u.w - pos.j) >> 16;
      const dy = (u.x - pos.k) >> 16;
      const dz = (u.y - pos.l) >> 16;
      const d2 = dx * dx + dy * dy + dz * dz;
      if (d2 < 250000 && this._hasPointLineOfSight({ j: u.w, k: u.x, l: u.y }, pos, u.B, sector)) {
        u.s -= (250000 - d2) >> 10;
        if (u.s < 0) {
          this._killTargetUnit(u, pos.j, pos.k, 0, false);
        }
      }
    }
  }

  _stepCorpseTimer(u) {
    if (u.k && u.s > -600) {
      u.s -= 1;
      if (u.s <= -600) u.N = false;
    }
  }

  // ==================== AI & TURRETS (q.java) ====================

  _hasPointLineOfSight(posA, posB, secA, secB) {
    if (secA === secB) return true;
    const st = this.state;
    const pA = { j: posA.j, k: posA.k, l: posA.l };
    const pB = { j: posB.j, k: posB.k, l: posB.l };
    let cur = secA;
    let ignore = -1;
    for (let hop = 0; hop < 24; hop += 1) {
      const por = raycastPortals(cur, pA, pB, ignore, st);
      if (por === -1) return false;
      cur = st.f[por].c === cur ? st.f[por].d : st.f[por].c;
      if (cur === secB) return true;
      if (cur < 0 || cur >= st.Y || st.Q[cur] === 1 || st.Q[cur] === 10 || st.Q[cur] < 0) return false;
      ignore = por;
    }
    return false;
  }

  _hasLineOfSight(unitA, unitB) {
    if (!unitA || !unitB) return false;
    const st = this.state;
    const posB = unitB.n === 0
      ? { j: st.ab[0], k: st.ab[1], l: st.ab[2] }
      : { j: unitB.w, k: unitB.x, l: unitB.y };
    return this._hasPointLineOfSight({ j: unitA.w, k: unitA.x, l: unitA.y }, posB, unitA.B, unitB.B);
  }

  _isBehindUnit(observer, target) {
    const dx = (observer.n === 0 ? this.state.ab[0] : observer.w) - target.w >> 16;
    const dy = (observer.n === 0 ? this.state.ab[1] : observer.x) - target.x >> 16;
    return dx * observer.E[0] + dy * observer.E[1] > 0;
  }

  _steerTowards(unit, tx, ty, maxDist, minDist) {
    let dx = (unit.w - tx) >> 16;
    let dy = (unit.x - ty) >> 16;
    const dist = Math.max(1, intSqrt(dx * dx + dy * dy));
    dx = Math.trunc((-dx << 16) / dist);
    dy = Math.trunc((-dy << 16) / dist);
    unit.E[0] = dx;
    unit.E[1] = dy;
    if (dist > maxDist) {
      unit.b[0] = dx;
      unit.b[1] = dy;
      return true;
    }
    if (dist < minDist) {
      unit.b[0] = -dx;
      unit.b[1] = -dy;
      return true;
    }
    return false;
  }

  _turnYawTowards(unit, tx, ty, stepDeg) {
    const dx = (unit.w - tx) >> 16;
    const dy = (unit.x - ty) >> 16;
    if (dx === 0 && dy === 0) return true;
    let aimed = false;
    unit.E[0] = -SIN_TABLE[unit.D];
    unit.E[1] = -COS_TABLE[unit.D];
    const cross = (dy * unit.E[0] - dx * unit.E[1]) >> 16;
    const facingTarget = () => -(dx * unit.E[0] + dy * unit.E[1]) >= 0;
    if (cross < 0) {
      unit.D = wrapDeg(unit.D - stepDeg);
      unit.E[0] = -SIN_TABLE[unit.D];
      unit.E[1] = -COS_TABLE[unit.D];
      for (let k = 0; k <= stepDeg; k += 1) {
        if (!facingTarget() || ((dy * unit.E[0] - dx * unit.E[1]) >> 16) < 0) break;
        aimed = true;
        unit.D = wrapDeg(unit.D + 1);
        unit.E[0] = -SIN_TABLE[unit.D];
        unit.E[1] = -COS_TABLE[unit.D];
      }
    } else {
      unit.D = wrapDeg(unit.D + stepDeg);
      unit.E[0] = -SIN_TABLE[unit.D];
      unit.E[1] = -COS_TABLE[unit.D];
      for (let k = 0; k <= stepDeg; k += 1) {
        if (!facingTarget() || ((dy * unit.E[0] - dx * unit.E[1]) >> 16) >= 0) break;
        aimed = true;
        unit.D = wrapDeg(unit.D - 1);
        unit.E[0] = -SIN_TABLE[unit.D];
        unit.E[1] = -COS_TABLE[unit.D];
      }
    }
    return aimed;
  }

  _turnPitchTowards(unit, tx, ty, tz, stepDeg) {
    const dz = (unit.y - tz) >> 16;
    const fwd = ((unit.w - tx) >> 16) * SIN_TABLE[unit.D] + COS_TABLE[unit.D] * ((unit.x - ty) >> 16) >> 16;
    let aimed = false;
    const test = (pitch) => ((-SIN_TABLE[pitch] * dz - fwd * COS_TABLE[pitch]) >> 16) > 0;
    if (test(unit.C)) {
      unit.C = wrapDeg(unit.C + stepDeg);
      for (let k = 0; k <= stepDeg; k += 1) {
        if (test(unit.C)) break;
        aimed = true;
        unit.C = wrapDeg(unit.C - 1);
      }
    } else {
      unit.C = wrapDeg(unit.C - stepDeg);
      for (let k = 0; k <= stepDeg; k += 1) {
        if (!test(unit.C)) break;
        aimed = true;
        unit.C = wrapDeg(unit.C + 1);
      }
    }
    return aimed;
  }

  _findAiTarget(unit) {
    const units = this.state.i;
    if (unit.K > 2) {
      // Enemy targets friendly units (K < 3, including player i[0])
      for (let idx = 0; idx < this.state.ah; idx += 1) {
        const cand = units[idx];
        if (!cand || cand.k) continue;
        const isFriendly = cand.K < 3 || (this.mpActive && this.mpMode === 0 && cand.mpSlot != null);
        if (isFriendly && this._hasLineOfSight(unit, cand)) {
          unit.l = idx;
          return;
        }
      }
    } else {
      // Friendly Clone ally (K < 3) NEVER targets player (0); fights enemies (K > 2)
      for (let idx = 1; idx < this.state.ah; idx += 1) {
        const cand = units[idx];
        if (!cand || cand.k) continue;
        if (this.mpActive && this.mpMode === 0 && cand.mpSlot != null) continue;
        if (cand.K > 2 && this._hasLineOfSight(unit, cand)) {
          unit.l = idx;
          return;
        }
      }
    }
  }

  _pickPatrolWaypoint(unit) {
    const st = this.state;
    const sec = st.g[unit.B];
    if (!sec || sec.n === 0) return;
    const pick = Math.floor(Math.random() * sec.n);
    const portals = st.f;
    const por0 = portals[sec.m[pick]];
    if (por0) {
      const nextId = por0.c === unit.B ? por0.d : por0.c;
      if (nextId !== unit.o && nextId >= 0 && nextId < st.Y && st.Q[nextId] !== 10) {
        const nextSec = st.g[nextId];
        unit.o = unit.B;
        unit.p = (nextSec.d + nextSec.g) >> 1;
        unit.q = (nextSec.e + nextSec.h) >> 1;
        unit.r = (nextSec.f + nextSec.i) >> 1;
        return;
      }
    }
    let fallbackId = -1;
    for (let i = 0; i < sec.n; i += 1) {
      const por = portals[sec.m[i]];
      if (!por) continue;
      const nextId = por.c === unit.B ? por.d : por.c;
      if (nextId >= 0 && nextId < st.Y) {
        if (fallbackId === -1 || st.Q[nextId] !== 10) fallbackId = nextId;
        if (nextId !== unit.o && st.Q[nextId] !== 10) {
          const nextSec = st.g[nextId];
          unit.o = unit.B;
          unit.p = (nextSec.d + nextSec.g) >> 1;
          unit.q = (nextSec.e + nextSec.h) >> 1;
          unit.r = (nextSec.f + nextSec.i) >> 1;
          return;
        }
      }
    }
    if (fallbackId >= 0) {
      const nextSec = st.g[fallbackId];
      unit.o = unit.B;
      unit.p = (nextSec.d + nextSec.g) >> 1;
      unit.q = (nextSec.e + nextSec.h) >> 1;
      unit.r = (nextSec.f + nextSec.i) >> 1;
    }
  }

  _stepAiUnit(unit) {
    if (!unit || unit.k || !unit.N) return;
    const st = this.state;

    // lvl 6/7 enemy guards try to board empty Mechs (q.java:16-31)
    if (unit.M === 1 && unit.K >= 3 && (this.currentLevel === 6 || this.currentLevel === 7) && unit.m === -1) {
      for (let k = 1; k < st.ah; k += 1) {
        const m = st.i[k];
        if (m && m.M === 3 && m.m === -1 && !m.k) {
          const dist = Math.abs((m.w - unit.w) >> 16) + Math.abs((m.x - unit.x) >> 16) + Math.abs((m.y - unit.y) >> 16);
          if (dist < 400) {
            unit.m = k;
            m.m = unit.n;
            unit.N = false;
            return;
          }
        }
      }
    }

    if (unit.M === 1 && unit.m !== -1) return;
    if (unit.M === 3 && unit.m <= 0) return; // unpiloted or player-piloted Mech
    if (unit.M === 4) return; // wrecked Mech

    if (unit.l < 0 || !st.i[unit.l] || st.i[unit.l].k) {
      unit.l = -1;
      this._findAiTarget(unit);
    }

    let target = unit.l >= 0 ? st.i[unit.l] : null;
    let hasLos = false;
    if (target) {
      hasLos = this._hasLineOfSight(unit, target);
      if (unit.a < 2 && this._isBehindUnit(unit, target)) hasLos = false;
    }

    // Friendly Clone allies hold position if squadHold is active and no enemy in sight
    if (unit.K < 3 && this.squadHold && !hasLos && unit.a < 2) {
      unit.P = false;
      unit.b[0] = 0; unit.b[1] = 0; unit.b[2] = 0;
      if (unit.A > 0) unit.A -= 1;
      return;
    }

    unit.P = unit.a !== 0;
    const fireCd = WEAPON_FIRE_COOLDOWN[unit.O] || 4; // q.java:407 exact f.r[unit.O]

    switch (unit.a) {
      case 0:
      case 1:
        if (hasLos) {
          unit.a = 2;
          unit.d = 35;
        } else {
          if (unit.K < 3 && !this.squadHold) {
            // Friendly clones follow player when idle & not holding
            const p0 = st.i[0];
            if (p0 && this._hasLineOfSight(unit, p0)) {
              unit.p = p0.w; unit.q = p0.x; unit.r = p0.y;
            } else if (unit.p === 0 && unit.q === 0) {
              this._pickPatrolWaypoint(unit);
            }
          } else if (unit.p === 0 && unit.q === 0) {
            this._pickPatrolWaypoint(unit);
          }
          if (this._steerTowards(unit, unit.p, unit.q, 320, 200)) {
            this._turnYawTowards(unit, unit.p, unit.q, 10);
            unit.b[0] = unit.E[0];
            unit.b[1] = unit.E[1];
          }
        }
        break;
      case 2:
        if (hasLos && target) {
          unit.p = target.w;
          unit.q = target.x;
          unit.r = target.y;
          if (this._turnYawTowards(unit, target.w, target.x, 10) && this._turnPitchTowards(unit, target.w, target.x, target.y, 10) && unit.A === 0) {
            this._fireUnitWeapon(unit);
            unit.A = fireCd;
            unit.u += 1;
          }
        }
        break;
      case 3:
        if (!hasLos) {
          if (this._steerTowards(unit, unit.p, unit.q, 200, 30)) {
            this._turnYawTowards(unit, unit.p, unit.q, 10);
            unit.b[0] = unit.E[0];
            unit.b[1] = unit.E[1];
          }
        } else if (target && this._steerTowards(unit, unit.p, unit.q, 200, 30)) {
          if (this._turnYawTowards(unit, target.w, target.x, 10) && this._turnPitchTowards(unit, target.w, target.x, target.y, 10) && unit.A === 0) {
            this._fireUnitWeapon(unit);
            unit.A = fireCd;
            unit.u += 1;
          }
          unit.b[0] = unit.E[0];
          unit.b[1] = unit.E[1];
        }
        break;
      case 4:
        if (hasLos && this._steerTowards(unit, unit.p, unit.q, 200, 30)) {
          this._turnYawTowards(unit, unit.p, unit.q, 10);
          unit.b[0] = unit.E[1];
          unit.b[1] = -unit.E[0];
        }
        break;
      case 5:
        if (hasLos && this._steerTowards(unit, unit.p, unit.q, 200, 30)) {
          this._turnYawTowards(unit, unit.p, unit.q, 10);
          unit.b[0] = -unit.E[1];
          unit.b[1] = unit.E[0];
        }
        break;
      case 6:
        if (target && this._steerTowards(unit, target.w, target.x, 200, 30)) {
          if (hasLos && this._turnYawTowards(unit, target.w, target.x, 10) && this._turnPitchTowards(unit, target.w, target.x, target.y, 10) && unit.A === 0) {
            this._fireUnitWeapon(unit);
            unit.A = fireCd;
            unit.u += 1;
          }
          unit.b[0] = -unit.E[0];
          unit.b[1] = -unit.E[1];
        }
        break;
      case 7:
        this._turnYawTowards(unit, unit.p, unit.q, 10);
        unit.b[0] = unit.E[0];
        unit.b[1] = unit.E[1];
        break;
    }

    if (unit.d <= 0) {
      switch (unit.a) {
        case 0:
          unit.d = 50;
          if (!this._steerTowards(unit, unit.p, unit.q, 320, 200)) this._pickPatrolWaypoint(unit);
          break;
        case 1:
          unit.d = 30;
          if (!this._steerTowards(unit, unit.p, unit.q, 320, 200)) this._pickPatrolWaypoint(unit);
          break;
        case 2:
          if (unit.s < 40) {
            if (Math.random() < 0.5) {
              unit.a = 6;
              unit.d = 20;
            } else {
              let coverSec = unit.B;
              if (target) {
                const sec = st.g[unit.B];
                const savedW = unit.w, savedX = unit.x, savedY = unit.y;
                for (let i = 0; i < (sec?.n || 0); i += 1) {
                  const por = st.f[sec.m[i]];
                  const candId = por.c !== unit.B ? por.c : por.d;
                  const cSec = st.g[candId];
                  if (!cSec) continue;
                  unit.w = (cSec.d + cSec.g) >> 1;
                  unit.x = (cSec.e + cSec.h) >> 1;
                  unit.y = (cSec.f + cSec.i) >> 1;
                  if (!this._hasLineOfSight(unit, target)) { coverSec = candId; break; }
                }
                unit.w = savedW; unit.x = savedX; unit.y = savedY;
              }
              if (coverSec !== unit.B) {
                unit.o = unit.B;
                unit.p = (st.g[coverSec].d + st.g[coverSec].g) >> 1;
                unit.q = (st.g[coverSec].e + st.g[coverSec].h) >> 1;
                unit.r = (st.g[coverSec].f + st.g[coverSec].i) >> 1;
                unit.a = 7;
                unit.d = 30;
              }
            }
          } else if (hasLos && target) {
            unit.d = 30;
            if (unit.u > 4) {
              if (Math.abs(target.w - unit.w) + Math.abs(target.x - unit.x) > 98304000) unit.d = 50;
              unit.a = 3;
            }
            if (unit.u > 2) {
              unit.d = 8;
              unit.a = 4 + (Math.random() < 0.5 ? 0 : 1);
            }
          } else {
            unit.d = 35;
            if (Math.random() < 0.5 || unit.u > 12) unit.a = 3;
          }
          unit.u = 0;
          break;
        case 3:
          unit.a = hasLos ? 2 : (!this._steerTowards(unit, unit.p, unit.q, 200, 30) ? 1 : 0);
          break;
        case 4:
        case 5:
          unit.a = hasLos ? 2 : 0;
          break;
        case 6:
          unit.a = 2;
          unit.d = 10;
          break;
        case 7: {
          const prevSec = st.g[unit.o];
          if (prevSec) {
            unit.p = (prevSec.d + prevSec.g) >> 1;
            unit.q = (prevSec.e + prevSec.h) >> 1;
            unit.r = (prevSec.f + prevSec.i) >> 1;
          }
          unit.a = 3;
          unit.d = 30;
          break;
        }
      }
    }

    unit.E[0] = -SIN_TABLE[unit.D];
    unit.E[1] = -COS_TABLE[unit.D];
    if (unit.d > 0) unit.d -= 1;
    if (unit.A > 0) unit.A -= 1;
  }

  _issueSquadOrder(cmd) {
    // f.java:1296-1336 (1=Follow Me, 2=Hold Position, 0=Advance)
    this.squadHold = cmd === 2;
    const p0 = this.state.i[0];
    if (!p0) return;
    for (let idx = 1; idx < this.state.ah; idx += 1) {
      const u = this.state.i[idx];
      if (!u || u.M !== 1 || u.K >= 3) continue;
      if (this._hasLineOfSight(p0, u)) {
        u.l = -1;
        if (cmd === 1) {
          u.a = 1;
          u.p = p0.w;
          u.q = p0.x;
          u.d = 50;
        } else if (cmd === 2) {
          u.a = 0;
          u.d = 0;
          u.b[0] = 0; u.b[1] = 0;
        }
      }
    }
    this.audio?.playSfx('menu_ok');
  }

  // Port of q.java:99-231 (automated ceiling turrets state.V[] / W[])
  _stepTurrets() {
    const st = this.state;
    const V = st.V;
    const W = st.W;
    if (!V || V.length === 0) return;
    const p0 = st.i[0];
    if (!p0) return;

    for (let t = 0; t < V.length; t += 5) {
      if (V[t + 4] === 0) continue;
      const turProp = st.e[V[t]];
      const sec = st.g[V[t + 1]];
      if (!turProp || !sec || sec.m.length === 0) continue;
      const por = st.f[sec.m[0]];
      const adjSec = por.c === V[t + 1] ? por.d : por.c;
      const turPos = { j: turProp.l, k: turProp.m, l: turProp.n - 6553600 };
      const seesPlayer = !p0.k && this._hasPointLineOfSight(turPos, { j: p0.w, k: p0.x, l: p0.y }, adjSec, p0.B);

      switch (V[t + 3]) {
        case 0:
          if (seesPlayer || st.z === V[t]) V[t + 3] = 1;
          if (V[t + 2] > 0) V[t + 2] -= 1;
          break;
        case 1:
          if (V[t + 2] < 32) V[t + 2] += 1;
          if (V[t + 2] === 32) V[t + 3] = 127;
          break;
        default:
          if (seesPlayer && st.z !== V[t]) {
            V[t + 3] = 127;
            const savedW = p0.w, savedX = p0.x, savedY = p0.y;
            const savedC = p0.C, savedD = p0.D;
            const savedE0 = p0.E[0], savedE1 = p0.E[1];
            p0.w = turProp.l;
            p0.x = turProp.m;
            p0.y = turProp.n - 6553600;
            p0.D = wrapDeg(359 - turProp.p);
            p0.C = W[t >> 4] || 270;
            if (this._turnYawTowards(p0, savedW, savedX, 10) && this._turnPitchTowards(p0, savedW, savedX, savedY, 10)) {
              this._fireTurretProp(turProp, p0.C, p0.D, adjSec);
              if (this.turretTickParity === 0) {
                this._spawnHitSprite(
                  turProp.l + -SIN_TABLE[p0.D] * 155,
                  turProp.m + -COS_TABLE[p0.D] * 155,
                  turProp.n - 1310720,
                  3,
                  adjSec,
                );
              }
            }
            turProp.p = wrapDeg(359 - p0.D);
            W[t >> 4] = p0.C;
            p0.E[0] = savedE0; p0.E[1] = savedE1;
            p0.C = savedC; p0.D = savedD;
            p0.w = savedW; p0.x = savedX; p0.y = savedY;
          }
          V[t + 3] -= 1;
          if (V[t + 3] === 1) V[t + 3] = 0;
          break;
      }

      // Animate hatch doors (s=32, 33) and turret Z position
      const cy = (sec.e + sec.h) >> 1;
      let hatchA = null;
      let hatchB = null;
      for (let k = sec.o; k < sec.c; k += 1) {
        if (st.e[k]?.s === 32) hatchA = st.e[k];
        if (st.e[k]?.s === 33) hatchB = st.e[k];
      }
      if (V[t + 2] < 17) {
        const off = ((V[t + 2] * 150) >> 4) << 16;
        if (hatchA) hatchA.m = cy + off;
        if (hatchB) hatchB.m = cy - off;
      } else {
        turProp.n = sec.i + 2883584 - ((((V[t + 2] - 16) * 100) >> 4) << 16);
        turProp.q = turProp.n < sec.i ? adjSec : V[t + 1];
      }
    }
    this.turretTickParity = 1 - this.turretTickParity;
  }

  // ==================== LEVEL TRIGGERS, DOORS, ELEVATORS, PICKUPS (f.java) ====================

  // Port of f.java:4537-4738 s()
  _scanSwitchesAndInteractables(p0) {
    const st = this.state;
    st.n = 0;
    st.nearInteractable = null;

    if (!this.mpActive || this.mpRole === 'host') {
      const Q = st.Q;
      const I = st.I;
      switch (this.currentLevel) {
        case 2:
          if (Q[9] === 10) {
            if (p0.B === 8 && p0.w < 304742400) p0.w = 304742400;
            if (Math.abs(p0.w - 284819456) + Math.abs(p0.x - 110755840) < 19660800) st.n = 9;
          }
          if (Q[32] === 10) {
            if (p0.B === 31 && p0.w < -285081600) p0.w = -285081600;
            if (Math.abs(p0.w + 281280512) + Math.abs(p0.x - 235274240) < 19660800) st.n = 32;
          }
          break;
        case 3:
          if (I.length > 2 && I[2] === 0) {
            if (Math.abs(p0.w + 274595840) + Math.abs(p0.x - 117964800) < 19660800) st.n = 1;
          } else if (Q[39] === 10) {
            if (p0.w > 6553600) p0.w = 6553600;
            if (Math.abs(p0.w + 274595840) + Math.abs(p0.x + 9961472) < 19660800) st.n = 39;
          }
          break;
        case 4:
          if (Q[15] === 10) {
            if (p0.B === 13 && p0.x > -134348800) p0.x = -134348800;
            if (Math.abs(p0.w - 88473600) + Math.abs(p0.x - 38666240) < 19660800) st.n = 15;
          }
          if (Q[30] === 10) {
            if (p0.B === 29 && p0.x < 108134400) p0.x = 108134400;
            if (Math.abs(p0.w) + Math.abs(p0.x - 108134400) < 19660800) st.n = 30;
          } else if (I.length > 2 && I[2] === 0 && Math.abs(p0.w - 4390912) + Math.abs(p0.x - 655360) < 19660800) {
            st.n = -1;
          }
          break;
        case 5:
          if (Q[18] === 10) {
            if ((p0.B === 13 || p0.B === 23) && p0.w > 68812800) p0.w = 68812800;
            if (Math.abs(p0.w + 16384000) + Math.abs(p0.x - 59441152) + Math.abs(p0.y - 46923776) < 19660800) st.n = 18;
          }
          break;
        case 6:
          if (I.length > 2 && I[2] === 0 && Math.abs(p0.w - 78643200) + Math.abs(p0.x - 274595840) + Math.abs(p0.y - 65536000) < 19660800) {
            st.n = -1;
          }
          break;
        case 8:
          if (I.length > 2 && I[2] === 0 && Math.abs(p0.w - 39321600) + Math.abs(p0.x + 472514560) < 19660800) {
            st.n = -1;
          }
          break;
        case 9:
          if (I.length > 2 && I[2] === 0 && Math.abs(p0.w - 77987840) + Math.abs(p0.x + 373555200) < 19660800) st.n = -1;
          if (Q[44] === 10) {
            if (p0.B === 45 && p0.x < -522649600) p0.x = -522649600;
            if (Math.abs(p0.w + 9240576) + Math.abs(p0.x + 530186240) < 19660800) st.n = 44;
          }
          if (this.fanSpeed !== 0 && Math.abs(p0.w + 29818880) + Math.abs(p0.x + 294256640) < 19660800) {
            st.n = 100;
          }
          break;
        case 10:
          if (I.length > 2 && I[2] === 0 && Math.abs(p0.w) + Math.abs(p0.x - 77660160) < 19660800) st.n = -1;
          if (I.length > 5 && I[5] === 0 && Math.abs(p0.w - 176291840) + Math.abs(p0.x + 265420800) < 19660800) st.n = -2;
          if (I.length > 8 && I[8] === 0 && Math.abs(p0.w + 176291840) + Math.abs(p0.x + 265420800) < 19660800) st.n = -3;
          if (Q[42] === 10) {
            if (p0.B === 41 && p0.w < -104857600) p0.w = -104857600;
            if (Math.abs(p0.w + 28835840) + Math.abs(p0.x - 933888000) < 19660800) st.n = 42;
          }
          if (Q[45] === 10) {
            if (p0.B === 41 && p0.x > 792985600) p0.x = 792985600;
            if (Math.abs(p0.w - 206438400) + Math.abs(p0.x - 737280000) < 19660800) st.n = 45;
          }
          break;
        case 11:
          for (let k = 0; k < 11 && 2 + k * 3 < I.length; k += 1) {
            if ((I[2 + k * 3] === 0 || I[2 + k * 3] === -1) &&
                Math.abs(p0.w - (LVL11_ELEV_SWITCHES[k * 3] << 16)) +
                Math.abs(p0.x - (LVL11_ELEV_SWITCHES[k * 3 + 1] << 16)) +
                Math.abs(p0.y - (LVL11_ELEV_SWITCHES[k * 3 + 2] << 16)) < 19660800) {
              st.n = -(k + 1);
            }
          }
          if (st.n === 0) {
            for (let k = 5; k < 10 && 2 + k * 3 < I.length; k += 1) {
              if ((I[2 + k * 3] === 0 || I[2 + k * 3] === 1) &&
                  Math.abs(p0.w - (LVL11_ELEV_SWITCHES[k * 3 + 15] << 16)) +
                  Math.abs(p0.x - (LVL11_ELEV_SWITCHES[k * 3 + 16] << 16)) +
                  Math.abs(p0.y - (LVL11_ELEV_SWITCHES[k * 3 + 17] << 16)) < 19660800) {
                st.n = k;
              }
            }
          }
          if (Q[65] === 10 && p0.B === 39 && p0.w > 128450560) p0.w = 128450560;
          if ((this.fanSpeed & 1) === 0 && Math.abs(p0.w - 30277632) + Math.abs(p0.x + 18612224) + Math.abs(p0.y - 660471808) < 19660800) st.n = 64;
          if ((this.fanSpeed & 2) === 0 && Math.abs(p0.w + 29294592) + Math.abs(p0.x + 39714816) + Math.abs(p0.y - 660471808) < 19660800) st.n = 65;
          break;
      }
    }

    // Track nearby security terminal (s=12) or unmanned Mech (M=3)
    for (let idx = 0; idx < st.N; idx += 1) {
      const pr = st.e[idx];
      if (pr && pr.s === 12 &&
          Math.abs((pr.l - p0.w) >> 16) + Math.abs((pr.m - p0.x) >> 16) + Math.abs((pr.n - p0.y) >> 16) < 400) {
        st.nearInteractable = { type: 'terminal', idx, prop: pr };
        return;
      }
    }
    if ((this.currentLevel === 6 || this.currentLevel === 7) && p0.m === -1) {
      for (let uid = 1; uid < st.ah; uid += 1) {
        const u = st.i[uid];
        if (u && u.N && u.M === 3 && u.m === -1 &&
            Math.abs((u.w - p0.w) >> 16) + Math.abs((u.x - p0.x) >> 16) + Math.abs((u.y - p0.y) >> 16) < 400) {
          st.nearInteractable = { type: 'mech', idx: uid, unit: u };
          return;
        }
      }
    }
  }

  // Port of f.java:1572-1653 h()
  _triggerLevelSwitch() {
    const st = this.state;
    let n = st.n;
    const Q = st.Q;
    const I = st.I;
    if (n === 0) return;
    this.audio?.playSfx('door');

    switch (this.currentLevel) {
      case 2:
        if (n >= 0 && n < Q.length) Q[n] = 0;
        break;
      case 3:
        if (I.length > 2 && I[2] === 0) I[2] = 1;
        else if (n >= 0 && n < Q.length) Q[n] = 0;
        break;
      case 4:
        if (n === -1 && I.length > 2) I[2] = 1;
        else if (n >= 0 && n < Q.length) Q[n] = 0;
        break;
      case 5:
        if (n === 18) { Q[18] = 0; Q[21] = 0; }
        break;
      case 6:
      case 8:
        if (n === -1 && I.length > 2) I[2] = 1;
        break;
      case 9:
        if (n === 100) this.fanSpeed = 0;
        else if (n < 0 && I.length > 2) I[2] = Math.abs(n);
        else if (n >= 0 && n < Q.length) Q[n] = 0;
        break;
      case 10:
        if (n < 0) {
          const eIdx = Math.abs(n) - 1;
          if (eIdx * 3 + 2 < I.length) I[eIdx * 3 + 2] = 1;
        } else if (n >= 0 && n < Q.length) {
          Q[n] = 0;
        }
        break;
      case 11:
        if (n > 50) {
          if (n === 64) this.fanSpeed |= 1;
          if (n === 65) this.fanSpeed |= 2;
          if (this.fanSpeed === 3) Q[65] = 0;
        } else if (n < 0) {
          const eIdx = Math.abs(n) - 1;
          if (eIdx * 3 + 2 < I.length) {
            if (I[eIdx * 3 + 1] !== 0) I[eIdx * 3 + 1] = 0;
            I[eIdx * 3 + 2] = 1;
          }
        } else {
          const eIdx = n - 1;
          if (eIdx >= 0 && eIdx * 3 + 2 < I.length) I[eIdx * 3 + 2] = -1;
        }
        break;
    }
  }

  _tryOpenTerminal(p0) {
    if (this.mpActive && this.mpRole !== 'host') return false;
    const st = this.state;
    for (let idx = 0; idx < st.N; idx += 1) {
      const pr = st.e[idx];
      if (pr && pr.s === 12 &&
          Math.abs((pr.l - p0.w) >> 16) + Math.abs((pr.m - p0.x) >> 16) + Math.abs((pr.n - p0.y) >> 16) < 400) {
        this.activeTerminalId = idx;
        this.screenMode = 'menu';
        this.menuId = 25;
        this.menuCursor = 0;
        this.audio?.playSfx('menu_ok');
        return true;
      }
    }
    return false;
  }

  _tryBoardMech(p0) {
    const st = this.state;
    for (let uid = 1; uid < st.ah; uid += 1) {
      const m = st.i[uid];
      if (m && m.M === 3 && m.m === -1 && !m.k &&
          Math.abs((m.w - p0.w) >> 16) + Math.abs((m.x - p0.x) >> 16) + Math.abs((m.y - p0.y) >> 16) < 400) {
        p0.m = uid;
        m.m = 0;
        m.N = false;
        p0.N = false;
        st.aY = 15;
        this.audio?.playSfx('menu_ok');
        return true;
      }
    }
    return false;
  }

  _exitMech(p0) {
    if (p0.m < 0) return;
    const mech = this.state.i[p0.m];
    if (mech) {
      mech.m = -1;
      mech.N = true;
    }
    p0.m = -1;
    p0.N = true;
    this.state.aY = 0;
  }

  // Port of f.java:3172-3209 m()
  _stepElevators() {
    const st = this.state;
    const I = st.I;
    if (!I || I.length === 0) return;
    const rider = this.mpActive ? st.i[st.ah - 1] : st.i[0];
    if (!rider) return;

    for (let i = 0; i < I.length; i += 3) {
      if (I[i + 2] === 0) continue;
      const plat = st.e[I[i]];
      if (!plat) continue;
      if (
        plat.l - plat.e < rider.w &&
        plat.l + plat.e > rider.w &&
        plat.m - plat.e < rider.x &&
        plat.m + plat.e > rider.x &&
        Math.abs(rider.y - plat.n) <= 26214400
      ) {
        if (I[i + 2] < 0) {
          plat.n -= 655360;
          if (updatePropSector(plat, st) === 2) {
            plat.n = st.g[plat.q].i;
            I[i + 2] = 0;
            I[i + 1] = 0;
          }
        } else if (I[i + 1] < 2) {
          plat.n += 655360;
          if (updatePropSector(plat, st) === 1) {
            I[i + 1] += 1;
            if (I[i + 1] >= 2) {
              I[i + 1] = 2;
              plat.n = st.g[plat.q].i;
            }
          }
        }
      }
    }
  }

  // Port of f.java:4818-4823 v() & f.java:2977-3033 k()
  _stepWaveSpawner() {
    const st = this.state;
    const p0 = st.i[0];
    if (!p0) return;
    if (this.waveCursorEnemy < this.waveSectors.length && p0.B === this.waveSectors[this.waveCursorEnemy]) {
      this.waveCursorAlly += 1;
      this.waveCursorEnemy += 1;
    }
    if (this.waveRespawnCd > 0) {
      this.waveRespawnCd -= 1;
      return;
    }
    if (this.waveCursorEnemy >= this.waveSectors.length) return;

    const limit = this.mpActive ? st.ah - 1 : st.ah;
    let cand = st.i[limit - 1];
    for (let idx = 1; idx < limit; idx += 1) {
      const u = st.i[idx];
      if (u && u.M < 3 && u.k && (!cand || u.s < cand.s)) cand = u;
    }
    if (!cand || !cand.k || cand.s >= -100) return;

    const mIdx = cand.K < 3 ? this.waveCursorAlly : this.waveCursorEnemy;
    const secId = this.waveSectors[mIdx];
    const sec = st.g[secId];
    if (!sec) return;
    const savedB = cand.B, savedW = cand.w, savedX = cand.x, savedY = cand.y;
    cand.B = secId;
    cand.w = sec.g + Math.floor(Math.random() * Math.max(1, sec.d - sec.g));
    cand.x = sec.h + Math.floor(Math.random() * Math.max(1, sec.e - sec.h));
    cand.y = sec.i + Math.floor(Math.random() * Math.max(1, sec.f - sec.i));
    stepUnitPhysics(cand, st);

    const dist = Math.abs((cand.w - p0.w) >> 16) + Math.abs((cand.x - p0.x) >> 16);
    if (dist >= 700 && (!this._hasLineOfSight(cand, p0) || this._isBehindUnit(p0, cand))) {
      cand.p = 0; cand.q = 0; cand.k = false; cand.N = true; cand.i = true; cand.P = false;
      cand.s = WEAPON_MAX_HP_TABLE[cand.M] ?? 100;
      cand.a = 0; cand.L = 0; cand.j = 0; cand.h = 0; cand.l = -1;
      this.waveRespawnCd = 100;
    } else {
      cand.B = savedB; cand.w = savedW; cand.x = savedX; cand.y = savedY;
    }
  }

  // Port of f.java:5372-5420 F() (lvl9 spinning ventilation fan + wind suction)
  _stepFanAndWind() {
    const st = this.state;
    for (let i = 0; i < st.N; i += 1) {
      const pr = st.e[i];
      if (pr && pr.s === 29) {
        pr.o = (pr.o + this.fanSpeed) % 360;
      }
    }
    if (this.currentLevel !== 9) return;
    for (let uIdx = 0; uIdx < st.ah; uIdx += 1) {
      const u = st.i[uIdx];
      if (!u || u.k) continue;
      if (u.y > 111411200 && u.y < 131072000 && u.w > -137625600 && u.w < 275251200) {
        const dx = (u.w >> 16) - 1800;
        const dy = (u.x >> 16) + 3300;
        const d2 = dx * dx + dy * dy;
        if (d2 < 15210000) {
          const dist = Math.max(1, intSqrt(d2));
          if (dist >= 30 && u.w <= 117964800) {
            u.g[0] -= Math.trunc(((dx << 16) / dist) * ((3900 - dist) >> 7));
            u.g[1] -= Math.trunc(((dy << 16) / dist) * ((3900 - dist) >> 7));
          } else if (uIdx !== 0 || !this.godMode) {
            u.k = true;
            u.L = 7;
            u.j = 0;
            u.s = -100;
            this._dropUnitLoot(u, true);
          }
        }
      }
    }
  }

  // Port of f.java:3088-3116 l() (weapon/ammo pickups o52..o55)
  _stepPickups(p0) {
    const st = this.state;
    for (let i = 0; i < st.N; i += 1) {
      const pr = st.e[i];
      if (!pr || !pr.t || pr.s <= 51 || pr.s >= 56) continue;
      if (Math.abs(pr.l - p0.w) + Math.abs(pr.m - p0.x) + Math.abs(pr.n - p0.y) < 19005440) {
        pr.t = false;
        const w = pr.s - 51;
        if (st.by[w] === 0) {
          st.by[w] = 1;
          st.l[w] = WEAPON_CLIP_CAP[w];
          st.k[w] = WEAPON_CLIP_CAP[w];
          if (st.aj === 0 || st.aj < w) {
            st.aD = w;
            st.bz = w;
            st.aC = 8;
          }
        } else {
          st.k[w] = Math.min(WEAPON_MAX_RESERVE[w], st.k[w] + (WEAPON_CLIP_CAP[w] << 1));
        }
        this.score += 50;
        this.audio?.playSfx('pickup');
      }
    }
  }

  // Port of f.java:4959-4966 x()
  _stepHealthRegen(p0) {
    if (p0.k) return;
    this.healthRegenAcc += 2;
    if (this.healthRegenAcc >= 17) {
      this.healthRegenAcc = 0;
      if (p0.s < 100) p0.s += 1;
    }
  }

  // Port of f.java:4789-4816 u() + f.java:4755-4787 t()
  _checkLevelExit(st, force = false) {
    if (!force) {
      if (!st.bg || st.bg.length === 0 || st.X !== st.bg[0]) return false;
      if (this.currentLevel === 6) {
        if (Math.abs(-345178112 - st.ab[0]) + Math.abs(-1060110336 - st.ab[1]) >= 32768000) return false;
      } else if (this.currentLevel === 7) {
        if (Math.abs(-967966720 - st.ab[0]) + Math.abs(-452198400 - st.ab[1]) >= 32768000) return false;
      }
    }
    if (this.mpActive) return false;
    if (this.currentLevel >= 12) {
      this._recordScore();
      this.screenMode = 'menu';
      this.menuId = 29;
      this.menuCursor = 0;
      return true;
    }
    this.loadLevel(this.currentLevel + 1, false);
    return true;
  }

  // Port of f.java:2834-2854
  _isNearDoorSector(sec) {
    if (this.cutsceneActive) return false;
    const units = this.state.i;
    const cx = (sec.g + sec.d) >> 1;
    const cy = (sec.h + sec.e) >> 1;
    for (let u = 0; u < this.state.ah; u += 1) {
      const unit = units[u];
      if (!unit || !unit.N || unit.k) continue;
      const dx = (cx - unit.w) >> 16;
      const dy = (cy - unit.x) >> 16;
      if (dx * dx + dy * dy < 202500) return true;
    }
    return false;
  }

  // Port of f.java:4825-4955 (sliding split-panel doors & updating Q[] portal occlusion state)
  _stepDoors() {
    const sectors = this.state.g;
    const props = this.state.e;
    const Q = this.state.Q;
    const bb = this.state.bb;
    for (let sIdx = 0; sIdx < this.state.Y; sIdx += 1) {
      const sec = sectors[sIdx];
      if (!sec || sec.c - sec.o !== 2 || Q[sIdx] === 10) continue;
      const pFirst = props[sec.o];
      const pSecond = props[sec.o + 1];
      if (!pFirst || !pSecond) continue;

      let panelA = null;
      let panelB = null;
      if (pFirst.s > 2 && pFirst.s < 7) {
        if (pFirst.s !== 3 && pFirst.s !== 5) { panelB = pFirst; panelA = pSecond; }
        else { panelA = pFirst; panelB = pSecond; }
      } else if (pFirst.s > 33 && pFirst.s < 38) {
        if (pFirst.s === 34 || pFirst.s === 37) { panelA = pFirst; panelB = pSecond; }
        else { panelB = pFirst; panelA = pSecond; }
      } else {
        continue;
      }

      const near = this._isNearDoorSector(sec);
      const baseH = bb[sIdx] || 0;

      let posB, spanB;
      if (panelB.s === 34 || panelB.s === 35) { posB = panelB.m; spanB = 2; }
      else if (panelB.s > 10) { posB = panelB.l; spanB = 2; }
      else { posB = panelB.n; spanB = 1; }

      if (near) {
        posB -= 1310720;
        if ((posB >> 16) < baseH - spanB * 300) posB = (baseH << 16) - spanB * 19660800;
      } else {
        posB += 1310720;
        if ((posB >> 16) > baseH - spanB * 150) posB = (baseH << 16) - spanB * 9830400;
      }
      const minB = posB;
      const maxB = posB + spanB * 9830400;

      if (panelB.s === 34 || panelB.s === 35) { panelB.i = minB; panelB.f = maxB; panelB.m = posB; }
      else if (panelB.s > 10) { panelB.h = minB; panelB.e = maxB; panelB.l = posB; }
      else { panelB.j = minB; panelB.g = maxB; panelB.n = posB; }

      let posA, spanA;
      if (panelA.s === 34 || panelA.s === 35) { posA = panelA.m; spanA = 2; }
      else if (panelA.s > 10) { posA = panelA.l; spanA = 2; }
      else { posA = panelA.n; spanA = 1; }

      if (Q[sIdx] >= 0) Q[sIdx] = 0;

      if (near) {
        posA += 1310720;
        if ((posA >> 16) > baseH) posA = baseH << 16;
      } else {
        posA -= 1310720;
        if ((posA >> 16) < baseH - spanA * 150) {
          posA = (baseH << 16) - spanA * 9830400;
          if (Q[sIdx] >= 0) Q[sIdx] = 1;
        }
      }
      const minA = posA;
      const maxA = posA + spanA * 9830400;

      if (panelA.s === 34 || panelA.s === 35) { panelA.i = minA; panelA.f = maxA; panelA.m = posA; }
      else if (panelA.s > 10) { panelA.h = minA; panelA.e = maxA; panelA.l = posA; }
      else { panelA.j = minA; panelA.g = maxA; panelA.n = posA; }
    }
  }

  // ==================== MULTIPLAYER SNAPSHOT SYNC ====================

  packMpSnapshot() {
    const enemies = [];
    for (let i = 1; i < this.state.i.length; i += 1) {
      const u = this.state.i[i];
      if (u && u.mpSlot == null) {
        enemies.push({ i, s: u.s, k: u.k ? 1 : 0, w: u.w, x: u.x, y: u.y, D: u.D, L: u.L, N: u.N ? 1 : 0 });
      }
    }
    return {
      level: this.currentLevel,
      mode: this.mpMode,
      matchOver: this.mpMatchOver,
      winnerSlot: this.mpWinnerSlot,
      players: this.mpPlayers.map((pl) => ({
        slot: pl.slot, clientId: pl.clientId, name: pl.name, character: pl.character,
        x: pl.x, y: pl.y, z: pl.z, yaw: pl.yaw, pitch: pl.pitch,
        hp: pl.hp, weapon: pl.weapon, kills: pl.kills, deaths: pl.deaths, firePulse: pl.firePulse || 0,
      })),
      enemies: enemies.slice(0, 24),
    };
  }

  applyMpSnapshot(snap) {
    if (!snap) return;
    if (snap.level && snap.level !== this.currentLevel && this.assets.levels?.[snap.level]) {
      this.loadLevel(snap.level, true);
    }
    this.mpMatchOver = Boolean(snap.matchOver);
    this.mpWinnerSlot = typeof snap.winnerSlot === 'number' ? snap.winnerSlot : -1;

    if (Array.isArray(snap.players)) {
      for (const sp of snap.players) {
        const local = this.mpPlayers.find((p) => p.slot === sp.slot);
        if (local) Object.assign(local, sp);
        if (sp.slot !== this.mpSlot) {
          const u = this.state.i.find((ent) => ent && ent.mpSlot === sp.slot);
          if (u) {
            u.w = sp.x; u.x = sp.y; u.y = sp.z;
            u.D = sp.yaw; u.C = sp.pitch;
            u.s = sp.hp;
            u.K = sp.character === 1 ? 13 : 1;
            u.L = sp.firePulse ? 3 : 1;
            updateUnitSector(u, this.state);
          }
        }
      }
    }
    if (Array.isArray(snap.enemies)) {
      for (const se of snap.enemies) {
        const u = this.state.i[se.i];
        if (u && u.mpSlot == null) {
          u.s = se.s; u.k = Boolean(se.k); u.N = Boolean(se.N);
          u.w = se.w; u.x = se.x; u.y = se.y; u.D = se.D; u.L = se.L;
          updateUnitSector(u, this.state);
        }
      }
    }
  }
}
