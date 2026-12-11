// Exact port of o.java, f.java binary loaders, v.java:1188-1214, and u.java:441-519
import { idiv, s8, s16, u8 } from './midp-graphics.js';

export function readU16LE(bytes, offset) {
  // Port of g.java:1167-1175
  return (bytes[offset] & 0xff) | ((bytes[offset + 1] & 0xff) << 8);
}

export function readS16LE(bytes, offset) {
  return s16(readU16LE(bytes, offset));
}

// Port of o.java:108-119
export function xorDecrypt(bytes, key = 100) {
  const out = new Uint8Array(bytes.length);
  let k = key & 0xff;
  for (let i = 0; i < bytes.length; i += 1) {
    out[i] = (bytes[i] ^ k) & 0xff;
    k = (k + 1) & 0xff;
  }
  return out;
}

// Port of o.java:297-363 & 453-487
export function decodeEncryptedText(rawBytes) {
  if (!rawBytes || rawBytes.length === 0) return '';
  let data = rawBytes;
  if (
    data.length > 1 &&
    ((data[0] === 59 && data[1] === 67) || (s8(data[0]) === -101 && s8(data[1]) === -101))
  ) {
    data = xorDecrypt(data, 100);
  }
  if (data.length >= 2 && s8(data[0]) === -1 && s8(data[1]) === -2) {
    const chars = [];
    for (let i = 2; i < data.length; i += 2) {
      const lo = data[i] & 0xff;
      const hi = i + 1 < data.length ? data[i + 1] & 0xff : 0;
      if (lo === 0 && hi === 0) break;
      chars.push(String.fromCharCode((hi << 8) | lo));
    }
    let s = chars.join('');
    if (s.startsWith('_&')) s = s.slice(2);
    return s;
  }
  let start = 0;
  if (data.length > 0 && data[0] === 95) start = 2;
  let end = data.length;
  for (let i = start; i < data.length; i += 1) {
    if (data[i] === 0) {
      end = i;
      break;
    }
  }
  const chars = [];
  for (let i = start; i < end; i += 1) {
    let b = data[i] & 0xff;
    if (b === 0) break;
    if (b < 10) b = 32;
    else if (b >= 192 && b <= 255) b += 848;
    chars.push(String.fromCharCode(b));
  }
  return chars.join('');
}

// Port of o.java:369-447
export function wrapText(text, font, maxWidth, wrap = true, trimTrailingSpace = true) {
  const str = String(text ?? '');
  const n3 = str.length;
  const out = [];
  let n4 = 0;
  let n5 = 0;
  let n6 = 0;
  let n8 = 0;
  let n9 = 1;
  let n10 = 0;
  for (let n11 = 0; n11 < n3 + 1; n11 += 1) {
    let n12 = n11 >= n3 ? 10 : str.charCodeAt(n11);
    const n13 = n12;
    const n14 = wrap && font ? font.measure(str[n11] ?? '') : 5;
    if (n12 !== 10 && n12 !== 13) {
      n5 += n14;
      n4 += n14;
    }
    if (n13 === 32) {
      n9 = n11 + 1;
      n4 = 0;
    } else if (n13 === 10 || n13 === 13) {
      n9 = n11;
      n5 = maxWidth + 1;
      n4 = 0;
      if (n11 < n3) {
        if (n11 + 1 < n3) {
          const next = str.charCodeAt(n11 + 1);
          if ((next === 10 || next === 13) && next !== n13) {
            n11 += 1;
          }
        }
        n10 = n11 + 1;
      } else {
        n10 = n3;
      }
      n12 = 10;
    }
    if (!((n5 > maxWidth && wrap) || n12 === 10)) {
      n6 += 1;
    } else {
      if (n9 === n8 && n6 > 0) {
        n9 = n8 + n6;
        n4 = 0;
        if (n11 < n3 && n11 + 1 > n9 && font) {
          n4 = font.measure(str.slice(n9, n11 + 1));
        }
      }
      let line = n9 > n8 ? str.slice(n8, n9) : '';
      n8 = n9;
      if (n8 < n10) n8 = n10;
      n9 = n8;
      n5 = n4;
      n6 = n11 - n9 + 1;
      if (trimTrailingSpace && line.length > 0) {
        line = line.replace(/ +$/, '');
      }
      out.push(line);
    }
  }
  return out;
}

// Port of o.java:213-253
export function splitEqualsTable(text) {
  const lines = wrapText(text, null, 0, false, false);
  return lines.map((line) => {
    if (line == null) return [];
    return line.split('=').slice(0, 256);
  });
}

// Port of f.java:2943-2975
export function decodeBipPalette(bytes) {
  let n2 = 3;
  const hasAlpha = bytes[3] === 1;
  n2 = 5;
  const count = u8(bytes[5]);
  const pal = new Int32Array(count);
  if (!hasAlpha) {
    for (let i = 0; i < count; i += 1) {
      const r = u8(bytes[++n2]);
      const g = u8(bytes[++n2]);
      const b = u8(bytes[++n2]);
      pal[i] = (r << 16) | (g << 8) | b;
    }
  } else {
    for (let i = 0; i < count; i += 1) {
      const a = u8(bytes[++n2]);
      if (a !== 0) {
        const r = u8(bytes[++n2]);
        const g = u8(bytes[++n2]);
        const b = u8(bytes[++n2]);
        pal[i] = (0xff000000 | (r << 16) | (g << 8) | b) | 0;
      } else {
        n2 += 3;
        pal[i] = 0;
      }
    }
  }
  return pal;
}

// Port of f.java:2701-2739
export function decodeBipMeta(bytes) {
  const hasAlpha = bytes[3] === 1;
  const rle = s8(bytes[4]);
  const count = u8(bytes[5]);
  const base = hasAlpha ? 5 + (count << 2) : 5 + count * 3;
  const width = (u8(bytes[base + 1]) << 8) | u8(bytes[base + 2]);
  const height = (u8(bytes[base + 3]) << 8) | u8(bytes[base + 4]);
  return { width, height, rle, hasAlpha, colorCount: count };
}

// Port of f.java:2977-3043 (verified against f.javap.txt)
export function decodeBipPixels(bytes, crop = false, cx = 0, cy = 0, cw = 0, ch = 0) {
  const hasAlpha = bytes[3] === 1;
  const isRle = bytes[4] === 1;
  const count = u8(bytes[5]);
  let n8 = hasAlpha ? 5 + (count << 2) : 5 + count * 3;
  if (!crop) {
    const w = (u8(bytes[++n8]) << 8) | u8(bytes[++n8]);
    const h = (u8(bytes[++n8]) << 8) | u8(bytes[++n8]);
    n8 += 1; // f.java:3001 (++n8)
    if (!isRle) {
      const total = w * h;
      const out = new Int8Array(total);
      for (let i = 0; i < total; i += 1) {
        out[i] = s8(bytes[++n8]);
      }
      return out;
    }
    n8 += 1; // f.java:3010 (++n8 before length calc)
    const rem = bytes.length - n8;
    const out = new Int8Array(rem);
    for (let i = 0; i < rem; i += 1) {
      out[i] = s8(bytes[n8++]);
    }
    return out;
  }
  const sheetW = (u8(bytes[++n8]) << 8) | u8(bytes[++n8]);
  n8 += 2;
  const out = new Int8Array(cw * ch);
  n8 += cy * sheetW + cx + 2;
  let dst = 0;
  for (let row = 0; row < ch; row += 1) {
    const srcRow = row * sheetW + n8;
    for (let col = 0; col < cw; col += 1) {
      out[dst++] = s8(bytes[srcRow + col]);
    }
  }
  return out;
}

// Port of f.java:3045-3066
export function parseCuTable(bytes) {
  const count = Math.floor(bytes.length / 6);
  const table = [];
  for (let i = 0; i < count; i += 1) {
    const base = i * 6;
    table.push([
      u8(bytes[base]),
      u8(bytes[base + 1]),
      u8(bytes[base + 2]),
      u8(bytes[base + 3]),
      u8(bytes[base + 4]),
      u8(bytes[base + 5]),
    ]);
  }
  return table;
}

// Port of v.java:1188-1214
export function parseCccTable(bytes) {
  const count = Math.floor(bytes.length / 6);
  const table = [];
  for (let i = 0; i < count; i += 1) {
    const base = i * 6;
    table.push([
      s8(bytes[base]),
      s8(bytes[base + 1]),
      s8(bytes[base + 2]),
      s8(bytes[base + 3]),
      s8(bytes[base + 4]),
      s8(bytes[base + 5]),
    ]);
  }
  return table;
}

// Port of f.java:3068-3454
export function parseLevel(bytes, levelNum, SIN, COS, unitHealthTable, isMultiplayer = false) {
  const neededTextures = new Uint8Array(57);
  const neededProps = new Uint8Array(59);
  const neededUnitModels = new Uint8Array(5);

  const b = levelNum === 9 ? 61 : 0; // f.java:3074
  let ptr = -2;
  const bgLen = readU16LE(bytes, (ptr += 2));
  const bg = new Int8Array(bgLen);
  for (let i = 0; i < bgLen; i += 1) {
    bg[i] = s8(readU16LE(bytes, (ptr += 2)));
  }

  const spawnPos = [
    (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    (readU16LE(bytes, (ptr += 2)) << 16) | 0,
  ];
  let Z = readU16LE(bytes, (ptr += 2));
  let aa = readU16LE(bytes, (ptr += 2));
  if (aa > 361) aa -= 65536;
  if (Z > 361) Z -= 65536;
  aa = aa < 0 ? -aa : 360 - aa;
  if (aa === 360) aa = 0;
  Z = Z < 0 ? 270 + Z : 270 - Z;
  if (Z === 360) Z = 0;
  const bn = 270;

  const Y = readU16LE(bytes, (ptr += 2));
  const normalsLen = readU16LE(bytes, (ptr += 2));
  const normals = new Int32Array(normalsLen);
  for (let i = 0; i < normalsLen; i += 3) {
    normals[i] = idiv((readU16LE(bytes, (ptr += 2)) << 16) | 0, 10000);
    normals[i + 1] = idiv((readU16LE(bytes, (ptr += 2)) << 16) | 0, 10000);
    normals[i + 2] = idiv((readU16LE(bytes, (ptr += 2)) << 16) | 0, 10000);
  }

  const uvLen = readU16LE(bytes, (ptr += 2));
  const uvs = new Int16Array(uvLen);
  for (let i = 0; i < uvLen; i += 2) {
    uvs[i] = s16(idiv(128 * readU16LE(bytes, (ptr += 2)), 100));
    uvs[i + 1] = s16(idiv(128 * readU16LE(bytes, (ptr += 2)), 100));
  }

  const sectors = new Array(Y);
  const doorState = new Int8Array(Y);
  for (let sIdx = 0; sIdx < Y; sIdx += 1) {
    const sec = {
      d: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
      e: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
      f: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
      g: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
      h: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
      i: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
      k: 0,
      l: 0,
      a: null,
      b: null,
      j: null,
      m: new Int8Array(9).fill(-1),
      n: 0,
      o: 0,
      c: 0,
    };
    const vCount = readU16LE(bytes, (ptr += 2));
    const triCount = readU16LE(bytes, (ptr += 2));
    sec.k = vCount;
    sec.l = triCount;
    sec.a = new Int16Array(vCount * 3);
    sec.b = new Int16Array(triCount * 7);

    for (let v = 0; v < vCount; v += 1) {
      sec.a[v * 3] = s16(readU16LE(bytes, (ptr += 2)));
      sec.a[v * 3 + 1] = s16(readU16LE(bytes, (ptr += 2)));
      sec.a[v * 3 + 2] = s16(readU16LE(bytes, (ptr += 2)));
    }
    for (let t = 0; t < triCount; t += 1) {
      const off = t * 7;
      sec.b[off] = s16(readU16LE(bytes, (ptr += 2)) * 3);
      sec.b[off + 1] = s16(readU16LE(bytes, (ptr += 2)) * 3);
      sec.b[off + 2] = s16(readU16LE(bytes, (ptr += 2)) * 3);
    }
    const planeCount = readU16LE(bytes, (ptr += 2));
    sec.j = new Int32Array(planeCount << 1);
    for (let pl = 0; pl < planeCount; pl += 1) {
      sec.j[pl << 1] = readU16LE(bytes, (ptr += 2)) * 3;
      sec.j[(pl << 1) + 1] = sec.b[readU16LE(bytes, (ptr += 2)) * 7];
    }
    for (let t = 0; t < triCount; t += 1) {
      const off = t * 7;
      sec.b[off + 3] = s16(readU16LE(bytes, (ptr += 2)) << 1);
      sec.b[off + 4] = s16(readU16LE(bytes, (ptr += 2)) << 1);
      sec.b[off + 5] = s16(readU16LE(bytes, (ptr += 2)) << 1);
    }
    ptr += 1;
    for (let t = 0; t < triCount; t += 1) {
      const texId = u8(bytes[++ptr]);
      sec.b[t * 7 + 6] = texId;
      if (texId < 50) neededTextures[texId] = 1;
    }
    for (let t = 0; t < triCount; t += 1) {
      let light = readU16LE(bytes, ++ptr) & 0xff;
      if (light < 70) light = 70;
      const tex = sec.b[t * 7 + 6] & 0xff;
      sec.b[t * 7 + 6] = s16((light << 8) | tex);
    }
    ptr -= 1;
    sectors[sIdx] = sec;
  }

  // Portals f.java:3202-3247
  const portalCount = readU16LE(bytes, (ptr += 2));
  const portals = new Array(portalCount);
  for (let p = 0; p < portalCount; p += 1) {
    portals[p] = {
      a: 0,
      b: [
        { j: 0, k: 0, l: 0, a: 0, b: 0, c: 0, d: 0, e: 0, f: 0, h: 0, g: 0, i: 0, m: 0 },
        { j: 0, k: 0, l: 0, a: 0, b: 0, c: 0, d: 0, e: 0, f: 0, h: 0, g: 0, i: 0, m: 0 },
        { j: 0, k: 0, l: 0, a: 0, b: 0, c: 0, d: 0, e: 0, f: 0, h: 0, g: 0, i: 0, m: 0 },
        { j: 0, k: 0, l: 0, a: 0, b: 0, c: 0, d: 0, e: 0, f: 0, h: 0, g: 0, i: 0, m: 0 },
      ],
      c: 0,
      d: 0,
      e: false,
    };
  }
  for (let p = 0; p < portalCount; p += 1) {
    const por = portals[p];
    for (let v = 0; v < 4; v += 1) {
      por.b[v].j = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      por.b[v].k = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      por.b[v].l = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
    }
    const nx = idiv((readU16LE(bytes, (ptr += 2)) << 16) | 0, 10000);
    const ny = idiv((readU16LE(bytes, (ptr += 2)) << 16) | 0, 10000);
    const nz = idiv((readU16LE(bytes, (ptr += 2)) << 16) | 0, 10000);
    por.c = s16(readU16LE(bytes, (ptr += 2)) - 1);
    por.d = s16(readU16LE(bytes, (ptr += 2)) - 1);
    if (nx !== 0) por.a = 1;
    else if (ny !== 0) por.a = 2;
    else if (nz !== 0) por.a = 3;
  }
  for (let p = 0; p < portalCount; p += 1) {
    const por = portals[p];
    if (por.c >= 0 && por.c < 999) {
      sectors[por.c].m[sectors[por.c].n++] = p;
    }
    if (por.d >= 0 && por.d < 999) {
      sectors[por.d].m[sectors[por.d].n++] = p;
    }
  }
  for (let sIdx = 0; sIdx < sectors.length; sIdx += 1) {
    sectors[sIdx].m = sectors[sIdx].m.slice(0, sectors[sIdx].n);
  }

  // Props f.java:3248-3326
  const N = readU16LE(bytes, (ptr += 2));
  const props = new Array(N);
  const doorHeightBase = new Int16Array(Y);
  for (let i = 0; i < N; i += 1) {
    props[i] = {
      a: null, b: null, c: false, d: 0,
      e: 0, f: 0, g: 0, h: 0, i: 0, j: 0,
      k: false, l: 0, m: 0, n: 0, o: 0, p: 0, q: 0, r: false, s: 0, t: true,
    };
  }
  let pCursor = 0;
  for (let sIdx = 0; sIdx < Y; sIdx += 1) {
    const cnt = readU16LE(bytes, (ptr += 2));
    sectors[sIdx].o = pCursor;
    sectors[sIdx].c = pCursor + cnt;
    for (let k = 0; k < cnt; k += 1) {
      const pr = props[pCursor];
      pr.q = sIdx;
      pr.l = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      pr.m = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      pr.n = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      pr.o = readU16LE(bytes, (ptr += 2));
      pr.p = s16(readU16LE(bytes, (ptr += 2)));
      if (pr.p > 360) pr.p = 65536 - pr.p;
      if (pr.o > 360) pr.o = 65536 - pr.o;
      if (pr.p < 0) pr.p = 360 + pr.p;
      pr.o = pr.o < 0 ? 360 + pr.o : 360 - pr.o;
      if (pr.o === 360) pr.o = 0;
      pr.s = s8(readU16LE(bytes, (ptr += 2)));
      if ((pr.s > 2 && pr.s < 7) || (pr.s > 33 && pr.s < 38)) {
        doorState[sIdx] = 1;
        doorHeightBase[sIdx] = pr.s < 10
          ? s16((pr.n >> 16) + 150)
          : pr.s < 36
            ? s16((pr.m >> 16) + 300)
            : s16((pr.l >> 16) + 300);
      }
      if (pr.s >= 0 && pr.s < 59) neededProps[pr.s] = 1;
      let dVal = s16(readU16LE(bytes, (ptr += 2)));
      if (dVal < 0) dVal += 256;
      dVal &= 0xff;
      if (dVal < 70) dVal = 70;
      pr.d = dVal;
      ptr += 2;
      pCursor += 1;
    }
  }

  // Turrets V[] / W[] (f.java:3303-3326)
  let turretCount = 0;
  for (let i = 0; i < N; i += 1) {
    if (props[i].s === 31) turretCount += 1;
  }
  const V = new Int8Array(turretCount * 5);
  const W = new Int16Array(turretCount);
  let tIdx = 0;
  for (let i = 0; i < N; i += 1) {
    if (props[i].s === 31) {
      V[tIdx * 5] = s8(i);
      V[tIdx * 5 + 1] = s8(props[i].q);
      V[tIdx * 5 + 3] = 0;
      V[tIdx * 5 + 4] = 1;
      tIdx += 1;
    }
  }

  // Units f.java:3340-3417
  let ah = readU16LE(bytes, (ptr += 2)) + 1;
  if (isMultiplayer) ah += 1;
  const units = new Array(ah);
  for (let u = 0; u < ah; u += 1) {
    units[u] = {
      a: 0, b: [0, 0, 0], c: false, d: 20,
      e: null, f: null, g: [0, 0, 0], h: 0,
      i: true, j: 0, k: false, l: -1, m: -1, n: u,
      o: 0, p: 0, q: 0, r: 0, s: 100, t: 0, u: 0,
      v: null, w: 0, x: 0, y: 0, z: 0, A: 0,
      B: 0, C: 270, D: 0, E: [0, 0, 0], F: 0, G: 0,
      H: 0, I: 0, J: 0, K: 1, L: 0, M: 0, N: true, O: 1, P: false,
    };
  }
  units[0].w = spawnPos[0];
  units[0].x = spawnPos[1];
  units[0].y = spawnPos[2];

  let uCursor = 1;
  for (let sIdx = 0; sIdx < Y; sIdx += 1) {
    const cnt = readU16LE(bytes, (ptr += 2));
    for (let k = 0; k < cnt; k += 1) {
      const p2 = units[uCursor];
      p2.w = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      p2.x = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      p2.y = (readU16LE(bytes, (ptr += 2)) << 16) | 0;
      p2.M = s8(readU16LE(bytes, (ptr += 2)));
      let n4 = p2.M;
      for (let pi = 0; pi < N; pi += 1) {
        const h2 = props[pi];
        if (
          h2.s > 51 &&
          h2.s < 56 &&
          h2.l === p2.w &&
          h2.m === p2.x &&
          Math.abs((h2.n - p2.y) >> 16) <= 30
        ) {
          p2.O = h2.s - 51;
          h2.t = false;
        }
      }
      if (n4 > 30) {
        n4 -= 30;
        if (n4 === 1) { p2.K = 4; neededTextures[4] = 1; }
      } else if (n4 > 20) {
        n4 -= 20;
        if (n4 === 1) { p2.K = 3; neededTextures[3] = 1; }
      } else if (n4 > 10) {
        n4 -= 10;
        if (n4 === 1) { p2.K = 2; neededTextures[2] = 1; }
      }
      if (n4 === 2) p2.K = 5;
      if (n4 === 3 || n4 === 4) p2.K = 6;
      p2.M = n4;
      if (n4 >= 0 && n4 < 5) neededUnitModels[n4] = 1;

      let yaw = readU16LE(bytes, (ptr += 2));
      if (yaw > 360) yaw -= 65536;
      yaw = yaw < 0 ? -yaw : 360 - yaw;
      if (yaw === 360) yaw = 0;
      p2.E[0] = -SIN[yaw];
      p2.E[1] = -COS[yaw];
      p2.D = yaw;
      p2.B = sIdx;
      uCursor += 1;
    }
  }
  for (let u = 0; u < units.length; u += 1) {
    units[u].s = unitHealthTable[units[u].M] ?? 100;
  }

  // Patrol waypoints aK (f.java:3418-3428)
  const aJ = s8(readU16LE(bytes, (ptr += 2)));
  const aK = new Int16Array(Math.max(0, aJ) * 3);
  for (let i = 0; i < aJ; i += 1) {
    aK[i * 3] = s16(readU16LE(bytes, (ptr += 2)));
    aK[i * 3 + 1] = s16(readU16LE(bytes, (ptr += 2)));
    aK[i * 3 + 2] = s16(readU16LE(bytes, (ptr += 2)));
  }

  // Wave sectors m (f.java:3429-3436)
  ptr += 2;
  const mLen = readU16LE(bytes, (ptr += 2));
  const waveSectors = new Int8Array(mLen);
  for (let i = 0; i < mLen; i += 1) {
    waveSectors[i] = s8(readU16LE(bytes, (ptr += 2)));
  }

  return {
    b,
    bg,
    spawnPos,
    Z,
    aa,
    bn,
    Y,
    normals,
    uvs,
    sectors,
    doorState,
    doorHeightBase,
    portals,
    N,
    props,
    V,
    W,
    ah,
    units,
    aJ,
    aK,
    waveSectors,
    neededTextures,
    neededProps,
    neededUnitModels,
  };
}

// Port of f.java:3697-3810
export function parsePropMesh(bytes, propId, neededTextures) {
  let ptr = -2;
  const w2 = {
    a: null,
    b: null,
    c: 0,
    d: 0,
    e: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    f: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    g: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    h: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    i: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    j: (readU16LE(bytes, (ptr += 2)) << 16) | 0,
    k: 0,
  };
  let n7 = w2.e >> 16;
  let n8 = w2.f >> 16;
  let n4 = w2.g >> 16;
  const distSq = n7 * n7 + n8 * n8 + n4 * n4;
  let bit = 65536;
  let radius = 0;
  while ((bit >>= 1) > 0) {
    if ((radius + bit) * (radius + bit) <= distSq) radius += bit;
  }
  w2.d = (radius << 3) * 240 * 2;
  w2.c = (radius << 1) * 252;

  ptr += 8; // 4 skipped shorts (f.java:3734-3738)
  const vCount = readU16LE(bytes, (ptr += 2));
  const triCount = readU16LE(bytes, (ptr += 2));
  const uvCount = readU16LE(bytes, (ptr += 2)) << 1;
  w2.k = vCount;
  w2.a = new Int16Array(vCount * 3);
  w2.b = new Int16Array(triCount << 4);
  const uvArr = new Int32Array(uvCount);

  for (let i = 0; i < vCount; i += 1) {
    const off = i * 3;
    w2.a[off] = s16(readU16LE(bytes, (ptr += 2)));
    w2.a[off + 1] = s16(readU16LE(bytes, (ptr += 2)));
    w2.a[off + 2] = s16(readU16LE(bytes, (ptr += 2)));
  }
  for (let i = 0; i < triCount; i += 1) {
    const off = i << 4;
    w2.b[off] = s16(readU16LE(bytes, (ptr += 2)) * 3);
    w2.b[off + 1] = s16(readU16LE(bytes, (ptr += 2)) * 3);
    w2.b[off + 2] = s16(readU16LE(bytes, (ptr += 2)) * 3);
  }
  ptr += 1;
  for (let i = 0; i < triCount; i += 1) {
    const off = i << 4;
    w2.b[off + 10] = s8(bytes[++ptr]);
    w2.b[off + 11] = s8(bytes[++ptr]);
    w2.b[off + 12] = s8(bytes[++ptr]);
  }
  ptr -= 1;
  const uvScale = propId >= 44 && propId <= 51 ? 256 : 128;
  for (let i = 0; i < uvCount; i += 2) {
    uvArr[i] = idiv(uvScale * readU16LE(bytes, (ptr += 2)), 100);
    uvArr[i + 1] = idiv(uvScale * readU16LE(bytes, (ptr += 2)), 100);
  }
  for (let i = 0; i < triCount; i += 1) {
    const off = i << 4;
    const u0 = readU16LE(bytes, (ptr += 2)) << 1;
    w2.b[off + 3] = s16(uvArr[u0]);
    w2.b[off + 4] = s16(uvArr[u0 + 1]);
    const u1 = readU16LE(bytes, (ptr += 2)) << 1;
    w2.b[off + 5] = s16(uvArr[u1]);
    w2.b[off + 6] = s16(uvArr[u1 + 1]);
    const u2 = readU16LE(bytes, (ptr += 2)) << 1;
    w2.b[off + 7] = s16(uvArr[u2]);
    w2.b[off + 8] = s16(uvArr[u2 + 1]);
  }
  ptr += 2;
  for (let i = 0; i < triCount; i += 1) {
    const tex = u8(bytes[ptr++]);
    w2.b[(i << 4) + 9] = tex;
    if (neededTextures && tex < neededTextures.length) neededTextures[tex] = 1;
  }
  return w2;
}

// Port of f.java:3812-3859
export function applyOiMetadata(props, oiBytes, propMeshes) {
  for (let i = 0; i < props.length; i += 1) {
    const h2 = props[i];
    if (h2.s < 120) {
      const idx = h2.s << 2;
      if (oiBytes[idx] === 1) h2.c = true;
      if (oiBytes[idx + 1] === 1) h2.r = true;
      if (oiBytes[idx + 3] === 1) h2.k = true;
      const w2 = propMeshes[h2.s];
      if (w2) {
        h2.a = w2.a;
        h2.b = new Int16Array(w2.b);
        h2.e = w2.e;
        h2.h = w2.h;
        h2.f = w2.f;
        h2.i = w2.i;
        h2.g = w2.g;
        h2.j = w2.j;
      }
    }
  }
  const elevList = [];
  for (let i = 0; i < props.length; i += 1) {
    if (props[i].s > 39 && props[i].s < 44) {
      elevList.push(i, 0, 0);
    }
  }
  return new Int16Array(elevList);
}

// Port of f.java:3518-3618
export function parseUnitModel(bytes, modelId, neededTextures) {
  const vCount = readU16LE(bytes, 12);
  const triCount = readU16LE(bytes, 14);
  const uvCount = readU16LE(bytes, 16) << 1;
  const frameCount = readU16LE(bytes, 18);

  let ptr = 18;
  const a = new Array(frameCount);
  const c = new Array(frameCount);
  for (let fr = 0; fr < frameCount; fr += 1) {
    c[fr] = new Int8Array(triCount * 3);
    a[fr] = new Int16Array((vCount + 13) * 3);
  }
  const b = new Int16Array((triCount + 22) << 4);
  const uvArr = new Int16Array(uvCount);
  const flipSign = modelId < 3 ? -1 : 1;

  for (let fr = 0; fr < frameCount; fr += 1) {
    for (let v = 0; v < vCount; v += 1) {
      a[fr][v * 3] = s16(readU16LE(bytes, (ptr += 2)) * flipSign);
      a[fr][v * 3 + 1] = s16(readU16LE(bytes, (ptr += 2)) * flipSign);
      a[fr][v * 3 + 2] = s16(readU16LE(bytes, (ptr += 2)));
    }
  }
  for (let t = 0; t < triCount; t += 1) {
    const off = t << 4;
    b[off] = s16(readU16LE(bytes, (ptr += 2)) * 3);
    b[off + 1] = s16(readU16LE(bytes, (ptr += 2)) * 3);
    b[off + 2] = s16(readU16LE(bytes, (ptr += 2)) * 3);
  }
  ptr += 1;
  for (let fr = 0; fr < frameCount; fr += 1) {
    for (let t = 0; t < triCount * 3; t += 3) {
      c[fr][t] = s8(s8(bytes[++ptr]) * flipSign);
      c[fr][t + 1] = s8(s8(bytes[++ptr]) * flipSign);
      c[fr][t + 2] = s8(bytes[++ptr]);
    }
  }
  ptr -= 1;
  for (let i = 0; i < uvCount; i += 2) {
    uvArr[i] = s16(idiv(256 * readU16LE(bytes, (ptr += 2)), 1000));
    uvArr[i + 1] = s16(idiv(256 * readU16LE(bytes, (ptr += 2)), 1000));
  }
  for (let t = 0; t < triCount; t += 1) {
    const off = t << 4;
    const u0 = readU16LE(bytes, (ptr += 2)) << 1;
    b[off + 3] = uvArr[u0];
    b[off + 4] = uvArr[u0 + 1];
    const u1 = readU16LE(bytes, (ptr += 2)) << 1;
    b[off + 5] = uvArr[u1];
    b[off + 6] = uvArr[u1 + 1];
    const u2 = readU16LE(bytes, (ptr += 2)) << 1;
    b[off + 7] = uvArr[u2];
    b[off + 8] = uvArr[u2 + 1];
  }
  for (let t = 0; t < triCount; t += 1) {
    const tex = s8(readU16LE(bytes, (ptr += 2)));
    b[(t << 4) + 9] = tex;
    if (neededTextures && tex >= 0 && tex < neededTextures.length) neededTextures[tex] = 1;
  }
  return { a, b, c, d: vCount, e: triCount };
}

// Port of u.java:441-519
export function parseLevelScript(bytes) {
  const ops = [];
  let lineCount = 0;
  for (let i = 0; i < bytes.length; i += 1) {
    if (bytes[i] === 13) lineCount += 1;
  }
  let pos = 0;
  for (let row = 0; row < lineCount; row += 1) {
    const opcode = bytes[pos] & 0xff;
    pos += 2;
    let end = pos;
    while (end < bytes.length && bytes[end] !== 13) end += 1;
    const rawArgs = String.fromCharCode(...bytes.subarray(pos, end));
    // Note: s1.png has occasional typo '--5660' (u.java:485 handles '-' inside digit parse)
    const parts = rawArgs.split(',').map((tok) => {
      const m = tok.match(/-?\d+/);
      return m ? s16(parseInt(m[0], 10)) : 0;
    });
    ops.push([opcode, ...parts]);
    pos = end + 2;
  }
  return ops;
}
