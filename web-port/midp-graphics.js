// Exact JVM integer & MIDP 2.0 graphics primitives (m.java:18-64, n.java:109-166)

export const s8 = (v) => {
  const b = v & 0xff;
  return b > 127 ? b - 256 : b;
};

export const u8 = (v) => v & 0xff;

export const s16 = (v) => {
  const w = v & 0xffff;
  return w > 32767 ? w - 65536 : w;
};

export const u16 = (v) => v & 0xffff;

export const s32 = (v) => v | 0;

export const idiv = (a, b) => Math.trunc(a / b) | 0;

// Exact 64-bit signed arithmetic right shift for fixed-point products (e.g. (int)((long)a * b >> shift))
export function mulShift(a, b, shift) {
  const prod = a * b;
  if (prod >= -9007199254740991 && prod <= 9007199254740991) {
    return Math.floor(prod / (2 ** shift)) | 0;
  }
  return Number((BigInt(a | 0) * BigInt(b | 0)) >> BigInt(shift)) | 0;
}

export function mulShiftLong(a, b, shift) {
  const prod = a * b;
  if (prod >= -9007199254740991 && prod <= 9007199254740991) {
    return Math.floor(prod / (2 ** shift));
  }
  return Number((BigInt(Math.trunc(a)) * BigInt(Math.trunc(b))) >> BigInt(shift));
}

export function withMIDPClip(ctx, x, y, w, h, fn) {
  if (!ctx || w <= 0 || h <= 0) return;
  ctx.save();
  ctx.beginPath();
  ctx.rect(Math.round(x), Math.round(y), Math.round(w), Math.round(h));
  ctx.clip();
  fn();
  ctx.restore();
}

export function drawRegionMIDP(ctx, img, sx, sy, sw, sh, transform, x, y, anchor = 20) {
  const rotated = (transform & 4) !== 0;
  const dw = rotated ? sh : sw;
  const dh = rotated ? sw : sh;
  let dx = x;
  let dy = y;
  if (anchor & 1) dx -= dw >> 1;
  else if (anchor & 8) dx -= dw;
  if (anchor & 2) dy -= dh >> 1;
  else if (anchor & 32) dy -= dh;

  if (transform === 0) {
    ctx.drawImage(img, sx, sy, sw, sh, Math.round(dx), Math.round(dy), sw, sh);
    return;
  }
  ctx.save();
  ctx.translate(Math.round(dx) + dw / 2, Math.round(dy) + dh / 2);
  if (transform === 2) ctx.scale(-1, 1);
  else if (transform === 3) ctx.rotate(Math.PI);
  else if (transform === 1) ctx.scale(1, -1);
  else if (transform === 5) ctx.rotate(Math.PI / 2);
  else if (transform === 6) ctx.rotate(-Math.PI / 2);
  else if (transform === 7) {
    ctx.rotate(Math.PI / 2);
    ctx.scale(-1, 1);
  } else if (transform === 4) {
    ctx.rotate(-Math.PI / 2);
    ctx.scale(-1, 1);
  }
  ctx.drawImage(img, sx, sy, sw, sh, -sw / 2, -sh / 2, sw, sh);
  ctx.restore();
}

// Crisp 1px integer borders matching MIDP Graphics.drawRect (draws w+1 x h+1 outline)
export function drawRectMIDP(ctx, x, y, width, height, color) {
  const rx = Math.round(x);
  const ry = Math.round(y);
  const rw = Math.round(width);
  const rh = Math.round(height);
  if (rw < 0 || rh < 0) return;
  if (color !== undefined && color !== null) {
    ctx.fillStyle = typeof color === 'number' ? colorHex(color) : color;
  }
  if (rw === 0 || rh === 0) {
    ctx.fillRect(rx, ry, rw + 1, rh + 1);
    return;
  }
  ctx.fillRect(rx, ry, rw + 1, 1);
  ctx.fillRect(rx, ry + rh, rw + 1, 1);
  ctx.fillRect(rx, ry + 1, 1, Math.max(0, rh - 1));
  ctx.fillRect(rx + rw, ry + 1, 1, Math.max(0, rh - 1));
}

// Crisp Bresenham 1px integer line matching MIDP Graphics.drawLine
export function drawLineMIDP(ctx, x0, y0, x1, y1, color) {
  let ix0 = Math.round(x0);
  let iy0 = Math.round(y0);
  const ix1 = Math.round(x1);
  const iy1 = Math.round(y1);
  if (color !== undefined && color !== null) {
    ctx.fillStyle = typeof color === 'number' ? colorHex(color) : color;
  }
  const dx = Math.abs(ix1 - ix0);
  const sx = ix0 < ix1 ? 1 : -1;
  const dy = -Math.abs(iy1 - iy0);
  const sy = iy0 < iy1 ? 1 : -1;
  let err = dx + dy;
  while (true) {
    ctx.fillRect(ix0, iy0, 1, 1);
    if (ix0 === ix1 && iy0 === iy1) break;
    const e2 = err << 1;
    if (e2 >= dy) {
      err += dy;
      ix0 += sx;
    }
    if (e2 <= dx) {
      err += dx;
      iy0 += sy;
    }
  }
}

// Crisp integer scanline triangle fill matching MIDP Graphics.fillTriangle
export function fillTriangleMIDP(ctx, x0, y0, x1, y1, x2, y2, color) {
  if (color !== undefined && color !== null) {
    ctx.fillStyle = typeof color === 'number' ? colorHex(color) : color;
  }
  const pts = [
    [Math.round(x0), Math.round(y0)],
    [Math.round(x1), Math.round(y1)],
    [Math.round(x2), Math.round(y2)],
  ].sort((a, b) => a[1] - b[1]);
  const [p0, p1, p2] = pts;
  const totalH = p2[1] - p0[1];
  if (totalH === 0) {
    const minX = Math.min(p0[0], p1[0], p2[0]);
    const maxX = Math.max(p0[0], p1[0], p2[0]);
    ctx.fillRect(minX, p0[1], maxX - minX + 1, 1);
    return;
  }
  for (let i = 0; i <= totalH; i += 1) {
    const secondHalf = i > p1[1] - p0[1] || p1[1] === p0[1];
    const segH = secondHalf ? p2[1] - p1[1] : p1[1] - p0[1];
    const alpha = i / totalH;
    const beta = segH === 0 ? 0 : (i - (secondHalf ? p1[1] - p0[1] : 0)) / segH;
    let ax = Math.round(p0[0] + (p2[0] - p0[0]) * alpha);
    let bx = secondHalf
      ? Math.round(p1[0] + (p2[0] - p1[0]) * beta)
      : Math.round(p0[0] + (p1[0] - p0[0]) * beta);
    if (ax > bx) {
      const tmp = ax;
      ax = bx;
      bx = tmp;
    }
    ctx.fillRect(ax, p0[1] + i, bx - ax + 1, 1);
  }
}

// Port of m.java:18-64 (semi-transparent black fillRect)
export function fillAlphaRectMIDP(ctx, x, y, w, h, alpha255, rgb = 0) {
  ctx.save();
  const r = (rgb >> 16) & 0xff;
  const g = (rgb >> 8) & 0xff;
  const b = rgb & 0xff;
  ctx.fillStyle = `rgba(${r},${g},${b},${Math.max(0, Math.min(255, alpha255)) / 255})`;
  ctx.fillRect(Math.round(x), Math.round(y), Math.round(w), Math.round(h));
  ctx.restore();
}

// Format 24-bit integer color (0x00RRGGBB or MIDP int) as CSS hex
export function colorHex(rgb) {
  return `#${(rgb & 0xffffff).toString(16).padStart(6, '0')}`;
}
