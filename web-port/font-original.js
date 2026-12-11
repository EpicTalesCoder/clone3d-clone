// Exact port of n.java:18-386 (NET Lizard fnt.png + cf.png bitmap font) with VI NFD diacritics
import { s8, u8, withMIDPClip } from './midp-graphics.js';

const COMBINING_MARK_RE = /^[\u0300-\u036f]$/;

// Extended Latin lookup table from n.java:24
const EXT_LATIN_TABLE = [
  0, 4, 0, 0, 0, 0, 0, 0, 0, 8, 0, 0, 0, 10, 0, 0, 0, 0, 0, 12, 0, 0, 2, 0, 0, 0, 16, 0, 3, 17, 0, 1,
  0, -4, 0, 0, 0, 0, 0, 0, 0, -8, 0, 0, 0, -10, 0, 0, 0, 0, 0, -12, 0, 0, -2, 0, 0, 0, -16, 0, -3, -17, -1, 0,
  0, 0, 5, -5, 19, -19, 20, -20, 0, 0, 0, 0, 6, -6, 7, -7, 0, 0, 0, 0, 0, 0, 0, 0, 21, -21, 9, -9, 0, 0, 0, 0,
  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
  0, 22, -22, 23, -23, 0, 0, 11, -11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 13, -13, 24, -24, 0, 0, 0, 0,
  14, -14, 0, 0, 15, -15, 0, 0, 0, 0, 0, 0, 0, 0, 27, -27, 0, 0, 0, 0, 0, 0, 0, 0, 0, 25, -25, 26, -26, 18, -18, 0,
  0, 0,
];

// Crisp 1px-black-outlined #00ff00 pixel masks matching fnt.png aesthetic for VI diacritics
const DIACRITIC_PIXELS = {
  '\u0302': [[0, 1], [-1, 2], [1, 2]],       // Circumflex ^
  '\u0306': [[-1, 1], [1, 1], [0, 2]],       // Breve u
  '\u0301': [[1, 0], [0, 1]],                // Acute '
  '\u0300': [[-1, 0], [0, 1]],               // Grave `
  '\u0303': [[-2, 1], [-1, 0], [0, 1], [1, 0]], // Tilde ~
  '\u0309': [[0, 0], [1, 0], [1, 1], [0, 2]], // Hook above ?
  '\u031b': [[0, 0], [1, 0], [0, 1]],        // Horn ,
  '\u0323': [[0, 0]],                        // Dot below .
};

function tokenizeClusters(text) {
  const clusters = [];
  for (const ch of String(text).normalize('NFD')) {
    if (COMBINING_MARK_RE.test(ch) && clusters.length > 0) {
      clusters[clusters.length - 1].marks.push(ch);
      continue;
    }
    if (ch === 'Đ' || ch === 'đ') {
      clusters.push({ base: 'D', marks: ['dbar'] });
    } else if (ch === '·' || ch === '•' || ch === '–' || ch === '—') {
      clusters.push({ base: '-', marks: [] });
    } else if (ch === 'Ё') {
      clusters.push({ base: 'Е', marks: [] });
    } else if (ch === 'ё' || ch === '¸') {
      clusters.push({ base: 'е', marks: [] });
    } else {
      clusters.push({ base: ch, marks: [] });
    }
  }
  return clusters;
}

function drawOutlinedPixels(ctx, originX, originY, pixels) {
  if (!ctx.fillRect || pixels.length === 0) return;
  const outlineSet = new Set();
  const fillSet = new Set();
  for (const [px, py] of pixels) {
    fillSet.add(`${px},${py}`);
    for (let dy = -1; dy <= 1; dy += 1) {
      for (let dx = -1; dx <= 1; dx += 1) {
        if (dx !== 0 || dy !== 0) outlineSet.add(`${px + dx},${py + dy}`);
      }
    }
  }
  ctx.fillStyle = '#000000';
  for (const key of outlineSet) {
    if (fillSet.has(key)) continue;
    const [dx, dy] = key.split(',').map(Number);
    ctx.fillRect(originX + dx, originY + dy, 1, 1);
  }
  ctx.fillStyle = '#00ff00';
  for (const [dx, dy] of pixels) {
    ctx.fillRect(originX + dx, originY + dy, 1, 1);
  }
}

// Port of n.java:42-147
export function decodeFontMetrics(bytes) {
  if (bytes.length % 6 !== 0) throw new Error(`cf: ${bytes.length} bytes is not divisible by 6`);
  const n3 = bytes.length / 6;
  const iCount = Math.max(127, n3);
  const f = Array.from({ length: iCount + 2 }, () => [0, 0, 0, 0, 0, 0]);
  let ptr = 0;
  for (let n5 = 0; n5 < iCount; n5 += 1) {
    if (ptr >= bytes.length) break;
    f[n5][0] = u8(bytes[ptr++]);
    f[n5][1] = u8(bytes[ptr++]);
    f[n5][2] = s8(bytes[ptr++]);
    f[n5][3] = s8(bytes[ptr++]);
    f[n5][4] = s8(bytes[ptr++]);
    f[n5][5] = s8(bytes[ptr++]);
  }
  if (f[0][2] === 0) f[0][2] = f[16][2];
  if (f[0][2] === 0) f[0][2] = f[33][2];
  f[0][3] = 0;

  const hasLower = n3 >= 146;
  const hasExtended = n3 >= 146;

  // Determine d = max uppercase A..Z glyph height (n.java:86-96)
  let d = 0;
  for (let cp = 65; cp <= 90; cp += 1) {
    const idx = sourceGlyphIndex(cp, iCount, hasLower, hasLower, hasExtended);
    if (d < f[idx][3]) d = f[idx][3];
  }

  // Baseline normalization pass 1 (n.java:97-120)
  let minY = 100;
  let maxY = -100;
  for (let idx = 0; idx < f.length; idx += 1) {
    const top = -f[idx][5];
    const bot = -(f[idx][3] + f[idx][5]);
    if (maxY < top) maxY = top;
    if (minY > bot) minY = bot;
  }
  const span = maxY - minY;
  if (d > span) d = span;
  const shift1 = ((span - d) >> 1) - maxY;
  if (shift1 !== 0) {
    for (let idx = 0; idx < f.length; idx += 1) f[idx][5] -= shift1;
  }

  // Baseline normalization pass 2 on A..Z (n.java:121-145)
  minY = 100;
  maxY = -100;
  for (let cp = 65; cp <= 90; cp += 1) {
    const idx = sourceGlyphIndex(cp, iCount, hasLower, hasLower, hasExtended);
    const top = -f[idx][5];
    const bot = -(f[idx][3] + f[idx][5]);
    if (maxY < top) maxY = top;
    if (minY > bot) minY = bot;
  }
  const shift2 = ((d - (maxY - minY)) >> 1) - maxY;
  if (shift2 !== 0) {
    for (let idx = 0; idx < f.length; idx += 1) f[idx][5] -= shift2;
  }

  return { f, d, iCount, hasLower, hasExtended };
}

// Port of n.java:341-377
export function sourceGlyphIndex(codePoint, glyphCount, hasLower = false, hasCyrLower = false, hasExtended = false) {
  let n2 = codePoint;
  let n3 = n2;
  if (n2 === 946) n3 = 223;
  if (n3 >= 192 && n3 - 192 < EXT_LATIN_TABLE.length) {
    const t = EXT_LATIN_TABLE[n3 - 192];
    if (t < 0) return (hasExtended ? 201 : 100) + (-t);
    return (hasExtended ? 165 : 100) + t;
  }
  if (n3 > 848) n3 = n2 - 848;
  if (n3 >= 97 && n3 <= 122) {
    n3 = hasLower ? n3 + 35 : n3 - 32;
  } else if (n3 >= 192 && n3 <= 223) {
    n3 -= 96;
  } else if (n3 >= 224 && n3 <= 255) {
    n3 = hasCyrLower ? n3 - 61 : n3 - 128;
  } else if (n3 >= 154 && n3 <= 191) {
    n3 -= 26;
  }
  n3 -= 32;
  if (n3 < 0 || n3 >= glyphCount) return 0;
  return n3;
}

// Port of n.java:32-386 with r.java:1180 b = -1 spacing and VI NFD diacritics
export function createOriginalFont(image, cfBytes) {
  const { f, d, iCount, hasLower, hasExtended } = decodeFontMetrics(cfBytes);
  const b = -1; // r.java:1180: n.a().b = -1
  const c = 1;  // n.java:23: c = 1
  const a = d;
  const lineHeight = c + d;

  const glyphAdvance = (ch) => {
    if (ch === '\n' || ch === '\r') return 0;
    const idx = sourceGlyphIndex(ch.codePointAt(0), iCount, hasLower, hasLower, hasExtended);
    return b + f[idx][2];
  };

  const measure = (text) => tokenizeClusters(text).reduce((w, cl) => w + glyphAdvance(cl.base), 0);

  // Port of n.java:216-310
  function draw(ctx, text, x, y, anchor = 20, start = 0, len = null) {
    const rawStr = String(text);
    const sliceStr = len === null ? rawStr.slice(start) : rawStr.slice(start, start + len);
    const clusters = tokenizeClusters(sliceStr);
    const totalW = clusters.reduce((acc, cl) => acc + glyphAdvance(cl.base), 0);
    let dx = 0;
    let dy = 0;
    if (anchor !== 0 && anchor !== 20) {
      if (anchor & 32) dy -= lineHeight;
      if (anchor & 2) dy -= lineHeight >> 1;
      if (anchor & 8) dx -= totalW;
      if (anchor & 1) dx -= totalW >> 1;
    }
    let penX = Math.round(x + dx);
    const penY = Math.round(y + dy + d);

    for (const cluster of clusters) {
      const ch = cluster.base;
      const idx = sourceGlyphIndex(ch.codePointAt(0), iCount, hasLower, hasLower, hasExtended);
      const s = f[idx];
      const gx = penX + s[4];
      const gy = penY - (s[5] + s[3]);
      const gw = s[2];
      const gh = s[3];
      if (ch !== '\n' && ch !== '\r' && gw > 0 && gh > 0 && image) {
        withMIDPClip(ctx, gx, gy, gw, gh, () => {
          ctx.drawImage(image, gx - s[0], gy - s[1]);
        });
        if (cluster.marks.length > 0) {
          const cx = gx + (gw >> 1);
          const hasShapeTop = cluster.marks.includes('\u0302') || cluster.marks.includes('\u0306');
          for (const mark of cluster.marks) {
            if (mark === 'dbar') {
              drawOutlinedPixels(ctx, gx, gy + (gh >> 1), [[0, 0], [1, 0], [2, 0]]);
            } else if (mark === '\u0323') {
              drawOutlinedPixels(ctx, cx, gy + gh + 1, DIACRITIC_PIXELS[mark]);
            } else if (mark === '\u031b') {
              drawOutlinedPixels(ctx, gx + gw - 1, gy, DIACRITIC_PIXELS[mark]);
            } else if (DIACRITIC_PIXELS[mark]) {
              let shiftX = 0;
              let baseY = gy - 2;
              if (hasShapeTop && mark !== '\u0302' && mark !== '\u0306') {
                shiftX = mark === '\u0300' ? -3 : 3;
                baseY = gy - 3;
              }
              drawOutlinedPixels(ctx, cx + shiftX, baseY, DIACRITIC_PIXELS[mark]);
            }
          }
        }
      }
      if (ch !== '\n' && ch !== '\r') {
        penX += gw + b;
      }
    }
  }

  return {
    draw,
    measure,
    a,
    d,
    b,
    c,
    lineHeight,
    bHeight: () => lineHeight,
  };
}
