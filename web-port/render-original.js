// Exact port of r.java:paint(), v.java menu chrome, b.java Invaders renderer, and 3D viewport blit
import {
  drawLineMIDP,
  drawRectMIDP,
  drawRegionMIDP,
  fillAlphaRectMIDP,
  withMIDPClip,
} from './midp-graphics.js';
import { collectVisibleSectors, renderScene3D, VIEWPORT_H, VIEWPORT_W } from './clone3d-raster.js';
import { projectPoint, transformPointToCamera } from './clone3d-math.js';
import { wrapText } from './clone3d-io.js';

const COLOR_BAR_FILL = '#2f4b23';
const COLOR_BAR_HI = '#6cd94f';
const COLOR_BAR_DARK = '#162410';
const COLOR_BAR_SEL = '#3d7427';
const COLOR_SCANLINE = '#142a0d';

export class OriginalRenderer {
  constructor({ font, images = {}, textPack, cccTable = [] }) {
    this.font = font;
    this.images = images; // { lz, nl, or, or_f, b, ccu }
    this.textPack = textPack;
    this.cccTable = cccTable;

    this.vpCanvas = null;
    this.vpCtx = null;
    this.vpImgData = null;
    this.vpRgba = null;
  }

  _ensureViewportBuffer() {
    if (this.vpCanvas) return;
    if (typeof document !== 'undefined') {
      this.vpCanvas = document.createElement('canvas');
      this.vpCanvas.width = VIEWPORT_W;
      this.vpCanvas.height = VIEWPORT_H;
      this.vpCtx = this.vpCanvas.getContext('2d');
      this.vpImgData = this.vpCtx.createImageData(VIEWPORT_W, VIEWPORT_H);
      this.vpRgba = this.vpImgData.data;
    }
  }

  render(ctx, sim) {
    ctx.imageSmoothingEnabled = false;
    const G = this.textPack ? this.textPack.getG(sim.lang) : [];
    const ui = this.textPack ? this.textPack.getUi(sim.lang) : {};

    // Clear full 240x320 screen
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 0, 240, 320);

    if (sim.screenMode === 'splash') {
      this._renderSplash(ctx, sim);
      return;
    }

    if (sim.screenMode === 'invaders' || sim.menuId === 28) {
      this._renderInvaders(ctx, sim, G, ui);
      return;
    }

    if (sim.screenMode === 'menu') {
      this._renderMenuScreen(ctx, sim, G, ui);
      return;
    }

    // Active 3D game viewport (f.s)
    collectVisibleSectors([126, 127, 120, 121], sim.state.X, sim.state);
    renderScene3D(sim.state);
    this._blitViewport(ctx, sim.state.s);

    // Letterbox bars (r.F)
    if (sim.bannerAlpha > 0) {
      const h = (17 * sim.bannerAlpha) >> 3;
      ctx.fillStyle = '#000000';
      ctx.fillRect(0, 34, 240, h);
      ctx.fillRect(0, 284 - h, 240, h);
    }

    if (sim.cutsceneActive) {
      this._renderHudChrome(ctx, sim, G, ui, true);
      this._renderCutsceneSubtitle(ctx, sim);
      return;
    }

    this._renderMpOverheadTags(ctx, sim);
    this._renderHudChrome(ctx, sim, G, ui, false);

    // Muzzle flash sprite overlay (v.a)
    if (sim.state.v && sim.state.aj !== 0 && sim.state.aj !== 6) {
      this._drawWeaponFlash(ctx, sim);
    }

    // Center crosshair (r.java:1169-1173)
    const p0 = sim.state.i[0];
    if (p0 && p0.m === -1 && sim.state.z === -1) {
      const spread = p0.z || 4;
      ctx.fillStyle = '#d6ffbe';
      ctx.fillRect(120, 160 + spread, 1, 2);
      ctx.fillRect(120, 160 - spread - 1, 1, 2);
      ctx.fillRect(120 + spread, 160, 2, 1);
      ctx.fillRect(120 - spread - 1, 160, 2, 1);
    } else if (sim.state.z >= 0) {
      // Turret remote visor reticle (r.a)
      drawRectMIDP(ctx, 18, 52, 204, 214, 0x39c444);
      drawLineMIDP(ctx, 108, 160, 132, 160, 0x39c444);
      drawLineMIDP(ctx, 120, 148, 120, 172, 0x39c444);
      this.font?.draw(ctx, `${G[57] || 'TURRET'} [0]`, 120, 42, 17);
    }

    // "Press '0'" interact hint (f.n != 0)
    if (sim.state.n !== 0) {
      const prompt = G[26] || "Press '0'";
      fillAlphaRectMIDP(ctx, 60, 260, 120, 18, 175);
      this.font?.draw(ctx, prompt, 120, 262, 17);
    }

    // Squad commands popup (r.ai -> v.b)
    if (sim.squadPopupOpen) {
      this._renderSquadPopup(ctx, sim, G);
    }
  }

  _blitViewport(ctx, fb) {
    this._ensureViewportBuffer();
    if (!this.vpRgba) return;
    const rgba = this.vpRgba;
    for (let i = 0; i < 60000; i += 1) {
      const rgb = fb[i];
      const o = i << 2;
      rgba[o] = (rgb >> 16) & 0xff;
      rgba[o + 1] = (rgb >> 8) & 0xff;
      rgba[o + 2] = rgb & 0xff;
      rgba[o + 3] = 255;
    }
    this.vpCtx.putImageData(this.vpImgData, 0, 0);
    ctx.drawImage(this.vpCanvas, 0, 34);
  }

  _renderSplash(ctx, sim) {
    const img = sim.splashTimer > 14 ? this.images.lz : this.images.nl;
    if (img) {
      const x = Math.trunc((240 - img.width) / 2);
      const y = Math.trunc((320 - img.height) / 2);
      ctx.drawImage(img, x, y);
    } else {
      this.font?.draw(ctx, 'NET LIZARD', 120, 152, 17);
    }
  }

  _renderMenuBackdrop(ctx, sim) {
    const bg = this.images.or;
    if (bg) {
      ctx.drawImage(bg, 0, 0, 240, 320);
    } else {
      ctx.fillStyle = '#091408';
      ctx.fillRect(0, 0, 240, 320);
    }
    const fg = this.images.or_f;
    if (fg && sim.menuId === 0) {
      ctx.drawImage(fg, Math.trunc((240 - fg.width) / 2), 18);
    }
  }

  // Port of v.java bevel cyber bar
  _drawBevelBar(ctx, x, y, w, h, selected = false) {
    ctx.fillStyle = selected ? COLOR_BAR_SEL : COLOR_BAR_FILL;
    ctx.fillRect(x, y, w, h);
    if (selected) {
      ctx.fillStyle = COLOR_SCANLINE;
      for (let sy = y + 2; sy < y + h - 2; sy += 3) {
        ctx.fillRect(x + 2, sy, w - 4, 1);
      }
    }
    drawLineMIDP(ctx, x, y, x + w - 1, y, selected ? 0x9bff75 : 0x6cd94f);
    drawLineMIDP(ctx, x, y, x, y + h - 1, selected ? 0x9bff75 : 0x6cd94f);
    drawLineMIDP(ctx, x, y + h - 1, x + w - 1, y + h - 1, 0x101c0b);
    drawLineMIDP(ctx, x + w - 1, y, x + w - 1, y + h - 1, 0x101c0b);
    if (selected) drawRectMIDP(ctx, x - 1, y - 1, w + 1, h + 1, 0xb8ff8e);
  }

  // Port of v.java:682-694 (left green chamfered HUD health cross box)
  _drawHudHealthIcon(ctx) {
    ctx.fillStyle = '#00be3a';
    ctx.fillRect(1, 290, 27, 27);
    drawRectMIDP(ctx, 1, 290, 27, 27, 0x006d21);
    ctx.fillStyle = '#000000';
    ctx.fillRect(1, 290, 1, 1);
    ctx.fillRect(28, 290, 1, 1);
    ctx.fillRect(1, 317, 1, 1);
    ctx.fillRect(28, 317, 1, 1);
    ctx.fillRect(12, 295, 6, 18);
    ctx.fillRect(6, 301, 18, 6);
  }

  // Port of v.java:521-536 (right green chamfered HUD 3-bullet ammo clip box)
  _drawHudAmmoIcon(ctx) {
    ctx.fillStyle = '#00be3a';
    ctx.fillRect(212, 290, 27, 27);
    drawRectMIDP(ctx, 212, 290, 27, 27, 0x006d21);
    ctx.fillStyle = '#000000';
    ctx.fillRect(212, 290, 1, 1);
    ctx.fillRect(239, 290, 1, 1);
    ctx.fillRect(212, 317, 1, 1);
    ctx.fillRect(239, 317, 1, 1);
    ctx.fillRect(216, 294, 19, 19);
    ctx.fillStyle = '#00be3a';
    ctx.fillRect(222, 294, 1, 19);
    ctx.fillRect(228, 294, 1, 19);
    ctx.fillRect(216, 298, 19, 1);
  }

  // Port of v.java:597-603 (muzzle flash sprite from ccu.png + ccc.png)
  _drawWeaponFlash(ctx, sim) {
    const img = this.images.ccu;
    const row = this.cccTable[sim.state.aj];
    if (!img || !img.width || !row) return;
    const sx = row[0] & 0xff;
    const sy = row[1] & 0xff;
    const sw = Math.max(0, Math.min(row[2] & 0xff, img.width - sx));
    const sh = Math.max(0, Math.min(row[3] & 0xff, img.height - sy));
    if (sw <= 0 || sh <= 0) return;
    const dx = sim.state.al + row[4];
    const dy = sim.state.am + 34 + row[5];
    drawRegionMIDP(ctx, img, sx, sy, sw, sh, 0, dx, dy, 20);
  }

  _renderMenuScreen(ctx, sim, G, ui) {
    this._renderMenuBackdrop(ctx, sim);
    fillAlphaRectMIDP(ctx, 0, 0, 240, 320, sim.menuId === 0 ? 70 : 165);

    if (sim.menuId === 0) {
      // Title screen
      const pulse = (Math.floor(sim.tickCount / 5) % 2) === 0;
      if (pulse) {
        this._drawBevelBar(ctx, 28, 250, 184, 24, true);
        this.font?.draw(ctx, G[49] || 'Press 5 or OK', 120, 255, 17);
      }
      this.font?.draw(ctx, 'NET LIZARD · 2010', 120, 294, 17);
      return;
    }

    // Header title pill
    let title = G[5] || 'CLONE 3D';
    if (sim.menuId === 2) title = G[6] || 'LOCATIONS';
    else if (sim.menuId === 3) title = G[7] || 'OPTIONS';
    else if (sim.menuId === 5) title = G[8] || 'HELP';
    else if (sim.menuId === 6) title = G[9] || 'ABOUT';
    else if (sim.menuId === 9) title = G[5] || 'PAUSE';
    else if (sim.menuId === 10) title = G[68] || 'RECORDS';
    else if (sim.menuId === 25) title = G[56] || 'TERMINAL';
    else if (sim.menuId === 26) title = G[53] || 'SECURITY';
    else if (sim.menuId === 27) title = G[54] || 'DOCUMENTS';
    else if (sim.menuId === 29) title = ui.winTitle || 'VICTORY!';
    else if (sim.menuId === 30) title = ui.loseTitle || 'GAME OVER';

    this._drawBevelBar(ctx, 14, 10, 212, 24, true);
    this.font?.draw(ctx, title.toUpperCase(), 120, 15, 17);

    // Scrollable text pages (Help, About, Documents)
    if (sim.menuId === 5 || sim.menuId === 6 || sim.menuId === 27) {
      const body = sim.menuId === 5
        ? this.textPack.getHelp(sim.lang)
        : sim.menuId === 6
          ? this.textPack.getAbout(sim.lang)
          : (this.textPack.getTgRow(sim.lang, sim.activeDocIdx)?.[0] || '');
      const lines = wrapText(body, this.font, 206, true, true);
      const lineH = Math.max(14, this.font?.lineHeight || 15);
      const visible = 14;
      const start = Math.min(Math.max(0, lines.length - visible), sim.menuScroll);
      fillAlphaRectMIDP(ctx, 10, 42, 220, 236, 185);
      drawRectMIDP(ctx, 10, 42, 219, 235, 0x4b8735);
      withMIDPClip(ctx, 14, 46, 206, 228, () => {
        for (let i = 0; i < visible && start + i < lines.length; i += 1) {
          this.font?.draw(ctx, lines[start + i], 18, 48 + i * lineH, 20);
        }
      });
      // Scrollbar track
      if (lines.length > visible) {
        const trackH = 228;
        const thumbH = Math.max(18, Math.trunc((visible * trackH) / lines.length));
        const thumbY = 46 + Math.trunc((start * (trackH - thumbH)) / Math.max(1, lines.length - visible));
        ctx.fillStyle = COLOR_BAR_DARK;
        ctx.fillRect(222, 46, 4, trackH);
        ctx.fillStyle = COLOR_BAR_HI;
        ctx.fillRect(222, thumbY, 4, thumbH);
      }
      this._renderSoftkeys(ctx, G[23] || 'Back', '');
      return;
    }

    // Local High Scores screen (n=10)
    if (sim.menuId === 10) {
      fillAlphaRectMIDP(ctx, 12, 44, 216, 226, 185);
      drawRectMIDP(ctx, 12, 44, 215, 225, 0x4b8735);
      const recs = sim.records || [];
      if (recs.length === 0) {
        this.font?.draw(ctx, ui.recordsEmpty || 'No records', 120, 140, 17);
      } else {
        for (let i = 0; i < Math.min(10, recs.length); i += 1) {
          const r = recs[i];
          const y = 54 + i * 20;
          this.font?.draw(ctx, `${i + 1}. ${r.name}`, 20, y, 20);
          this.font?.draw(ctx, `${r.score} (L${r.level || 1})`, 220, y, 24);
        }
      }
      this._renderSoftkeys(ctx, G[23] || 'Back', '');
      return;
    }

    // Standard vertical scrollable button list (v.a)
    const items = sim.getCurrentMenuItems(G);
    const maxVisible = 9;
    const rowH = 24;
    let firstIdx = 0;
    if (items.length > maxVisible) {
      firstIdx = Math.max(0, Math.min(items.length - maxVisible, sim.menuCursor - 4));
    }
    const startY = Math.trunc((280 - Math.min(maxVisible, items.length) * rowH) / 2) + 12;

    for (let v = 0; v < Math.min(maxVisible, items.length); v += 1) {
      const idx = firstIdx + v;
      const item = items[idx];
      const y = startY + v * rowH;
      const sel = idx === sim.menuCursor;
      this._drawBevelBar(ctx, 20, y, 200, 21, sel);
      this.font?.draw(ctx, item.label, 120, y + 4, 17);
    }

    if (sim.menuId === 9 && sim.godMode) {
      this.font?.draw(ctx, 'GOD MODE ACTIVE', 120, 276, 17);
    }

    this._renderSoftkeys(ctx, 'OK', sim.menuId === 1 ? '' : (G[23] || 'Back'));
  }

  _renderSoftkeys(ctx, leftLabel, rightLabel) {
    ctx.fillStyle = '#070e05';
    ctx.fillRect(0, 294, 240, 26);
    drawLineMIDP(ctx, 0, 294, 240, 294, 0x3b6c29);
    if (leftLabel) this.font?.draw(ctx, leftLabel, 8, 300, 20);
    if (rightLabel) this.font?.draw(ctx, rightLabel, 232, 300, 24);
  }

  _renderHudChrome(ctx, sim, G, ui, isCutscene) {
    // Top bar (0..34) & bottom bar (284..320) matching r.java:1129-1155
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 0, 240, 34);
    ctx.fillRect(0, 284, 240, 36);
    drawLineMIDP(ctx, 0, 33, 240, 33, 0x264419);
    drawLineMIDP(ctx, 0, 284, 240, 284, 0x264419);

    if (isCutscene) {
      this.font?.draw(ctx, `${G[14] || 'Next'} [5/Space]`, 234, 10, 24);
      return;
    }

    const p0 = sim.state.i[0];
    if (!p0) return;

    // Top bar: Level / Score / Kills or MP Scoreboard
    if (sim.mpActive) {
      const me = sim.mpPlayers[sim.mpSlot];
      const opp = sim.mpPlayers.find((p) => p.slot !== sim.mpSlot);
      this.font?.draw(ctx, `${me?.name || 'P1'}: ${me?.kills ?? 0}`, 6, 9, 20);
      if (sim.mpMode === 1 && opp) {
        this.font?.draw(ctx, `${opp.name}: ${opp.kills ?? 0}/${sim.mpTargetLimit}`, 234, 9, 24);
      } else {
        this.font?.draw(ctx, `MP L${sim.currentLevel} (${sim.mpPlayers.length}P)`, 234, 9, 24);
      }
    } else {
      this.font?.draw(ctx, `LVL ${sim.currentLevel}`, 8, 9, 20);
      this.font?.draw(ctx, `${ui.scoreLabel || 'SCORE'}: ${sim.score}`, 232, 9, 24);
    }

    // Bottom bar: Left health cross + HP; Right ammo + 3-bullet icon (r.java:1132-1155)
    this._drawHudHealthIcon(ctx);
    if (p0.s > 0) {
      this.font?.draw(ctx, `${p0.s}`, 35, 295, 20);
    }

    const w = sim.state.aj;
    if (w !== 0) {
      const ammoStr = `${sim.state.l[w]}/${sim.state.k[w]}`;
      this.font?.draw(ctx, ammoStr, 209, 295, 24);
    }
    this._drawHudAmmoIcon(ctx);

    // Subtle Match Over banner in MP
    if (sim.mpActive && sim.mpMatchOver) {
      fillAlphaRectMIDP(ctx, 22, 110, 196, 60, 200);
      drawRectMIDP(ctx, 22, 110, 195, 59, 0x9bff75);
      const won = sim.mpWinnerSlot === sim.mpSlot;
      const msg = sim.mpWinnerSlot < 0 ? (ui.drawTitle || 'DRAW!') : (won ? (ui.winTitle || 'VICTORY!') : (ui.loseTitle || 'DEFEAT!'));
      this.font?.draw(ctx, msg, 120, 124, 17);
      this.font?.draw(ctx, G[25] || 'Press # for Menu', 120, 146, 17);
    }
  }

  _renderCutsceneSubtitle(ctx, sim) {
    const cur = sim.cutsceneLines[sim.cutsceneLineIdx];
    if (!cur) return;
    const shown = cur.slice(0, Math.max(1, sim.cutsceneCharPos));
    const lines = wrapText(shown, this.font, 224, true, true);
    const boxH = Math.min(72, Math.max(28, lines.length * 14 + 12));
    const boxY = 282 - boxH;
    fillAlphaRectMIDP(ctx, 6, boxY, 228, boxH, 200);
    drawRectMIDP(ctx, 6, boxY, 227, boxH - 1, 0x5bbd45);
    for (let i = 0; i < Math.min(4, lines.length); i += 1) {
      this.font?.draw(ctx, lines[i], 12, boxY + 6 + i * 14, 20);
    }
  }

  _renderSquadPopup(ctx, sim, G) {
    fillAlphaRectMIDP(ctx, 44, 112, 152, 62, 205);
    drawRectMIDP(ctx, 44, 112, 151, 61, 0x9bff75);
    this.font?.draw(ctx, `[1] ${G[27] || 'Follow Me'}${!sim.squadHold ? ' *' : ''}`, 54, 122, 20);
    this.font?.draw(ctx, `[2] ${G[28] || 'Hold Pos'}${sim.squadHold ? ' *' : ''}`, 54, 144, 20);
  }

  _renderMpOverheadTags(ctx, sim) {
    if (!sim.mpActive) return;
    for (const pl of sim.mpPlayers) {
      if (pl.slot === sim.mpSlot) continue;
      const u = sim.state.i.find((ent) => ent && ent.mpSlot === pl.slot);
      if (!u) continue;
      const pt = { j: u.w, k: u.x, l: u.y + (95 << 16), a: 0, b: 0, c: 0, d: 0, e: 0 };
      transformPointToCamera(pt, sim.state);
      if (pt.c <= 0x20000) continue;
      projectPoint(pt, 240 << 16);
      const sx = pt.d;
      const sy = pt.e + 34 - 14;
      if (sx < 10 || sx > 230 || sy < 40 || sy > 278) continue;
      fillAlphaRectMIDP(ctx, sx - 28, sy - 2, 56, 16, 160);
      this.font?.draw(ctx, `${pl.name.slice(0, 8)} ${pl.hp}`, sx, sy, 17);
    }
  }

  // Port of b.java:295-382 (Space Invaders terminal mini-game)
  _renderInvaders(ctx, sim, G, ui) {
    const inv = sim.invaders;
    ctx.fillStyle = '#040a04';
    ctx.fillRect(0, 0, 240, 320);
    drawRectMIDP(ctx, 6, 36, 227, 246, 0x45c44e);

    // Top bar
    this.font?.draw(ctx, `${ui.invadersScore || 'SCORE:'} ${inv.score}`, 10, 10, 20);
    this.font?.draw(ctx, `HP: ${inv.lives}  L${inv.level}`, 230, 10, 24);

    const drawGridSprite = (spriteIdx, cx, cy) => {
      const data = inv.SPRITES[spriteIdx];
      const w = inv.WIDTHS[spriteIdx];
      if (!data || !w) return;
      const h = Math.trunc(data.length / w);
      const halfW = (w * inv.cellW) >> 1;
      const halfH = (h * inv.cellH) >> 1;
      for (let r = 0; r < h; r += 1) {
        for (let c = 0; c < w; c += 1) {
          if (data[r * w + c]) {
            const px = cx + c * inv.cellW - halfW;
            const py = cy + r * inv.cellH - halfH;
            ctx.fillStyle = '#00be3a';
            ctx.fillRect(px, py, inv.cellW, inv.cellH);
            drawRectMIDP(ctx, px, py, inv.cellW - 1, inv.cellH - 1, 0x00531a);
          }
        }
      }
    };

    for (const a of inv.aliens) {
      if (a.alive > 0) drawGridSprite(a.kind, a.x, a.y + 34);
      else if (a.alive < 0) drawGridSprite(3 + (Math.abs(a.alive) & 1), a.x, a.y + 34);
    }
    for (const b of inv.bullets) {
      drawGridSprite(5, b.x, b.y + 34);
    }
    if (inv.playerAlive > 0) {
      drawGridSprite(2, inv.playerX, inv.playerY + 34);
    }

    if (inv.mode === 2) {
      fillAlphaRectMIDP(ctx, 30, 130, 180, 44, 200);
      this.font?.draw(ctx, ui.invadersWin || 'STAGE CLEAR!', 120, 146, 17);
    } else if (inv.mode === 3) {
      fillAlphaRectMIDP(ctx, 30, 130, 180, 44, 200);
      this.font?.draw(ctx, ui.invadersOver || 'GAME OVER', 120, 146, 17);
    }

    this._renderSoftkeys(ctx, '5/Space: Fire', `${G[23] || 'Back'} (#)`);
  }
}
