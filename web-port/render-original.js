// Exact port of r.java:paint(), v.java menu chrome, b.java Invaders renderer, and 3D viewport blit
import {
  drawLineMIDP,
  drawRectMIDP,
  drawRegionMIDP,
  fillAlphaRectMIDP,
  fillTriangleMIDP,
  withMIDPClip,
} from './midp-graphics.js';
import { collectVisibleSectors, renderScene3D, VIEWPORT_H, VIEWPORT_W } from './clone3d-raster.js';
import { projectPoint, transformPointToCamera } from './clone3d-math.js';
import { wrapText } from './clone3d-io.js';

// Exact v.java MIDP 24-bit colors: 48698=0x00be3a, 26112=0x006600, 27937=0x006d21, 30464=0x007700, 65280=0x00ff00, 21760=0x005500
const COLOR_CHROME = '#00be3a';
const COLOR_CHROME_DARK = '#006d21';
const COLOR_SCANLINE = '#006600';
const COLOR_SCROLL_TRACK = '#007700';
const COLOR_BRIGHT = '#00ff00';
const COLOR_POPUP_SEL = '#005500';

// Port of v.java:1155-1186 menu geometry
export function getMenuLayout(itemCount, lineHeight = 14, cursor = 0) {
  const lineH = Math.max(12, lineHeight || 14);
  const C = lineH + 14; // row pitch (~28px)
  const D = lineH + 8;  // cyber bar height (~22px)
  const P = (C - D) >> 1;
  const O = (C - lineH) >> 1;
  const J = 210;
  const H = Math.max(1, Math.min(itemCount, Math.floor(J / C)));
  const Q = 160 - ((H * C) >> 1);
  let firstIdx = 0;
  if (itemCount > H) {
    firstIdx = Math.max(0, Math.min(itemCount - H, cursor - (H >> 1)));
  }
  return { lineH, C, D, P, O, H, Q, firstIdx };
}

export function getSquadPopupLayout(font, G) {
  const lineH = Math.max(12, font?.bHeight?.() || 14);
  const C = lineH + 14;
  const rowH = Math.max(18, (C >> 1) + (C >> 2));
  const w5 = font ? font.measure(G?.[5] || 'Clone 3D') : 60;
  const w14 = font ? font.measure(G?.[14] || 'Next') : 44;
  const w27 = font ? font.measure(G?.[27] || 'Follow me') : 72;
  const w28 = font ? font.measure(G?.[28] || 'Hold pos') : 64;
  const S = Math.max(108, w5, w14, w27, w28) + 28;
  return { lineH, rowH, S, top: 34 };
}

export function getSquadPopupHitTest(font, G, x, y) {
  const { rowH, S, top } = getSquadPopupLayout(font, G);
  if (x < 0 || x > S || y < top || y >= top + rowH * 3) return null;
  const row = Math.floor((y - top) / rowH);
  return { row };
}

export function getMenuHitTest(sim, textPack, font, x, y) {
  if (!sim || sim.screenMode !== 'menu') return null;
  if (sim.menuId === 0) return { zone: 'title', action: 'ok' };

  // Bottom softkey bar (y = 286..320)
  if (y >= 286) {
    if (x >= 130 && sim.menuId > 1) return { zone: 'softkey_right', action: 'back' };
    if (x < 130 && sim.menuId !== 5 && sim.menuId !== 6 && sim.menuId !== 10 && sim.menuId !== 27) {
      return { zone: 'softkey_left', action: 'ok' };
    }
    return null;
  }

  // Scrollable text pages (Help 5, About 6, Documents 27)
  if (sim.menuId === 5 || sim.menuId === 6 || sim.menuId === 27) {
    if (y >= 34 && y < 160) return { zone: 'scroll_up', action: 'up' };
    if (y >= 160 && y < 286) return { zone: 'scroll_down', action: 'down' };
    return null;
  }

  // Records screen (10)
  if (sim.menuId === 10) return null;

  const G = textPack ? textPack.getG(sim.lang) : [];
  const items = sim.getCurrentMenuItems(G);
  const lineH = font?.bHeight?.() || 14;
  const { C, H, Q, firstIdx } = getMenuLayout(items.length, lineH, sim.menuCursor);

  if (firstIdx > 0 && y >= Q - 18 && y < Q && x >= 95 && x <= 145) {
    return { zone: 'arrow_up', action: 'up' };
  }
  if (firstIdx + H < items.length && y >= Q + H * C && y <= Q + H * C + 18 && x >= 95 && x <= 145) {
    return { zone: 'arrow_down', action: 'down' };
  }

  if (y >= Q && y < Q + H * C) {
    const v = Math.floor((y - Q) / C);
    const idx = firstIdx + v;
    if (idx >= 0 && idx < items.length) {
      return { zone: 'row', index: idx, item: items[idx], isRightHalf: x >= 140 };
    }
  }
  return null;
}

export class OriginalRenderer {
  constructor({ font, images = {}, textPack, cccTable = [] }) {
    this.font = font;
    this.images = images; // { fnt, lz, nl, or, or_f, b, ccu }
    this.textPack = textPack;
    this.cccTable = cccTable;

    this.vpCanvas = null;
    this.vpCtx = null;
    this.vpImgData = null;
    this.vpRgba = null;

    this.slideAnim = new Int8Array(32); // v.x[var4] 0..8
    this.visorFlash = 0; // r.k low-HP red flash counter
    this.squadCursor = 1; // v.o in squad popup
    this.letterboxF = 0; // r.F cutscene letterbox bars (0..8)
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

    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 0, 240, 320);

    if (sim.screenMode === 'splash') {
      this._renderSplash(ctx, sim);
      return;
    }

    if (sim.screenMode === 'loading') {
      this._renderLoading(ctx, sim, G);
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

    const p0 = sim.state.i[0];

    // Hit damage red flash on foot (state.aY) inside 3D viewport
    if (p0 && p0.m === -1 && sim.state.z === -1 && sim.state.aY > 0) {
      const alpha = Math.min(130, sim.state.aY * 22);
      fillAlphaRectMIDP(ctx, 0, 34, 240, 250, alpha, 0xff0000);
    }

    // Muzzle flash sprite overlay (v.a / r.java:1141-1148), clipped to 3D viewport
    if (!sim.cutsceneActive && p0 && p0.m === -1 && sim.state.z === -1 && sim.state.v && sim.state.aj !== 0 && sim.state.aj !== 6) {
      withMIDPClip(ctx, 0, 34, 240, 250, () => {
        this._drawWeaponFlash(ctx, sim);
      });
    }

    // Letterbox bars (r.F: ramps 0..8 during u.a cutscenes)
    if (sim.cutsceneActive) {
      if (this.letterboxF < 8) this.letterboxF += 1;
    } else if (this.letterboxF > 0) {
      this.letterboxF -= 1;
    }
    const lbAlpha = Math.max(sim.bannerAlpha || 0, this.letterboxF);
    if (lbAlpha > 0) {
      const h = (17 * lbAlpha) >> 3;
      ctx.fillStyle = '#000000';
      ctx.fillRect(0, 34, 240, h);
      ctx.fillRect(0, 284 - h, 240, h);
    }

    if (sim.cutsceneActive) {
      this._renderHudChrome(ctx, sim, G, ui, true);
      this._renderCutsceneSubtitle(ctx, sim);
      return;
    }

    // MP overhead nametags clipped to 3D viewport
    withMIDPClip(ctx, 0, 34, 240, 250, () => {
      this._renderMpOverheadTags(ctx, sim);
    });

    // Mech & Turret HUD visor (r.java:667-720) vs standard soldier HUD (r.java:1122-1174)
    if (p0 && (p0.m !== -1 || sim.state.z !== -1)) {
      this._renderMechTurretHud(ctx, sim, G);
    } else {
      this._renderHudChrome(ctx, sim, G, ui, false);
      if (p0) {
        const spread = p0.z || 4;
        ctx.fillStyle = '#ffffff';
        ctx.fillRect(120, 160 + spread, 1, 2);
        ctx.fillRect(120, 160 - spread - 1, 1, 2);
        ctx.fillRect(120 + spread, 160, 2, 1);
        ctx.fillRect(120 - spread - 1, 160, 2, 1);
      }
    }

    // "Press '0'" interact hint (r.java:1161-1163 + nearInteractable terminal/mech)
    if (sim.state.n !== 0 || sim.state.nearInteractable) {
      const prompt = G[26] || "press '0'";
      const lineH = this.font?.bHeight?.() || 14;
      fillAlphaRectMIDP(ctx, 48, 286 - lineH - 6, 144, lineH + 5, 185);
      this.font?.draw(ctx, prompt, 120, 286 - lineH - 3, 17);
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

  // Port of r.java:1077-1089
  _renderSplash(ctx, sim) {
    const img = sim.splashTimer > 14 ? this.images.lz : this.images.nl;
    if (img) {
      const x = Math.trunc((240 - img.width) / 2);
      const y = Math.trunc((320 - img.height) / 2);
      ctx.drawImage(img, x, y);
    } else {
      this.font?.draw(ctx, 'NET LIZARD', 120, 152, 17);
    }
    const pct = Math.max(0, Math.min(100, Math.round(((28 - (sim.splashTimer || 0)) / 28) * 100)));
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(30, 302, 180, 1);
    ctx.fillStyle = COLOR_BRIGHT;
    ctx.fillRect(30, 300, Math.trunc((180 * pct) / 100), 5);
  }

  // Port of v.java:328-373 (loading screen with hh.png hint + level band + progress bar)
  _renderLoading(ctx, sim, G) {
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 0, 240, 320);
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(0, 34, 240, 1);
    ctx.fillRect(0, 286, 240, 1);

    const lineH = this.font?.bHeight?.() || 14;
    const hints = this.textPack ? this.textPack.getHints(sim.lang) : [];
    const hintText = sim.loadingHint || hints[(Math.max(1, sim.currentLevel || 1) - 1) % Math.max(1, hints.length)] || '';
    if (hintText) {
      const lines = wrapText(hintText, this.font, 232, true, true);
      for (let i = 0; i < lines.length; i += 1) {
        this.font?.draw(ctx, lines[i], 120, 37 + i * lineH, 17);
      }
    }

    const lvl = sim.currentLevel || 1;
    const lvlName = lvl === 11
      ? (G[60] || '11. Exit')
      : lvl === 12
        ? (G[10] || 'Epilogue')
        : (G[30 + lvl] || `Level ${lvl}`);
    const bandY = (320 - lineH) >> 1;
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, bandY - 2, 240, lineH + 4);
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(0, bandY - 2, 240, 1);
    ctx.fillRect(0, bandY + lineH + 2, 240, 1);
    this.font?.draw(ctx, lvlName, 120, bandY, 17);

    const pct = Math.max(0, Math.min(100, sim.loadingProgress ?? 50));
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(30, 302, 180, 2);
    ctx.fillStyle = COLOR_BRIGHT;
    ctx.fillRect(30, 300, Math.trunc((180 * pct) / 100), 6);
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
      // r.java:1058: bottom centered logo at y = 320 - (h + 5)
      ctx.drawImage(fg, (240 - fg.width) >> 1, 320 - (fg.height + 5));
    }
  }

  // Port of v.java:466-482 & 696-704 (chamfered green cyber bar)
  _drawCyberBar(ctx, y, w, h, slide = 0) {
    const halfH = h >> 1;
    const rx = slide + w;
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(0, y, rx, h);
    ctx.fillStyle = '#000000';
    ctx.fillRect(slide + 10, y + 1, Math.max(0, w - 10), Math.max(0, h - 2));

    drawLineMIDP(ctx, rx, y + h - 1, rx + halfH, y + h - halfH - 1, COLOR_CHROME);
    drawRectMIDP(ctx, rx, y, halfH, halfH, COLOR_CHROME);
    ctx.fillStyle = '#000000';
    ctx.fillRect(rx, y + 1, halfH, Math.max(0, halfH - 2));

    ctx.fillStyle = COLOR_CHROME;
    let bw = halfH;
    let by = y + h - halfH - 1;
    while (bw >= 0) {
      ctx.fillRect(rx, by, bw, 1);
      by += 1;
      bw -= 1;
    }
  }

  // Port of v.java:509-519 (horizontal green scanline highlight behind active row)
  _drawRowScanlines(ctx, y, rowH) {
    ctx.fillStyle = COLOR_SCANLINE;
    for (let i = 0; i < rowH; i += 2) {
      ctx.fillRect(0, y + i, 240, 1);
    }
  }

  // Port of v.java:682-694 (left green chamfered HUD health cross box)
  _drawHudHealthIcon(ctx) {
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(1, 290, 27, 27);
    drawRectMIDP(ctx, 1, 290, 27, 27, COLOR_CHROME_DARK);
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
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(212, 290, 27, 27);
    drawRectMIDP(ctx, 212, 290, 27, 27, COLOR_CHROME_DARK);
    ctx.fillStyle = '#000000';
    ctx.fillRect(212, 290, 1, 1);
    ctx.fillRect(239, 290, 1, 1);
    ctx.fillRect(212, 317, 1, 1);
    ctx.fillRect(239, 317, 1, 1);
    ctx.fillRect(216, 294, 19, 19);
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(222, 294, 1, 19);
    ctx.fillRect(228, 294, 1, 19);
    ctx.fillRect(216, 298, 19, 1);
  }

  // Port of v.java:597-603 (muzzle flash sprite from ccu.png + ccc.png anchored to state.al/am)
  _drawWeaponFlash(ctx, sim) {
    const img = this.images.ccu;
    const table = (this.cccTable && this.cccTable.length) ? this.cccTable : (sim.cccTable || []);
    const row = table[sim.state.aj];
    if (!img || !img.width || !row) return;
    const sx = row[0] & 0xff;
    const sy = row[1] & 0xff;
    const sw = Math.max(0, Math.min(row[2] & 0xff, img.width - sx));
    const sh = Math.max(0, Math.min(row[3] & 0xff, img.height - sy));
    if (sw <= 0 || sh <= 0) return;
    const dx = (sim.state.al | 0) + row[4];
    const dy = (sim.state.am | 0) + 34 + row[5];
    drawRegionMIDP(ctx, img, sx, sy, sw, sh, 0, dx, dy, 20);
  }

  _renderMenuScreen(ctx, sim, G, ui) {
    this._renderMenuBackdrop(ctx, sim);

    if (sim.menuId === 0) {
      // Title screen (r.java:1045-1071): or.png + or_f.png + flashing "Press 5 or OK"
      const pulse = (Math.floor(sim.tickCount / 4) % 2) === 0;
      const lineH = this.font?.bHeight?.() || 14;
      if (pulse) {
        const msg = G[49] || 'Press 5 or OK';
        const mw = this.font ? this.font.measure(msg) : 110;
        const my = (320 - lineH) >> 1;
        fillAlphaRectMIDP(ctx, ((240 - mw) >> 1) - 6, my - 3, mw + 12, lineH + 6, 155);
        this.font?.draw(ctx, msg, 120, my, 17);
      }
      return;
    }

    // Darken backdrop cleanly for menu legibility (r.java:1100-1102)
    fillAlphaRectMIDP(ctx, 0, 0, 240, 320, 215);

    let title = G[5] || 'Clone 3D';
    if (sim.menuId === 2) title = G[6] || 'Locations';
    else if (sim.menuId === 3) title = G[7] || 'Options';
    else if (sim.menuId === 5) title = G[8] || 'Help';
    else if (sim.menuId === 6) title = G[9] || 'About';
    else if (sim.menuId === 9) title = G[5] || 'Pause';
    else if (sim.menuId === 10) title = G[68] || 'Records';
    else if (sim.menuId === 25) title = G[56] || 'Terminal';
    else if (sim.menuId === 26) title = G[53] || 'Security';
    else if (sim.menuId === 27) title = G[54] || 'Documents';
    else if (sim.menuId === 29) title = ui.winTitle || 'VICTORY!';
    else if (sim.menuId === 30) title = ui.loseTitle || 'GAME OVER';

    const lineH = this.font?.bHeight?.() || 14;

    // Scrollable text pages (v.java:538-578 — Help 5, About 6, Documents 27)
    if (sim.menuId === 5 || sim.menuId === 6 || sim.menuId === 27) {
      const body = sim.menuId === 5
        ? this.textPack.getHelp(sim.lang)
        : sim.menuId === 6
          ? this.textPack.getAbout(sim.lang)
          : (this.textPack.getTgRow(sim.lang, sim.activeDocIdx)?.join('\n') || '');
      const lines = wrapText(body, this.font, 218, true, true);
      const textRowH = lineH + 4;
      const visible = Math.max(1, Math.floor(230 / textRowH));
      const Q = 160 - ((visible * textRowH) >> 1);
      const maxStart = Math.max(0, lines.length - visible);
      const start = Math.min(maxStart, Math.max(0, sim.menuScroll));

      // Scanline overlay over 34..286
      ctx.fillStyle = '#000000';
      for (let sy = 0; sy < 252; sy += 2) {
        ctx.fillRect(0, 34 + sy, 240, 1);
      }

      // Header cyber bar
      const barH = lineH + 8;
      const barTop = Math.max(6, (34 - barH) >> 1);
      this._drawCyberBar(ctx, barTop, 190, barH, 0);
      this.font?.draw(ctx, title, 100, barTop + ((barH - lineH) >> 1), 17);

      ctx.fillStyle = COLOR_CHROME;
      ctx.fillRect(0, 34, 240, 1);
      ctx.fillRect(0, 286, 240, 1);

      withMIDPClip(ctx, 4, 38, 224, 244, () => {
        for (let i = 0; i < visible && start + i < lines.length; i += 1) {
          const line = lines[start + i];
          const py = Q + i * textRowH + ((textRowH - lineH) >> 1);
          if (line.length > 0 && line[0] === '|') {
            this.font?.draw(ctx, line.slice(1), 116, py, 17);
          } else {
            this.font?.draw(ctx, line, 10, py, 20);
          }
        }
      });

      if (lines.length > visible) {
        const trackH = 320 - (Q << 1);
        const thumbH = Math.max(14, Math.trunc((visible * trackH) / lines.length));
        const thumbY = Q + Math.trunc((start * (trackH - thumbH)) / Math.max(1, lines.length - visible));
        ctx.fillStyle = COLOR_SCROLL_TRACK;
        ctx.fillRect(233, Q, 5, trackH);
        ctx.fillStyle = COLOR_BRIGHT;
        ctx.fillRect(233, thumbY, 5, thumbH);
      }

      this._renderSoftkeys(ctx, '', G[23] || 'Back');
      return;
    }

    // Header bar (0..34)
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 0, 240, 34);
    this.font?.draw(ctx, title, 120, (34 - lineH) >> 1, 17);
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(0, 34, 240, 1);
    ctx.fillRect(0, 286, 240, 1);

    // Local High Scores screen (n=10)
    if (sim.menuId === 10) {
      fillAlphaRectMIDP(ctx, 10, 42, 220, 236, 185);
      drawRectMIDP(ctx, 10, 42, 219, 235, COLOR_CHROME);
      const recs = sim.records || [];
      if (recs.length === 0) {
        this.font?.draw(ctx, ui.recordsEmpty || 'No records', 120, 148, 17);
      } else {
        for (let i = 0; i < Math.min(10, recs.length); i += 1) {
          const r = recs[i];
          const y = 50 + i * 22;
          if ((i & 1) === 0) {
            fillAlphaRectMIDP(ctx, 14, y - 2, 212, 19, 90);
          }
          this.font?.draw(ctx, `${i + 1}. ${r.name}`, 18, y, 20);
          this.font?.draw(ctx, `${r.score} (L${r.level || 1})`, 222, y, 24);
        }
      }
      this._renderSoftkeys(ctx, '', G[23] || 'Back');
      return;
    }

    // Standard v.java vertical scrollable cyber-bar button list
    const items = sim.getCurrentMenuItems(G);
    const { C, D, P, O, H, Q, firstIdx } = getMenuLayout(items.length, lineH, sim.menuCursor);

    for (let v = 0; v < H; v += 1) {
      const idx = firstIdx + v;
      const item = items[idx];
      const rowY = Q + v * C;
      const sel = idx === sim.menuCursor;

      if (sel) {
        this._drawRowScanlines(ctx, rowY, C);
        if (this.slideAnim[idx] < 8) this.slideAnim[idx] += 2;
      } else if (this.slideAnim[idx] > 0) {
        this.slideAnim[idx] -= 2;
      }

      const slide = sel ? 10 : 0;
      this._drawCyberBar(ctx, rowY + P, 180, D, slide);

      const tw = this.font ? this.font.measure(item.label) : 80;
      const centeredX = Math.max(slide + 14, ((240 - tw) >> 1) - 10);
      const anim = Math.max(0, Math.min(8, this.slideAnim[idx] || 0));
      let tx = 20 + (((centeredX - 20) * anim) >> 3);
      if (tx + tw > slide + 178) tx = Math.max(slide + 12, slide + 178 - tw);
      this.font?.draw(ctx, item.label, tx, rowY + O, 20);
    }

    // Up / Down scroll indicator triangles (v.java:498-505)
    if (firstIdx > 0) {
      fillTriangleMIDP(ctx, 115, Q - 2, 125, Q - 2, 120, Q - 10, COLOR_CHROME);
    }
    if (firstIdx + H < items.length) {
      const botY = Q + H * C;
      fillTriangleMIDP(ctx, 115, botY + 2, 125, botY + 2, 120, botY + 10, COLOR_CHROME);
    }

    if (sim.menuId === 9 && sim.godMode) {
      this.font?.draw(ctx, 'GOD MODE ACTIVE', 120, 272, 17);
    }

    const rightSoft = sim.menuId === 1 ? '' : (sim.menuId === 2 ? (G[23] || 'Back') : (G[23] || 'Back'));
    const leftSoft = sim.menuId === 29 || sim.menuId === 30 ? 'OK' : 'OK';
    this._renderSoftkeys(ctx, leftSoft, rightSoft);
  }

  _renderSoftkeys(ctx, leftLabel, rightLabel) {
    const lineH = this.font?.bHeight?.() || 14;
    const y = 320 - ((34 + lineH) >> 1);
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 287, 240, 33);
    if (leftLabel) this.font?.draw(ctx, leftLabel, 4, y, 20);
    if (rightLabel) this.font?.draw(ctx, rightLabel, 236, y, 24);
  }

  // Port of r.java:667-720 (Mech & Turret HUD visor with segmented health bar & low-HP red flash)
  _renderMechTurretHud(ctx, sim, G) {
    const p0 = sim.state.i[0];
    const isTurret = sim.state.z !== -1;
    const visUnit = isTurret ? p0 : (sim.state.i[p0.m] || p0);
    const hp = Math.max(0, Math.min(1024, visUnit?.s ?? 0));

    if (!isTurret && hp < 120) {
      this.visorFlash -= 1;
      if (this.visorFlash < 0) this.visorFlash = 2;
    } else {
      this.visorFlash = 0;
    }

    const barCol = this.visorFlash !== 0 ? '#ff0000' : '#000000';
    ctx.fillStyle = barCol;
    ctx.fillRect(0, 284, 240, 36);
    ctx.fillRect(0, 0, 240, 34);
    ctx.fillStyle = COLOR_BRIGHT;
    ctx.fillRect(0, 284, 240, 1);
    ctx.fillRect(0, 34, 240, 1);

    // Visor corner reticle brackets (r.java:683-691)
    const spread = 6 + (p0?.z || 0);
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(120 - 5 - spread, 160 - spread, 5, 1);
    ctx.fillRect(120 - spread, 160 - 5 - spread, 1, 5);
    ctx.fillRect(120 + spread, 160 - spread, 5, 1);
    ctx.fillRect(120 + spread, 160 - 5 - spread, 1, 5);
    ctx.fillRect(120 - 5 - spread, 160 + spread, 5, 1);
    ctx.fillRect(120 - spread, 160 + spread, 1, 5);
    ctx.fillRect(120 + spread, 160 + spread, 5, 1);
    ctx.fillRect(120 + spread, 160 + spread, 1, 5);

    const lineH = this.font?.bHeight?.() || 14;
    if (sim.state.z !== -1) {
      const label = `${G[57] || 'Turret'} ${sim.state.z} [0]`;
      this.font?.draw(ctx, label, 120, (34 - lineH) >> 1, 17);
    } else {
      // Top bar Mech label + bottom segmented dual health bar (r.java:696-711)
      this.font?.draw(ctx, `MECH [0]`, 120, (34 - lineH) >> 1, 17);
      const rCol = Math.max(0, Math.min(255, (1024 - hp) >> 2));
      const gCol = Math.max(0, Math.min(255, (hp - 1) >> 2));
      ctx.fillStyle = `rgb(${rCol},${gCol},0)`;
      let segs = hp >> 6;
      if ((hp & 1023) !== 0) segs += 1;
      for (let k = 0; k < segs; k += 1) {
        ctx.fillRect(120 + (k << 3), 295, 7, 17);
        ctx.fillRect(120 - (k << 3), 295, 7, 17);
      }
      const px = (128 * hp) >> 10;
      ctx.fillStyle = barCol;
      ctx.fillRect(120 + px, 295, Math.max(0, 128 - px), 17);
      ctx.fillRect(120 - 128 + 7, 295, Math.max(0, 128 - px), 17);
    }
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

    if (sim.mpActive) {
      const me = sim.mpPlayers[sim.mpSlot];
      const opp = sim.mpPlayers.find((p) => p.slot !== sim.mpSlot);
      const rightX = this.images.b ? 240 - this.images.b.width - 4 : 234;
      const topY = (34 - (this.font?.bHeight?.() || 14)) >> 1;
      this.font?.draw(ctx, `${me?.name || 'P1'}: ${me?.kills ?? 0}`, 6, topY, 20);
      if (sim.mpMode === 1 && opp) {
        this.font?.draw(ctx, `${opp.name}: ${opp.kills ?? 0}/${sim.mpTargetLimit}`, rightX, topY, 24);
      } else {
        this.font?.draw(ctx, `MP L${sim.currentLevel} (${sim.mpPlayers.length}P)`, rightX, topY, 24);
      }
      if (this.images.b) {
        ctx.drawImage(this.images.b, 240 - this.images.b.width, (34 - this.images.b.height) >> 1);
      }
    } else {
      this.font?.draw(ctx, `LVL ${sim.currentLevel}`, 8, 9, 20);
      this.font?.draw(ctx, `${ui.scoreLabel || 'SCORE'}: ${sim.score}`, 232, 9, 24);
    }

    // Bottom bar: Left health cross + HP; Right ammo + 3-bullet icon (r.java:1132-1155)
    const lineH = this.font?.bHeight?.() || 14;
    this._drawHudHealthIcon(ctx);
    if (p0.s > 0) {
      this.font?.draw(ctx, `${p0.s}`, 35, 320 - ((34 + lineH) >> 1), 20);
    }

    const w = sim.state.aj;
    if (w !== 0) {
      const ammoStr = `${sim.state.l[w]}/${sim.state.k[w]}`;
      this.font?.draw(ctx, ammoStr, 209, 286 + ((34 - lineH) >> 1), 24);
    }
    this._drawHudAmmoIcon(ctx);

    if (sim.mpActive && sim.mpMatchOver) {
      fillAlphaRectMIDP(ctx, 22, 110, 196, 60, 200);
      drawRectMIDP(ctx, 22, 110, 195, 59, 0x9bff75);
      const won = sim.mpWinnerSlot === sim.mpSlot;
      const msg = sim.mpWinnerSlot < 0 ? (ui.drawTitle || 'DRAW!') : (won ? (ui.winTitle || 'VICTORY!') : (ui.loseTitle || 'DEFEAT!'));
      this.font?.draw(ctx, msg, 120, 124, 17);
      this.font?.draw(ctx, G[25] || 'Press # for Menu', 120, 146, 17);
    }
  }

  // Port of v.java:605-660 (v.c cutscene subtitle box at bottom y=269..320, wraps full paragraph first)
  _renderCutsceneSubtitle(ctx, sim) {
    if (sim.subtitleActive === false) return;
    const cur = sim.cutsceneLines[sim.cutsceneLineIdx];
    if (!cur) return;
    const lineH = this.font?.bHeight?.() || 14;
    const fullLines = wrapText(cur, this.font, 228, true, true);
    const maxVis = Math.max(2, Math.floor(51 / lineH));

    // Reveal characters across wrapped lines without mid-word jumping
    let rem = Math.max(1, sim.cutsceneCharPos);
    const visibleSlices = [];
    let lastActiveLine = 0;
    for (let i = 0; i < fullLines.length; i += 1) {
      const ln = fullLines[i];
      if (rem <= 0) break;
      if (rem >= ln.length) {
        visibleSlices.push(ln);
        rem -= ln.length + 1;
        lastActiveLine = i;
      } else {
        visibleSlices.push(ln.slice(0, rem));
        lastActiveLine = i;
        rem = 0;
      }
    }

    const startLine = Math.max(0, lastActiveLine - (maxVis - 1));
    const boxY = 266;
    const boxH = 54;
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, boxY, 240, boxH);
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(0, boxY, 240, 1);
    for (let i = 0; i < maxVis && startLine + i < visibleSlices.length; i += 1) {
      this.font?.draw(ctx, visibleSlices[startLine + i], 6, 269 + i * lineH, 20);
    }
  }

  // Port of v.java:580-595 (v.b squad command popup anchored at top-left (0, 34))
  _renderSquadPopup(ctx, sim, G) {
    const { lineH, rowH, S, top } = getSquadPopupLayout(this.font, G);
    const selRow = sim.squadHold ? 2 : 1;
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, top, S, rowH * 3);
    drawRectMIDP(ctx, 0, top + rowH * selRow, S - 1, rowH, COLOR_BRIGHT);
    ctx.fillStyle = COLOR_POPUP_SEL;
    ctx.fillRect(2, top + 2 + rowH * selRow, S - 4, rowH - 3);

    const textOffY = top + ((rowH - lineH) >> 1);
    this.font?.draw(ctx, `[0] ${G[14] || 'Next'}`, S >> 1, textOffY, 17);
    this.font?.draw(ctx, `[1] ${G[27] || 'Follow me'}`, S >> 1, textOffY + rowH, 17);
    this.font?.draw(ctx, `[2] ${G[28] || 'Hold pos'}`, S >> 1, textOffY + rowH * 2, 17);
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

  // Port of b.java:298-382 (Space Invaders terminal mini-game)
  _renderInvaders(ctx, sim, G, ui) {
    const inv = sim.invaders;
    const lineH = this.font?.bHeight?.() || 14;
    ctx.fillStyle = '#000000';
    ctx.fillRect(0, 0, 240, 320);
    ctx.fillStyle = COLOR_CHROME;
    ctx.fillRect(0, 34, 240, 1);
    ctx.fillRect(0, 286, 240, 1);

    this.font?.draw(ctx, `${ui.invadersScore || 'SCORE:'} ${inv.score}`, 6, (34 - lineH) >> 1, 20);
    this.font?.draw(ctx, `HP:${inv.lives} L${inv.level}`, 234, (34 - lineH) >> 1, 24);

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
            ctx.fillStyle = COLOR_CHROME;
            ctx.fillRect(px, py, inv.cellW, inv.cellH);
            drawRectMIDP(ctx, px, py, inv.cellW, inv.cellH, 0x00531a);
          }
        }
      }
    };

    withMIDPClip(ctx, 0, 35, 240, 250, () => {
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
    });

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
