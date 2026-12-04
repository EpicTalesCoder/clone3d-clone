/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public final class g {
    static final int[] a;
    private static int[][] f;
    static final int[] b;
    public static Random c;
    static final int[] d;
    private static int[] g;
    static final int[] e;

    static {
        c = new Random();
        f = new int[][]{{20, 40, 200, 70}, {20, 40, 200, 70}, {20, 40, 200, 70}, {40, 120, 200, 70}, {20, 60, 200, 70}};
        a = new int[]{65536, 65526, 65496, 65446, 65376, 65287, 65177, 65048, 64898, 64729, 64540, 64332, 64104, 63856, 63589, 63303, 62997, 62672, 62328, 61966, 61584, 61183, 60764, 60326, 59870, 59396, 58903, 58393, 57865, 57319, 56756, 56175, 55578, 54963, 54332, 53684, 53020, 52339, 51643, 50931, 50203, 49461, 48703, 47930, 47143, 46341, 45525, 44695, 43852, 42995, 42126, 41243, 40348, 39441, 38521, 37590, 36647, 35693, 34729, 33754, 32768, 31772, 30767, 29753, 28729, 27697, 26656, 25607, 24550, 23486, 22415, 21336, 20252, 19161, 18064, 16962, 15855, 14742, 13626, 12505, 11380, 10252, 9121, 7987, 6850, 5712, 4572, 3430, 2287, 1144, 0, -1144, -2287, -3430, -4572, -5712, -6850, -7987, -9121, -10252, -11380, -12505, -13626, -14742, -15855, -16962, -18064, -19161, -20252, -21336, -22415, -23486, -24550, -25607, -26656, -27697, -28729, -29753, -30767, -31772, Short.MIN_VALUE, -33754, -34729, -35693, -36647, -37590, -38521, -39441, -40348, -41243, -42126, -42995, -43852, -44695, -45525, -46341, -47143, -47930, -48703, -49461, -50203, -50931, -51643, -52339, -53020, -53684, -54332, -54963, -55578, -56175, -56756, -57319, -57865, -58393, -58903, -59396, -59870, -60326, -60764, -61183, -61584, -61966, -62328, -62672, -62997, -63303, -63589, -63856, -64104, -64332, -64540, -64729, -64898, -65048, -65177, -65287, -65376, -65446, -65496, -65526, -65536, -65526, -65496, -65446, -65376, -65287, -65177, -65048, -64898, -64729, -64540, -64332, -64104, -63856, -63589, -63303, -62997, -62672, -62328, -61966, -61584, -61183, -60764, -60326, -59870, -59396, -58903, -58393, -57865, -57319, -56756, -56175, -55578, -54963, -54332, -53684, -53020, -52339, -51643, -50931, -50203, -49461, -48703, -47930, -47143, -46341, -45525, -44695, -43852, -42995, -42126, -41243, -40348, -39441, -38521, -37590, -36647, -35693, -34729, -33754, Short.MIN_VALUE, -31772, -30767, -29753, -28729, -27697, -26656, -25607, -24550, -23486, -22415, -21336, -20252, -19161, -18064, -16962, -15855, -14742, -13626, -12505, -11380, -10252, -9121, -7987, -6850, -5712, -4572, -3430, -2287, -1144, 0, 1144, 2287, 3430, 4572, 5712, 6850, 7987, 9121, 10252, 11380, 12505, 13626, 14742, 15855, 16962, 18064, 19161, 20252, 21336, 22415, 23486, 24550, 25607, 26656, 27697, 28729, 29753, 30767, 31772, 32768, 33754, 34729, 35693, 36647, 37590, 38521, 39441, 40348, 41243, 42126, 42995, 43852, 44695, 45525, 46341, 47143, 47930, 48703, 49461, 50203, 50931, 51643, 52339, 53020, 53684, 54332, 54963, 55578, 56175, 56756, 57319, 57865, 58393, 58903, 59396, 59870, 60326, 60764, 61183, 61584, 61966, 62328, 62672, 62997, 63303, 63589, 63856, 64104, 64332, 64540, 64729, 64898, 65048, 65177, 65287, 65376, 65446, 65496, 65526};
        d = new int[]{0, 1144, 2287, 3430, 4572, 5712, 6850, 7987, 9121, 10252, 11380, 12505, 13626, 14742, 15855, 16962, 18064, 19161, 20252, 21336, 22415, 23486, 24550, 25607, 26656, 27697, 28729, 29753, 30767, 31772, 32768, 33754, 34729, 35693, 36647, 37590, 38521, 39441, 40348, 41243, 42126, 42995, 43852, 44695, 45525, 46341, 47143, 47930, 48703, 49461, 50203, 50931, 51643, 52339, 53020, 53684, 54332, 54963, 55578, 56175, 56756, 57319, 57865, 58393, 58903, 59396, 59870, 60326, 60764, 61183, 61584, 61966, 62328, 62672, 62997, 63303, 63589, 63856, 64104, 64332, 64540, 64729, 64898, 65048, 65177, 65287, 65376, 65446, 65496, 65526, 65536, 65526, 65496, 65446, 65376, 65287, 65177, 65048, 64898, 64729, 64540, 64332, 64104, 63856, 63589, 63303, 62997, 62672, 62328, 61966, 61584, 61183, 60764, 60326, 59870, 59396, 58903, 58393, 57865, 57319, 56756, 56175, 55578, 54963, 54332, 53684, 53020, 52339, 51643, 50931, 50203, 49461, 48703, 47930, 47143, 46341, 45525, 44695, 43852, 42995, 42126, 41243, 40348, 39441, 38521, 37590, 36647, 35693, 34729, 33754, 32768, 31772, 30767, 29753, 28729, 27697, 26656, 25607, 24550, 23486, 22415, 21336, 20252, 19161, 18064, 16962, 15855, 14742, 13626, 12505, 11380, 10252, 9121, 7987, 6850, 5712, 4572, 3430, 2287, 1144, 0, -1144, -2287, -3430, -4572, -5712, -6850, -7987, -9121, -10252, -11380, -12505, -13626, -14742, -15855, -16962, -18064, -19161, -20252, -21336, -22415, -23486, -24550, -25607, -26656, -27697, -28729, -29753, -30767, -31772, Short.MIN_VALUE, -33754, -34729, -35693, -36647, -37590, -38521, -39441, -40348, -41243, -42126, -42995, -43852, -44695, -45525, -46341, -47143, -47930, -48703, -49461, -50203, -50931, -51643, -52339, -53020, -53684, -54332, -54963, -55578, -56175, -56756, -57319, -57865, -58393, -58903, -59396, -59870, -60326, -60764, -61183, -61584, -61966, -62328, -62672, -62997, -63303, -63589, -63856, -64104, -64332, -64540, -64729, -64898, -65048, -65177, -65287, -65376, -65446, -65496, -65526, -65536, -65526, -65496, -65446, -65376, -65287, -65177, -65048, -64898, -64729, -64540, -64332, -64104, -63856, -63589, -63303, -62997, -62672, -62328, -61966, -61584, -61183, -60764, -60326, -59870, -59396, -58903, -58393, -57865, -57319, -56756, -56175, -55578, -54963, -54332, -53684, -53020, -52339, -51643, -50931, -50203, -49461, -48703, -47930, -47143, -46341, -45525, -44695, -43852, -42995, -42126, -41243, -40348, -39441, -38521, -37590, -36647, -35693, -34729, -33754, Short.MIN_VALUE, -31772, -30767, -29753, -28729, -27697, -26656, -25607, -24550, -23486, -22415, -21336, -20252, -19161, -18064, -16962, -15855, -14742, -13626, -12505, -11380, -10252, -9121, -7987, -6850, -5712, -4572, -3430, -2287, -1144};
        g = new int[]{125, 125, 125, 200, 200};
        e = new int[]{0x7D0000, 0x7D0000, 0x7D0000, 0xDC0000, 0xC80000};
        b = new int[]{15625, 16900, 15625, 48400, 40000};
    }

    public static final void a(p p2, int n2) {
        if (u.a) {
            return;
        }
        p p3 = f.i[n2];
        int n3 = p2.w - p3.w >> 16;
        int n4 = p2.x - p3.x >> 16;
        int n5 = p2.y - p3.y >> 16;
        int n6 = n3 * n3 + n4 * n4 + n5 * n5;
        if (b[p3.M] > n6) {
            int n7 = 0x40000000;
            int n8 = 0;
            while (n7 != 0) {
                int n9 = n8 | n7;
                n8 >>= 1;
                if (n6 >= n9) {
                    n6 -= n9;
                    n8 |= n7;
                }
                n7 >>= 2;
            }
            p3.w -= n3 * f.o[n8] * ((e[p3.M] >> 16) - n8);
            p3.x -= n4 * f.o[n8] * ((e[p3.M] >> 16) - n8);
            p3.y -= n5 * f.o[n8] * ((e[p3.M] >> 16) - n8);
        }
    }

    public static final int a(int n2, e e2, e e3) {
        int n3 = -1;
        int[] nArray = f.t;
        int[] nArray2 = f.g[n2].j;
        short[] sArray = f.g[n2].a;
        int[] nArray3 = f.c;
        int n4 = nArray2.length - 2;
        while (n4 >= 0) {
            long l2;
            long l3;
            int n5 = nArray2[n4];
            int n6 = nArray2[n4 + 1];
            n2 = (int)((long)((e2.j >> 16) - sArray[n6]) * (long)nArray3[n5] + (long)((e2.k >> 16) - sArray[n6 + 1]) * (long)nArray3[n5 + 1] + (long)((e2.l >> 16) - sArray[n6 + 2]) * (long)nArray3[n5 + 2] >> 16);
            if ((n6 = (n5 = (int)((long)((e3.j >> 16) - sArray[n6]) * (long)nArray3[n5] + (long)((e3.k >> 16) - sArray[n6 + 1]) * (long)nArray3[n5 + 1] + (long)((e3.l >> 16) - sArray[n6 + 2]) * (long)nArray3[n5 + 2] >> 16)) - n2) > 0) {
                l3 = n5 * nArray[n6];
                l2 = -n2 * nArray[n6];
            } else if (-n6 < 33600) {
                l3 = -n5 * nArray[-n6];
                l2 = n2 * nArray[-n6];
            } else {
                l3 = -n5;
                l2 = n2;
            }
            if (n5 <= 0) {
                e3.j = (int)((long)e2.j * l3 + (long)e3.j * l2 >> 18);
                e3.k = (int)((long)e2.k * l3 + (long)e3.k * l2 >> 18);
                e3.l = (int)((long)e2.l * l3 + (long)e3.l * l2 >> 18);
                n3 = n4;
            }
            n4 -= 2;
        }
        return n3;
    }

    public static final boolean a(e e2, int n2, e e3, e e4) {
        if (((e3.j - e2.j) * (e3.j - e2.j) << 3) + ((e3.k - e2.k) * (e3.k - e2.k) << 3) + (e3.l - e2.l) * (e3.l - e2.l) <= n2) {
            e4.j = e3.j;
            e4.k = e3.k;
            e4.l = e3.l;
            return true;
        }
        if (((e4.j - e2.j) * (e4.j - e2.j) << 3) + ((e4.k - e2.k) * (e4.k - e2.k) << 3) + (e4.l - e2.l) * (e4.l - e2.l) <= n2) {
            return true;
        }
        e4.g = (e2.j * e3.a + e2.k * e3.b + e2.l * e3.c >> 16) - (e3.j * e3.a + e3.k * e3.b + e3.l * e3.c >> 16);
        e4.a = e3.j + (e4.g * e3.a >> 16);
        e4.b = e3.k + (e4.g * e3.b >> 16);
        e4.c = e3.l + (e4.g * e3.c >> 16);
        if (((e4.a - e2.j) * (e4.a - e2.j) << 3) + ((e4.b - e2.k) * (e4.b - e2.k) << 3) + (e4.c - e2.l) * (e4.c - e2.l) <= n2 && e4.g >= 0 && e4.g <= e2.m) {
            e4.j = e4.a;
            e4.k = e4.b;
            e4.l = e4.c;
            return true;
        }
        return false;
    }

    public static final void a(int[] nArray, int n2) {
        int[] nArray2 = f.c;
        int[] nArray3 = f.g[n2].j;
        short[] sArray = f.g[n2].a;
        int n3 = e[0];
        int n4 = nArray3.length - 2;
        while (n4 >= 0) {
            n2 = nArray3[n4];
            int n5 = nArray3[n4 + 1];
            long l2 = (long)nArray2[n2] * (long)((nArray[0] >> 16) - sArray[n5]) + (long)nArray2[n2 + 1] * (long)((nArray[1] >> 16) - sArray[n5 + 1]) + (long)nArray2[n2 + 2] * (long)((nArray[2] >> 16) - sArray[n5 + 2]);
            if (l2 < (long)n3) {
                long l3 = (long)n3 - l2;
                nArray[0] = (int)((long)nArray[0] + ((long)nArray2[n2] * l3 >> 16));
                nArray[1] = (int)((long)nArray[1] + ((long)nArray2[n2 + 1] * l3 >> 16));
                nArray[2] = (int)((long)nArray[2] + ((long)nArray2[n2 + 2] * l3 >> 16));
            }
            n4 -= 2;
        }
    }

    public static final int a(int n2) {
        return Math.abs(c.nextInt() % n2);
    }

    public static final int a(int n2, e e2, e e3, int n3) {
        j[] jArray = f.f;
        byte[] byArray = f.g[n2].m;
        n2 = f.g[n2].n;
        int[] nArray = f.t;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        int n12 = n2 - 1;
        while (n12 >= 0) {
            if (byArray[n12] != n3) {
                j j2 = jArray[byArray[n12]];
                Object object = j2.b;
                e e4 = j2.b[0];
                e e5 = object[1];
                object = object[2];
                switch (j2.a) {
                    case 1: {
                        n4 = e2.j - e4.j;
                        n5 = e3.j - e4.j;
                        n7 = Math.max(e4.k, Math.max(e5.k, object.k));
                        n10 = Math.min(e4.k, Math.min(e5.k, object.k));
                        n8 = Math.max(e4.l, Math.max(e5.l, object.l));
                        n11 = Math.min(e4.l, Math.min(e5.l, object.l));
                        break;
                    }
                    case 2: {
                        n4 = e2.k - e4.k;
                        n5 = e3.k - e4.k;
                        n6 = Math.max(e4.j, Math.max(e5.j, object.j));
                        n9 = Math.min(e4.j, Math.min(e5.j, object.j));
                        n8 = Math.max(e4.l, Math.max(e5.l, object.l));
                        n11 = Math.min(e4.l, Math.min(e5.l, object.l));
                        break;
                    }
                    case 3: {
                        n4 = e2.l - e4.l;
                        n5 = e3.l - e4.l;
                        n6 = Math.max(e4.j, Math.max(e5.j, object.j));
                        n9 = Math.min(e4.j, Math.min(e5.j, object.j));
                        n7 = Math.max(e4.k, Math.max(e5.k, object.k));
                        n10 = Math.min(e4.k, Math.min(e5.k, object.k));
                    }
                }
                if (n5 >= 0 && n4 <= 0 || n4 >= 0 && n5 <= 0) {
                    long l2;
                    long l3;
                    if ((n5 >>= 16) - (n4 >>= 16) > 0) {
                        l3 = n5 * nArray[n5 - n4];
                        l2 = -n4 * nArray[n5 - n4];
                    } else if (n4 - n5 >= 33600) {
                        l3 = -n5;
                        l2 = n4;
                    } else {
                        l3 = -n5 * nArray[n4 - n5];
                        l2 = n4 * nArray[n4 - n5];
                    }
                    int n13 = (int)((long)e2.j * l3 + (long)e3.j * l2 >> 18);
                    int n14 = (int)((long)e2.k * l3 + (long)e3.k * l2 >> 18);
                    int n15 = (int)((long)e2.l * l3 + (long)e3.l * l2 >> 18);
                    switch (j2.a) {
                        case 1: {
                            if (n11 > n15 || n10 > n14 || n8 < n15 || n7 < n14) break;
                            e2.j = n13;
                            e2.k = n14;
                            e2.l = n15;
                            return byArray[n12];
                        }
                        case 2: {
                            if (n11 > n15 || n9 > n13 || n8 < n15 || n6 < n13) break;
                            e2.j = n13;
                            e2.k = n14;
                            e2.l = n15;
                            return byArray[n12];
                        }
                        case 3: {
                            if (n9 > n13 || n10 > n14 || n6 < n13 || n7 < n14) break;
                            e2.j = n13;
                            e2.k = n14;
                            e2.l = n15;
                            return byArray[n12];
                        }
                    }
                }
            }
            --n12;
        }
        return -1;
    }

    public static final boolean a(p p2) {
        c c2;
        int n2;
        int[] nArray = f.ai;
        Object object = f.g[p2.B];
        if (((c)object).d < p2.w || ((c)object).g > p2.w || ((c)object).e < p2.x || ((c)object).h > p2.x || ((c)object).f < p2.y || ((c)object).i > p2.y) {
            n2 = f.Y - 1;
            while (n2 >= 0) {
                c2 = f.g[n2];
                if (c2.d > p2.w && c2.g < p2.w && c2.e > p2.x && c2.h < p2.x && c2.f > p2.y && c2.i < p2.y) {
                    p2.B = (short)n2;
                    break;
                }
                --n2;
            }
        }
        if (nArray[0] == 0 && nArray[1] == 0 && nArray[2] == 0) {
            return false;
        }
        nArray[0] = p2.w + nArray[0] * g[p2.M];
        nArray[1] = p2.x + nArray[1] * g[p2.M];
        nArray[2] = p2.y + nArray[2] * g[p2.M];
        if (((c)object).d < nArray[0] || ((c)object).g > nArray[0] || ((c)object).e < nArray[1] || ((c)object).h > nArray[1] || ((c)object).f < nArray[2] || ((c)object).i > nArray[2]) {
            n2 = f.Y - 1;
            while (n2 >= 0) {
                c2 = f.g[n2];
                if (c2.d > nArray[0] && c2.g < nArray[0] && c2.e > nArray[1] && c2.h < nArray[1] && c2.f > nArray[2] && c2.i < nArray[2]) {
                    int n3 = n2;
                    object = f.c;
                    int[] nArray2 = f.g[n3].j;
                    short[] sArray = f.g[n3].a;
                    int n4 = e[p2.M];
                    int n5 = nArray2.length - 2;
                    while (n5 >= 0) {
                        n3 = nArray2[n5];
                        int n6 = nArray2[n5 + 1];
                        long l2 = (long)object[n3] * (long)((p2.w >> 16) - sArray[n6]) + (long)object[n3 + 1] * (long)((p2.x >> 16) - sArray[n6 + 1]) + (long)object[n3 + 2] * (long)((p2.y >> 16) - sArray[n6 + 2]);
                        if (l2 < (long)n4) {
                            long l3 = (long)n4 - l2;
                            p2.w = (int)((long)p2.w + ((long)object[n3] * l3 >> 16));
                            p2.x = (int)((long)p2.x + ((long)object[n3 + 1] * l3 >> 16));
                            p2.y = (int)((long)p2.y + ((long)object[n3 + 2] * l3 >> 16));
                        }
                        n5 -= 2;
                    }
                    return false;
                }
                --n2;
            }
            if (nArray[0] > ((c)object).d) {
                p2.w += ((c)object).d - nArray[0];
            }
            if (nArray[0] < ((c)object).g) {
                p2.w += ((c)object).g - nArray[0];
            }
            if (nArray[1] > ((c)object).e) {
                p2.x += ((c)object).e - nArray[1];
            }
            if (nArray[1] < ((c)object).h) {
                p2.x += ((c)object).h - nArray[1];
            }
            if (nArray[2] > ((c)object).f) {
                p2.y += ((c)object).f - nArray[2];
            }
            if (nArray[2] < ((c)object).i) {
                p2.y += ((c)object).i - nArray[2];
            }
        }
        return true;
    }

    public static final void a() {
        c c2 = f.g[f.X];
        if (c2.d < f.ab[0] || c2.g > f.ab[0] || c2.e < f.ab[1] || c2.h > f.ab[1] || c2.f < f.ab[2] || c2.i > f.ab[2]) {
            int n2 = f.Y - 1;
            while (n2 >= 0) {
                c2 = f.g[n2];
                if (c2.d > f.ab[0] && c2.g < f.ab[0] && c2.e > f.ab[1] && c2.h < f.ab[1] && c2.f > f.ab[2] && c2.i < f.ab[2]) {
                    f.X = (short)n2;
                    return;
                }
                --n2;
            }
        }
    }

    public static final byte a(h h2) {
        c c2 = f.g[h2.q];
        if (c2.d < h2.l || c2.g > h2.l || c2.e < h2.m || c2.h > h2.m || c2.f < h2.n || c2.i > h2.n) {
            int n2 = f.Y - 1;
            while (n2 >= 0) {
                c2 = f.g[n2];
                if (c2.d > h2.l && c2.g < h2.l && c2.e > h2.m && c2.h < h2.m && c2.f >= h2.n && c2.i <= h2.n) {
                    h2.q = (short)n2;
                    return 1;
                }
                --n2;
            }
            return 2;
        }
        return 0;
    }

    public static final boolean a(int[] nArray) {
        c c2 = f.g[nArray[7]];
        if (c2.d < nArray[0] || c2.g > nArray[0] || c2.e < nArray[1] || c2.h > nArray[1] || c2.f < nArray[2] || c2.i > nArray[2]) {
            int n2 = f.Y - 1;
            while (n2 >= 0) {
                c2 = f.g[n2];
                if (c2.d > nArray[0] && c2.g < nArray[0] && c2.e > nArray[1] && c2.h < nArray[1] && c2.f >= nArray[2] && c2.i <= nArray[2]) {
                    nArray[7] = (short)n2;
                    return true;
                }
                --n2;
            }
            return false;
        }
        return true;
    }

    static final int a(int n2, int n3) {
        if (n3 != 0) {
            n2 += (n3 >> 1) - g.a(n3);
        }
        if (n2 > 359) {
            n2 -= 360;
        }
        if (n2 < 0) {
            n2 += 360;
        }
        return n2;
    }

    static final void b(p p2) {
        boolean bl;
        long l2;
        int n2;
        int n3;
        int n4;
        int[] nArray = p2.b;
        int[] nArray2 = p2.g;
        int[] nArray3 = f.ai;
        int[] nArray4 = f.o;
        int[] nArray5 = f[p2.M];
        int n5 = p2.F;
        if (!p2.c) {
            nArray2[0] = nArray2[0] + nArray[0] * 40;
            nArray2[1] = nArray2[1] + nArray[1] * 40;
            nArray2[2] = nArray2[2] + nArray[2] * 40;
        } else {
            nArray2[2] = nArray2[2] - 0x100000;
            n5 = 2;
        }
        int n6 = nArray2[0] >> 16;
        int n7 = nArray2[1] >> 16;
        int n8 = nArray2[2] >> 16;
        n8 = n6 * n6 + n7 * n7 + n8 * n8;
        int n9 = 0x40000000;
        n7 = 0;
        while (n9 != 0) {
            n6 = n7 | n9;
            n7 >>= 1;
            if (n8 >= n6) {
                n8 -= n6;
                n7 |= n9;
            }
            n9 >>= 2;
        }
        nArray3[0] = (int)((long)nArray2[0] * (long)nArray4[n7] >> 16);
        nArray3[1] = (int)((long)nArray2[1] * (long)nArray4[n7] >> 16);
        nArray3[2] = (int)((long)nArray2[2] * (long)nArray4[n7] >> 16);
        if (nArray5[n5] < n7) {
            n7 = nArray5[n5];
            nArray2[0] = nArray3[0] * n7;
            nArray2[1] = nArray3[1] * n7;
            nArray2[2] = nArray3[2] * n7;
        } else if (!p2.c && n7 > 0) {
            n9 = 16;
            if (p2.M != 0) {
                n9 = 20;
            }
            nArray2[0] = nArray2[0] + -nArray3[0] * n9;
            nArray2[1] = nArray2[1] + -nArray3[1] * n9;
            nArray2[2] = nArray2[2] + -nArray3[2] * n9;
        }
        if (n7 < 15) {
            nArray2[0] = 0;
            nArray2[1] = 0;
            nArray2[2] = 0;
        }
        p2.G = (byte)n7;
        p2.w += nArray2[0];
        p2.x += nArray2[1];
        p2.y += nArray2[2];
        int n10 = n7;
        p p3 = p2;
        nArray3 = p3.g;
        Object object = f.ai;
        boolean bl2 = false;
        nArray5 = f.g[p3.B].j;
        short[] sArray = f.g[p3.B].a;
        int[] nArray6 = f.c;
        int n11 = e[p3.M];
        int n12 = nArray5.length - 2;
        while (n12 >= 0) {
            n9 = nArray5[n12];
            n4 = nArray6[n9];
            n3 = nArray6[n9 + 1];
            n2 = nArray6[n9 + 2];
            l2 = (long)n4 * (long)((p3.w >> 16) - sArray[n9 = nArray5[n12 + 1]]) + (long)n3 * (long)((p3.x >> 16) - sArray[n9 + 1]) + (long)n2 * (long)((p3.y >> 16) - sArray[n9 + 2]);
            if (l2 < (long)n11) {
                if (n2 > 0) {
                    bl2 = true;
                }
                long l3 = (long)n11 - l2;
                p3.w = (int)((long)p3.w + ((long)n4 * l3 >> 16));
                p3.x = (int)((long)p3.x + ((long)n3 * l3 >> 16));
                p3.y = (int)((long)p3.y + ((long)n2 * l3 >> 16));
                l2 = (long)n4 * (long)object[0] + (long)n3 * (long)object[1] + (long)n2 * (long)object[2] >> 16;
                object[0] = (int)((long)object[0] - ((long)n4 * l2 >> 16));
                object[1] = (int)((long)object[1] - ((long)n3 * l2 >> 16));
                object[2] = (int)((long)object[2] - ((long)n2 * l2 >> 16));
                nArray3[0] = object[0] * n10;
                nArray3[1] = object[1] * n10;
                nArray3[2] = object[2] * n10;
            }
            n12 -= 2;
        }
        if (f.I != null) {
            p p4 = p3;
            int n13 = 0;
            while (n13 < f.I.length) {
                if (f.I[n13 + 2] != 0) {
                    h h2 = f.e[f.I[n13]];
                    object = h2;
                    if (h2.l - object.e < p4.w && object.l + object.e > p4.w && object.m - object.e < p4.x && object.m + object.e > p4.x && Math.abs(l2 = (long)(p4.y - object.n)) <= 0x1900000L && l2 < (long)e[p3.M]) {
                        p3.y = (int)((long)p3.y + ((long)e[p3.M] - l2));
                        nArray3[2] = 0;
                        bl2 = true;
                    }
                }
                n13 += 3;
            }
        }
        h[] hArray = f.e;
        if (p3.g[0] == 0 && p3.g[1] == 0 && p3.g[2] == 0) {
            bl = false;
        } else {
            int n14 = p3.w - p3.g[0];
            int n15 = p3.x - p3.g[1];
            int n16 = p3.y - p3.g[2];
            boolean bl3 = false;
            n9 = f.N;
            n4 = e[p3.M];
            n3 = 0;
            while (n3 < n9) {
                h h3 = hArray[n3];
                if (h3.k && h3.t) {
                    int n17;
                    int n18;
                    int n19;
                    long l4;
                    long l5;
                    p p5 = p3;
                    int n20 = h3.j + h3.n - n4;
                    int n21 = h3.i + h3.m - n4;
                    int n22 = h3.h + h3.l - n4;
                    int n23 = h3.g + h3.n + n4;
                    int n24 = h3.f + h3.m + n4;
                    int n25 = h3.e + h3.l + n4;
                    int n26 = p3.y;
                    int n27 = p3.x;
                    n12 = p3.w;
                    n11 = n16;
                    n2 = n15;
                    int n28 = n14;
                    int[] nArray7 = f.t;
                    int n29 = 0;
                    int n30 = n25 - n28 >> 16;
                    int n31 = n25 - n12 >> 16;
                    if (n31 >= 0 && n30 <= 0) {
                        if (n31 - n30 > 0) {
                            l5 = n31 * nArray7[n31 - n30];
                            l4 = -n30 * nArray7[n31 - n30];
                        } else {
                            l5 = -n31 * nArray7[n30 - n31];
                            l4 = n30 * nArray7[n30 - n31];
                        }
                        n19 = (int)((long)n28 * l5 + (long)n12 * l4 >> 18);
                        n18 = (int)((long)n2 * l5 + (long)n27 * l4 >> 18);
                        n17 = (int)((long)n11 * l5 + (long)n26 * l4 >> 18);
                        if (n21 <= n18 && n20 <= n17 && n24 >= n18 && n23 >= n17) {
                            n12 = n19 + 65536;
                            n29 = 1;
                        }
                    }
                    n30 = n24 - n2 >> 16;
                    n31 = n24 - n27 >> 16;
                    if (n31 >= 0 && n30 <= 0) {
                        if (n31 - n30 > 0) {
                            l5 = n31 * nArray7[n31 - n30];
                            l4 = -n30 * nArray7[n31 - n30];
                        } else {
                            l5 = -n31 * nArray7[n30 - n31];
                            l4 = n30 * nArray7[n30 - n31];
                        }
                        n19 = (int)((long)n28 * l5 + (long)n12 * l4 >> 18);
                        n18 = (int)((long)n2 * l5 + (long)n27 * l4 >> 18);
                        n17 = (int)((long)n11 * l5 + (long)n26 * l4 >> 18);
                        if (n22 <= n19 && n20 <= n17 && n25 >= n19 && n23 >= n17) {
                            n27 = n18 + 65536;
                            n29 = 2;
                        }
                    }
                    n30 = n28 - n22 >> 16;
                    n31 = n12 - n22 >> 16;
                    if (n31 >= 0 && n30 <= 0) {
                        if (n31 - n30 > 0) {
                            l5 = n31 * nArray7[n31 - n30];
                            l4 = -n30 * nArray7[n31 - n30];
                        } else {
                            l5 = -n31 * nArray7[n30 - n31];
                            l4 = n30 * nArray7[n30 - n31];
                        }
                        n19 = (int)((long)n28 * l5 + (long)n12 * l4 >> 18);
                        n18 = (int)((long)n2 * l5 + (long)n27 * l4 >> 18);
                        n17 = (int)((long)n11 * l5 + (long)n26 * l4 >> 18);
                        if (n21 <= n18 && n20 <= n17 && n24 >= n18 && n23 >= n17) {
                            n12 = n19 - 65536;
                            n29 = -1;
                        }
                    }
                    n30 = n2 - n21 >> 16;
                    n31 = n27 - n21 >> 16;
                    if (n31 >= 0 && n30 <= 0) {
                        if (n31 - n30 > 0) {
                            l5 = n31 * nArray7[n31 - n30];
                            l4 = -n30 * nArray7[n31 - n30];
                        } else {
                            l5 = -n31 * nArray7[n30 - n31];
                            l4 = n30 * nArray7[n30 - n31];
                        }
                        n19 = (int)((long)n28 * l5 + (long)n12 * l4 >> 18);
                        n18 = (int)((long)n2 * l5 + (long)n27 * l4 >> 18);
                        n17 = (int)((long)n11 * l5 + (long)n26 * l4 >> 18);
                        if (n22 <= n19 && n20 <= n17 && n25 >= n19 && n23 >= n17) {
                            n27 = n18 - 65536;
                            n29 = -2;
                        }
                    }
                    n30 = n11 - n20 >> 16;
                    n31 = n26 - n20 >> 16;
                    if (n31 >= 0 && n30 <= 0) {
                        if (n31 - n30 > 0) {
                            l5 = n31 * nArray7[n31 - n30];
                            l4 = -n30 * nArray7[n31 - n30];
                        } else {
                            l5 = -n31 * nArray7[n30 - n31];
                            l4 = n30 * nArray7[n30 - n31];
                        }
                        n19 = (int)((long)n28 * l5 + (long)n12 * l4 >> 18);
                        n18 = (int)((long)n2 * l5 + (long)n27 * l4 >> 18);
                        n17 = (int)((long)n11 * l5 + (long)n26 * l4 >> 18);
                        if (n22 <= n19 && n21 <= n18 && n25 >= n19 && n24 >= n18) {
                            n26 = n17 - 65536;
                            n29 = 3;
                        }
                    }
                    n30 = n23 - n11 >> 16;
                    n31 = n23 - n26 >> 16;
                    if (n31 >= 0 && n30 <= 0) {
                        if (n31 - n30 > 0) {
                            l5 = n31 * nArray7[n31 - n30];
                            l4 = -n30 * nArray7[n31 - n30];
                        } else {
                            l5 = -n31 * nArray7[n30 - n31];
                            l4 = n30 * nArray7[n30 - n31];
                        }
                        n19 = (int)((long)n28 * l5 + (long)n12 * l4 >> 18);
                        n18 = (int)((long)n2 * l5 + (long)n27 * l4 >> 18);
                        n17 = (int)((long)n11 * l5 + (long)n26 * l4 >> 18);
                        if (n22 <= n19 && n21 <= n18 && n25 >= n19 && n24 >= n18) {
                            n26 = n17 + 65536;
                            n29 = -3;
                        }
                    }
                    p5.w = n12;
                    p5.x = n27;
                    p5.y = n26;
                    n28 = n29;
                    if (n28 != 0) {
                        bl3 = true;
                        if (n28 < 0) {
                            n28 = (byte)Math.abs(n28);
                        }
                        p3.g[n28 - 1] = 0;
                    }
                }
                ++n3;
            }
            bl = bl3;
        }
        if (bl) {
            bl2 = true;
        }
        p2.c = !bl2;
        g.a(p2);
    }

    static final void b(int n2) {
        p p2 = f.i[n2];
        if (n2 != 0 ? !p2.P || p2.O != 4 : f.aj != 4) {
            return;
        }
        boolean bl = true;
        e e2 = f.x[8];
        e e3 = f.x[9];
        e2.j = p2.w;
        e2.k = p2.x;
        e2.l = p2.y + 0x460000;
        short s2 = p2.B;
        int n3 = -1;
        while (bl) {
            if (n2 == 0) {
                e3.j = e2.j + ((int)((long)(-d[f.aa]) * (long)(-d[f.Z]) >> 16) << 9);
                e3.k = e2.k + ((int)((long)(-a[f.aa]) * (long)(-d[f.Z]) >> 16) << 9);
                e3.l = e2.l + (-a[f.Z] << 9);
            } else {
                e3.j = e2.j + ((int)((long)(-d[p2.D]) * (long)(-d[p2.C]) >> 16) << 9);
                e3.k = e2.k + ((int)((long)(-a[p2.D]) * (long)(-d[p2.C]) >> 16) << 9);
                e3.l = e2.l + (-a[p2.C] << 9);
            }
            while (bl) {
                if ((n3 = g.a(s2, e2, e3, n3)) != -1) {
                    if (f.f[n3].c == s2) {
                        s2 = f.f[n3].d;
                        continue;
                    }
                    s2 = f.f[n3].c;
                    continue;
                }
                if (g.a(s2, e2, e3) == -1) break;
                f.a(e3.j, e3.k, e3.l, (byte)2, s2);
                p2.H = e3.j;
                p2.I = e3.k;
                p2.J = e3.l;
                bl = false;
                break;
            }
            if (!bl) continue;
            e2.j = e3.j;
            e2.k = e3.k;
            e2.l = e3.l;
            if (n2 == 0) {
                e3.j = e2.j + ((int)((long)(-d[f.aa]) * (long)(-d[f.Z]) >> 16) << 9);
                e3.k = e2.k + ((int)((long)(-a[f.aa]) * (long)(-d[f.Z]) >> 16) << 9);
                e3.l = e2.l + (-a[f.Z] << 9);
                continue;
            }
            e3.j = e2.j + ((int)((long)(-d[p2.D]) * (long)(-d[p2.C]) >> 16) << 9);
            e3.k = e2.k + ((int)((long)(-a[p2.D]) * (long)(-d[p2.C]) >> 16) << 9);
            e3.l = e2.l + (-a[p2.C] << 9);
        }
    }

    public static final void a(e e2) {
        e2.d = (short)(0x780000L + (long)e2.a * (long)f.P / (long)e2.c >> 16);
        e2.e = (short)(0x7E0000L - (long)e2.b * (long)f.P / (long)e2.c >> 16);
    }

    static final void a(int[] nArray, int[] nArray2, int n2, int n3) {
        while (n2 < n3) {
            int n4 = n3;
            int n5 = n2;
            int[] nArray3 = nArray2;
            int[] nArray4 = nArray;
            int n6 = n5;
            while (n5 <= n4) {
                if (nArray4[n5] <= nArray4[n4]) {
                    int n7 = nArray4[n6];
                    nArray4[n6] = nArray4[n5];
                    nArray4[n5] = n7;
                    n7 = nArray3[n6];
                    nArray3[n6] = nArray3[n5];
                    nArray3[n5] = n7;
                    ++n6;
                }
                ++n5;
            }
            int n8 = n6 - 1;
            g.a(nArray, nArray2, n2, n8 - 1);
            n2 = n8 + 1;
        }
        return;
    }

    static final void b() {
        g.a(f.ai, f.Z, f.aa);
        p p2 = f.i[0];
        e e2 = f.x[8];
        e e3 = f.x[9];
        e2.j = f.ab[0];
        e2.k = f.ab[1];
        e2.l = f.ab[2];
        e3.j = e2.j + f.ai[0] * 7000;
        e3.k = e2.k + f.ai[1] * 7000;
        e3.l = e2.l + f.ai[2] * 7000;
        short s2 = p2.B;
        int n2 = -1;
        while (s2 != 999) {
            if ((n2 = g.a(s2, e2, e3, n2)) != -1) {
                if (f.f[n2].c == s2) {
                    s2 = f.f[n2].d;
                    continue;
                }
                s2 = f.f[n2].c;
                continue;
            }
            if (g.a(s2, e2, e3) == -1) break;
            return;
        }
    }

    static final void a(h h2, int n2) {
        int n3;
        short[] sArray = h2.a;
        short[] sArray2 = h2.b;
        int n4 = f.ab[0];
        int n5 = f.ab[1];
        int n6 = f.ab[2];
        int n7 = f.aa;
        int n8 = f.Z;
        int n9 = a[h2.p];
        int n10 = d[h2.p];
        int n11 = a[h2.o];
        int n12 = d[h2.o];
        int n13 = f.d[h2.s].k;
        int n14 = (n13 - 1) * 3;
        int n15 = n14 + n2 * 3;
        int[] nArray = f.K;
        while (--n13 >= 0) {
            nArray[n15] = (int)((long)sArray[n14] * (long)n9 - (long)sArray[n14 + 1] * (long)n10);
            n3 = (int)((long)sArray[n14] * (long)n10 + (long)sArray[n14 + 1] * (long)n9 >> 16);
            nArray[n15 + 2] = (int)((long)sArray[n14 + 2] * (long)n11 - (long)n3 * (long)n12);
            n3 = (int)((long)sArray[n14 + 2] * (long)n12 + (long)n3 * (long)n11);
            n2 = n5 - (n3 + h2.m) >> 16;
            n3 = n4 - (nArray[n15] + h2.l) >> 16;
            nArray[n15] = (int)((long)n3 * (long)a[n7] - (long)n2 * (long)d[n7]);
            n3 = (int)((long)n3 * (long)d[n7] + (long)n2 * (long)a[n7] >> 16);
            n2 = n6 - (nArray[n15 + 2] + h2.n) >> 16;
            nArray[n15 + 2] = (int)((long)n2 * (long)a[n8] - (long)n3 * (long)d[n8]);
            nArray[n15 + 1] = (int)((long)n2 * (long)d[n8] + (long)n3 * (long)a[n8]);
            n14 -= 3;
            n15 -= 3;
        }
        n13 = sArray2.length >> 4;
        while (--n13 >= 0) {
            n14 = n13 << 4;
            n2 = sArray2[n14 + 10];
            n3 = sArray2[n14 + 11];
            sArray2[n14 + 13] = (short)((long)n2 * (long)n9 - (long)n3 * (long)n10 >> 16);
            n3 = (short)((long)n2 * (long)n10 + (long)n3 * (long)n9 >> 16);
            sArray2[n14 + 15] = (short)((long)sArray2[n14 + 12] * (long)n11 - (long)n3 * (long)n12 >> 16);
            sArray2[n14 + 14] = (short)((long)sArray2[n14 + 12] * (long)n12 + (long)n3 * (long)n11 >> 16);
        }
    }

    static void b(h h2) {
        int n2;
        int n3;
        short[] sArray = h2.a;
        short[] sArray2 = h2.b;
        int n4 = f.ab[0];
        int n5 = f.ab[1];
        int n6 = f.ab[2];
        int n7 = f.aa;
        int n8 = f.Z;
        int n9 = a[h2.p];
        int n10 = d[h2.p];
        int n11 = a[h2.o];
        int n12 = d[h2.o];
        int n13 = f.d[h2.s].k;
        int n14 = (n13 - 1) * 3;
        int[] nArray = f.K;
        while (--n13 >= 0) {
            nArray[n14 + 2] = (int)((long)sArray[n14 + 1] * (long)n11 - (long)sArray[n14 + 2] * (long)n12);
            n3 = (int)((long)sArray[n14 + 1] * (long)n12 + (long)sArray[n14 + 2] * (long)n11 >> 16);
            nArray[n14] = (int)((long)sArray[n14] * (long)n9 - (long)n3 * (long)n10);
            n3 = (int)((long)sArray[n14] * (long)n10 + (long)n3 * (long)n9);
            n2 = n5 - (n3 + h2.m) >> 16;
            n3 = n4 - (nArray[n14] + h2.l) >> 16;
            nArray[n14] = (int)((long)n3 * (long)a[n7] - (long)n2 * (long)d[n7]);
            n3 = (int)((long)n3 * (long)d[n7] + (long)n2 * (long)a[n7] >> 16);
            n2 = n6 - (nArray[n14 + 2] + h2.n) >> 16;
            nArray[n14 + 2] = (int)((long)n2 * (long)a[n8] - (long)n3 * (long)d[n8]);
            nArray[n14 + 1] = (int)((long)n2 * (long)d[n8] + (long)n3 * (long)a[n8]);
            n14 -= 3;
        }
        n13 = sArray2.length >> 4;
        while (--n13 >= 0) {
            n14 = n13 << 4;
            n2 = sArray2[n14 + 11];
            n3 = sArray2[n14 + 12];
            sArray2[n14 + 15] = (short)((long)n2 * (long)n11 - (long)n3 * (long)n12 >> 16);
            n3 = (short)((long)n2 * (long)n12 + (long)n3 * (long)n11 >> 16);
            sArray2[n14 + 13] = (short)((long)sArray2[n14 + 10] * (long)n9 - (long)n3 * (long)n10 >> 16);
            sArray2[n14 + 14] = (short)((long)sArray2[n14 + 10] * (long)n10 + (long)n3 * (long)n9 >> 16);
        }
    }

    static final void c(p p2) {
        int n2;
        int n3;
        int n4;
        short[] sArray = p2.e[p2.h];
        byte[] byArray = p2.v[p2.h];
        short[] sArray2 = p2.f;
        int n5 = f.ab[0];
        int n6 = f.ab[1];
        int n7 = f.ab[2];
        int n8 = f.aa;
        int n9 = f.Z;
        int n10 = p2.y - e[p2.M];
        int n11 = -p2.E[0];
        int n12 = -p2.E[1];
        int n13 = p2.M != 0 ? f.h[p2.M].d : f.h[1].d;
        int n14 = (n13 - 1) * 3;
        int[] nArray = f.K;
        while (--n13 >= 0) {
            nArray[n14] = (int)((long)sArray[n14] * (long)n11 - (long)sArray[n14 + 1] * (long)n12);
            n4 = (int)((long)sArray[n14] * (long)n12 + (long)sArray[n14 + 1] * (long)n11);
            nArray[n14 + 2] = sArray[n14 + 2] << 16;
            n3 = n6 - (n4 + p2.x) >> 16;
            n2 = n5 - (nArray[n14] + p2.w) >> 16;
            nArray[n14] = (int)((long)n2 * (long)a[n8] - (long)n3 * (long)d[n8]);
            n4 = (int)((long)n2 * (long)d[n8] + (long)n3 * (long)a[n8] >> 16);
            n3 = n7 - (nArray[n14 + 2] + n10) >> 16;
            nArray[n14 + 2] = (int)((long)n3 * (long)a[n9] - (long)n4 * (long)d[n9]);
            nArray[n14 + 1] = (int)((long)n3 * (long)d[n9] + (long)n4 * (long)a[n9]);
            n14 -= 3;
        }
        n13 = p2.M != 0 ? f.h[p2.M].e : f.h[1].e;
        n3 = n13 * 3 - 1;
        while (--n13 >= 0) {
            n14 = n13 << 4;
            n4 = byArray[n3 - 2];
            n2 = byArray[n3 - 1];
            sArray2[n14 + 13] = (short)((long)n4 * (long)n11 - (long)n2 * (long)n12 >> 16);
            sArray2[n14 + 14] = (short)((long)n4 * (long)n12 + (long)n2 * (long)n11 >> 16);
            sArray2[n14 + 15] = byArray[n3];
            n3 -= 3;
        }
    }

    static final void a(int[] nArray, int[] nArray2, int[] nArray3) {
        Object object = f.ac;
        int n2 = 49;
        while (n2 >= 0) {
            if (object[n2][6] == 0) {
                object = object[n2];
                n2 = nArray3[2] & 0xFF;
                object[8] = (int[])nArray3[2];
                object[3] = (int[])(nArray2[0] << n2);
                object[4] = (int[])(nArray2[1] << n2);
                object[5] = (int[])(nArray2[2] << n2);
                object[0] = (int[])nArray[0];
                object[1] = (int[])nArray[1];
                object[2] = (int[])nArray[2];
                object[6] = (int[])nArray3[3];
                object[7] = (int[])nArray3[1];
                object[9] = (int[])nArray3[0];
                object[10] = (int[])nArray3[4];
                object[11] = (int[])nArray3[5];
                f.ad = (short)(f.ad + 1);
                return;
            }
            --n2;
        }
        n2 = 49;
        while (n2 >= 0) {
            if (object[n2][9] <= -2000 && object[n2][6] != 0) {
                object = object[n2];
                n2 = nArray3[2] & 0xFF;
                object[8] = (int[])nArray3[2];
                object[3] = (int[])(nArray2[0] << n2);
                object[4] = (int[])(nArray2[1] << n2);
                object[5] = (int[])(nArray2[2] << n2);
                object[0] = (int[])nArray[0];
                object[1] = (int[])nArray[1];
                object[2] = (int[])nArray[2];
                object[6] = (int[])nArray3[3];
                object[7] = (int[])nArray3[1];
                object[9] = (int[])nArray3[0];
                object[10] = (int[])nArray3[4];
                object[11] = (int[])nArray3[5];
                return;
            }
            --n2;
        }
    }

    static final void b(int[] nArray, int[] nArray2, int[] nArray3) {
        Object object = f.ac;
        int n2 = 49;
        while (n2 >= 0) {
            if (object[n2][6] == 0) {
                int[] nArray4 = object[n2];
                object = nArray4;
                nArray4[3] = nArray2[0];
                object[4] = (int[])nArray2[1];
                object[5] = (int[])nArray2[2];
                object[8] = (int[])nArray3[2];
                object[0] = (int[])nArray[0];
                object[1] = (int[])nArray[1];
                object[2] = (int[])nArray[2];
                object[6] = (int[])nArray3[3];
                object[7] = (int[])nArray3[1];
                object[9] = (int[])nArray3[0];
                object[10] = (int[])nArray3[4];
                object[11] = (int[])nArray3[5];
                object[12] = (int[])nArray3[6];
                f.ad = (short)(f.ad + 1);
                return;
            }
            --n2;
        }
        n2 = 0;
        while (n2 < 50) {
            if (object[n2][9] <= -2000 && object[n2][6] != 0) {
                int[] nArray5 = object[n2];
                object = nArray5;
                nArray5[3] = nArray2[0];
                object[4] = (int[])nArray2[1];
                object[5] = (int[])nArray2[2];
                object[8] = (int[])nArray3[2];
                object[0] = (int[])nArray[0];
                object[1] = (int[])nArray[1];
                object[2] = (int[])nArray[2];
                object[6] = (int[])nArray3[3];
                object[7] = (int[])nArray3[1];
                object[9] = (int[])nArray3[0];
                object[10] = (int[])nArray3[4];
                object[11] = (int[])nArray3[5];
                object[12] = (int[])nArray3[6];
                return;
            }
            ++n2;
        }
    }

    static final void a(short[] sArray, int[] nArray) {
        int[] nArray2 = f.B;
        int[] nArray3 = f.y;
        int n2 = sArray.length >> 4;
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3 << 4;
            nArray3[n3] = nArray[sArray[n4] + 5] + nArray[sArray[n4 + 1] + 5] + nArray[sArray[n4 + 2] + 5];
            nArray2[n3] = n3;
            ++n3;
        }
        g.a(nArray3, nArray2, 0, n2 - 1);
    }

    static final void a(short[] sArray, int[] nArray, int n2) {
        int[] nArray2 = f.B;
        int[] nArray3 = f.y;
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3 << 4;
            nArray3[n3] = nArray[sArray[n4] + 5] + nArray[sArray[n4 + 1] + 5] + nArray[sArray[n4 + 2] + 5];
            nArray2[n3] = n3;
            ++n3;
        }
        g.a(nArray3, nArray2, 0, n2 - 1);
    }

    public static final void c() {
        p[] pArray = f.i;
        int n2 = 0;
        while (n2 < f.ah) {
            p p2 = pArray[n2];
            p2.b[0] = 0;
            p2.b[1] = 0;
            p2.b[2] = 0;
            ++n2;
        }
    }

    static final int a(e e2, e e3, e e4, h h2) {
        int n2;
        long l2;
        int[] nArray = f.t;
        int n3 = -1;
        w w2 = f.d[h2.s];
        int n4 = w2.e + h2.l;
        int n5 = w2.f + h2.m;
        int n6 = w2.g + h2.n;
        int n7 = w2.h + h2.l;
        int n8 = w2.i + h2.m;
        int n9 = w2.j + h2.n;
        long l3 = Math.abs(e2.j - e3.j) + Math.abs(e2.k - e3.k) + Math.abs(e2.l - e3.l);
        int n10 = n4 - e3.j >> 16;
        int n11 = n4 - e4.j >> 16;
        if (n11 >= 0 && n10 <= 0 || n10 >= 0 && n11 <= 0) {
            long l4;
            if (n11 - n10 > 0) {
                l4 = n11 * nArray[n11 - n10];
                l2 = -n10 * nArray[n11 - n10];
            } else {
                l4 = -n11 * nArray[n10 - n11];
                l2 = n10 * nArray[n10 - n11];
            }
            n10 = (int)((long)e3.j * l4 + (long)e4.j * l2 >> 18);
            n11 = (int)((long)e3.k * l4 + (long)e4.k * l2 >> 18);
            n2 = (int)((long)e3.l * l4 + (long)e4.l * l2 >> 18);
            if (n8 <= n11 && n9 <= n2 && n5 >= n11 && n6 >= n2) {
                e4.j = n10 + 65536;
                e4.k = n11;
                e4.l = n2;
                n3 = 1;
            }
        }
        n10 = n5 - e3.k >> 16;
        n11 = n5 - e4.k >> 16;
        if (n11 >= 0 && n10 <= 0 || n10 >= 0 && n11 <= 0) {
            long l5;
            if (n11 - n10 > 0) {
                l5 = n11 * nArray[n11 - n10];
                l2 = -n10 * nArray[n11 - n10];
            } else {
                l5 = -n11 * nArray[n10 - n11];
                l2 = n10 * nArray[n10 - n11];
            }
            n10 = (int)((long)e3.j * l5 + (long)e4.j * l2 >> 18);
            n11 = (int)((long)e3.k * l5 + (long)e4.k * l2 >> 18);
            n2 = (int)((long)e3.l * l5 + (long)e4.l * l2 >> 18);
            if (n7 <= n10 && n9 <= n2 && n4 >= n10 && n6 >= n2) {
                e4.j = n10;
                e4.k = n11 + 65536;
                e4.l = n2;
                n3 = 2;
            }
        }
        n10 = n6 - e3.l >> 16;
        n11 = n6 - e4.l >> 16;
        if (n11 >= 0 && n10 <= 0 || n10 >= 0 && n11 <= 0) {
            long l6;
            if (n11 - n10 > 0) {
                l6 = n11 * nArray[n11 - n10];
                l2 = -n10 * nArray[n11 - n10];
            } else {
                l6 = -n11 * nArray[n10 - n11];
                l2 = n10 * nArray[n10 - n11];
            }
            n10 = (int)((long)e3.j * l6 + (long)e4.j * l2 >> 18);
            n11 = (int)((long)e3.k * l6 + (long)e4.k * l2 >> 18);
            n2 = (int)((long)e3.l * l6 + (long)e4.l * l2 >> 18);
            if (n7 <= n10 && n8 <= n11 && n4 >= n10 && n5 >= n11) {
                e4.j = n10;
                e4.k = n11;
                e4.l = n2 + 65536;
                n3 = 3;
            }
        }
        n10 = e3.j - n7 >> 16;
        n11 = e4.j - n7 >> 16;
        if (n11 >= 0 && n10 <= 0 || n10 >= 0 && n11 <= 0) {
            long l7;
            if (n11 - n10 > 0) {
                l7 = n11 * nArray[n11 - n10];
                l2 = -n10 * nArray[n11 - n10];
            } else {
                l7 = -n11 * nArray[n10 - n11];
                l2 = n10 * nArray[n10 - n11];
            }
            n10 = (int)((long)e3.j * l7 + (long)e4.j * l2 >> 18);
            n11 = (int)((long)e3.k * l7 + (long)e4.k * l2 >> 18);
            n2 = (int)((long)e3.l * l7 + (long)e4.l * l2 >> 18);
            if (n8 <= n11 && n9 <= n2 && n5 >= n11 && n6 >= n2) {
                e4.j = n10;
                e4.k = n11;
                e4.l = n2;
                n3 = 1;
            }
        }
        n10 = e3.k - n8 >> 16;
        n11 = e4.k - n8 >> 16;
        if (n11 >= 0 && n10 <= 0 || n10 >= 0 && n11 <= 0) {
            long l8;
            if (n11 - n10 > 0) {
                l8 = n11 * nArray[n11 - n10];
                l2 = -n10 * nArray[n11 - n10];
            } else {
                l8 = -n11 * nArray[n10 - n11];
                l2 = n10 * nArray[n10 - n11];
            }
            n10 = (int)((long)e3.j * l8 + (long)e4.j * l2 >> 18);
            n11 = (int)((long)e3.k * l8 + (long)e4.k * l2 >> 18);
            n2 = (int)((long)e3.l * l8 + (long)e4.l * l2 >> 18);
            if (n7 <= n10 && n9 <= n2 && n4 >= n10 && n6 >= n2) {
                e4.j = n10;
                e4.k = n11;
                e4.l = n2;
                n3 = 2;
            }
        }
        n10 = e3.l - n9 >> 16;
        n11 = e4.l - n9 >> 16;
        if (n11 >= 0 && n10 <= 0 || n10 >= 0 && n11 <= 0) {
            long l9;
            if (n11 - n10 > 0) {
                l9 = n11 * nArray[n11 - n10];
                l2 = -n10 * nArray[n11 - n10];
            } else {
                l9 = -n11 * nArray[n10 - n11];
                l2 = n10 * nArray[n10 - n11];
            }
            n10 = (int)((long)e3.j * l9 + (long)e4.j * l2 >> 18);
            n11 = (int)((long)e3.k * l9 + (long)e4.k * l2 >> 18);
            int n12 = (int)((long)e3.l * l9 + (long)e4.l * l2 >> 18);
            if (n7 <= n10 && n8 <= n11 && n4 >= n10 && n5 >= n11) {
                e4.j = n10;
                e4.k = n11;
                e4.l = n12;
                n3 = 3;
            }
        }
        if ((long)(Math.abs(e4.j - e3.j) + Math.abs(e4.k - e3.k) + Math.abs(e4.l - e3.l)) < l3) {
            e2.j = e4.j;
            e2.k = e4.k;
            e2.l = e4.l;
            Math.abs(e2.j - e3.j);
            Math.abs(e2.k - e3.k);
            Math.abs(e2.l - e3.l);
        }
        return n3;
    }

    public static final int b(int n2, int n3) {
        if (n2 < 0) {
            n2 += 256;
        }
        if (n3 < 0) {
            n3 += 256;
        }
        return n2 + (n3 << 8);
    }

    public static final void a(int[] nArray, int n2, int n3) {
        int[] nArray2 = d;
        int[] nArray3 = a;
        nArray[0] = (int)((long)(-nArray2[n3]) * (long)(-nArray2[n2]) >> 16);
        nArray[1] = (int)((long)(-nArray3[n3]) * (long)(-nArray2[n2]) >> 16);
        nArray[2] = -nArray3[n2];
    }

    public static final void a(short[] sArray, int n2) {
        int[] nArray = f.ab;
        int[] nArray2 = f.K;
        int n3 = nArray[0] >> 16;
        int n4 = nArray[1] >> 16;
        int n5 = nArray[2] >> 16;
        int n6 = a[f.aa];
        int n7 = d[f.aa];
        int n8 = a[f.Z];
        int n9 = d[f.Z];
        while (--n2 >= 0) {
            int n10 = n2 * 3;
            int n11 = n4 - sArray[n10 + 1];
            int n12 = n3 - sArray[n10];
            nArray2[n10] = (int)((long)n12 * (long)n6 - (long)n11 * (long)n7);
            nArray2[n10 + 1] = (int)((long)n12 * (long)n7 + (long)n11 * (long)n6);
            n11 = n5 - sArray[n10 + 2];
            n12 = nArray2[n10 + 1] >> 16;
            nArray2[n10 + 2] = (int)((long)n11 * (long)n8 - (long)n12 * (long)n9);
            nArray2[n10 + 1] = (int)((long)n11 * (long)n9 + (long)n12 * (long)n8);
        }
    }

    public static final void b(e e2) {
        int[] nArray = f.ab;
        e2.a = (int)((long)(nArray[0] - e2.j) * (long)a[f.aa] - (long)(nArray[1] - e2.k) * (long)d[f.aa] >> 16);
        e2.b = (int)((long)(nArray[0] - e2.j) * (long)d[f.aa] + (long)(nArray[1] - e2.k) * (long)a[f.aa] >> 16);
        e2.c = (int)((long)(nArray[2] - e2.l) * (long)a[f.Z] - (long)e2.b * (long)d[f.Z] >> 16);
        e2.b = (int)((long)(nArray[2] - e2.l) * (long)d[f.Z] + (long)e2.b * (long)a[f.Z] >> 16);
    }
}

