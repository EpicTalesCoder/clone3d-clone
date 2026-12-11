// Exact port of l.java (all 766 lines) and f.java 3D portal-sector renderer & RLE FP weapon blitter
import {
  COS_TABLE,
  SIN_TABLE,
  clipTriangleToFrustum,
  projectPoint,
  sortDepthDesc,
  sortMeshTriangles,
  transformDebrisMesh,
  transformPointToCamera,
  transformPropMesh,
  transformSectorVertices,
  transformUnitMesh,
} from './clone3d-math.js';
import { UNIT_RADII_FP } from './clone3d-math.js';
import { mulShift } from './midp-graphics.js';

export const VIEWPORT_W = 240;
export const VIEWPORT_H = 250;
export const VIEWPORT_FULL_H = 254; // 60960 = 240 * 254

// Port of l.java:19-25
function ceilFixed16(n2) {
  const n3 = (n2 >> 16) << 16;
  return n3 < n2 ? (n3 >> 16) + 1 : n3 >> 16;
}

function clampIdx(idx, max) {
  return idx < 0 ? 0 : idx > max ? max : idx;
}

// Match f.java:3949-3953 where o[0] == 0 (never 65536) for degenerate/flat edges
function invZero(invTable, idx) {
  if (idx <= 0) return 0;
  return invTable[idx > 640 ? 640 : idx] || 0;
}

function wrapAngle360(deg) {
  let a = deg | 0;
  a %= 360;
  return a < 0 ? a + 360 : a;
}

// Port of l.java:255-579 (perspective-correct 16px-span 128x128 lit textured triangle)
export function drawPerspectiveLitTriangle(e2, e3, e4, state) {
  const invTable = state.o;
  const invZTable = state.t;
  const P = 0xf00000;

  const c2 = e2.c || 1;
  const c3 = e3.c || 1;
  const c4 = e4.c || 1;
  e2.d = Number((0x780000n + (BigInt(e2.a | 0) * BigInt(P)) / BigInt(c2)) >> 16n) | 0;
  e2.e = Number((0x7e0000n - (BigInt(e2.b | 0) * BigInt(P)) / BigInt(c2)) >> 16n) | 0;
  e3.d = Number((0x780000n + (BigInt(e3.a | 0) * BigInt(P)) / BigInt(c3)) >> 16n) | 0;
  e3.e = Number((0x7e0000n - (BigInt(e3.b | 0) * BigInt(P)) / BigInt(c3)) >> 16n) | 0;
  e4.d = Number((0x780000n + (BigInt(e4.a | 0) * BigInt(P)) / BigInt(c4)) >> 16n) | 0;
  e4.e = Number((0x7e0000n - (BigInt(e4.b | 0) * BigInt(P)) / BigInt(c4)) >> 16n) | 0;

  let v0 = e2;
  let v1 = e3;
  let v2 = e4;
  if (v0.e > v1.e) { const t = v0; v0 = v1; v1 = t; }
  if (v0.e > v2.e) { const t = v0; v0 = v2; v2 = t; }
  if (v1.e > v2.e) { const t = v1; v1 = v2; v2 = t; }

  const setInvZ = (v) => {
    const z = v.c >> 16;
    v.m = z < 0 ? -(invZTable[clampIdx(-z, 33599)] || 0) : (invZTable[clampIdx(z, 33599)] || 0);
    v.g = (v.f * v.m) | 0;
    v.i = (v.h * v.m) | 0;
  };
  setInvZ(v0);
  setInvZ(v1);
  setInvZ(v2);

  const dy02 = clampIdx(v2.e - v0.e, 640);
  const dy01 = clampIdx(v1.e - v0.e, 640);
  const dy12 = clampIdx(v2.e - v1.e, 640);
  const n27 = ((v1.e - v0.e) * invZero(invTable, dy02)) | 0;
  const n26Raw = v0.d + Number((BigInt(v2.d - v0.d) * BigInt(n27)) >> 16n) - v1.d;
  let dUdX, dVdX, dInvZdX;
  if (n26Raw < 0) {
    const inv = invZero(invTable, -n26Raw);
    dUdX = -(Number((BigInt(v0.g + Number((BigInt(v2.g - v0.g) * BigInt(n27)) >> 16n) - v1.g) * BigInt(inv)) >> 12n) | 0);
    dVdX = -(Number((BigInt(v0.i + Number((BigInt(v2.i - v0.i) * BigInt(n27)) >> 16n) - v1.i) * BigInt(inv)) >> 12n) | 0);
    dInvZdX = -(Number((BigInt(v0.m + Number((BigInt(v2.m - v0.m) * BigInt(n27)) >> 16n) - v1.m) * BigInt(inv)) >> 12n) | 0);
  } else {
    const inv = invZero(invTable, n26Raw);
    dUdX = Number((BigInt(v0.g + Number((BigInt(v2.g - v0.g) * BigInt(n27)) >> 16n) - v1.g) * BigInt(inv)) >> 12n) | 0;
    dVdX = Number((BigInt(v0.i + Number((BigInt(v2.i - v0.i) * BigInt(n27)) >> 16n) - v1.i) * BigInt(inv)) >> 12n) | 0;
    dInvZdX = Number((BigInt(v0.m + Number((BigInt(v2.m - v0.m) * BigInt(n27)) >> 16n) - v1.m) * BigInt(inv)) >> 12n) | 0;
  }

  const tex = state.af[state.A];
  const pal = state.R[state.A];
  if (!tex || !pal) return;
  const fb = state.s;
  const light = state.j;

  const drawScan = (py, xStart, w, u0, v0s, z0, uEnd, vEnd, zEnd, fracEdge) => {
    if (py < 0 || py >= VIEWPORT_H) return;
    let rem = w;
    if (rem <= 0) return;
    let uZ = u0;
    let vZ = v0s;
    let invZ = z0;
    let invZVal = invZTable[clampIdx(invZ, 33599)] || 0;
    let curU = (uZ * invZVal) | 0;
    let curV = (vZ * invZVal) | 0;
    let xCol = xStart;
    let px = py * 240 + xStart;

    while (rem >= 16) {
      invZ = (invZ + dInvZdX) | 0;
      uZ = (uZ + dUdX) | 0;
      vZ = (vZ + dVdX) | 0;
      invZVal = invZTable[clampIdx(invZ, 33599)] || 0;
      const nextU = (uZ * invZVal) | 0;
      const nextV = (vZ * invZVal) | 0;
      const stepU = (nextU - curU) >> 4;
      const stepV = (nextV - curV) >> 4;
      for (let k = 0; k < 16; k += 1) {
        if (xCol >= 0 && xCol < 240) {
          const c = pal[tex[(((curV >> 18) << 7) + (curU >> 18)) & 0x3fff] & 0xff] | 0;
          fb[px] =
            ((((c >> 16) & 0xff) * light) >> 8 << 16) |
            ((((c >> 8) & 0xff) * light) >> 8 << 8) |
            (((c & 0xff) * light) >> 8);
        }
        xCol += 1;
        px += 1;
        curU = (curU + stepU) | 0;
        curV = (curV + stepV) | 0;
      }
      rem -= 16;
      curU = nextU;
      curV = nextV;
    }
    if (rem > 0) {
      const zRight = invZTable[clampIdx(zEnd, 33599)] || 0;
      const invW = invZero(invTable, rem);
      const stepU = Number((BigInt((uEnd * zRight) - curU) * BigInt(invW)) >> 16n) | 0;
      const stepV = Number((BigInt((vEnd * zRight) - curV) * BigInt(invW)) >> 16n) | 0;
      while (rem-- > 0) {
        if (xCol >= 0 && xCol < 240) {
          const c = pal[tex[(((curV >> 18) << 7) + (curU >> 18)) & 0x3fff] & 0xff] | 0;
          fb[px] =
            ((((c >> 16) & 0xff) * light) >> 8 << 16) |
            ((((c >> 8) & 0xff) * light) >> 8 << 8) |
            (((c & 0xff) * light) >> 8);
        }
        xCol += 1;
        px += 1;
        curU = (curU + stepU) | 0;
        curV = (curV + stepV) | 0;
      }
    }
    void fracEdge;
  };

  const leftLongTop = (v2.d - v0.d) * (invZTable[dy02] || 0) < (v1.d - v0.d) * (invZTable[dy01] || 0);
  const inv02 = invZero(invTable, dy02);
  const inv01 = invZero(invTable, dy01);
  for (let py = v0.e; py < v1.e; py += 1) {
    const f02 = ((py - v0.e) * inv02) | 0;
    const f01 = ((py - v0.e) * inv01) | 0;
    const x02 = v0.d + (Number((BigInt(v2.d - v0.d) * BigInt(f02)) >> 16n) | 0);
    const x01 = v0.d + (Number((BigInt(v1.d - v0.d) * BigInt(f01)) >> 16n) | 0);
    const u02 = v0.g + (Number((BigInt(v2.g - v0.g) * BigInt(f02)) >> 16n) | 0);
    const v02 = v0.i + (Number((BigInt(v2.i - v0.i) * BigInt(f02)) >> 16n) | 0);
    const z02 = v0.m + (Number((BigInt(v2.m - v0.m) * BigInt(f02)) >> 16n) | 0);
    const u01 = v0.g + (Number((BigInt(v1.g - v0.g) * BigInt(f01)) >> 16n) | 0);
    const v01 = v0.i + (Number((BigInt(v1.i - v0.i) * BigInt(f01)) >> 16n) | 0);
    const z01 = v0.m + (Number((BigInt(v1.m - v0.m) * BigInt(f01)) >> 16n) | 0);
    if (leftLongTop) {
      drawScan(py, x02, x01 - x02, u02, v02, z02, u01, v01, z01, f01);
    } else {
      drawScan(py, x01, x02 - x01, u01, v01, z01, u02, v02, z02, f02);
    }
  }

  const leftLongBot = (v2.d - v0.d) * (invZTable[dy02] || 0) > (v2.d - v1.d) * (invZTable[dy12] || 0);
  const inv12 = invZero(invTable, dy12);
  for (let py = v1.e; py < v2.e; py += 1) {
    const f02 = ((py - v0.e) * inv02) | 0;
    const f12 = ((py - v1.e) * inv12) | 0;
    const x02 = v0.d + (Number((BigInt(v2.d - v0.d) * BigInt(f02)) >> 16n) | 0);
    const x12 = v1.d + (Number((BigInt(v2.d - v1.d) * BigInt(f12)) >> 16n) | 0);
    const u02 = v0.g + (Number((BigInt(v2.g - v0.g) * BigInt(f02)) >> 16n) | 0);
    const v02 = v0.i + (Number((BigInt(v2.i - v0.i) * BigInt(f02)) >> 16n) | 0);
    const z02 = v0.m + (Number((BigInt(v2.m - v0.m) * BigInt(f02)) >> 16n) | 0);
    const u12 = v1.g + (Number((BigInt(v2.g - v1.g) * BigInt(f12)) >> 16n) | 0);
    const v12 = v1.i + (Number((BigInt(v2.i - v1.i) * BigInt(f12)) >> 16n) | 0);
    const z12 = v1.m + (Number((BigInt(v2.m - v1.m) * BigInt(f12)) >> 16n) | 0);
    if (leftLongBot) {
      drawScan(py, x02, x12 - x02, u02, v02, z02, u12, v12, z12, f12);
    } else {
      drawScan(py, x12, x02 - x12, u12, v12, z12, u02, v02, z02, f02);
    }
  }
}

// Port of l.java:30-147 & 581-612 (transparent-keyed 128x128 linear texture triangle)
export function drawTransparentPropTriangle(e2, e3, e4, state) {
  const invTable = state.o;
  const P = 0xf00000;
  const c2 = e2.c || 1;
  const c3 = e3.c || 1;
  const c4 = e4.c || 1;
  e2.d = Number((0x780000n + (BigInt(e2.a | 0) * BigInt(P)) / BigInt(c2)) >> 16n) | 0;
  e2.e = Number((0x7e0000n - (BigInt(e2.b | 0) * BigInt(P)) / BigInt(c2)) >> 16n) | 0;
  e3.d = Number((0x780000n + (BigInt(e3.a | 0) * BigInt(P)) / BigInt(c3)) >> 16n) | 0;
  e3.e = Number((0x7e0000n - (BigInt(e3.b | 0) * BigInt(P)) / BigInt(c3)) >> 16n) | 0;
  e4.d = Number((0x780000n + (BigInt(e4.a | 0) * BigInt(P)) / BigInt(c4)) >> 16n) | 0;
  e4.e = Number((0x7e0000n - (BigInt(e4.b | 0) * BigInt(P)) / BigInt(c4)) >> 16n) | 0;

  let v0 = e2, v1 = e3, v2 = e4;
  if (v0.e > v1.e) { const t = v0; v0 = v1; v1 = t; }
  if (v0.e > v2.e) { const t = v0; v0 = v2; v2 = t; }
  if (v1.e > v2.e) { const t = v1; v1 = v2; v2 = t; }

  const n2 = (v1.e - v0.e) * invZero(invTable, v2.e - v0.e);
  const n3 = v0.d + (((v2.d - v0.d) * n2) >> 16) - v1.d;
  let du, dv;
  if (n3 < 0) {
    const inv = invZero(invTable, -n3);
    du = -(v0.f + (((v2.f - v0.f) * n2) >> 16) - v1.f) * inv;
    dv = -(v0.h + (((v2.h - v0.h) * n2) >> 16) - v1.h) * inv;
  } else {
    const inv = invZero(invTable, n3);
    du = (v0.f + (((v2.f - v0.f) * n2) >> 16) - v1.f) * inv;
    dv = (v0.h + (((v2.h - v0.h) * n2) >> 16) - v1.h) * inv;
  }

  const tex = state.af[state.A];
  const pal = state.R[state.A];
  if (!tex || !pal) return;
  const fb = state.s;
  drawLinearTriangleCore(v0, v1, v2, du, dv, invTable, (u, v, px) => {
    const col = pal[tex[(((v >> 16) << 7) + (u >> 16)) & 16383] & 0xff] | 0;
    if (col !== 0) fb[px] = col;
  });
}

// Port of l.java:152-253 & 614-646 (opaque 256x256 linear texture triangle for units)
export function drawUnitTriangle(e2, e3, e4, state) {
  state.rasterHits += 1;
  const invTable = state.o;
  const P = 0xf00000;
  const c2 = e2.c || 1;
  const c3 = e3.c || 1;
  const c4 = e4.c || 1;
  e2.d = Number((0x780000n + (BigInt(e2.a | 0) * BigInt(P)) / BigInt(c2)) >> 16n) | 0;
  e2.e = Number((0x7e0000n - (BigInt(e2.b | 0) * BigInt(P)) / BigInt(c2)) >> 16n) | 0;
  e3.d = Number((0x780000n + (BigInt(e3.a | 0) * BigInt(P)) / BigInt(c3)) >> 16n) | 0;
  e3.e = Number((0x7e0000n - (BigInt(e3.b | 0) * BigInt(P)) / BigInt(c3)) >> 16n) | 0;
  e4.d = Number((0x780000n + (BigInt(e4.a | 0) * BigInt(P)) / BigInt(c4)) >> 16n) | 0;
  e4.e = Number((0x7e0000n - (BigInt(e4.b | 0) * BigInt(P)) / BigInt(c4)) >> 16n) | 0;

  let v0 = e2, v1 = e3, v2 = e4;
  if (v0.e > v1.e) { const t = v0; v0 = v1; v1 = t; }
  if (v0.e > v2.e) { const t = v0; v0 = v2; v2 = t; }
  if (v1.e > v2.e) { const t = v1; v1 = v2; v2 = t; }

  const n2 = (v1.e - v0.e) * invZero(invTable, v2.e - v0.e);
  const n3 = v0.d + (((v2.d - v0.d) * n2) >> 16) - v1.d;
  let du, dv;
  if (n3 < 0) {
    const inv = invZero(invTable, -n3);
    du = -(v0.f + (((v2.f - v0.f) * n2) >> 16) - v1.f) * inv;
    dv = -(v0.h + (((v2.h - v0.h) * n2) >> 16) - v1.h) * inv;
  } else {
    const inv = invZero(invTable, n3);
    du = (v0.f + (((v2.f - v0.f) * n2) >> 16) - v1.f) * inv;
    dv = (v0.h + (((v2.h - v0.h) * n2) >> 16) - v1.h) * inv;
  }

  const tex = state.af[state.A];
  const pal = state.R[state.A];
  if (!tex || !pal) return;
  const fb = state.s;
  drawLinearTriangleCore(v0, v1, v2, du, dv, invTable, (u, v, px) => {
    fb[px] = pal[tex[(((v >> 16) << 8) + (u >> 16)) & 65535] & 0xff] | 0;
  });
}

function drawLinearTriangleCore(v0, v1, v2, du, dv, invTable, plotFn) {
  let rowBase = v0.e * 240;
  let xl = v0.d << 16;
  let xm = v1.d << 16;
  let xr = v0.d << 16;
  let ul = v0.f << 16;
  let um = v1.f << 16;
  let ur = v0.f << 16;
  let vl = v0.h << 16;
  let vm = v1.h << 16;
  let vr = v0.h << 16;

  const inv02 = invZero(invTable, v2.e - v0.e);
  const inv01 = invZero(invTable, v1.e - v0.e);
  const inv12 = invZero(invTable, v2.e - v1.e);
  const dx02 = ((v2.d - v0.d) * inv02) | 0;
  const dx01 = ((v1.d - v0.d) * inv01) | 0;
  const dx12 = ((v2.d - v1.d) * inv12) | 0;
  const du02 = ((v2.f - v0.f) * inv02) | 0;
  const du01 = ((v1.f - v0.f) * inv01) | 0;
  const du12 = ((v2.f - v1.f) * inv12) | 0;
  const dv02 = ((v2.h - v0.h) * inv02) | 0;
  const dv01 = ((v1.h - v0.h) * inv01) | 0;
  const dv12 = ((v2.h - v1.h) * inv12) | 0;

  let py = v0.e;
  if (dx02 < dx01) {
    while (py <= v1.e) {
      let cu = ul, cv = vl;
      let xCol = xl >> 16;
      let px = rowBase + xCol;
      let cnt = ceilFixed16(xr - xl);
      while (--cnt >= 0) {
        cu = (cu + du) | 0;
        cv = (cv + dv) | 0;
        if (py >= 0 && py < VIEWPORT_H && xCol >= 0 && xCol < 240) plotFn(cu, cv, px);
        xCol += 1;
        px += 1;
      }
      xl = (xl + dx02) | 0;
      xr = (xr + dx01) | 0;
      ul = (ul + du02) | 0;
      vl = (vl + dv02) | 0;
      rowBase += 240;
      py += 1;
    }
  } else {
    while (py <= v1.e) {
      let cu = ur, cv = vr;
      let xCol = xr >> 16;
      let px = rowBase + xCol;
      let cnt = ceilFixed16(xl - xr);
      while (--cnt >= 0) {
        cu = (cu + du) | 0;
        cv = (cv + dv) | 0;
        if (py >= 0 && py < VIEWPORT_H && xCol >= 0 && xCol < 240) plotFn(cu, cv, px);
        xCol += 1;
        px += 1;
      }
      xl = (xl + dx02) | 0;
      xr = (xr + dx01) | 0;
      ur = (ur + du01) | 0;
      vr = (vr + dv01) | 0;
      rowBase += 240;
      py += 1;
    }
  }

  if (dx02 + xl < dx12 + xm) {
    while (py < v2.e) {
      let cu = ul, cv = vl;
      let xCol = xl >> 16;
      let px = rowBase + xCol;
      let cnt = ceilFixed16(xm - xl);
      while (--cnt >= 0) {
        cu = (cu + du) | 0;
        cv = (cv + dv) | 0;
        if (py >= 0 && py < VIEWPORT_H && xCol >= 0 && xCol < 240) plotFn(cu, cv, px);
        xCol += 1;
        px += 1;
      }
      xl = (xl + dx02) | 0;
      xm = (xm + dx12) | 0;
      ul = (ul + du02) | 0;
      vl = (vl + dv02) | 0;
      rowBase += 240;
      py += 1;
    }
  } else {
    while (py < v2.e) {
      let cu = um, cv = vm;
      let xCol = xm >> 16;
      let px = rowBase + xCol;
      let cnt = ceilFixed16(xl - xm);
      while (--cnt >= 0) {
        cu = (cu + du) | 0;
        cv = (cv + dv) | 0;
        if (py >= 0 && py < VIEWPORT_H && xCol >= 0 && xCol < 240) plotFn(cu, cv, px);
        xCol += 1;
        px += 1;
      }
      xl = (xl + dx02) | 0;
      xm = (xm + dx12) | 0;
      um = (um + du12) | 0;
      vm = (vm + dv12) | 0;
      rowBase += 240;
      py += 1;
    }
  }
}

// Port of l.java:648-691 (colored 3D square particle)
export function drawParticleSquare(nArray, frustum, state) {
  const color = nArray[11];
  const yaw = wrapAngle360(state.aa);
  const pitch = wrapAngle360(state.Z);
  const cosY = COS_TABLE[yaw];
  const sinY = SIN_TABLE[yaw];
  const cosP = COS_TABLE[pitch];
  const sinP = SIN_TABLE[pitch];
  const dx = (state.ab[0] - nArray[0]) | 0;
  const dy = (state.ab[1] - nArray[1]) | 0;
  const dz = (state.ab[2] - nArray[2]) | 0;
  const camX = Number((BigInt(dx) * BigInt(cosY) - BigInt(dy) * BigInt(sinY)) >> 16n) | 0;
  const b0 = Number((BigInt(dx) * BigInt(sinY) + BigInt(dy) * BigInt(cosY)) >> 16n) | 0;
  const camZ = Number((BigInt(dz) * BigInt(cosP) - BigInt(b0) * BigInt(sinP)) >> 16n) | 0;
  if (camZ <= 0) return;
  const camY = Number((BigInt(dz) * BigInt(sinP) + BigInt(b0) * BigInt(cosP)) >> 16n) | 0;
  const fb = state.s;
  const sx = (120 + Math.trunc((camX * 240) / camZ)) | 0;
  const sy = (126 - Math.trunc((camY * 240) / camZ)) | 0;
  const size = nArray[10] & 0xff;
  let x0 = sx - (size >> 1);
  let y0 = sy - (size >> 1);
  let x1 = x0 + size;
  let y1 = y0 + size;
  if (x0 > frustum[4][2] + 120 || y0 > frustum[2][2] + 126 || x1 < 120 - frustum[3][2] || y1 < 126 - frustum[1][2]) return;
  if (x0 <= 120 - frustum[3][2]) x0 = 120 - frustum[3][2];
  if (y0 <= 126 - frustum[1][2]) y0 = 126 - frustum[1][2];
  if (x1 >= frustum[4][2] + 120) x1 = frustum[4][2] + 120 - 2;
  if (y1 >= frustum[2][2] + 126) y1 = frustum[2][2] + 126 - 3;
  const w = x1 - x0;
  const h = y1 - y0;
  if (w <= 0 || h <= 0) return;
  let base = y0 * 240 + x0;
  for (let row = 0; row < h; row += 1) {
    base += 240;
    const py = y0 + 1 + row;
    if (py < 0 || py >= VIEWPORT_H) continue;
    for (let col = 0; col < w; col += 1) {
      const xCol = x0 + col;
      if (xCol >= 0 && xCol < 240) {
        fb[base + col] = color;
      }
    }
  }
}

// Port of l.java:693-765 (50%-blended u0.png billboard sprite)
export function drawBillboardSprite(spriteId, wx, wy, wz, frustum, state) {
  const fb = state.s;
  const tex = state.ag[spriteId];
  const pal = state.S;
  const cuRec = state.q[spriteId];
  if (!tex || !pal || !cuRec) return;
  const invZTable = state.t;

  const e2 = { j: wx, k: wy, l: wz, a: 0, b: 0, c: 0, d: 0, e: 0 };
  transformPointToCamera(e2, state);
  if (e2.c <= 0) return;
  const sw = cuRec[2];
  const sh = cuRec[3];
  const e3a = e2.a + (cuRec[4] << 16);
  const e3b = e2.b + (cuRec[5] << 16);
  e2.d = (120 + Math.trunc((e2.a * 240) / e2.c)) | 0;
  e2.e = (126 - Math.trunc((e2.b * 240) / e2.c)) | 0;
  const e3d = (120 + Math.trunc((e3a * 240) / e2.c)) | 0;
  const e3e = (126 - Math.trunc((e3b * 240) / e2.c)) | 0;

  let u0 = 0;
  let v0 = 0;
  const hScreen = Math.abs((e2.e - e3e) << 1);
  const wScreen = Math.abs((e2.d - e3d) << 1);
  if (wScreen >= 33600 || hScreen >= 33600 || wScreen === 0 || hScreen === 0) return;
  const stepU = (sw * (invZTable[wScreen] || 0)) | 0;
  const stepV = (sh * (invZTable[hScreen] || 0)) | 0;
  let x0 = e3d - wScreen;
  let y0 = e2.e - (hScreen >> 1);
  let x1 = x0 + wScreen;
  let y1 = y0 + hScreen;
  if (x0 > frustum[4][2] + 120 || y0 > frustum[2][2] + 126 || x1 < 120 - frustum[3][2] || y1 < 126 - frustum[1][2]) return;
  if (x0 <= 120 - frustum[3][2]) {
    u0 = (stepU * (120 - frustum[3][2] - x0)) | 0;
    x0 = 120 - frustum[3][2];
  }
  if (y0 <= 126 - frustum[1][2]) {
    v0 = (stepV * (126 - frustum[1][2] - y0)) | 0;
    y0 = 126 - frustum[1][2];
  }
  if (x1 >= frustum[4][2] + 120) x1 = frustum[4][2] + 120 - 2;
  if (y1 >= frustum[2][2] + 126) y1 = frustum[2][2] + 126 - 3;

  let cv = v0;
  let base = y0 * 240 + x0;
  const rows = y1 - y0;
  const cols = x1 - x0;
  for (let r = 0; r < rows; r += 1) {
    base += 240;
    const py = y0 + 1 + r;
    if (py < 0 || py >= VIEWPORT_H) {
      cv = (cv + stepV) | 0;
      continue;
    }
    let px = base;
    let cu = u0 + (((cv >> 18) * sw) << 18);
    for (let c = 0; c < cols; c += 1) {
      const tIdx = cu >> 18;
      const col = tIdx >= 0 && tIdx < tex.length ? (pal[tex[tIdx] & 0xff] | 0) : 0;
      px += 1;
      const xCol = x0 + 1 + c;
      if (col !== 0 && xCol >= 0 && xCol < 240) {
        const bg = fb[px];
        fb[px] =
          ((((bg & 0xff0000) + (col & 0xff0000)) >> 17) << 16) |
          ((((bg & 0xff00) + (col & 0xff00)) >> 9) << 8) |
          (((bg & 0xff) + (col & 0xff)) >> 1);
      }
      cu = (cu + stepU) | 0;
    }
    cv = (cv + stepV) | 0;
  }
}

// Port of f.java:1892-1988 (RLE first-person weapon blitter into 240x250 framebuffer)
export function drawRleFpWeapon(fb, weaponFrame, xNorm, yNorm, state) {
  const meta = state.bM[weaponFrame];
  const palSrc = state.ao[weaponFrame];
  const rleData = state.ap[weaponFrame];
  if (!meta || !palSrc || !rleData) return;
  let w = meta[0];
  let h = meta[1];
  const fullW = w;
  let dy = 252 - ((yNorm * h) >> 8) - 2;
  let dx = (xNorm * (240 - w)) >> 8;
  state.al = dx;
  state.am = dy;
  if (dx >= 240 || dx + w < 0 || dy >= 252 || dy + h < 0) return;

  const pal = state.bc;
  let amb = state.i[0].t;
  if (amb < 30) amb = 30;
  for (let i = 0; i < palSrc.length; i += 1) {
    const c = palSrc[i];
    pal[i] =
      ((c & 0xff000000) |
        ((((((c >> 16) & 0xff) * amb) >> 8) & 0xff) << 16) |
        ((((((c >> 8) & 0xff) * amb) >> 8) & 0xff) << 8) |
        (((((c & 0xff) * amb) >> 8) & 0xff))) |
      0;
  }

  let sx0 = 0;
  let sy0 = 0;
  let stride = 240 - w;
  if (dx < 0) {
    sx0 = -dx;
    stride -= dx;
    dx = 0;
  }
  if (dy < 0) {
    sy0 = -dy;
    dy = 0;
  }
  if (dx + w > 240) {
    w = 240 - dx;
    stride = 240 - w;
  }
  if (dy + h > 252) {
    h = 252 - dy;
  }

  let si = 0;
  let run = 0;
  let pix = 0;
  let dst = dy * 240 + dx;
  for (let row = sy0; row < h; row += 1) {
    let col = sx0;
    while (col < w) {
      if (run !== 0) {
        if (pix === 0 && run > 0 && col + run <= w) {
          dst += run;
          col += run - 1;
          run = 0;
        } else {
          run -= 1;
          if (pix !== 0 && dst >= 0 && dst < 60000) fb[dst] = pix;
          dst += 1;
        }
      } else {
        if (si >= rleData.length) return;
        const v = rleData[si];
        if (v < 0) {
          run = -v;
          si += 1;
        }
        pix = pal[rleData[si++] & 0xff] || 0;
        if (pix === 0 && run > 0) {
          if (col + run < fullW) {
            dst += run + 1;
            col += run;
            run = 0;
          } else {
            run = run - (fullW - col) + 1;
            dst += fullW - col;
            break;
          }
        } else {
          if (pix !== 0 && dst >= 0 && dst < 60000) fb[dst] = pix;
          dst += 1;
        }
      }
      col += 1;
    }
    dst += stride;
  }
}

// Port of f.java:1425-1739 (portal visibility traversal)
export function collectVisibleSectors(frustum, sectorId, state) {
  const sec = state.g[sectorId];
  if (!sec) return;
  const u = state.u;
  const portals = state.f;
  if (state.aF === 0) {
    for (let i = portals.length - 1; i >= 0; i -= 1) portals[i].e = false;
  }
  const nextFrustum = [0, 0, 0, 0];

  for (let idx = sec.n - 1; idx >= 0; idx -= 1) {
    const porId = sec.m[idx];
    const j2 = portals[porId];
    let nextSec = -1;
    if (!j2.e) {
      const eArray = state.aH;
      const eArray2 = state.x;
      const cam = state.ab;
      const copyPortalVert = (dstV, srcV) => {
        dstV.j = srcV.j; dstV.k = srcV.k; dstV.l = srcV.l;
        dstV.a = srcV.a; dstV.b = srcV.b; dstV.c = srcV.c;
        dstV.f = srcV.f; dstV.h = srcV.h;
      };
      copyPortalVert(eArray[0], j2.b[3]);
      copyPortalVert(eArray[1], j2.b[1]);
      copyPortalVert(eArray[2], j2.b[0]);
      copyPortalVert(eArray[3], j2.b[2]);

      let nearDist = 9830401;
      if (j2.a === 1) {
        if (Math.max(eArray[0].k, eArray[1].k, eArray[2].k) > cam[1] && Math.max(eArray[0].l, eArray[1].l, eArray[2].l) > cam[2]) {
          nearDist = Math.abs(cam[0] - eArray[0].j);
        }
      } else if (j2.a === 2) {
        if (Math.max(eArray[0].j, eArray[1].j, eArray[2].j) > cam[0] && Math.max(eArray[0].l, eArray[1].l, eArray[2].l) > cam[2]) {
          nearDist = Math.abs(cam[1] - eArray[0].k);
        }
      } else if (j2.a === 3) {
        if (Math.max(eArray[0].k, eArray[1].k, eArray[2].k) > cam[1] && Math.max(eArray[0].j, eArray[1].j, eArray[2].j) > cam[0]) {
          nearDist = Math.abs(cam[2] - eArray[0].l);
        }
      }

      if (nearDist <= 0x960000) {
        j2.e = true;
        u[state.aF] = frustum[0];
        u[state.aF + 1] = frustum[1];
        u[state.aF + 2] = frustum[2];
        u[state.aF + 3] = frustum[3];
        nextSec = j2.c === sectorId ? j2.d : j2.c;
        u[state.aF + 4] = nextSec;
        state.aF += 5;
      } else {
        for (let vi = 3; vi >= 0; vi -= 1) transformPointToCamera(eArray[vi], state);
        const invTable = state.t;
        const clipPlane = (src, dst, count, fn) => {
          let outN = 0;
          const ringBase = count * 9;
          for (let i = 0; i < count; i += 1) {
            const pA = src[i];
            const pB = src[FRUSTUM_RING_LOCAL(ringBase + i)];
            const dA = fn(pA);
            const dB = fn(pB);
            const outV = dst[outN];
            if (dA >= 0) {
              outV.a = pA.a; outV.b = pA.b; outV.c = pA.c; outV.f = pA.f; outV.h = pA.h;
              outN += 1;
            }
            if ((dA > 0 && dB < 0) || (dB > 0 && dA < 0)) {
              const target = dst[outN];
              const diff = dB - dA;
              let l3, l2;
              if (diff > 0) {
                const inv = invTable[Math.min(33599, diff)] || 0;
                l3 = dB * inv; l2 = -dA * inv;
              } else {
                const inv = invTable[Math.min(33599, -diff)] || 0;
                l3 = -dB * inv; l2 = dA * inv;
              }
              target.a = Number((BigInt(pA.a | 0) * BigInt(Math.trunc(l3)) + BigInt(pB.a | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
              target.b = Number((BigInt(pA.b | 0) * BigInt(Math.trunc(l3)) + BigInt(pB.b | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
              target.c = Number((BigInt(pA.c | 0) * BigInt(Math.trunc(l3)) + BigInt(pB.c | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
              target.f = Number((BigInt(pA.f | 0) * BigInt(Math.trunc(l3)) + BigInt(pB.f | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
              target.h = Number((BigInt(pA.h | 0) * BigInt(Math.trunc(l3)) + BigInt(pB.h | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
              outN += 1;
            }
          }
          return outN;
        };

        const O = 240;
        let n15 = clipPlane(eArray, eArray2, 4, (v) => Number((BigInt(v.a | 0) * BigInt(O) + BigInt(v.c | 0) * BigInt(frustum[2])) >> 24n) | 0);
        if (n15 > 0) n15 = clipPlane(eArray2, eArray, n15, (v) => Number((BigInt(v.a | 0) * BigInt(-O) + BigInt(v.c | 0) * BigInt(frustum[3])) >> 24n) | 0);
        if (n15 > 0) n15 = clipPlane(eArray, eArray2, n15, (v) => Number((BigInt(v.b | 0) * BigInt(O) + BigInt(v.c | 0) * BigInt(frustum[1])) >> 24n) | 0);
        if (n15 > 0) n15 = clipPlane(eArray2, eArray, n15, (v) => Number((BigInt(v.b | 0) * BigInt(-O) + BigInt(v.c | 0) * BigInt(frustum[0])) >> 24n) | 0);
        if (n15 > 0) {
          for (let vi = n15 - 1; vi >= 0; vi -= 1) projectPoint(eArray[vi], 240 << 16);
          let maxY = eArray[0].e, minY = eArray[0].e;
          let maxX = eArray[0].d, minX = eArray[0].d;
          for (let vi = n15 - 1; vi > 0; vi -= 1) {
            if (maxX < eArray[vi].d) maxX = eArray[vi].d;
            if (minX > eArray[vi].d) minX = eArray[vi].d;
            if (maxY < eArray[vi].e) maxY = eArray[vi].e;
            if (minY > eArray[vi].e) minY = eArray[vi].e;
          }
          u[state.aF] = 126 - minY;
          u[state.aF + 1] = maxY - 126 + 1;
          u[state.aF + 2] = 120 - minX + 1;
          u[state.aF + 3] = maxX - 120 + 1;
          nextSec = j2.c === sectorId ? j2.d : j2.c;
          u[state.aF + 4] = nextSec;
          state.aF += 5;
          j2.e = true;
        }
      }
    }
    if (nextSec >= 0) {
      if (state.Q[nextSec] === 1 || state.Q[nextSec] < 0) {
        const m0 = state.g[nextSec].m[0];
        const m1 = state.g[nextSec].m[1];
        if (m0 >= 0 && portals[m0]) portals[m0].e = true;
        if (m1 >= 0 && portals[m1]) portals[m1].e = true;
      }
      const n7 = state.aF - 5;
      nextFrustum[0] = u[n7];
      nextFrustum[1] = u[n7 + 1];
      nextFrustum[2] = u[n7 + 2];
      nextFrustum[3] = u[n7 + 3];
      if (u[n7 + 4] === 999) {
        u[n7 + 4] = -1;
      } else {
        collectVisibleSectors(nextFrustum, nextSec, state);
      }
    }
  }
}

function FRUSTUM_RING_LOCAL(idx) {
  return (
    [
      0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
      1, 0, 1, 0, 1, 0, 0, 1, 2, 0, 1, 2, 0, 1, 2, 0, 1, 2, 3, 0,
      1, 2, 3, 0, 1, 1, 2, 3, 4, 0, 1, 2, 3, 4, 1, 2, 3, 4, 5, 0,
      1, 2, 3, 1, 2, 3, 4, 5, 6, 0, 1, 2, 1, 2, 3, 4, 5, 6, 7, 0,
      1, 1, 2, 3, 4, 5, 6, 7, 8, 0,
    ][idx] || 0
  );
}

// Port of f.java:1994-2509 (render one sector's geometry + sorted props/units/FX/particles)
export function renderSector(sectorId, planes, state) {
  if (sectorId < 0 || sectorId >= state.Y) return;
  if (planes[1][2] > 126) planes[1][2] = 126;
  if (planes[2][2] > 126) planes[2][2] = 126;
  if (planes[3][2] > 120) planes[3][2] = 120;

  const sec = state.g[sectorId];
  const verts = sec.a;
  const tris = sec.b;
  const triLen = sec.l * 7;
  const inV = state.aH;
  const outV = state.x;
  const v0 = inV[0], v1 = inV[1], v2 = inV[2], fan0 = outV[0];
  const uvs = state.bG;
  transformSectorVertices(verts, sec.k, state);
  const K = state.K;
  const muzX = state.bN >> 16;
  const muzY = state.bO >> 16;

  for (let ti = 0; ti < triLen; ti += 7) {
    let idx = tris[ti];
    v0.a = K[idx]; v0.b = K[idx + 1]; v0.c = K[idx + 2];
    idx = tris[ti + 1];
    v1.a = K[idx]; v1.b = K[idx + 1]; v1.c = K[idx + 2];
    idx = tris[ti + 2];
    v2.a = K[idx]; v2.b = K[idx + 1]; v2.c = K[idx + 2];
    idx = tris[ti + 3];
    v0.f = uvs[idx]; v0.h = uvs[idx + 1];
    idx = tris[ti + 4];
    v1.f = uvs[idx]; v1.h = uvs[idx + 1];
    idx = tris[ti + 5];
    v2.f = uvs[idx]; v2.h = uvs[idx + 1];

    let polyVerts = clipTriangleToFrustum(outV, inV, planes, state.t);
    if (polyVerts > 0) {
      let light = (tris[ti + 6] >> 8) & 255;
      if (state.v) {
        const dx = muzX - verts[tris[ti]];
        const dy = muzY - verts[tris[ti] + 1];
        let falloff = Number((65536n * BigInt(dx * dx + dy * dy)) >> 28n);
        if (falloff > 255) falloff = 255;
        light = Math.min(255, light + (255 - falloff));
      }
      if (state.levelNum === 4) {
        light = addPointLight(verts, tris, ti, light, state.e[0]);
        light = addPointLight(verts, tris, ti, light, state.e[13]);
      }
      state.j = light;
    }
    if (polyVerts-- > 0) {
      state.A = tris[ti + 6] & 255;
      polyVerts -= 1;
      while (--polyVerts >= 0) {
        drawPerspectiveLitTriangle(fan0, outV[polyVerts + 1], outV[polyVerts + 2], state);
      }
    }
  }

  // Sort units, props, billboards, particles back-to-front (f.java:2073-2140)
  const aI = state.aI;
  const aG = state.aG;
  const cam0 = state.ab[0];
  const cam1 = state.ab[1];
  const cam2 = state.ab[2];
  let objCount = 0;
  const startUnit = state.i[0].k ? 0 : 1;
  for (let u = state.ah - 1; u >= startUnit; u -= 1) {
    const unit = state.i[u];
    if (unit.N && sectorId === unit.B) {
      aI[objCount] = u;
      aG[objCount] = Math.abs(unit.w - cam0) + Math.abs(unit.x - cam1) + Math.abs(unit.y - cam2);
      objCount += 1;
    }
  }
  const propBase = state.aZ;
  for (let pIdx = 0; pIdx < state.N; pIdx += 1) {
    const pr = state.e[pIdx];
    if (pr.t && pr.q === sectorId) {
      aI[objCount] = pIdx + propBase;
      aG[objCount] = Math.abs(pr.l - cam0) + Math.abs(pr.m - cam1) + Math.abs(pr.n - cam2);
      objCount += 1;
    }
  }
  const bE = state.bE;
  const fxBase = propBase + state.N;
  let seenFx = 0;
  for (let idx = 0; seenFx < state.bF && idx < bE.length; idx += 1) {
    if (bE[idx][4] === 0) continue;
    if (bE[idx][5] === sectorId) {
      aI[objCount] = idx + fxBase;
      aG[objCount] = Math.abs(bE[idx][0] - cam0) + Math.abs(bE[idx][1] - cam1) + Math.abs(bE[idx][2] - cam2);
      objCount += 1;
    }
    seenFx += 1;
  }
  const ac = state.ac;
  const partBase = fxBase + 15;
  let seenPart = 0;
  for (let idx = 0; seenPart < state.ad && idx < ac.length; idx += 1) {
    if (ac[idx][6] === 0) continue;
    if (ac[idx][7] === sectorId) {
      aI[objCount] = idx + partBase;
      aG[objCount] = Math.abs(ac[idx][0] - cam0) + Math.abs(ac[idx][1] - cam1) + Math.abs(ac[idx][2] - cam2);
      objCount += 1;
    }
    seenPart += 1;
  }

  sortDepthDesc(aG, aI, 0, objCount - 1);

  // Draw sorted entities (f.java:2162-2508)
  const yaw = wrapAngle360(state.aa);
  const pitch = wrapAngle360(state.Z);
  const cosY = COS_TABLE[yaw];
  const sinY = SIN_TABLE[yaw];
  const cosP = COS_TABLE[pitch];
  const sinP = SIN_TABLE[pitch];
  const sortB = state.B;

  for (let k = objCount - 1; k >= 0; k -= 1) {
    const id = aI[k];
    let meshTris = null;
    let triCount = 0;
    let isUnit = false;
    let isCulled = true;
    let isTransparent = false;
    let unitIdx = 0;

    if (id >= partBase) {
      const pIdx = id - partBase;
      const part = ac[pIdx];
      if (part[9] <= -2000) {
        if (part[9] > -2020) {
          drawBillboardSprite(-part[9] - 2000, part[0], part[1], part[2], planes, state);
          continue;
        }
        const ba = state.ba;
        ba.s = -part[9] - 2000;
        if (ba.s > 58) ba.s -= 49;
        const dm = state.d[ba.s];
        if (!dm) continue;
        ba.b = dm.b;
        ba.a = dm.a;
        meshTris = ba.b;
        triCount = ba.b.length >> 4;
        ba.l = part[0]; ba.m = part[1]; ba.n = part[2];
        ba.o = ba.s === 58 ? 0 : part[11];
        ba.p = part[10];
        transformPropMesh(ba, 0, state);
        isTransparent = true;
        isCulled = false;
      } else if (part[9] > 1) {
        drawParticleSquare(part, planes, state);
        continue;
      } else {
        const ba = state.ba;
        ba.s = 56 + part[9];
        const dm = state.d[ba.s];
        if (!dm) continue;
        ba.b = dm.b;
        ba.a = dm.a;
        meshTris = ba.b;
        triCount = ba.b.length >> 4;
        ba.l = part[0]; ba.m = part[1]; ba.n = part[2];
        ba.o = 359 - (part[11] >> 16);
        ba.p = 359 - (part[11] & 0xffff);
        transformDebrisMesh(ba, state);
        isCulled = false;
        isTransparent = part[9] !== 0;
      }
    } else if (id >= fxBase) {
      const fxIdx = id - fxBase;
      const fx = bE[fxIdx];
      const anim = state.ar[fx[3]];
      const spriteId = anim[Math.max(0, fx[4] - 1)] ?? 0;
      drawBillboardSprite(spriteId, fx[0], fx[1], fx[2], planes, state);
      continue;
    } else if (id >= propBase) {
      const pr = state.e[id - propBase];
      if (!pr || !pr.b) continue;
      const w2 = state.d[pr.s];
      if (!w2) continue;
      meshTris = pr.b;
      triCount = pr.b.length >> 4;
      if (pr.s <= 39 || pr.s >= 44) {
        const dx = (state.ab[0] - pr.l) | 0;
        const dy = (state.ab[1] - pr.m) | 0;
        const dz = (state.ab[2] - pr.n) | 0;
        const cx = Number((BigInt(dx) * BigInt(cosY) - BigInt(dy) * BigInt(sinY)) >> 16n) | 0;
        const b0 = Number((BigInt(dx) * BigInt(sinY) + BigInt(dy) * BigInt(cosY)) >> 16n) | 0;
        const cz = (Number((BigInt(dz) * BigInt(cosP) - BigInt(b0) * BigInt(sinP)) >> 16n) | 0) >> 16;
        const cy = (Number((BigInt(dz) * BigInt(sinP) + BigInt(b0) * BigInt(cosP)) >> 16n) | 0) >> 16;
        const cxs = cx >> 16;
        if (
          cz * planes[0][2] <= 0 ||
          cy * planes[1][1] + cz * planes[1][2] <= -w2.c ||
          cy * planes[2][1] + cz * planes[2][2] <= -w2.c ||
          cxs * planes[3][0] + cz * planes[3][2] <= -w2.d ||
          cxs * planes[4][0] + cz * planes[4][2] <= -w2.d
        ) {
          continue;
        }
      }
      transformPropMesh(pr, 0, state);
      state.j = pr.d;
      if (state.v) {
        const dx = (state.bN - pr.l) >> 16;
        const dy = (state.bO - pr.m) >> 16;
        let falloff = Number((65536n * BigInt(dx * dx + dy * dy)) >> 28n);
        if (falloff > 255) falloff = 255;
        state.j = Math.min(255, state.j + (255 - falloff));
      }
      isTransparent = pr.c;
      isCulled = pr.r;
    } else {
      unitIdx = id;
      const unit = state.i[unitIdx];
      meshTris = unit.f;
      const mdl = unit.M !== 0 ? state.h[unit.M] : state.h[1];
      if (!meshTris || !mdl) continue;
      triCount = mdl.e;
      transformUnitMesh(unit, state);
      // Attach held weapon prop to unit mesh (f.java:2272-2387)
      if (!unit.k && unit.M < 3 && unit.P && unit.O !== 0) {
        const ba = state.ba;
        if (attachUnitWeaponToMesh(ba, unit, state)) {
          const wTris = ba.b.length >> 4;
          const vOff = mdl.d * 3;
          let dst = triCount << 4;
          for (let wi = 0; wi < wTris; wi += 1) {
            const src = wi << 4;
            for (let c = 0; c < 16; c += 1) meshTris[dst + c] = ba.b[src + c];
            meshTris[dst] += vOff;
            meshTris[dst + 1] += vOff;
            meshTris[dst + 2] += vOff;
            dst += 16;
          }
          triCount += wTris;
        }
      }
      isCulled = false;
      isUnit = true;
      isTransparent = true;
    }

    if (isUnit) {
      sortMeshTriangles(meshTris, K, triCount, state);
    } else {
      let texBase = meshTris[9];
      if (texBase < 6) {
        texBase += partBase <= id ? ((ac[id - partBase][12] || 1) - 1) : 0;
      }
      state.A = texBase;
      sortMeshTriangles(meshTris, K, meshTris.length >> 4, state);
    }

    for (let ti = triCount - 1; ti >= 0; ti -= 1) {
      const off = sortB[ti] << 4;
      if (isTransparent) {
        const nx = meshTris[off + 13];
        const ny = meshTris[off + 14];
        const nz = meshTris[off + 15];
        const rx = ((nx * cosY - ny * sinY) >> 16);
        const rTemp = ((nx * sinY + ny * cosY) >> 16);
        const rz = ((nz * cosP - rTemp * sinP) >> 16);
        const ry = ((nz * sinP + rTemp * cosP) >> 16);
        meshTris[off + 13] = rx;
        meshTris[off + 14] = ry;
        meshTris[off + 15] = rz;
        const vi = meshTris[off];
        if (rx * K[vi] + ry * K[vi + 1] + rz * K[vi + 2] <= 0) continue;
      }
      let vi = meshTris[off];
      v0.a = K[vi]; v0.b = K[vi + 1]; v0.c = K[vi + 2];
      vi = meshTris[off + 1];
      v1.a = K[vi]; v1.b = K[vi + 1]; v1.c = K[vi + 2];
      vi = meshTris[off + 2];
      v2.a = K[vi]; v2.b = K[vi + 1]; v2.c = K[vi + 2];
      v0.f = meshTris[off + 3]; v0.h = meshTris[off + 4];
      v1.f = meshTris[off + 5]; v1.h = meshTris[off + 6];
      v2.f = meshTris[off + 7]; v2.h = meshTris[off + 8];
      let polyV = clipTriangleToFrustum(outV, inV, planes, state.t);
      if (polyV >= 3) {
        polyV -= 2;
        if (isUnit) {
          const tex = meshTris[off + 9];
          state.A = tex;
          if (tex > 6) {
            while (--polyV >= 0) {
              drawPerspectiveLitTriangle(fan0, outV[polyV + 1], outV[polyV + 2], state);
            }
          } else {
            state.A = state.i[unitIdx].K;
            while (--polyV >= 0) {
              drawUnitTriangle(fan0, outV[polyV + 1], outV[polyV + 2], state);
            }
          }
        } else if (state.A > 6) {
          if (!isCulled) {
            while (--polyV >= 0) {
              drawTransparentPropTriangle(fan0, outV[polyV + 1], outV[polyV + 2], state);
            }
          } else {
            while (--polyV >= 0) {
              drawPerspectiveLitTriangle(fan0, outV[polyV + 1], outV[polyV + 2], state);
            }
          }
        } else {
          while (--polyV >= 0) {
            drawUnitTriangle(fan0, outV[polyV + 1], outV[polyV + 2], state);
          }
        }
      }
    }

    // Auto-aim screen-space vertical feedback (f.java:2481-2505)
    if (isUnit && state.rasterHits !== 0) {
      const target = state.i[unitIdx];
      if (target.M !== 4) {
        const pt = { j: target.w, k: target.x, l: target.y + (state.az[target.M] << 16), a: 0, b: 0, c: 0, d: 0, e: 0 };
        transformPointToCamera(pt, state);
        if (pt.c > 0) {
          projectPoint(pt, 240 << 16);
          state.aA[unitIdx] = 3;
          if (pt.e - 5 >= 126) state.aA[unitIdx] = 1;
          if (pt.e + 5 <= 126) state.aA[unitIdx] = 2;
        }
      }
    }
    state.rasterHits = 0;
  }
}

function addPointLight(verts, tris, ti, light, h2) {
  if (!h2) return light;
  const avgX = Math.trunc((verts[tris[ti]] + verts[tris[ti + 1]] + verts[tris[ti + 2]]) / 3);
  const avgY = Math.trunc((verts[tris[ti] + 1] + verts[tris[ti + 1] + 1] + verts[tris[ti + 2] + 1]) / 3);
  const dx = (h2.l >> 16) - avgX;
  const dy = (h2.m >> 16) - avgY;
  let falloff = Number((65536n * BigInt(dx * dx + dy * dy)) >> 28n);
  if (falloff > 255) falloff = 255;
  return Math.min(255, light + (255 - falloff));
}

function attachUnitWeaponToMesh(ba, unit, state) {
  const f = unit.h;
  const dy = wrapAngle360(unit.D);
  const radZ = UNIT_RADII_FP[unit.M];
  if (unit.M < 2) {
    if (unit.O === 1 && f < 8) {
      ba.l = unit.w + state.bp[f << 1] * -SIN_TABLE[dy];
      ba.m = unit.x + state.bp[f << 1] * -COS_TABLE[dy];
      ba.n = unit.y + (state.bp[(f << 1) + 1] << 16) - radZ;
    } else if (unit.O === 2 && f - 8 >= 0 && f - 8 <= 7) {
      const idx = (f - 8) << 1;
      ba.l = unit.w + state.br[idx] * -SIN_TABLE[dy] + -26 * COS_TABLE[dy];
      ba.m = unit.x + state.br[idx] * -COS_TABLE[dy] + -26 * -SIN_TABLE[dy];
      ba.n = unit.y + (state.br[idx + 1] << 16) - radZ;
    } else if (unit.O === 3 && f - 8 >= 0 && f - 8 <= 7) {
      const idx = (f - 8) << 1;
      ba.l = unit.w + state.bo[idx] * -SIN_TABLE[dy] + -26 * COS_TABLE[dy];
      ba.m = unit.x + state.bo[idx] * -COS_TABLE[dy] + -26 * -SIN_TABLE[dy];
      ba.n = unit.y + (state.bo[idx + 1] << 16) - radZ;
    } else if (unit.O === 4 && f - 8 >= 0 && f - 8 <= 7) {
      const idx = (f - 8) << 1;
      ba.l = unit.w + state.bq[idx] * -SIN_TABLE[dy] + -37 * COS_TABLE[dy];
      ba.m = unit.x + state.bq[idx] * -COS_TABLE[dy] + -37 * -SIN_TABLE[dy];
      ba.n = unit.y + 0xb60000 - radZ;
    }
  } else if (unit.M === 2) {
    if (unit.O === 1) {
      const idx = Math.max(0, Math.min(9, f - 10)) << 1;
      ba.l = unit.w + state.aS[idx] * -SIN_TABLE[dy] + state.aS[idx + 1] * COS_TABLE[dy];
      ba.m = unit.x + state.aS[idx] * -COS_TABLE[dy] + state.aS[idx + 1] * -SIN_TABLE[dy];
      ba.n = unit.y + 0xb10000 - radZ;
    } else if (unit.O === 2 && f - 20 >= 0 && f - 20 <= 20) {
      const idx = (f - 20) << 1;
      ba.l = unit.w + state.aU[idx] * -SIN_TABLE[dy] + state.aU[idx + 1] * COS_TABLE[dy];
      ba.m = unit.x + state.aU[idx] * -COS_TABLE[dy] + state.aU[idx + 1] * -SIN_TABLE[dy];
      ba.n = unit.y + 0xb40000 - radZ;
    } else if (unit.O === 3 && f - 20 >= 0 && f - 20 <= 20) {
      const idx = (f - 20) << 1;
      ba.l = unit.w + state.aR[idx] * -SIN_TABLE[dy] + state.aR[idx + 1] * COS_TABLE[dy];
      ba.m = unit.x + state.aR[idx] * -COS_TABLE[dy] + state.aR[idx + 1] * -SIN_TABLE[dy];
      ba.n = unit.y + 0xad0000 - radZ;
    } else if (unit.O === 4 && f - 20 >= 0 && f - 20 <= 20 && ((f - 20) << 1) < 10) {
      const idx = (f - 20) << 1;
      ba.l = unit.w + state.aT[idx] * -SIN_TABLE[dy] + -26 * COS_TABLE[dy];
      ba.m = unit.x + state.aT[idx] * -COS_TABLE[dy] + -26 * -SIN_TABLE[dy];
      ba.n = unit.y + 0xb60000 - radZ;
    }
  }
  ba.o = 0;
  ba.p = wrapAngle360(359 - unit.D);
  ba.s = unit.O + 51;
  const mIdx = unit.M === 0 ? 1 : unit.M;
  const wMesh = state.d[ba.s];
  const uModel = state.h[mIdx];
  if (!wMesh || !uModel) return false;
  ba.b = new Int16Array(wMesh.b);
  ba.a = wMesh.a;
  transformPropMesh(ba, uModel.d, state);
  return true;
}

// Port of f.java:1741-1887 (render full 3D scene + FP weapon + damage red tint + fade)
export function renderScene3D(state) {
  const fb = state.s;
  fb.fill(0);
  const planes = [
    [0, 0, 1],
    [0, -240, 0],
    [0, 240, 0],
    [240, 0, 0],
    [-240, 0, 0],
  ];
  for (let i = state.f.length - 1; i >= 0; i -= 1) {
    state.f[i].e = false;
  }
  const u = state.u;
  for (let n5 = state.aF - 5; n5 >= 0; n5 -= 5) {
    planes[1][2] = u[n5];
    planes[2][2] = u[n5 + 1];
    planes[3][2] = u[n5 + 2];
    planes[4][2] = u[n5 + 3];
    renderSector(u[n5 + 4], planes, state);
  }
  renderSector(state.X, state.be, state);
  state.aF = 0;

  if (!state.cutsceneActive && !state.i[0].k) {
    if (state.i[0].m === -1 && state.z === -1) {
      let frame = state.aj;
      let wx = state.bA[state.aj << 1] + state.bB;
      let wy = state.bA[(state.aj << 1) + 1] + state.bC;
      if (state.aj !== 0) {
        if (state.aj === 1 && state.bi !== 0 && state.ap[5]) frame = 5;
        if (state.aj === 2 && state.ap[state.bv[state.bt]]) frame = state.bv[state.bt];
        if (state.aj === 3 && state.bi !== 0 && state.ap[7]) frame = 7;
        if (state.aj === 6) {
          frame += state.ax[state.bt] || 0;
          wx = state.ay[state.bt << 1] ?? wx;
          wy = state.ay[(state.bt << 1) + 1] ?? wy;
        }
        if (state.aC > 0) {
          wy = Math.abs(4 - state.aC) << 6;
        } else {
          wy -= state.bK << 2;
        }
        let n4 = wrapAngle360(state.bk << 1);
        let n3 = wrapAngle360(state.bk * 3);
        wy -= 13 + ((COS_TABLE[n3] * 12) >> 16);
        wx = Math.max(0, Math.min(256, wx + 13 + ((SIN_TABLE[n4] * 12) >> 16)));
        wy = Math.max(0, Math.min(256, wy));
        if (frame === 5 && state.ap[10]) {
          const biIdx = Math.max(0, Math.min((state.bd.length >> 1) - 1, state.bi)) << 1;
          const rx = Math.max(0, wx - (state.bd[biIdx] || 0));
          const ry = Math.max(0, wy - (state.bd[biIdx + 1] || 0));
          drawRleFpWeapon(fb, 10, rx, ry, state);
        }
        if (frame === 7 && state.ap[11]) {
          const biIdx = Math.max(0, Math.min((state.aB.length >> 1) - 1, state.bi)) << 1;
          const rx = Math.max(0, wx - (state.aB[biIdx] || 0));
          const ry = Math.max(0, wy - (state.aB[biIdx + 1] || 0));
          drawRleFpWeapon(fb, 11, rx, ry, state);
        }
        drawRleFpWeapon(fb, frame, wx, wy, state);
      }
    } else if (state.aY <= 10) {
      if (state.aY === 0 || (Math.floor(Math.random() * 2) & 1) !== 0) {
        for (let i = 0; i < 59999; i += 1) fb[i] &= 0xff0000;
      }
    }
    if (state.aY > 0) state.aY -= 1;
  }

  if (state.ak !== 255) {
    let f = Math.max(0, Math.min(255, state.ak));
    state.ak = f;
    let rMult = f;
    let rShift = 8;
    if (state.i[0].k) {
      rMult = 1;
      rShift = 0;
    }
    for (let i = 0; i < 60000; i += 1) {
      const c = fb[i];
      fb[i] =
        ((((((c >> 16) & 0xff) * rMult) >> rShift) & 0xff) << 16) |
        ((((((c >> 8) & 0xff) * f) >> 8) & 0xff) << 8) |
        (((((c & 0xff) * f) >> 8) & 0xff));
    }
    if (rShift !== 0 && state.ak < 255) state.ak += 1;
  }
}
