// Exact port of g.java (all 1216 lines) and j.java (all 78 lines)
import { idiv, mulShift, mulShiftLong } from './midp-graphics.js';

// 360-entry 16.16 fixed-point cosine table (g.java:18)
export const COS_TABLE = new Int32Array([
  65536, 65526, 65496, 65446, 65376, 65287, 65177, 65048, 64898, 64729, 64540, 64332, 64104, 63856, 63589, 63303,
  62997, 62672, 62328, 61966, 61584, 61183, 60764, 60326, 59870, 59396, 58903, 58393, 57865, 57319, 56756, 56175,
  55578, 54963, 54332, 53684, 53020, 52339, 51643, 50931, 50203, 49461, 48703, 47930, 47143, 46341, 45525, 44695,
  43852, 42995, 42126, 41243, 40348, 39441, 38521, 37590, 36647, 35693, 34729, 33754, 32768, 31772, 30767, 29753,
  28729, 27697, 26656, 25607, 24550, 23486, 22415, 21336, 20252, 19161, 18064, 16962, 15855, 14742, 13626, 12505,
  11380, 10252, 9121, 7987, 6850, 5712, 4572, 3430, 2287, 1144, 0, -1144, -2287, -3430, -4572, -5712,
  -6850, -7987, -9121, -10252, -11380, -12505, -13626, -14742, -15855, -16962, -18064, -19161, -20252, -21336, -22415, -23486,
  -24550, -25607, -26656, -27697, -28729, -29753, -30767, -31772, -32768, -33754, -34729, -35693, -36647, -37590, -38521, -39441,
  -40348, -41243, -42126, -42995, -43852, -44695, -45525, -46341, -47143, -47930, -48703, -49461, -50203, -50931, -51643, -52339,
  -53020, -53684, -54332, -54963, -55578, -56175, -56756, -57319, -57865, -58393, -58903, -59396, -59870, -60326, -60764, -61183,
  -61584, -61966, -62328, -62672, -62997, -63303, -63589, -63856, -64104, -64332, -64540, -64729, -64898, -65048, -65177, -65287,
  -65376, -65446, -65496, -65526, -65536, -65526, -65496, -65446, -65376, -65287, -65177, -65048, -64898, -64729, -64540, -64332,
  -64104, -63856, -63589, -63303, -62997, -62672, -62328, -61966, -61584, -61183, -60764, -60326, -59870, -59396, -58903, -58393,
  -57865, -57319, -56756, -56175, -55578, -54963, -54332, -53684, -53020, -52339, -51643, -50931, -50203, -49461, -48703, -47930,
  -47143, -46341, -45525, -44695, -43852, -42995, -42126, -41243, -40348, -39441, -38521, -37590, -36647, -35693, -34729, -33754,
  -32768, -31772, -30767, -29753, -28729, -27697, -26656, -25607, -24550, -23486, -22415, -21336, -20252, -19161, -18064, -16962,
  -15855, -14742, -13626, -12505, -11380, -10252, -9121, -7987, -6850, -5712, -4572, -3430, -2287, -1144, 0, 1144,
  2287, 3430, 4572, 5712, 6850, 7987, 9121, 10252, 11380, 12505, 13626, 14742, 15855, 16962, 18064, 19161,
  20252, 21336, 22415, 23486, 24550, 25607, 26656, 27697, 28729, 29753, 30767, 31772, 32768, 33754, 34729, 35693,
  36647, 37590, 38521, 39441, 40348, 41243, 42126, 42995, 43852, 44695, 45525, 46341, 47143, 47930, 48703, 49461,
  50203, 50931, 51643, 52339, 53020, 53684, 54332, 54963, 55578, 56175, 56756, 57319, 57865, 58393, 58903, 59396,
  59870, 60326, 60764, 61183, 61584, 61966, 62328, 62672, 62997, 63303, 63589, 63856, 64104, 64332, 64540, 64729,
  64898, 65048, 65177, 65287, 65376, 65446, 65496, 65526,
]);

// 360-entry 16.16 fixed-point sine table (g.java:19)
export const SIN_TABLE = new Int32Array([
  0, 1144, 2287, 3430, 4572, 5712, 6850, 7987, 9121, 10252, 11380, 12505, 13626, 14742, 15855, 16962,
  18064, 19161, 20252, 21336, 22415, 23486, 24550, 25607, 26656, 27697, 28729, 29753, 30767, 31772, 32768, 33754,
  34729, 35693, 36647, 37590, 38521, 39441, 40348, 41243, 42126, 42995, 43852, 44695, 45525, 46341, 47143, 47930,
  48703, 49461, 50203, 50931, 51643, 52339, 53020, 53684, 54332, 54963, 55578, 56175, 56756, 57319, 57865, 58393,
  58903, 59396, 59870, 60326, 60764, 61183, 61584, 61966, 62328, 62672, 62997, 63303, 63589, 63856, 64104, 64332,
  64540, 64729, 64898, 65048, 65177, 65287, 65376, 65446, 65496, 65526, 65536, 65526, 65496, 65446, 65376, 65287,
  65177, 65048, 64898, 64729, 64540, 64332, 64104, 63856, 63589, 63303, 62997, 62672, 62328, 61966, 61584, 61183,
  60764, 60326, 59870, 59396, 58903, 58393, 57865, 57319, 56756, 56175, 55578, 54963, 54332, 53684, 53020, 52339,
  51643, 50931, 50203, 49461, 48703, 47930, 47143, 46341, 45525, 44695, 43852, 42995, 42126, 41243, 40348, 39441,
  38521, 37590, 36647, 35693, 34729, 33754, 32768, 31772, 30767, 29753, 28729, 27697, 26656, 25607, 24550, 23486,
  22415, 21336, 20252, 19161, 18064, 16962, 15855, 14742, 13626, 12505, 11380, 10252, 9121, 7987, 6850, 5712,
  4572, 3430, 2287, 1144, 0, -1144, -2287, -3430, -4572, -5712, -6850, -7987, -9121, -10252, -11380, -12505,
  -13626, -14742, -15855, -16962, -18064, -19161, -20252, -21336, -22415, -23486, -24550, -25607, -26656, -27697, -28729, -29753,
  -30767, -31772, -32768, -33754, -34729, -35693, -36647, -37590, -38521, -39441, -40348, -41243, -42126, -42995, -43852, -44695,
  -45525, -46341, -47143, -47930, -48703, -49461, -50203, -50931, -51643, -52339, -53020, -53684, -54332, -54963, -55578, -56175,
  -56756, -57319, -57865, -58393, -58903, -59396, -59870, -60326, -60764, -61183, -61584, -61966, -62328, -62672, -62997, -63303,
  -63589, -63856, -64104, -64332, -64540, -64729, -64898, -65048, -65177, -65287, -65376, -65446, -65496, -65526, -65536, -65526,
  -65496, -65446, -65376, -65287, -65177, -65048, -64898, -64729, -64540, -64332, -64104, -63856, -63589, -63303, -62997, -62672,
  -62328, -61966, -61584, -61183, -60764, -60326, -59870, -59396, -58903, -58393, -57865, -57319, -56756, -56175, -55578, -54963,
  -54332, -53684, -53020, -52339, -51643, -50931, -50203, -49461, -48703, -47930, -47143, -46341, -45525, -44695, -43852, -42995,
  -42126, -41243, -40348, -39441, -38521, -37590, -36647, -35693, -34729, -33754, -32768, -31772, -30767, -29753, -28729, -27697,
  -26656, -25607, -24550, -23486, -22415, -21336, -20252, -19161, -18064, -16962, -15855, -14742, -13626, -12505, -11380, -10252,
  -9121, -7987, -6850, -5712, -4572, -3430, -2287, -1144,
]);

export const UNIT_MAX_SPEEDS = [
  [20, 40, 200, 70],
  [20, 40, 200, 70],
  [20, 40, 200, 70],
  [40, 120, 200, 70],
  [20, 60, 200, 70],
];
export const UNIT_MAX_HEIGHT = [125, 125, 125, 200, 200];
export const UNIT_RADII_FP = [0x7d0000, 0x7d0000, 0x7d0000, 0xdc0000, 0xc80000];
export const UNIT_RADII_SQ = [15625, 16900, 15625, 48400, 40000];

// Port of f.java:157
export const FRUSTUM_RING = [
  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
  1, 0, 1, 0, 1, 0, 0, 1, 2, 0, 1, 2, 0, 1, 2, 0, 1, 2, 3, 0,
  1, 2, 3, 0, 1, 1, 2, 3, 4, 0, 1, 2, 3, 4, 1, 2, 3, 4, 5, 0,
  1, 2, 3, 1, 2, 3, 4, 5, 6, 0, 1, 2, 1, 2, 3, 4, 5, 6, 7, 0,
  1, 1, 2, 3, 4, 5, 6, 7, 8, 0,
];

function wrapAngle(deg) {
  let a = deg | 0;
  a %= 360;
  if (a < 0) a += 360;
  return a;
}

function intSqrt(n6) {
  let rem = n6 | 0;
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

// Port of j.java:10-77 (5-plane frustum clipper for triangle -> polygon)
export function clipTriangleToFrustum(outVerts, inVerts, planes, invDiffTable) {
  let n2 = -2097152;
  let n3 = 3;
  let n4 = 0;
  let src = inVerts;
  let dst = outVerts;

  for (let n5 = 0; n5 < 5; n5 += 1) {
    const pl = planes[n5];
    const p0 = pl[0];
    const p1 = pl[1];
    const p2 = pl[2];
    n4 = 0;
    const n9 = n3 * 9;
    for (let n10 = 0; n10 < n3; n10 += 1) {
      const e2 = src[n10];
      const e3 = src[FRUSTUM_RING[n9 + n10]];
      let e4 = dst[n4];
      const d0 = Number(
        (BigInt(e2.a | 0) * BigInt(p0 | 0) +
          BigInt(e2.b | 0) * BigInt(p1 | 0) +
          BigInt((e2.c + n2) | 0) * BigInt(p2 | 0)) >>
          22n,
      ) | 0;
      const d1 = Number(
        (BigInt(e3.a | 0) * BigInt(p0 | 0) +
          BigInt(e3.b | 0) * BigInt(p1 | 0) +
          BigInt((e3.c + n2) | 0) * BigInt(p2 | 0)) >>
          22n,
      ) | 0;
      if (d0 >= 0) {
        e4.a = e2.a;
        e4.b = e2.b;
        e4.c = e2.c;
        e4.f = e2.f;
        e4.h = e2.h;
        n4 += 1;
        e4 = dst[n4];
      }
      const diff = d1 - d0;
      let l3;
      let l2;
      if (diff > 0) {
        const inv = invDiffTable[Math.min(33599, diff)] || 0;
        l3 = d1 * inv;
        l2 = -d0 * inv;
      } else {
        const inv = invDiffTable[Math.min(33599, -diff)] || 0;
        l3 = -d1 * inv;
        l2 = d0 * inv;
      }
      if ((d0 > 0 && d1 < 0) || (d1 > 0 && d0 < 0)) {
        e4.a = Number((BigInt(e2.a | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.a | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
        e4.b = Number((BigInt(e2.b | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.b | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
        e4.c = Number((BigInt(e2.c | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.c | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
        e4.f = (Number((BigInt(e2.f | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.f | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0);
        e4.h = (Number((BigInt(e2.h | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.h | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0);
        n4 += 1;
      }
    }
    if (n4 === 0) return 0;
    if (n5 === 0) n2 = 0;
    const tmp = dst;
    dst = src;
    src = tmp;
    n3 = n4;
  }
  return n4;
}

// Port of g.java:693-696
export function projectPoint(e2, projScale = 240 << 16) {
  const cz = e2.c || 1;
  e2.d = (Number((0x780000n + (BigInt(e2.a | 0) * BigInt(projScale)) / BigInt(cz)) >> 16n)) | 0;
  e2.e = (Number((0x7e0000n - (BigInt(e2.b | 0) * BigInt(projScale)) / BigInt(cz)) >> 16n)) | 0;
}

// Port of g.java:1208-1214
export function transformPointToCamera(e2, state) {
  const cam = state.ab;
  const yaw = wrapAngle(state.aa);
  const pitch = wrapAngle(state.Z);
  const cy = COS_TABLE[yaw];
  const sy = SIN_TABLE[yaw];
  const cp = COS_TABLE[pitch];
  const sp = SIN_TABLE[pitch];
  const dx = (cam[0] - e2.j) | 0;
  const dy = (cam[1] - e2.k) | 0;
  const dz = (cam[2] - e2.l) | 0;
  e2.a = Number((BigInt(dx) * BigInt(cy) - BigInt(dy) * BigInt(sy)) >> 16n) | 0;
  const b0 = Number((BigInt(dx) * BigInt(sy) + BigInt(dy) * BigInt(cy)) >> 16n) | 0;
  e2.c = Number((BigInt(dz) * BigInt(cp) - BigInt(b0) * BigInt(sp)) >> 16n) | 0;
  e2.b = Number((BigInt(dz) * BigInt(sp) + BigInt(b0) * BigInt(cp)) >> 16n) | 0;
}

// Port of g.java:1185-1206
export function transformSectorVertices(sArray, n2, state) {
  const cam = state.ab;
  const K = state.K;
  const cx = cam[0] >> 16;
  const cy = cam[1] >> 16;
  const cz = cam[2] >> 16;
  const yaw = wrapAngle(state.aa);
  const pitch = wrapAngle(state.Z);
  const cosY = COS_TABLE[yaw];
  const sinY = SIN_TABLE[yaw];
  const cosP = COS_TABLE[pitch];
  const sinP = SIN_TABLE[pitch];
  for (let i = n2 - 1; i >= 0; i -= 1) {
    const off = i * 3;
    const ny = cy - sArray[off + 1];
    const nx = cx - sArray[off];
    K[off] = (nx * cosY - ny * sinY) | 0;
    K[off + 1] = (nx * sinY + ny * cosY) | 0;
    const nz = cz - sArray[off + 2];
    const bShift = K[off + 1] >> 16;
    K[off + 2] = (nz * cosP - bShift * sinP) | 0;
    K[off + 1] = (nz * sinP + bShift * cosP) | 0;
  }
}

// Port of g.java:751-793
export function transformPropMesh(h2, n2Start, state) {
  const sArray = h2.a;
  const sArray2 = h2.b;
  const propDef = state.d[h2.s];
  if (!sArray || !sArray2 || !propDef) return;
  const cam0 = state.ab[0];
  const cam1 = state.ab[1];
  const cam2 = state.ab[2];
  const yaw = wrapAngle(state.aa);
  const pitch = wrapAngle(state.Z);
  const hp = wrapAngle(h2.p);
  const ho = wrapAngle(h2.o);
  const n9 = COS_TABLE[hp];
  const n10 = SIN_TABLE[hp];
  const n11 = COS_TABLE[ho];
  const n12 = SIN_TABLE[ho];
  let n13 = propDef.k;
  let n14 = (n13 - 1) * 3;
  let n15 = n14 + n2Start * 3;
  const K = state.K;
  const cosYaw = COS_TABLE[yaw];
  const sinYaw = SIN_TABLE[yaw];
  const cosPitch = COS_TABLE[pitch];
  const sinPitch = SIN_TABLE[pitch];
  while (--n13 >= 0) {
    K[n15] = (sArray[n14] * n9 - sArray[n14 + 1] * n10) | 0;
    let n3 = Math.floor((sArray[n14] * n10 + sArray[n14 + 1] * n9) / 65536) | 0;
    K[n15 + 2] = (sArray[n14 + 2] * n11 - n3 * n12) | 0;
    n3 = (sArray[n14 + 2] * n12 + n3 * n11) | 0;
    let n2 = (cam1 - (n3 + h2.m)) >> 16;
    n3 = (cam0 - (K[n15] + h2.l)) >> 16;
    K[n15] = (n3 * cosYaw - n2 * sinYaw) | 0;
    n3 = Math.floor((n3 * sinYaw + n2 * cosYaw) / 65536) | 0;
    n2 = (cam2 - (K[n15 + 2] + h2.n)) >> 16;
    K[n15 + 2] = (n2 * cosPitch - n3 * sinPitch) | 0;
    K[n15 + 1] = (n2 * sinPitch + n3 * cosPitch) | 0;
    n14 -= 3;
    n15 -= 3;
  }
  let triCount = sArray2.length >> 4;
  while (--triCount >= 0) {
    const off = triCount << 4;
    const nx = sArray2[off + 10];
    let ny = sArray2[off + 11];
    sArray2[off + 13] = ((nx * n9 - ny * n10) >> 16);
    ny = ((nx * n10 + ny * n9) >> 16);
    sArray2[off + 15] = ((sArray2[off + 12] * n11 - ny * n12) >> 16);
    sArray2[off + 14] = ((sArray2[off + 12] * n12 + ny * n11) >> 16);
  }
}

// Port of g.java:795-836
export function transformDebrisMesh(h2, state) {
  const sArray = h2.a;
  const sArray2 = h2.b;
  const propDef = state.d[h2.s];
  if (!sArray || !sArray2 || !propDef) return;
  const cam0 = state.ab[0];
  const cam1 = state.ab[1];
  const cam2 = state.ab[2];
  const yaw = wrapAngle(state.aa);
  const pitch = wrapAngle(state.Z);
  const hp = wrapAngle(h2.p);
  const ho = wrapAngle(h2.o);
  const n9 = COS_TABLE[hp];
  const n10 = SIN_TABLE[hp];
  const n11 = COS_TABLE[ho];
  const n12 = SIN_TABLE[ho];
  let n13 = propDef.k;
  let n14 = (n13 - 1) * 3;
  const K = state.K;
  const cosYaw = COS_TABLE[yaw];
  const sinYaw = SIN_TABLE[yaw];
  const cosPitch = COS_TABLE[pitch];
  const sinPitch = SIN_TABLE[pitch];
  while (--n13 >= 0) {
    K[n14 + 2] = (sArray[n14 + 1] * n11 - sArray[n14 + 2] * n12) | 0;
    let n3 = Math.floor((sArray[n14 + 1] * n12 + sArray[n14 + 2] * n11) / 65536) | 0;
    K[n14] = (sArray[n14] * n9 - n3 * n10) | 0;
    n3 = (sArray[n14] * n10 + n3 * n9) | 0;
    let n2 = (cam1 - (n3 + h2.m)) >> 16;
    n3 = (cam0 - (K[n14] + h2.l)) >> 16;
    K[n14] = (n3 * cosYaw - n2 * sinYaw) | 0;
    n3 = Math.floor((n3 * sinYaw + n2 * cosYaw) / 65536) | 0;
    n2 = (cam2 - (K[n14 + 2] + h2.n)) >> 16;
    K[n14 + 2] = (n2 * cosPitch - n3 * sinPitch) | 0;
    K[n14 + 1] = (n2 * sinPitch + n3 * cosPitch) | 0;
    n14 -= 3;
  }
  let triCount = sArray2.length >> 4;
  while (--triCount >= 0) {
    const off = triCount << 4;
    const ny = sArray2[off + 11];
    let nz = sArray2[off + 12];
    sArray2[off + 15] = ((ny * n11 - nz * n12) >> 16);
    nz = ((ny * n12 + nz * n11) >> 16);
    sArray2[off + 13] = ((sArray2[off + 10] * n9 - nz * n10) >> 16);
    sArray2[off + 14] = ((sArray2[off + 10] * n10 + nz * n9) >> 16);
  }
}

// Port of g.java:838-880
export function transformUnitMesh(p2, state) {
  const sArray = p2.e?.[p2.h];
  const byArray = p2.v?.[p2.h];
  const sArray2 = p2.f;
  const mdl = state.h[p2.M !== 0 ? p2.M : 1];
  if (!sArray || !byArray || !sArray2 || !mdl) return;
  const cam0 = state.ab[0];
  const cam1 = state.ab[1];
  const cam2 = state.ab[2];
  const yaw = wrapAngle(state.aa);
  const pitch = wrapAngle(state.Z);
  const n10 = p2.y - UNIT_RADII_FP[p2.M];
  const n11 = -p2.E[0];
  const n12 = -p2.E[1];
  let n13 = mdl.d;
  let n14 = (n13 - 1) * 3;
  const K = state.K;
  const cosYaw = COS_TABLE[yaw];
  const sinYaw = SIN_TABLE[yaw];
  const cosPitch = COS_TABLE[pitch];
  const sinPitch = SIN_TABLE[pitch];
  while (--n13 >= 0) {
    K[n14] = (sArray[n14] * n11 - sArray[n14 + 1] * n12) | 0;
    let n4 = (sArray[n14] * n12 + sArray[n14 + 1] * n11) | 0;
    K[n14 + 2] = sArray[n14 + 2] << 16;
    let n3 = (cam1 - (n4 + p2.x)) >> 16;
    let n2 = (cam0 - (K[n14] + p2.w)) >> 16;
    K[n14] = (n2 * cosYaw - n3 * sinYaw) | 0;
    n4 = Math.floor((n2 * sinYaw + n3 * cosYaw) / 65536) | 0;
    n3 = (cam2 - (K[n14 + 2] + n10)) >> 16;
    K[n14 + 2] = (n3 * cosPitch - n4 * sinPitch) | 0;
    K[n14 + 1] = (n3 * sinPitch + n4 * cosPitch) | 0;
    n14 -= 3;
  }
  let triCount = mdl.e;
  let n3 = triCount * 3 - 1;
  while (--triCount >= 0) {
    const off = triCount << 4;
    const nx = byArray[n3 - 2];
    const ny = byArray[n3 - 1];
    sArray2[off + 13] = ((nx * n11 - ny * n12) >> 16);
    sArray2[off + 14] = ((nx * n12 + ny * n11) >> 16);
    sArray2[off + 15] = byArray[n3];
    n3 -= 3;
  }
}

// Port of g.java:698-722
export function sortDepthDesc(keys, indices, left, right) {
  let l = left;
  while (l < right) {
    const pivot = keys[right];
    let store = l;
    for (let i = l; i <= right; i += 1) {
      if (keys[i] <= pivot) {
        const tk = keys[store];
        keys[store] = keys[i];
        keys[i] = tk;
        const ti = indices[store];
        indices[store] = indices[i];
        indices[i] = ti;
        store += 1;
      }
    }
    const split = store - 1;
    sortDepthDesc(keys, indices, l, split - 1);
    l = split + 1;
  }
}

// Port of g.java:978-1003
export function sortMeshTriangles(sArray, K, count, state) {
  const B = state.B;
  const y = state.y;
  for (let i = 0; i < count; i += 1) {
    const off = i << 4;
    y[i] = (K[sArray[off] + 2] || 0) + (K[sArray[off + 1] + 2] || 0) + (K[sArray[off + 2] + 2] || 0);
    B[i] = i;
  }
  sortDepthDesc(y, B, 0, count - 1);
}

// Port of g.java:1177-1183
export function dirFromAngles(outArr, pitch, yaw) {
  const p = wrapAngle(pitch);
  const y = wrapAngle(yaw);
  outArr[0] = mulShift(-SIN_TABLE[y], -SIN_TABLE[p], 16);
  outArr[1] = mulShift(-COS_TABLE[y], -SIN_TABLE[p], 16);
  outArr[2] = -COS_TABLE[p];
}

// Port of g.java:299-312
export function updateCameraSector(state) {
  const sectors = state.g;
  const cam = state.ab;
  const cur = sectors[state.X];
  if (!cur || cur.d < cam[0] || cur.g > cam[0] || cur.e < cam[1] || cur.h > cam[1] || cur.f < cam[2] || cur.i > cam[2]) {
    for (let i = state.Y - 1; i >= 0; i -= 1) {
      const c2 = sectors[i];
      if (c2.d > cam[0] && c2.g < cam[0] && c2.e > cam[1] && c2.h < cam[1] && c2.f > cam[2] && c2.i < cam[2]) {
        state.X = i;
        return;
      }
    }
    for (let i = state.Y - 1; i >= 0; i -= 1) {
      const c2 = sectors[i];
      if (c2.d >= cam[0] && c2.g <= cam[0] && c2.e >= cam[1] && c2.h <= cam[1] && c2.f >= cam[2] && c2.i <= cam[2]) {
        state.X = i;
        return;
      }
    }
  }
}

// Port of g.java:314-329
export function updatePropSector(h2, state) {
  const sectors = state.g;
  const c2 = sectors[h2.q];
  if (!c2 || c2.d < h2.l || c2.g > h2.l || c2.e < h2.m || c2.h > h2.m || c2.f < h2.n || c2.i > h2.n) {
    for (let i = state.Y - 1; i >= 0; i -= 1) {
      const s = sectors[i];
      if (s.d > h2.l && s.g < h2.l && s.e > h2.m && s.h < h2.m && s.f >= h2.n && s.i <= h2.n) {
        h2.q = i;
        return 1;
      }
    }
    return 2;
  }
  return 0;
}

// Port of g.java:331-346
export function updateParticleSector(nArray, state) {
  const sectors = state.g;
  const c2 = sectors[nArray[7]];
  if (!c2 || c2.d < nArray[0] || c2.g > nArray[0] || c2.e < nArray[1] || c2.h > nArray[1] || c2.f < nArray[2] || c2.i > nArray[2]) {
    for (let i = state.Y - 1; i >= 0; i -= 1) {
      const s = sectors[i];
      if (s.d > nArray[0] && s.g < nArray[0] && s.e > nArray[1] && s.h < nArray[1] && s.f >= nArray[2] && s.i <= nArray[2]) {
        nArray[7] = i;
        return true;
      }
    }
    return false;
  }
  return true;
}

// Port of g.java:133-226 (ray vs sector portals)
export function raycastPortals(sectorId, e2, e3, ignorePortal, state) {
  const portals = state.f;
  const sec = state.g[sectorId];
  if (!sec) return -1;
  const porList = sec.m;
  const invTable = state.t;
  for (let i = sec.n - 1; i >= 0; i -= 1) {
    const porIdx = porList[i];
    if (porIdx === ignorePortal) continue;
    const j2 = portals[porIdx];
    const p0 = j2.b[0];
    const p1 = j2.b[1];
    const p2 = j2.b[2];
    let n4 = 0, n5 = 0, minX = 0, maxX = 0, minY = 0, maxY = 0, minZ = 0, maxZ = 0;
    if (j2.a === 1) {
      n4 = e2.j - p0.j;
      n5 = e3.j - p0.j;
      maxY = Math.max(p0.k, p1.k, p2.k);
      minY = Math.min(p0.k, p1.k, p2.k);
      maxZ = Math.max(p0.l, p1.l, p2.l);
      minZ = Math.min(p0.l, p1.l, p2.l);
    } else if (j2.a === 2) {
      n4 = e2.k - p0.k;
      n5 = e3.k - p0.k;
      maxX = Math.max(p0.j, p1.j, p2.j);
      minX = Math.min(p0.j, p1.j, p2.j);
      maxZ = Math.max(p0.l, p1.l, p2.l);
      minZ = Math.min(p0.l, p1.l, p2.l);
    } else if (j2.a === 3) {
      n4 = e2.l - p0.l;
      n5 = e3.l - p0.l;
      maxX = Math.max(p0.j, p1.j, p2.j);
      minX = Math.min(p0.j, p1.j, p2.j);
      maxY = Math.max(p0.k, p1.k, p2.k);
      minY = Math.min(p0.k, p1.k, p2.k);
    }
    if ((n5 >= 0 && n4 <= 0) || (n4 >= 0 && n5 <= 0)) {
      const s4 = n4 >> 16;
      const s5 = n5 >> 16;
      const diff = s5 - s4;
      let l3, l2;
      if (diff > 0) {
        const inv = invTable[Math.min(33599, diff)] || 0;
        l3 = s5 * inv;
        l2 = -s4 * inv;
      } else if (s4 - s5 >= 33600) {
        l3 = -s5;
        l2 = s4;
      } else {
        const inv = invTable[Math.min(33599, s4 - s5)] || 0;
        l3 = -s5 * inv;
        l2 = s4 * inv;
      }
      const hx = Number((BigInt(e2.j | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.j | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      const hy = Number((BigInt(e2.k | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.k | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      const hz = Number((BigInt(e2.l | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.l | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      if (j2.a === 1 && minZ <= hz && minY <= hy && maxZ >= hz && maxY >= hy) {
        e2.j = hx; e2.k = hy; e2.l = hz;
        return porIdx;
      }
      if (j2.a === 2 && minZ <= hz && minX <= hx && maxZ >= hz && maxX >= hx) {
        e2.j = hx; e2.k = hy; e2.l = hz;
        return porIdx;
      }
      if (j2.a === 3 && minX <= hx && minY <= hy && maxX >= hx && maxY >= hy) {
        e2.j = hx; e2.k = hy; e2.l = hz;
        return porIdx;
      }
    }
  }
  return -1;
}

// Port of g.java:52-84 (ray vs sector wall planes)
export function raycastSectorWalls(sectorId, e2, e3, state) {
  let hit = -1;
  const invTable = state.t;
  const planes = state.g[sectorId].j;
  const verts = state.g[sectorId].a;
  const normals = state.c;
  for (let i = planes.length - 2; i >= 0; i -= 2) {
    const ni = planes[i];
    const vi = planes[i + 1];
    const d0 =
      ((BigInt((e2.j >> 16) - verts[vi]) * BigInt(normals[ni]) +
        BigInt((e2.k >> 16) - verts[vi + 1]) * BigInt(normals[ni + 1]) +
        BigInt((e2.l >> 16) - verts[vi + 2]) * BigInt(normals[ni + 2])) >>
        16n);
    const d1 =
      ((BigInt((e3.j >> 16) - verts[vi]) * BigInt(normals[ni]) +
        BigInt((e3.k >> 16) - verts[vi + 1]) * BigInt(normals[ni + 1]) +
        BigInt((e3.l >> 16) - verts[vi + 2]) * BigInt(normals[ni + 2])) >>
        16n);
    const n2 = Number(d0) | 0;
    const n5 = Number(d1) | 0;
    const diff = n5 - n2;
    let l3, l2;
    if (diff > 0) {
      const inv = invTable[Math.min(33599, diff)] || 0;
      l3 = n5 * inv;
      l2 = -n2 * inv;
    } else if (-diff < 33600) {
      const inv = invTable[Math.min(33599, -diff)] || 0;
      l3 = -n5 * inv;
      l2 = n2 * inv;
    } else {
      l3 = -n5;
      l2 = n2;
    }
    if (n5 <= 0) {
      e3.j = Number((BigInt(e2.j | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.j | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      e3.k = Number((BigInt(e2.k | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.k | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      e3.l = Number((BigInt(e2.l | 0) * BigInt(Math.trunc(l3)) + BigInt(e3.l | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      hit = i;
    }
  }
  return hit;
}

// Port of g.java:86-107 (ray vs unit cylinder/ellipsoid)
export function raycastUnitHit(e2, radiusSq, e3, e4) {
  const dx3 = e3.j - e2.j;
  const dy3 = e3.k - e2.k;
  const dz3 = e3.l - e2.l;
  if (dx3 * dx3 * 8 + dy3 * dy3 * 8 + dz3 * dz3 <= radiusSq) {
    e4.j = e3.j;
    e4.k = e3.k;
    e4.l = e3.l;
    return true;
  }
  const dx4 = e4.j - e2.j;
  const dy4 = e4.k - e2.k;
  const dz4 = e4.l - e2.l;
  if (dx4 * dx4 * 8 + dy4 * dy4 * 8 + dz4 * dz4 <= radiusSq) {
    return true;
  }
  e4.g =
    (Math.floor((e2.j * e3.a + e2.k * e3.b + e2.l * e3.c) / 65536) -
      Math.floor((e3.j * e3.a + e3.k * e3.b + e3.l * e3.c) / 65536)) |
    0;
  e4.a = (e3.j + Math.floor((e4.g * e3.a) / 65536)) | 0;
  e4.b = (e3.k + Math.floor((e4.g * e3.b) / 65536)) | 0;
  e4.c = (e3.l + Math.floor((e4.g * e3.c) / 65536)) | 0;
  const dxa = e4.a - e2.j;
  const dya = e4.b - e2.k;
  const dza = e4.c - e2.l;
  if (dxa * dxa * 8 + dya * dya * 8 + dza * dza <= radiusSq && e4.g >= 0 && e4.g <= e2.m) {
    e4.j = e4.a;
    e4.k = e4.b;
    e4.l = e4.c;
    return true;
  }
  return false;
}

// Port of g.java:1017-1165 (ray vs prop AABB)
export function raycastPropAabb(e2, e3, e4, h2, state) {
  const invTable = state.t;
  let n3 = -1;
  const w2 = state.d[h2.s];
  if (!w2) return -1;
  const maxX = w2.e + h2.l;
  const maxY = w2.f + h2.m;
  const maxZ = w2.g + h2.n;
  const minX = w2.h + h2.l;
  const minY = w2.i + h2.m;
  const minZ = w2.j + h2.n;
  const bestDist = Math.abs(e2.j - e3.j) + Math.abs(e2.k - e3.k) + Math.abs(e2.l - e3.l);

  const testFace = (n10, n11, checkFn, axis, offset10, setFn) => {
    if ((n11 >= 0 && n10 <= 0) || (n10 >= 0 && n11 <= 0)) {
      let l4, l2;
      if (n11 - n10 > 0) {
        const inv = invTable[Math.min(33599, n11 - n10)] || 0;
        l4 = n11 * inv;
        l2 = -n10 * inv;
      } else {
        const inv = invTable[Math.min(33599, n10 - n11)] || 0;
        l4 = -n11 * inv;
        l2 = n10 * inv;
      }
      const hx = Number((BigInt(e3.j | 0) * BigInt(Math.trunc(l4)) + BigInt(e4.j | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      const hy = Number((BigInt(e3.k | 0) * BigInt(Math.trunc(l4)) + BigInt(e4.k | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      const hz = Number((BigInt(e3.l | 0) * BigInt(Math.trunc(l4)) + BigInt(e4.l | 0) * BigInt(Math.trunc(l2))) >> 18n) | 0;
      if (checkFn(hx, hy, hz)) {
        setFn(hx, hy, hz, offset10);
        n3 = axis;
      }
    }
  };

  testFace((maxX - e3.j) >> 16, (maxX - e4.j) >> 16, (hx, hy, hz) => minY <= hy && minZ <= hz && maxY >= hy && maxZ >= hz, 1, 65536, (hx, hy, hz, o) => {
    e4.j = hx + o; e4.k = hy; e4.l = hz;
  });
  testFace((maxY - e3.k) >> 16, (maxY - e4.k) >> 16, (hx, hy, hz) => minX <= hx && minZ <= hz && maxX >= hx && maxZ >= hz, 2, 65536, (hx, hy, hz, o) => {
    e4.j = hx; e4.k = hy + o; e4.l = hz;
  });
  testFace((maxZ - e3.l) >> 16, (maxZ - e4.l) >> 16, (hx, hy, hz) => minX <= hx && minY <= hy && maxX >= hx && maxY >= hy, 3, 65536, (hx, hy, hz, o) => {
    e4.j = hx; e4.k = hy; e4.l = hz + o;
  });
  testFace((e3.j - minX) >> 16, (e4.j - minX) >> 16, (hx, hy, hz) => minY <= hy && minZ <= hz && maxY >= hy && maxZ >= hz, 1, 0, (hx, hy, hz) => {
    e4.j = hx; e4.k = hy; e4.l = hz;
  });
  testFace((e3.k - minY) >> 16, (e4.k - minY) >> 16, (hx, hy, hz) => minX <= hx && minZ <= hz && maxX >= hx && maxZ >= hz, 2, 0, (hx, hy, hz) => {
    e4.j = hx; e4.k = hy; e4.l = hz;
  });
  testFace((e3.l - minZ) >> 16, (e4.l - minZ) >> 16, (hx, hy, hz) => minX <= hx && minY <= hy && maxX >= hx && maxY >= hy, 3, 0, (hx, hy, hz) => {
    e4.j = hx; e4.k = hy; e4.l = hz;
  });

  if (Math.abs(e4.j - e3.j) + Math.abs(e4.k - e3.k) + Math.abs(e4.l - e3.l) < bestDist) {
    e2.j = e4.j;
    e2.k = e4.k;
    e2.l = e4.l;
  }
  return n3;
}

// Port of g.java:25-50
export function separateUnits(p2, otherIdx, state) {
  if (state.cutsceneActive) return;
  const p3 = state.i[otherIdx];
  if (!p3 || !p3.N) return;
  const dx = (p2.w - p3.w) >> 16;
  const dy = (p2.x - p3.x) >> 16;
  const dz = (p2.y - p3.y) >> 16;
  const distSq = dx * dx + dy * dy + dz * dz;
  if (UNIT_RADII_SQ[p3.M] > distSq) {
    const dist = intSqrt(distSq);
    const inv = state.o[Math.min(640, dist)] || 0;
    const push = (UNIT_RADII_FP[p3.M] >> 16) - dist;
    p3.w = (p3.w - dx * inv * push) | 0;
    p3.x = (p3.x - dy * inv * push) | 0;
    p3.y = (p3.y - dz * inv * push) | 0;
  }
}

// Port of g.java:228-297
export function updateUnitSector(p2, state) {
  const ai = state.ai;
  const sectors = state.g;
  const cur = sectors[p2.B];
  if (!cur || cur.d < p2.w || cur.g > p2.w || cur.e < p2.x || cur.h > p2.x || cur.f < p2.y || cur.i > p2.y) {
    let found = false;
    for (let i = state.Y - 1; i >= 0; i -= 1) {
      const s = sectors[i];
      if (s.d > p2.w && s.g < p2.w && s.e > p2.x && s.h < p2.x && s.f > p2.y && s.i < p2.y) {
        p2.B = i;
        found = true;
        break;
      }
    }
    if (!found) {
      for (let i = state.Y - 1; i >= 0; i -= 1) {
        const s = sectors[i];
        if (s.d >= p2.w && s.g <= p2.w && s.e >= p2.x && s.h <= p2.x && s.f >= p2.y && s.i <= p2.y) {
          p2.B = i;
          break;
        }
      }
    }
  }
  if (ai[0] === 0 && ai[1] === 0 && ai[2] === 0) return false;
  const rad = UNIT_MAX_HEIGHT[p2.M] ?? 125;
  ai[0] = (p2.w + ai[0] * rad) | 0;
  ai[1] = (p2.x + ai[1] * rad) | 0;
  ai[2] = (p2.y + ai[2] * rad) | 0;
  const sCur = sectors[p2.B];
  if (sCur.d < ai[0] || sCur.g > ai[0] || sCur.e < ai[1] || sCur.h > ai[1] || sCur.f < ai[2] || sCur.i > ai[2]) {
    for (let i = state.Y - 1; i >= 0; i -= 1) {
      const c2 = sectors[i];
      if (c2.d > ai[0] && c2.g < ai[0] && c2.e > ai[1] && c2.h < ai[1] && c2.f > ai[2] && c2.i < ai[2]) {
        const normals = state.c;
        const planes = c2.j;
        const verts = c2.a;
        const radFp = UNIT_RADII_FP[p2.M];
        for (let pl = planes.length - 2; pl >= 0; pl -= 2) {
          const ni = planes[pl];
          const vi = planes[pl + 1];
          const d =
            mulShiftLong((p2.w >> 16) - verts[vi], normals[ni], 0) +
            mulShiftLong((p2.x >> 16) - verts[vi + 1], normals[ni + 1], 0) +
            mulShiftLong((p2.y >> 16) - verts[vi + 2], normals[ni + 2], 0);
          if (d < radFp) {
            const pen = radFp - d;
            p2.w = (p2.w + mulShiftLong(normals[ni], pen, 16)) | 0;
            p2.x = (p2.x + mulShiftLong(normals[ni + 1], pen, 16)) | 0;
            p2.y = (p2.y + mulShiftLong(normals[ni + 2], pen, 16)) | 0;
          }
        }
        if (sCur.d < p2.w || sCur.g > p2.w || sCur.e < p2.x || sCur.h > p2.x || sCur.f < p2.y || sCur.i > p2.y) {
          for (let j = state.Y - 1; j >= 0; j -= 1) {
            const s = sectors[j];
            if (s.d >= p2.w && s.g <= p2.w && s.e >= p2.x && s.h <= p2.x && s.f >= p2.y && s.i <= p2.y) {
              p2.B = j;
              break;
            }
          }
        }
        return false;
      }
    }
    if (ai[0] > sCur.d) p2.w = (p2.w + sCur.d - ai[0]) | 0;
    if (ai[0] < sCur.g) p2.w = (p2.w + sCur.g - ai[0]) | 0;
    if (ai[1] > sCur.e) p2.x = (p2.x + sCur.e - ai[1]) | 0;
    if (ai[1] < sCur.h) p2.x = (p2.x + sCur.h - ai[1]) | 0;
    if (ai[2] > sCur.f) p2.y = (p2.y + sCur.f - ai[2]) | 0;
    if (ai[2] < sCur.i) p2.y = (p2.y + sCur.i - ai[2]) | 0;
  }
  return true;
}

// Port of g.java:361-635 (unit movement, sliding wall collision, elevator & prop AABB collision)
export function stepUnitPhysics(p2, state) {
  const move = p2.b;
  const vel = p2.g;
  const ai = state.ai;
  const invTable = state.o;
  const speeds = UNIT_MAX_SPEEDS[p2.M] ?? UNIT_MAX_SPEEDS[0];
  let mode = p2.F;

  if (!p2.c) {
    vel[0] = (vel[0] + move[0] * 40) | 0;
    vel[1] = (vel[1] + move[1] * 40) | 0;
    vel[2] = (vel[2] + move[2] * 40) | 0;
  } else {
    vel[2] = (vel[2] - 0x100000) | 0;
    mode = 2;
  }

  const vx = vel[0] >> 16;
  const vy = vel[1] >> 16;
  const vz = vel[2] >> 16;
  const speed = intSqrt(vx * vx + vy * vy + vz * vz);
  const invSpd = speed <= 0 ? 0 : (invTable[Math.min(640, speed)] || 0);
  ai[0] = mulShift(vel[0], invSpd, 16);
  ai[1] = mulShift(vel[1], invSpd, 16);
  ai[2] = mulShift(vel[2], invSpd, 16);

  let clampedSpeed = speed;
  if (speeds[mode] < clampedSpeed) {
    clampedSpeed = speeds[mode];
    vel[0] = (ai[0] * clampedSpeed) | 0;
    vel[1] = (ai[1] * clampedSpeed) | 0;
    vel[2] = (ai[2] * clampedSpeed) | 0;
  } else if (!p2.c && clampedSpeed > 0) {
    const drag = p2.M !== 0 ? 20 : 16;
    vel[0] = (vel[0] + -ai[0] * drag) | 0;
    vel[1] = (vel[1] + -ai[1] * drag) | 0;
    vel[2] = (vel[2] + -ai[2] * drag) | 0;
  }
  if (clampedSpeed < 15) {
    vel[0] = 0;
    vel[1] = 0;
    vel[2] = 0;
  }
  p2.G = clampedSpeed & 0xff;
  p2.w = (p2.w + vel[0]) | 0;
  p2.x = (p2.x + vel[1]) | 0;
  p2.y = (p2.y + vel[2]) | 0;

  let grounded = false;
  const curSec = state.g[p2.B];
  if (!curSec) return;
  const planes = curSec.j;
  const verts = curSec.a;
  const normals = state.c;
  const radFp = UNIT_RADII_FP[p2.M];

  for (let i = planes.length - 2; i >= 0; i -= 2) {
    const ni = planes[i];
    const vi = planes[i + 1];
    const nx = normals[ni];
    const ny = normals[ni + 1];
    const nz = normals[ni + 2];
    const d =
      nx * ((p2.w >> 16) - verts[vi]) +
      ny * ((p2.x >> 16) - verts[vi + 1]) +
      nz * ((p2.y >> 16) - verts[vi + 2]);
    if (d < radFp) {
      if (nz > 0) grounded = true;
      const pen = radFp - d;
      p2.w = (p2.w + mulShiftLong(nx, pen, 16)) | 0;
      p2.x = (p2.x + mulShiftLong(ny, pen, 16)) | 0;
      p2.y = (p2.y + mulShiftLong(nz, pen, 16)) | 0;
      const vn = Math.floor((nx * ai[0] + ny * ai[1] + nz * ai[2]) / 65536) | 0;
      ai[0] = (ai[0] - mulShift(nx, vn, 16)) | 0;
      ai[1] = (ai[1] - mulShift(ny, vn, 16)) | 0;
      ai[2] = (ai[2] - mulShift(nz, vn, 16)) | 0;
      vel[0] = (ai[0] * clampedSpeed) | 0;
      vel[1] = (ai[1] * clampedSpeed) | 0;
      vel[2] = (ai[2] * clampedSpeed) | 0;
    }
  }

  // Elevators (g.java:456-471)
  if (state.I) {
    for (let i = 0; i < state.I.length; i += 3) {
      if (state.I[i + 2] !== 0) {
        const h2 = state.e[state.I[i]];
        if (
          h2 &&
          h2.l - h2.e < p2.w &&
          h2.l + h2.e > p2.w &&
          h2.m - h2.e < p2.x &&
          h2.m + h2.e > p2.x
        ) {
          const dz = p2.y - h2.n;
          if (Math.abs(dz) <= 0x1900000 && dz < radFp) {
            p2.y = (p2.y + (radFp - dz)) | 0;
            vel[2] = 0;
            grounded = true;
          }
        }
      }
    }
  }

  // Solid prop AABBs (g.java:472-629)
  const props = state.e;
  let hitProp = false;
  if (vel[0] !== 0 || vel[1] !== 0 || vel[2] !== 0) {
    const ox = p2.w - vel[0];
    const oy = p2.x - vel[1];
    const oz = p2.y - vel[2];
    const tTable = state.t;
    for (let i = 0; i < state.N; i += 1) {
      const h3 = props[i];
      if (!h3.k || !h3.t) continue;
      const minZ = h3.j + h3.n - radFp;
      const minY = h3.i + h3.m - radFp;
      const minX = h3.h + h3.l - radFp;
      const maxZ = h3.g + h3.n + radFp;
      const maxY = h3.f + h3.m + radFp;
      const maxX = h3.e + h3.l + radFp;
      let nx = p2.w;
      let ny = p2.x;
      let nz = p2.y;
      let axis = 0;

      const clipAxis = (d0, d1, testFn) => {
        if (d1 >= 0 && d0 <= 0) {
          let l5, l4;
          if (d1 - d0 > 0) {
            const inv = tTable[Math.min(33599, d1 - d0)] || 0;
            l5 = d1 * inv;
            l4 = -d0 * inv;
          } else {
            const inv = tTable[Math.min(33599, d0 - d1)] || 0;
            l5 = -d1 * inv;
            l4 = d0 * inv;
          }
          const hx = Number((BigInt(ox | 0) * BigInt(Math.trunc(l5)) + BigInt(nx | 0) * BigInt(Math.trunc(l4))) >> 18n) | 0;
          const hy = Number((BigInt(oy | 0) * BigInt(Math.trunc(l5)) + BigInt(ny | 0) * BigInt(Math.trunc(l4))) >> 18n) | 0;
          const hz = Number((BigInt(oz | 0) * BigInt(Math.trunc(l5)) + BigInt(nz | 0) * BigInt(Math.trunc(l4))) >> 18n) | 0;
          testFn(hx, hy, hz);
        }
      };

      clipAxis((maxX - ox) >> 16, (maxX - nx) >> 16, (hx, hy, hz) => {
        if (minY <= hy && minZ <= hz && maxY >= hy && maxZ >= hz) { nx = hx + 65536; axis = 1; }
      });
      clipAxis((maxY - oy) >> 16, (maxY - ny) >> 16, (hx, hy, hz) => {
        if (minX <= hx && minZ <= hz && maxX >= hx && maxZ >= hz) { ny = hy + 65536; axis = 2; }
      });
      clipAxis((ox - minX) >> 16, (nx - minX) >> 16, (hx, hy, hz) => {
        if (minY <= hy && minZ <= hz && maxY >= hy && maxZ >= hz) { nx = hx - 65536; axis = -1; }
      });
      clipAxis((oy - minY) >> 16, (ny - minY) >> 16, (hx, hy, hz) => {
        if (minX <= hx && minZ <= hz && maxX >= hx && maxZ >= hz) { ny = hy - 65536; axis = -2; }
      });
      clipAxis((oz - minZ) >> 16, (nz - minZ) >> 16, (hx, hy, hz) => {
        if (minX <= hx && minY <= hy && maxX >= hx && maxY >= hy) { nz = hz - 65536; axis = 3; }
      });
      clipAxis((maxZ - oz) >> 16, (maxZ - nz) >> 16, (hx, hy, hz) => {
        if (minX <= hx && minY <= hy && maxX >= hx && maxY >= hy) { nz = hz + 65536; axis = -3; }
      });

      p2.w = nx;
      p2.x = ny;
      p2.y = nz;
      if (axis !== 0) {
        hitProp = true;
        vel[Math.abs(axis) - 1] = 0;
      }
    }
  }
  if (hitProp) grounded = true;
  p2.c = !grounded;
  updateUnitSector(p2, state);
}
