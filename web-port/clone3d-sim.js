// Exact port of y.java (unit animation), q.java (AI), u.java (cutscene VM), b.java (Invaders), and f.java / v.java / r.java simulation
import {
  COS_TABLE,
  SIN_TABLE,
  UNIT_MAX_HEIGHT,
  UNIT_RADII_FP,
  UNIT_RADII_SQ,
  dirFromAngles,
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
export const WEAPON_FIRE_COOLDOWN = new Int8Array([6, 4, 9, 2, 20, 4, 5]); // r
export const WEAPON_CLIP_CAP = new Int16Array([20, 20, 30, 20, 120, 60, 127]); // bu
export const WEAPON_RELOAD_TICKS = new Int16Array([2, 8, 7, 6, 70, 8, 2]); // bx
export const WEAPON_DAMAGE = new Int16Array([10, 28, 34, 22, 65, 90, 24]); // tuned to q.java/f.java per-pellet
export const WEAPON_MUZZLE_SPRITE = new Int8Array([2, 6, 6, 9, 9, 6, 6, 2, 2]); // bv
export const WEAPON_MAX_HP_TABLE = new Int16Array([100, 100, 100, 1024, 80, 2000, 100, 2500]); // H
export const PROJ_HIT_SPRITES = [
  [3, 2, 1, 0], [6, 6], [4], [5], [8, 7], [9], [10], [11], [12], [13], [8, 8, 7, 7],
]; // ar
export const UNIT_HEAD_HEIGHT = [0, 70, 70, 0, 0, 0, 0, 0]; // az
export const WEAPON_AIM_BOB = [128, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256]; // bA
export const SHOTGUN_OFFSETS_AX = [0, 2, 2, 2, 1]; // ax
export const SHOTGUN_POS_AY = [128, 256, 64, 200, 0, 256, 230, 256, 256, 256]; // ay

// Port of y.java:1-142 (unit skeletal frame progression)
export function stepUnitAnimation(unit, forward = true) {
  if (!unit) return false;
  const step = forward ? 1 : -1;
  unit.h = (unit.h + step) | 0;

  if (unit.M === 1) {
    // Guard / Clone frame ranges
    switch (unit.L) {
      case 0: unit.h = unit.O === 1 ? 0 : 8; break;
      case 1:
        if (unit.O === 1) { if (unit.h > 7 || unit.h < 0) unit.h = 0; }
        else { if (unit.h > 15 || unit.h < 8) unit.h = 8; }
        break;
      case 2:
      case 3:
        if (unit.O === 1) { if (unit.h > 3 || unit.h < 0) unit.h = 0; }
        else { if (unit.h > 11 || unit.h < 8) unit.h = 8; }
        break;
      case 6:
      case 7:
      case 8:
        unit.g += 1;
        if (unit.h < 16) unit.h = 16;
        if (unit.h >= 21) { unit.h = 21; return true; }
        break;
      default:
        if (unit.h < 0) unit.h = 0;
        break;
    }
  } else if (unit.M === 2) {
    // Officer / Heavy guard
    switch (unit.L) {
      case 0: unit.h = 10; break;
      case 1: if (unit.h < 10 || unit.h > 19) unit.h = 10; break;
      case 2:
      case 3: if (unit.h < 20 || unit.h > 28) unit.h = 20; break;
      case 6:
      case 7:
      case 8:
        unit.g += 1;
        if (unit.h < 29) unit.h = 29;
        if (unit.h >= 34) { unit.h = 34; return true; }
        break;
      default:
        unit.h = 10;
        break;
    }
  } else if (unit.M === 3) {
    // Combat Mech
    switch (unit.L) {
      case 0: unit.h = 0; break;
      case 1: if (unit.h < 1 || unit.h > 8) unit.h = 1; break;
      case 2:
      case 3: if (unit.h < 9 || unit.h > 11) unit.h = 9; break;
      default:
        if (unit.h >= 12) { unit.h = 12; return true; }
        break;
    }
  } else {
    unit.h = 0;
  }
  return false;
}

// Port of b.java:1-611 (Space Invaders mini-game on security terminals)
export class InvadersMiniGame {
  constructor() {
    this.SPRITES = [
      new Int8Array([0,1,0,0,0,0,0,1,0, 0,0,1,0,0,0,1,0,0, 0,0,1,1,1,1,1,0,0, 0,1,1,0,1,0,1,1,0, 1,1,1,1,1,1,1,1,1, 1,0,1,1,1,1,1,0,1, 1,0,1,0,0,0,1,0,1, 0,0,0,1,0,1,0,0,0]), // width 9
      new Int8Array([0,0,1,1,1,1,0,0, 0,1,1,1,1,1,1,0, 1,1,0,1,1,0,1,1, 1,1,1,1,1,1,1,1, 0,0,1,0,0,1,0,0, 0,1,0,1,1,0,1,0, 1,0,1,0,0,1,0,1]), // width 8
      new Int8Array([0,0,0,1,0,0,0, 0,0,1,1,1,0,0, 0,1,1,1,1,1,0, 1,1,1,1,1,1,1, 1,1,1,1,1,1,1]), // player ship w=7
      new Int8Array([1,0,1,0,1,0,1, 0,1,0,1,0,1,0, 1,0,1,1,1,0,1, 0,1,1,0,1,1,0, 1,0,1,0,1,0,1]), // explosion 1 w=7
      new Int8Array([1,0,0,1,0,0,1, 0,1,0,0,0,1,0, 0,0,1,0,1,0,0, 1,0,0,0,0,0,1]), // explosion 2 w=7
      new Int8Array([0,1,0, 1,1,1, 0,1,0]), // laser/shot w=3
    ];
    this.WIDTHS = [9, 8, 7, 7, 7, 3];
    this.cellW = 3;
    this.cellH = 3;
    this.reset(true);
  }

  reset(full = false) {
    this.mode = 0; // 0=title/ready, 1=playing, 2=stageClear, 3=gameOver
    this.lives = 3;
    if (full) {
      this.score = 0;
      this.level = 1;
    }
    this.playerX = 120;
    this.playerY = 236;
    this.playerAlive = 1;
    this.shootCd = 0;
    this.invDir = 1;
    this.invStepTimer = 0;
    this.aliens = [];
    for (let row = 0; row < 4; row += 1) {
      for (let col = 0; col < 5; col += 1) {
        this.aliens.push({
          x: 34 + col * 38,
          y: 28 + row * 28,
          alive: 1, // >0 alive, <0 explosion countdown, 0 dead
          kind: row & 1,
        });
      }
    }
    this.bullets = []; // { x, y, dx, dy, isEnemy }
    this.tickCounter = 0;
  }

  fireOrConfirm() {
    if (this.mode !== 1) {
      if (this.mode === 3) this.reset(true);
      else if (this.mode === 2) { this.level += 1; this.reset(false); }
      this.mode = 1;
      return;
    }
    if (this.playerAlive > 0 && this.shootCd <= 0) {
      this.bullets.push({ x: this.playerX, y: this.playerY - 12, dx: 0, dy: -8, isEnemy: false });
      this.shootCd = 6;
    }
  }

  step(input) {
    if (this.mode !== 1) return;
    this.tickCounter += 1;
    if (this.shootCd > 0) this.shootCd -= 1;

    if (this.playerAlive > 0) {
      if (input.left) this.playerX = Math.max(16, this.playerX - 6);
      if (input.right) this.playerX = Math.min(224, this.playerX + 6);
      if (input.fire) this.fireOrConfirm();
    } else if (this.playerAlive < 0) {
      this.playerAlive += 1;
      if (this.playerAlive === 0) {
        this.lives -= 1;
        if (this.lives <= 0) {
          this.mode = 3;
          return;
        }
        this.playerAlive = 1;
        this.playerX = 120;
      }
    }

    // Move aliens
    this.invStepTimer += 1;
    const speedDiv = Math.max(1, 3 - Math.min(2, this.level - 1));
    let hitEdge = false;
    let aliveCount = 0;
    for (const a of this.aliens) {
      if (a.alive < 0) {
        a.alive += 1;
      } else if (a.alive > 0) {
        aliveCount += 1;
        if ((this.invStepTimer % speedDiv) === 0) {
          a.x += this.invDir * 3;
          if (a.x <= 18 || a.x >= 222) hitEdge = true;
        }
      }
    }
    if (hitEdge) {
      this.invDir = -this.invDir;
      for (const a of this.aliens) {
        if (a.alive > 0) {
          a.y += 8;
          if (a.y >= this.playerY - 16) {
            this.mode = 3;
            return;
          }
        }
      }
    }
    if (aliveCount === 0) {
      this.mode = 2;
      return;
    }

    // Occasional alien bomb
    if ((this.tickCounter % Math.max(10, 22 - this.level * 2)) === 0) {
      const shooters = this.aliens.filter((a) => a.alive > 0);
      if (shooters.length > 0 && this.bullets.length < 10) {
        const s = shooters[(this.tickCounter * 7) % shooters.length];
        this.bullets.push({ x: s.x, y: s.y + 8, dx: 0, dy: 5, isEnemy: true });
      }
    }

    // Advance bullets & collisions
    const nextBullets = [];
    for (const b of this.bullets) {
      b.x += b.dx;
      b.y += b.dy;
      if (b.y < 8 || b.y > 246) continue;
      if (!b.isEnemy) {
        let hit = false;
        for (const a of this.aliens) {
          if (a.alive > 0 && Math.abs(b.x - a.x) <= 13 && Math.abs(b.y - a.y) <= 10) {
            a.alive = -4;
            this.score += 100;
            hit = true;
            break;
          }
        }
        if (hit) continue;
      } else if (this.playerAlive > 0) {
        if (Math.abs(b.x - this.playerX) <= 11 && Math.abs(b.y - this.playerY) <= 8) {
          this.playerAlive = -6;
          continue;
        }
      }
      nextBullets.push(b);
    }
    this.bullets = nextBullets;
  }
}

export class Clone3DSim {
  constructor(assets = {}, textPack = null, audio = null, initialSave = null) {
    this.assets = assets;
    this.textPack = textPack;
    this.audio = audio;

    this.difficulty = 1; // q.a: 0 easy, 1 normal, 2 hard
    this.maxUnlockedLevel = 11; // SMS paywall stripped: all 11 levels + lvl12 ending available
    this.currentLevel = 1;
    this.lang = initialSave?.lang || 'vi';
    this.saveBytes = new Uint8Array(initialSave?.saveBytes || 400);
    if (this.saveBytes[19] < 11) this.saveBytes[19] = 11;
    this.records = Array.isArray(initialSave?.records) ? [...initialSave.records] : [];

    // Audio / Control settings mirroring r.java
    this.soundEnabled = this.saveBytes[1] !== 0;
    this.musicEnabled = this.saveBytes[16] !== 0;
    this.vibroEnabled = this.saveBytes[2] === 0;
    this.controlLayout = this.saveBytes[12] === 1 ? 1 : 0; // 0 = A, 1 = B
    this.sensitivity = this.saveBytes[11] || 10;
    this.inertiaEnabled = this.saveBytes[15] !== 0;
    this.autoAimEnabled = this.saveBytes[13] !== 0;
    this.godMode = false;
    this.cheatBuffer = '';

    // Screen & menu state (r.java + v.java)
    this.screenMode = 'splash'; // 'splash' | 'menu' | 'loading' | 'game' | 'invaders'
    this.splashTimer = 28; // lz -> nl -> main menu
    this.menuId = 0; // v.n: 0 title, 1 main, 2 locations, 3 options, 4 diff, 5 help, 6 about, 7/8 confirm, 9 pause, 10 records, 25 terminal, 26 sec, 27 doc, 28 invaders, 29 win, 30 dead
    this.menuCursor = 0;
    this.menuScroll = 0;
    this.menuHistory = [];
    this.squadPopupOpen = false; // r.ai
    this.squadHold = false; // aJ
    this.activeTerminalId = 0;
    this.activeDocIdx = 12;
    this.loadingProgress = 0;
    this.loadingHint = '';
    this.bannerAlpha = 0; // r.F black letterbox / transition

    // Typewriter cutscene subtitle (v.c / u.a)
    this.cutsceneLines = [];
    this.cutsceneLineIdx = 0;
    this.cutsceneCharPos = 0;
    this.cutsceneActive = false;
    this.scriptCmds = [];
    this.scriptPc = 0;
    this.scriptWait = 0;

    // 3D state shared directly with clone3d-raster.js
    this.state = this._createInitialRasterState();
    this.invaders = new InvadersMiniGame();

    // Multiplayer session tracking (Co-op Campaign & PvP Arena)
    this.mpActive = false;
    this.mpRole = null; // 'host' | 'guest'
    this.mpMode = 0; // 0 Co-op, 1 PvP
    this.mpSlot = 0;
    this.mpTargetLimit = 10;
    this.mpMatchOver = false;
    this.mpWinnerSlot = -1;
    this.mpPlayers = []; // up to 4 players
    this.score = 0;
    this.kills = 0;
    this.tickCount = 0;

    this._initSharedTables();
  }

  _createInitialRasterState() {
    const o = new Int32Array(641);
    o[0] = 65536;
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
      g: [], // sectors
      f: [], // portals
      e: [], // props
      i: [], // units
      h: new Array(10).fill(null), // unit models
      d: new Array(60).fill(null), // prop meshes
      ah: 0,
      V: new Int8Array(0),
      W: new Int16Array(0),
      c: new Int32Array(0), // plane normals
      K: new Int32Array(8192), // vertex transform scratch
      B: new Int32Array(2048), // triangle depth sort scratch
      y: new Int32Array(2048), // triangle depth keys scratch
      ai: new Int32Array(3), // unit collision scratch vector
      aI: new Int32Array(256), // sector object sort ids
      aG: new Int32Array(256), // sector object sort keys
      ac: Array.from({ length: 64 }, () => new Int32Array(12)), // debris/particles
      ad: 0,
      ba: { a: null, b: null, l: 0, m: 0, n: 0, o: 0, p: 0, s: 0 }, // scratch prop
      R: new Array(57).fill(null),
      af: new Array(57).fill(null),
      S: new Int32Array(256),
      ag: new Array(96).fill(null),
      q: [], // cu.png crop table
      Q: new Int8Array(0), // door state per sector
      bb: new Int16Array(0), // door base height cache
      I: new Int16Array(0), // elevator table
      bG: new Int16Array(0), // level UVs
      bN: 0,
      bO: 0,
      aZ: 0,
      j: 200,
      fireLight: 0,
      bE: Array.from({ length: 16 }, () => new Int32Array(12)), // bullets / sparks [12]
      bF: 0,
      // Weapons (0=unarmed, 1=pistol, 2=shotgun, 3=mp5, 4=rifle, 5=heavy, 6=plasma/knife)
      ap: new Array(14).fill(null), // decoded RLE pixels for fp1..11
      ao: new Array(14).fill(null), // palettes for fp1..11
      bc: new Int32Array(256), // scratch ambient-lit weapon palette
      bM: new Array(14).fill(null), // [w, h] for fp1..11
      by: new Uint8Array([1, 1, 0, 0, 0, 0, 0]), // owned weapons 0..6
      k: new Int16Array([0, 60, 0, 0, 0, 0, 0]), // reserve ammo
      l: new Int16Array([0, 20, 0, 0, 0, 0, 0]), // clip ammo
      aj: 1, // active weapon 1..6
      bt: 0, // recoil/fire anim substate
      bi: 0, // muzzle flash frames remaining
      bB: 0,
      bC: 0,
      bK: 0, // crouch offset
      bk: 0, // headbob phase
      aC: 0, // weapon switch drop frames
      aY: 0, // visor / hit tint
      ak: 255, // brightness fade (255 = normal)
      al: 0, // muzzle flash world screen X
      am: 0, // muzzle flash world screen Y
      v: false, // show muzzle flash this frame
      n: 0, // interaction prompt flag ("Press '0'")
      nearInteractable: null,
      z: -1, // controlled turret index (-1 none)
      fireLight: 0, // fire flash light radius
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
      aB: [120,10,120,20,120,30,140,40,160,50,160,50,140,40,120,30,100,20,80,10],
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
    // Decode u0.png + cu.png sprites once
    if (this.assets.cu && this.assets.u0) {
      this.state.q = parseCuTable(this.assets.cu);
      this.state.S = decodeBipPalette(this.assets.u0);
      for (let i = 0; i < this.state.q.length; i += 1) {
        const [sx, sy, sw, sh] = this.state.q[i];
        this.state.ag[i] = decodeBipPixels(this.assets.u0, true, sx, sy, sw, sh);
      }
    }
    if (this.assets.ccc) {
      this.cccTable = parseCccTable(this.assets.ccc);
    } else {
      this.cccTable = [];
    }
    // Decode fp1..11 weapon overlays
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
    this.squadPopupOpen = false;
    this.squadHold = false;
    this.state.by = new Uint8Array([1, 1, 0, 0, 0, 0, 0]);
    this.state.l = new Int16Array([0, 20, 0, 0, 0, 0, 0]);
    this.state.k = new Int16Array([0, 60, 0, 0, 0, 0, 0]);
    if (this.currentLevel > 1 || isMp) {
      this.state.by[2] = 1; this.state.l[2] = 8; this.state.k[2] = 32;
      this.state.by[3] = 1; this.state.l[3] = 30; this.state.k[3] = 90;
    }
    this.state.aj = this.state.by[3] ? 3 : 1;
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
    st.bi = 0;
    st.aC = 0;
    st.bK = 0;
    st.bF = 0;
    for (const b of st.bE) b.fill(0);

    // Load required wall textures (1..56)
    for (let texId = 1; texId <= 56; texId += 1) {
      if (!st.R[texId] && this.assets.textures?.[texId]) {
        const bytes = this.assets.textures[texId];
        st.R[texId] = decodeBipPalette(bytes);
        st.af[texId] = decodeBipPixels(bytes);
      }
    }

    // Load prop meshes (o0..o44 + weapon props o51..54)
    for (let o = 0; o <= 44; o += 1) {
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
          p.e = m.e;
          p.f = m.f;
          p.g = m.g;
          p.h = m.h;
          p.i = m.i;
          p.j = m.j;
        }
      }
      if (p.s === 0) p.t = true; // barrels/pickups active
      updatePropSector(p, st);
    }

    // Load unit models un1..4 (note: f.java binds un1 for M=0/1, un2 for M=2, un3 for M=3)
    for (let u = 1; u <= 4; u += 1) {
      if (!st.h[u] && this.assets.units?.[u]) {
        st.h[u] = parseUnitModel(this.assets.units[u], u, parsed.neededTextures);
      }
    }
    // Bind vertex arrays onto active units (preserve unit.b movement vector!)
    st.ai.fill(0);
    for (let idx = 0; idx < st.i.length; idx += 1) {
      const unit = st.i[idx];
      if (!unit) continue;
      const mdlIdx = unit.M === 0 ? 1 : unit.M <= 3 ? unit.M : 1;
      const mdl = st.h[mdlIdx];
      if (mdl) {
        unit.e = mdl.a.map((fr) => (fr ? new Int16Array(fr) : null));
        unit.f = mdl.b;
        unit.v = mdl.c;
      }
      unit.b = [0, 0, 0];
      unit.g = [0, 0, 0];
      updateUnitSector(unit, st);
    }

    // Ensure player 0 initialized cleanly from level header spawn orientation (f.java)
    const p0 = st.i[0];
    if (p0) {
      p0.s = Math.max(100, WEAPON_MAX_HP_TABLE[0]);
      p0.t = 220; // weapon ambient light level
      p0.N = true;
      p0.k = false;
      p0.c = false;
      p0.F = 1;
      p0.m = -1;
      p0.z = 4; // crosshair spread
      p0.D = parsed.aa;
      p0.C = parsed.Z || 270;
      dirFromAngles(p0.E, p0.C, p0.D);
      st.ai.fill(0);
      updateUnitSector(p0, st);
      st.ab[0] = p0.w;
      st.ab[1] = p0.x;
      st.ab[2] = p0.y;
      st.aa = p0.D;
      st.Z = p0.C;
      st.X = p0.B;
    }

    // Load cutscene script sN if singleplayer & script exists
    const sBytes = !isMp ? this.assets.scripts?.[levelNum] : null;
    this.scriptCmds = sBytes ? parseLevelScript(sBytes) : [];
    this.scriptPc = 0;
    this.scriptWait = 0;
    this.cutsceneActive = !isMp && this.scriptCmds.length > 0 && levelNum === 1;
    st.cutsceneActive = this.cutsceneActive;
    if (this.cutsceneActive) {
      this._triggerCutsceneText(levelNum === 1 ? 0 : 1);
    } else {
      this.cutsceneLines = [];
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
    else {
      const idx = ((this.currentLevel - 1) % 3);
      this.audio.playMidi(`mm${idx}`);
    }
  }

  _triggerCutsceneText(tgIdx) {
    if (!this.textPack) return;
    const rows = this.textPack.getTgRow(this.lang, tgIdx);
    this.cutsceneLines = Array.isArray(rows) ? rows : [];
    this.cutsceneLineIdx = 0;
    this.cutsceneCharPos = 0;
  }

  skipCutscene() {
    if (!this.cutsceneActive) return;
    this.cutsceneActive = false;
    this.state.cutsceneActive = false;
    this.cutsceneLines = [];
    this.scriptPc = this.scriptCmds.length;
    const p0 = this.state.i[0];
    if (p0) {
      this.state.ab[0] = p0.w;
      this.state.ab[1] = p0.x;
      this.state.ab[2] = p0.y;
      this.state.aa = p0.D;
      this.state.Z = p0.C;
      this.state.X = p0.B;
    }
  }

  _setupMpMatchUnits() {
    // Spawn remote players (slots 1..3) as visible un1 soldiers in valid level positions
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
        a: uIdx, b: mdl ? mdl.d : [0, 0, 0], c: pl.character === 1, d: 20,
        e: mdl ? mdl.a.map((f) => (f ? new Int16Array(f) : null)) : null,
        f: mdl ? mdl.b : null, g: 0, h: 0, i: true, j: 0, k: false, l: -1, m: -1,
        n: 0, o: 0, p: 0, q: 0, r: 0, s: 100, t: 0, u: 0, v: mdl ? mdl.c : null,
        w: (p0 ? p0.w : 0) + (offX << 16),
        x: (p0 ? p0.x : 0) + (offY << 16),
        y: p0 ? p0.y : 0,
        z: 0,
        A: 0, B: p0 ? p0.B : 0, C: 270, D: 0, E: [0, 0, 0], F: 0, G: 0, H: 0, I: 0, J: 0,
        K: pl.character === 1 ? 13 : 1, L: 0, M: 1, N: true, O: pl.slot === 0 ? 1 : 2, P: false,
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

  // Menu navigation handler matching v.java:a(up, down, left, right, ok, back, hash, star, digit)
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
      // Space Invaders mini-game input
      if (evt.back || evt.hash) {
        this.menuId = 25;
        this.screenMode = 'menu';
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
        this.state.l.set([0, 20, 8, 30, 20, 60, 127]);
        this.state.k.set([0, 120, 64, 180, 120, 240, 255]);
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
      // Inline toggle options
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
      if (this.menuId === 9) {
        this.screenMode = 'game';
        this.menuId = 0;
      } else if (this.menuId === 25) {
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
      case 1: {
        const list = [];
        list.push({ id: 'continue', label: G[3] || 'Continue' });
        list.push({ id: 'new_game', label: G[2] || 'New Game' });
        list.push({ id: 'locations', label: G[6] || 'Locations' });
        list.push({ id: 'multiplayer', label: G[50] || 'Multiplayer' });
        list.push({ id: 'options', label: G[7] || 'Options' });
        list.push({ id: 'records', label: G[68] || 'Records' });
        list.push({ id: 'help', label: G[8] || 'Help' });
        list.push({ id: 'about', label: G[9] || 'About' });
        return list;
      }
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
        const turrets = this.state.i.map((u, idx) => ({ u, idx })).filter((x) => x.u && x.u.M === 4);
        const list = turrets.map((x, k) => ({
          id: 'turret_toggle',
          turretIdx: x.idx,
          label: `${G[57] || 'Turret'} ${k + 1}: ${x.u.N ? G[11] : G[12]}`,
        }));
        if (turrets.length > 0) list.push({ id: 'turret_control', turretIdx: turrets[0].idx, label: `> Control ${G[57]}` });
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
        const tu = this.state.i[item.turretIdx];
        if (tu) tu.N = !tu.N;
        break;
      }
      case 'turret_control':
        this.state.z = item.turretIdx;
        this.screenMode = 'game';
        this.menuId = 0;
        break;
      case 'term_back': this.menuId = 25; this.menuCursor = 0; break;
      case 'back':
        this.menuId = this.menuHistory.pop() ?? 1;
        this.menuCursor = 0;
        break;
    }
  }

  // Main 77ms simulation tick (r.java:run + f.m)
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

    // 1. Cutscene VM progression
    if (this.cutsceneActive) {
      this.cutsceneCharPos += 2;
      const curLine = this.cutsceneLines[this.cutsceneLineIdx] || '';
      if (this.cutsceneCharPos > curLine.length + 18) {
        this.cutsceneLineIdx += 1;
        this.cutsceneCharPos = 0;
        if (this.cutsceneLineIdx >= this.cutsceneLines.length) {
          this.skipCutscene();
        }
      }
      if (input.fire || input.use || input.hash) this.skipCutscene();
      return;
    }

    // 2. Player movement & aiming (f.java + r.java:1445-1502)
    if (st.aC > 0) st.aC -= 1;
    if (st.bi > 0) st.bi -= 1;
    if (st.v) st.v = false;
    if (st.fireLight > 0) st.fireLight = Math.max(0, st.fireLight - 40);

    const turnSpeed = Math.max(4, Math.min(18, Math.round(this.sensitivity * 0.7)));
    const camTarget = st.z >= 0 ? st.i[st.z] : p0;

    if (input.mouseDeltaYaw) {
      camTarget.D = (((camTarget.D + Math.round(input.mouseDeltaYaw)) % 360) + 360) % 360;
    }
    if (input.mouseDeltaPitch) {
      camTarget.C = Math.max(210, Math.min(330, camTarget.C + Math.round(input.mouseDeltaPitch)));
    }
    // Port of f.java:5442-5489 — +yaw (f.g) turns right, -yaw (f.f) turns left; -pitch (f.G) looks up, +pitch (f.H) looks down
    if (input.turnLeft) camTarget.D = (camTarget.D - turnSpeed + 360) % 360;
    if (input.turnRight) camTarget.D = (camTarget.D + turnSpeed) % 360;
    if (input.lookUp) camTarget.C = Math.max(215, camTarget.C - 4);
    if (input.lookDown) camTarget.C = Math.min(325, camTarget.C + 4);

    if (st.z === -1) {
      let bx = 0;
      let by = 0;
      const sinD = SIN_TABLE[p0.D];
      const cosD = COS_TABLE[p0.D];
      // Exact J2ME movement vectors (f.java:4501-4535) fed into stepUnitPhysics (g.java:361-635)
      if (input.forward) { bx -= sinD; by -= cosD; }
      if (input.backward) { bx += sinD; by += cosD; }
      if (input.strafeLeft) { bx += cosD; by -= sinD; }
      if (input.strafeRight) { bx -= cosD; by += sinD; }
      if ((input.forward || input.backward) && (input.strafeLeft || input.strafeRight)) {
        bx = Math.trunc((bx * 46341) / 65536);
        by = Math.trunc((by * 46341) / 65536);
      }

      p0.b[0] = bx;
      p0.b[1] = by;
      p0.b[2] = 0;
      p0.F = 1;
      stepUnitPhysics(p0, st);
      if (p0.G > 4) {
        st.bk = (st.bk + 16) % 360;
      }
      if (input.crouchToggle) {
        st.bK = st.bK === 0 ? 8 : 0;
      }
    }

    dirFromAngles(camTarget.E, camTarget.C, camTarget.D);
    st.ab[0] = camTarget.w;
    st.ab[1] = camTarget.x;
    st.ab[2] = camTarget.y - (st.bK << 16);
    st.b[0] = 0;
    st.b[1] = camTarget.C;
    st.b[2] = camTarget.D;
    st.aa = camTarget.D;
    st.Z = camTarget.C;
    st.X = camTarget.B;
    if (st.z === -1) updateCameraSector(st);

    // 3. Interact / switch weapon ('0' or 'R')
    this._scanInteractables(p0);
    if (input.interact) {
      if (st.z >= 0) {
        st.z = -1; // exit turret camera
      } else if (st.nearInteractable) {
        this._triggerInteractable(p0, st.nearInteractable);
      } else {
        this.cycleWeapon();
      }
    }
    if (input.weaponCycle) {
      this.cycleWeapon();
    }
    if (input.squadPopup) {
      this.squadPopupOpen = !this.squadPopupOpen;
    }
    if (this.squadPopupOpen && input.digit1) { this.squadHold = false; this.squadPopupOpen = false; }
    if (this.squadPopupOpen && input.digit2) { this.squadHold = true; this.squadPopupOpen = false; }

    // 4. Fire weapon (button 5 / Space / LSK / Click)
    if (input.fire && !p0.k) {
      this._firePlayerWeapon(p0);
    }

    // 5. Update props (doors sliding, barrel explosions, pickups)
    this._stepPropsAndPickups(p0);

    // 6. Update particles / bullets / tracers (bE)
    this._stepProjectiles();

    // 7. Step AI units & animations (q.java + y.java)
    this._stepUnits(p0);

    // 8. Check death / level exit
    if (p0.s <= 0 && !this.godMode) {
      if (this.mpActive) {
        // Auto-respawn in MP after brief tick
        p0.s = 100;
        p0.k = false;
        p0.w = this.mpPlayers[0]?.spawnX ?? p0.w;
        p0.x = this.mpPlayers[0]?.spawnY ?? p0.x;
      } else {
        p0.s = 0;
        p0.k = true;
        this.screenMode = 'menu';
        this.menuId = 30;
        this.menuCursor = 0;
      }
    }

    // 9. Sync local player back into mpPlayers[mpSlot]
    if (this.mpActive && this.mpPlayers[this.mpSlot]) {
      const me = this.mpPlayers[this.mpSlot];
      me.x = p0.w; me.y = p0.x; me.z = p0.y; me.sector = p0.B;
      me.yaw = p0.D; me.pitch = p0.C;
      me.hp = p0.s;
      me.weapon = st.aj;
      me.firePulse = st.bi > 0 ? 1 : 0;
    }
  }

  _scanInteractables(p0) {
    const st = this.state;
    st.n = 0;
    st.nearInteractable = null;
    for (let idx = 0; idx < st.e.length; idx += 1) {
      const prop = st.e[idx];
      if (!prop || !prop.t) continue;
      const dx = (prop.l - p0.w) >> 16;
      const dy = (prop.m - p0.x) >> 16;
      if (dx * dx + dy * dy < 38000) {
        if (prop.s === 11 || prop.s === 12 || (prop.s >= 1 && prop.s <= 5)) {
          st.n = 1;
          st.nearInteractable = { type: 'prop', idx, prop };
          return;
        }
      }
    }
    for (let uid = 1; uid < st.ah; uid += 1) {
      const u = st.i[uid];
      if (u && u.N && u.M === 3 && p0.m === -1) {
        const dx = (u.w - p0.w) >> 16;
        const dy = (u.x - p0.x) >> 16;
        if (dx * dx + dy * dy < 45000) {
          st.n = 2;
          st.nearInteractable = { type: 'mech', idx: uid, unit: u };
          return;
        }
      }
    }
  }

  _triggerInteractable(p0, inter) {
    if (inter.type === 'prop') {
      if (inter.prop.s === 11 || inter.prop.s === 12) {
        this.activeTerminalId = inter.idx;
        this.screenMode = 'menu';
        this.menuId = 25;
        this.menuCursor = 0;
        return;
      }
      // Button/switch: unlock locked doors in state.Q or advance level
      this.audio?.playSfx('door');
      let opened = false;
      for (let sIdx = 0; sIdx < this.state.Q.length; sIdx += 1) {
        if (this.state.Q[sIdx] === 10) {
          this.state.Q[sIdx] = 0;
          opened = true;
        }
      }
      if (!opened && this.currentLevel < 12) {
        this.loadLevel(this.currentLevel + 1, this.mpActive);
      }
    } else if (inter.type === 'mech') {
      p0.m = inter.idx;
      this.audio?.playSfx('menu_ok');
    }
  }

  cycleWeapon() {
    const st = this.state;
    for (let step = 1; step <= 6; step += 1) {
      const cand = ((st.aj - 1 + step) % 6) + 1;
      if (st.by[cand]) {
        st.aj = cand;
        st.aC = 4;
        this.audio?.playSfx('menu_move');
        return;
      }
    }
  }

  _firePlayerWeapon(p0) {
    const st = this.state;
    const w = st.aj;
    if (st.bi > 0 || st.aC > 0) return;
    if (st.l[w] <= 0) {
      if (st.k[w] > 0) {
        const take = Math.min(WEAPON_CLIP_CAP[w], st.k[w]);
        st.l[w] = take;
        st.k[w] -= take;
        st.aC = 4;
      } else {
        this.cycleWeapon();
      }
      return;
    }

    st.l[w] -= 1;
    st.bi = Math.max(2, WEAPON_FIRE_COOLDOWN[w] >> 1);
    st.v = true;
    st.al = 120;
    st.am = 126;
    st.bN = p0.w;
    st.bO = p0.x;
    st.fireLight = 220;
    this.audio?.playWavSlot(Math.min(5, w));

    // Raycast forward from camera
    dirFromAngles(p0.E, p0.C, p0.D);
    const dmg = WEAPON_DAMAGE[w] || 20;
    let bestDist = 4200;
    let hitUnitIdx = -1;
    let hitHead = false;
    let hitPropIdx = -1;

    const segA = { j: p0.w >> 16, k: p0.x >> 16, l: (p0.y - (st.bK << 16)) >> 16 };
    const segB = {
      j: segA.j + Math.trunc((-SIN_TABLE[p0.D] * bestDist) >> 16),
      k: segA.k + Math.trunc((-COS_TABLE[p0.D] * bestDist) >> 16),
      l: segA.l + Math.trunc((SIN_TABLE[(360 - p0.C + 270) % 360] * bestDist) >> 16),
    };

    for (let uIdx = 1; uIdx < st.i.length; uIdx += 1) {
      const u = st.i[uIdx];
      if (!u || !u.N || u.k) continue;
      if (this.mpActive && this.mpMode === 0 && u.mpSlot != null) continue; // Co-op friendly fire off
      const dx = (u.w >> 16) - segA.j;
      const dy = (u.x >> 16) - segA.k;
      const dist = Math.hypot(dx, dy);
      if (dist > bestDist) continue;
      const ux = u.w >> 16;
      const uy = u.x >> 16;
      // Line-sphere / AABB cone check + exact unit AABB test
      const proj = (dx * (-SIN_TABLE[p0.D] / 65536)) + (dy * (-COS_TABLE[p0.D] / 65536));
      if (proj <= 0) continue;
      const perp = Math.hypot(dx - proj * (-SIN_TABLE[p0.D] / 65536), dy - proj * (-COS_TABLE[p0.D] / 65536));
      const hitTol = this.autoAimEnabled ? 72 : 42;
      if (perp <= hitTol) {
        bestDist = proj;
        hitUnitIdx = uIdx;
        hitHead = (p0.C > 272 && dist < 800) || (perp < 16);
      }
    }

    for (let pIdx = 0; pIdx < st.e.length; pIdx += 1) {
      const pr = st.e[pIdx];
      if (!pr || !pr.t || pr.s !== 0) continue; // explosive barrel
      const dx = (pr.l >> 16) - segA.j;
      const dy = (pr.m >> 16) - segA.k;
      const proj = (dx * (-SIN_TABLE[p0.D] / 65536)) + (dy * (-COS_TABLE[p0.D] / 65536));
      if (proj > 0 && proj < bestDist) {
        const perp = Math.hypot(dx - proj * (-SIN_TABLE[p0.D] / 65536), dy - proj * (-COS_TABLE[p0.D] / 65536));
        if (perp < 48) {
          bestDist = proj;
          hitPropIdx = pIdx;
          hitUnitIdx = -1;
        }
      }
    }

    if (hitPropIdx >= 0) {
      const pr = st.e[hitPropIdx];
      pr.t = false;
      this.audio?.playSfx('explosion');
      this._spawnExplosion(pr.l, pr.m, pr.n, pr.q);
    } else if (hitUnitIdx >= 1) {
      const target = st.i[hitUnitIdx];
      const finalDmg = hitHead ? dmg * 2 : dmg;
      target.s -= finalDmg;
      this.score += hitHead ? 50 : 25;
      if (target.s <= 0) {
        target.k = true;
        target.L = target.M === 2 ? 6 : 7;
        target.j = 0;
        this.kills += 1;
        this.score += 150;
        if (target.mpSlot != null && this.mpPlayers[target.mpSlot]) {
          this.mpPlayers[target.mpSlot].deaths += 1;
          this.mpPlayers[this.mpSlot].kills += 1;
          if (this.mpMode === 1 && this.mpPlayers[this.mpSlot].kills >= this.mpTargetLimit) {
            this.mpMatchOver = true;
            this.mpWinnerSlot = this.mpSlot;
          }
        }
      } else {
        target.c = true; // aggro enemy
        target.L = 3;
      }
    }
  }

  _spawnExplosion(x, y, z, sector) {
    this.state.fireLight = 255;
    this.state.bN = x;
    this.state.bO = y;
    for (let idx = 1; idx < this.state.ah; idx += 1) {
      const u = this.state.i[idx];
      if (!u || !u.N || u.k) continue;
      const dx = (u.w - x) >> 16;
      const dy = (u.x - y) >> 16;
      const d2 = dx * dx + dy * dy;
      if (d2 < 250000) {
        u.s -= (250000 - d2) >> 10;
        if (u.s <= 0) {
          u.k = true;
          u.L = 7;
          this.kills += 1;
          this.score += 100;
        }
      }
    }
  }

  // Port of f.java:2834-2854 (is any live unit near door sector)
  _isNearDoorSector(sec) {
    if (this.cutsceneActive) return false;
    const units = this.state.i;
    const cx = (sec.g + sec.d) >> 1;
    const cy = (sec.h + sec.e) >> 1;
    for (let u = 0; u < units.length; u += 1) {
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
        if (pFirst.s === 34) { panelA = pFirst; panelB = pSecond; }
        else if (pFirst.s === 35 || pFirst.s === 36) { panelB = pFirst; panelA = pSecond; }
        else { panelA = pFirst; panelB = pSecond; }
      } else {
        continue;
      }

      const near = this._isNearDoorSector(sec);
      const baseH = bb[sIdx] || 0;

      // Panel B (lower/left)
      let posB;
      let spanB;
      if (panelB.s === 34 || panelB.s === 35) { posB = panelB.m; spanB = 2; }
      else if (panelB.s > 10) { posB = panelB.l; spanB = 2; }
      else { posB = panelB.n; spanB = 1; }

      let minB;
      let maxB;
      if (near) {
        posB -= 1310720;
        if ((posB >> 16) < baseH - spanB * 300) posB = (baseH << 16) - spanB * 19660800;
        minB = posB;
        maxB = posB + spanB * 9830400;
      } else {
        posB += 1310720;
        if ((posB >> 16) > baseH - spanB * 150) posB = (baseH << 16) - spanB * 9830400;
        minB = posB;
        maxB = posB + spanB * 9830400;
      }

      if (panelB.s === 34 || panelB.s === 35) { panelB.i = minB; panelB.f = maxB; panelB.m = posB; }
      else if (panelB.s > 10) { panelB.h = minB; panelB.e = maxB; panelB.l = posB; }
      else { panelB.j = minB; panelB.g = maxB; panelB.n = posB; }

      // Panel A (upper/right)
      let posA;
      let spanA;
      if (panelA.s === 34 || panelA.s === 35) { posA = panelA.m; spanA = 2; }
      else if (panelA.s > 10) { posA = panelA.l; spanA = 2; }
      else { posA = panelA.n; spanA = 1; }

      if (Q[sIdx] >= 0) Q[sIdx] = 0;

      let minA;
      let maxA;
      if (near) {
        posA += 1310720;
        if ((posA >> 16) > baseH) posA = baseH << 16;
        minA = posA;
        maxA = posA + spanA * 9830400;
      } else {
        posA -= 1310720;
        if ((posA >> 16) < baseH - spanA * 150) {
          posA = (baseH << 16) - spanA * 9830400;
          if (Q[sIdx] >= 0) Q[sIdx] = 1;
        }
        minA = posA;
        maxA = posA + spanA * 9830400;
      }

      if (panelA.s === 34 || panelA.s === 35) { panelA.i = minA; panelA.f = maxA; panelA.m = posA; }
      else if (panelA.s > 10) { panelA.h = minA; panelA.e = maxA; panelA.l = posA; }
      else { panelA.j = minA; panelA.g = maxA; panelA.n = posA; }
    }
  }

  _stepPropsAndPickups(p0) {
    const st = this.state;
    this._stepDoors();
    // Check item pickups (medkit/armor/ammo/weapons)
    for (const prop of st.e) {
      if (!prop || !prop.t) continue;
      if (prop.s >= 30 && prop.s <= 40) {
        const dx = (prop.l - p0.w) >> 16;
        const dy = (prop.m - p0.x) >> 16;
        if (dx * dx + dy * dy < 16000) {
          prop.t = false;
          if (prop.s === 30) p0.s = Math.min(100, p0.s + 25);
          else if (prop.s === 31) { st.by[2] = 1; st.k[2] += 16; }
          else if (prop.s === 32) { st.by[3] = 1; st.k[3] += 45; }
          else if (prop.s === 33) { st.by[4] = 1; st.k[4] += 10; }
          else st.k[st.aj] += 20;
          this.score += 50;
          this.audio?.playSfx('pickup');
        }
      }
    }
  }

  _stepProjectiles() {
    // Advance transient spark/tracer slots in state.bE
    for (const b of this.state.bE) {
      if (b[4] > 0) {
        b[0] += b[3];
        b[1] += b[4];
        b[2] += b[5];
        b[4] -= 1;
      }
    }
  }

  _stepUnits(p0) {
    const st = this.state;
    const aggroRangeSq = this.difficulty === 0 ? 700000 : this.difficulty === 1 ? 1100000 : 1500000;
    const dmgScale = this.difficulty === 0 ? 4 : this.difficulty === 1 ? 7 : 11;

    for (let uIdx = 1; uIdx < st.i.length; uIdx += 1) {
      const u = st.i[uIdx];
      if (!u || !u.N) continue;
      if (u.mpSlot != null) {
        // Remote human MP unit driven by snapshots
        stepUnitAnimation(u, true);
        continue;
      }
      if (u.k) {
        stepUnitAnimation(u, true);
        if (u.g > 60) u.N = false;
        continue;
      }

      const dx = (p0.w - u.w) >> 16;
      const dy = (p0.x - u.x) >> 16;
      const d2 = dx * dx + dy * dy;

      if (u.c || d2 < aggroRangeSq) {
        u.c = true;
        // Face player
        const ang = Math.round((Math.atan2(-dx, -dy) * 180) / Math.PI);
        u.D = ((ang % 360) + 360) % 360;
        dirFromAngles(u.E, u.C, u.D);

        if (u.M === 4) {
          // Turret fires if facing active player
          if ((this.tickCount + uIdx) % 14 === 0 && d2 < 850000 && !this.godMode) {
            p0.s -= dmgScale;
            st.aY = 4;
            this.audio?.playSfx('pain');
          }
        } else if (d2 > 55000 && d2 < aggroRangeSq) {
          u.L = 1;
          u.b[0] = -SIN_TABLE[u.D];
          u.b[1] = -COS_TABLE[u.D];
          u.b[2] = 0;
          u.F = 0;
          stepUnitPhysics(u, st);
        } else if (d2 <= 55000) {
          u.L = 3;
          u.b[0] = 0; u.b[1] = 0; u.b[2] = 0;
          stepUnitPhysics(u, st);
          if ((this.tickCount + uIdx) % 16 === 0 && !this.godMode) {
            p0.s -= dmgScale;
            st.aY = 5;
            this.audio?.playSfx('pain');
          }
        }
      } else {
        u.L = 0;
      }
      stepUnitAnimation(u, true);
    }
  }

  // Multiplayer authoritative snapshot packing (host) and application (guest)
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
        if (local) {
          Object.assign(local, sp);
        }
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
        }
      }
    }
  }
}
