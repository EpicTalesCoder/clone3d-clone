/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public final class f {
    private static byte an;
    static byte a;
    static byte b;
    private static int[][] ao;
    private static byte[][] ap;
    private static short aq;
    static int[] c;
    private static final int[][] ar;
    static w[] d;
    static h[] e;
    static j[] f;
    static c[] g;
    static s[] h;
    static p[] i;
    private static int[] as;
    private static int[] at;
    private static int[] au;
    static int j;
    private static byte av;
    static byte[] k;
    static byte[] l;
    private static byte aw;
    private static byte[] ax;
    private static short[] ay;
    private static byte[] az;
    static byte[] m;
    private static byte[] aA;
    private static short[] aB;
    static byte n;
    private static byte aC;
    private static int aD;
    static int[] o;
    static boolean p;
    static short[][] q;
    static final byte[] r;
    static int[] s;
    private static short aE;
    static int[] t;
    private static int aF;
    static int[] u;
    static boolean v;
    static short w;
    static e[] x;
    private static int[] aG;
    static int[] y;
    private static e[] aH;
    static byte z;
    static int A;
    private static int[] aI;
    static int[] B;
    static byte[] C;
    static byte[] D;
    static byte E;
    static byte F;
    static byte G;
    static final short[] H;
    static short[] I;
    private static int aJ;
    private static short[] aK;
    static boolean J;
    private static boolean[] aL;
    private static short[] aM;
    private static boolean[] aN;
    private static boolean[] aO;
    private static byte[] aP;
    private static byte[] aQ;
    static int[] K;
    private static byte[] aR;
    private static byte[] aS;
    private static byte[] aT;
    private static byte[] aU;
    static String[][] L;
    private static Random aV;
    private static byte aW;
    private static byte aX;
    private static byte aY;
    static byte M;
    private static int aZ;
    private static h ba;
    static short N;
    static int O;
    static int P;
    private static short[] bb;
    static byte[] Q;
    static int[][] R;
    private static int[] bc;
    static int[] S;
    private static short[] bd;
    private static int[][] be;
    private static short bf;
    static final int[] T;
    private static byte[] bg;
    private static byte[] bh;
    private static byte bi;
    static final int[] U;
    static byte[] V;
    static short[] W;
    private static short bj;
    static int X;
    static short Y;
    private static short bk;
    private static int bl;
    private static int bm;
    static int Z;
    private static int bn;
    static int aa;
    static int[] ab;
    private static int[] bo;
    private static int[] bp;
    private static int[] bq;
    private static int[] br;
    static int[][] ac;
    private static int bs;
    private static byte bt;
    private static byte[] bu;
    private static byte[] bv;
    private static byte[] bw;
    private static short[] bx;
    static short ad;
    private static byte[] by;
    private static byte bz;
    private static short[] bA;
    private static byte bB;
    private static byte bC;
    private static int bD;
    private static int[][] bE;
    private static short bF;
    static byte ae;
    private static short[] bG;
    static byte[][] af;
    static byte[][] ag;
    private static boolean bH;
    private static boolean bI;
    static short ah;
    static int[] ai;
    private static boolean bJ;
    private static byte bK;
    private static byte bL;
    static int aj;
    private static short[][] bM;
    static short ak;
    static short al;
    private static int bN;
    static short am;
    private static int bO;
    private static int bP;

    static {
        aV = new Random();
        p = false;
        U = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 1, 2, 0, 1, 2, 0, 1, 2, 0, 1, 2, 3, 0, 1, 2, 3, 0, 1, 1, 2, 3, 4, 0, 1, 2, 3, 4, 1, 2, 3, 4, 5, 0, 1, 2, 3, 1, 2, 3, 4, 5, 6, 0, 1, 2, 1, 2, 3, 4, 5, 6, 7, 0, 1, 1, 2, 3, 4, 5, 6, 7, 8, 0};
        O = 240;
        P = 240 << 16;
        T = new int[]{126, 127, 120, 121};
        be = new int[][]{{0, 0, O}, {0, -O, 126}, {0, O, 127}, {O, 0, 120}, {-O, 0, 121}};
        X = 0;
        aF = 0;
        ar = new int[][]{{3, 2, 1, 0}, {6, 6}, {4}, {5}, {8, 7}, {9}, {10}, {11}, {12}, {13}, {8, 8, 7, 7}};
        aj = 0;
        bz = 0;
        aD = 0;
        v = false;
        r = new byte[]{6, 4, 9, 2, 20, 4, 5};
        by = new byte[]{1, 0, 0, 0, 0, 0, 0};
        l = new byte[]{0, 0, 0, 0, 0, 0, 0};
        k = new byte[]{0, 0, 0, 0, 0, 0, 0};
        aQ = new byte[]{0, 9, 5, 30, 5, 10, 0};
        aP = new byte[]{0, 72, 50, 120, 30, 50, 0};
        bh = new byte[]{0, 7, 11, 4, 6, 7, 0};
        bt = 0;
        bB = 0;
        bC = 0;
        bA = new short[]{128, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256};
        short[] sArray = new short[]{128, 128, 150, 180, 200, 200, 220, 220, 256, 240, 0, 130, 70, 130};
        bd = new short[]{70, 0, 70, 0, 70, 0, 90, 40, 100, 80, 150, 255, 150, 255, 150, 255, 200, 255, 200, 255, 200, 255, 200, 255, 200, 255, 150, 255, 150, 255, 150, 200, 150, 150, 90, 80, 80, 0, 70, 0};
        aB = new short[]{120, 10, 120, 20, 120, 30, 140, 40, 160, 80, 150, 255, 150, 255, 150, 255, 200, 255, 200, 255, 200, 255, 200, 255, 200, 255, 150, 255, 150, 255, 170, 200, 170, 150, 160, 80, 140, 10, 120, 10};
        byte[] byArray = new byte[]{5, 5, 5, 5, 5, 5};
        bv = new byte[]{2, 6, 6, 9, 9, 6, 6, 2, 2};
        ay = new short[]{128, 256, 64, 200, 0, 256, 230, 256, 256, 256};
        ax = new byte[]{0, 2, 2, 2, 1};
        bK = 0;
        bL = (byte)4;
        bk = 0;
        J = false;
        bw = new byte[]{8, 10, 10, 11, 8};
        int[] nArray = new int[]{0, 0xFFFF00, 0xFFFF00, 0xFFFF00, 0xFFFF00, 255, 0};
        bx = new short[]{2, 8, 7, 6, 70, 8, 2};
        bu = new byte[]{20, 20, 30, 20, 120, 60, 127};
        H = new short[]{100, 100, 100, 1024, 80, 2000, 100, 2500};
        az = new byte[]{0, 70, 70, 0, 0, 0, 0, 0};
        ak = (short)255;
        b = 0;
        E = 0;
        aX = 0;
        aW = 0;
        as = new int[]{1999599360};
        at = new int[]{796209152};
        au = new int[]{0x66700000};
        aM = new short[]{3290, -1650, 135, 1050, 4790, 3430, 1050, -1190, 4642, 1050, 2390, 5857, 3590, 300, 7049, 750, 2690, 9142, -750, 2690, 9142, -2690, 750, 9142, -750, -2690, 9125, 1050, -2955, 9137, 2840, -1200, 9149, 750, 2690, 10055, -750, 2690, 10055, -2690, 750, 10055, -750, -2690, 10038, 1050, -2955, 10050};
        aq = 0;
        ae = 0;
        z = (byte)-1;
        short[] sArray2 = new short[]{-2898, 1500, -900, 4037, 900, 4039, 5285, -1500, 2700, -4014};
        short[] sArray3 = new short[]{2100, -1800, 3600, 0, 0, 1500};
        F = (byte)-1;
        bm = 0;
        bl = 0;
        bH = false;
        bI = false;
        aw = 1;
        aE = (short)490;
        bp = new int[]{119, 176, 119, 174, 119, 176, 123, 176, 120, 178, 123, 178, 126, 178, 122, 178};
        br = new int[]{66, 183, 69, 182, 71, 181, 74, 177, 68, 183, 72, 180, 74, 179, 66, 182};
        bo = new int[]{51, 176, 55, 177, 59, 176, 62, 175, 56, 178, 59, 177, 64, 175, 55, 178};
        bq = new int[]{56, 0xB90000, 59, 0xB90000, 62, 0xB80000, 65, 0xB70000, 58, 0xB90000, 62, 0xB70000, 65, 0xB60000, 59, 0xB90000};
        aT = new byte[]{53, 53, 50, 48, 46, 46, 48, 52, 56, 58};
        aS = new byte[]{110, -5, 110, -5, 109, -7, 109, -9, 109, -8, 111, -4, 111, -2, 111, -2, 111, -2, 111, -5};
        aU = new byte[]{85, -15, 75, -15, 74, -15, 73, -17, 73, -18, 73, -18, 75, -18, 78, -16, 81, -15, 82, -13};
        aR = new byte[]{67, -14, 57, -14, 54, -14, 54, -16, 53, -17, 53, -18, 54, -16, 55, -15, 56, -13, 57, -12};
    }

    private static void a(e e2, short s2) {
        int n2 = v.g ? 1 : 0;
        while (n2 < ah) {
            p p2 = i[n2];
            if (p2.N && p2.M <= 2) {
                int n3 = p2.w - e2.j >> 16;
                int n4 = p2.x - e2.k >> 16;
                int n5 = p2.y - e2.l >> 16;
                if ((n3 = n3 * n3 + n4 * n4 + n5 * n5) < 250000 && q.a(i[n2], e2, s2)) {
                    p2.s = (short)(p2.s - (250000 - n3 >> 10));
                    if (p2.s < 0) {
                        p2.k = true;
                        p2.L = (byte)7;
                        if ((e2.j - p2.w >> 16) * p2.E[0] + (e2.k - p2.x >> 16) * p2.E[1] < 0) {
                            p2.L = (byte)8;
                        }
                        if (p2.M == 2) {
                            p2.L = (byte)6;
                        }
                        p2.j = 0;
                        f.a(p2, true);
                    }
                }
            }
            ++n2;
        }
    }

    public static final void a(int n2, int n3, int n4, byte by, short s2) {
        if (bF >= 15) {
            return;
        }
        int[][] nArray = bE;
        int n5 = 0;
        bF = (short)(bF + 1);
        while (true) {
            if (nArray[n5][4] <= 0) {
                nArray[n5][0] = n2;
                nArray[n5][1] = n3;
                nArray[n5][2] = n4;
                nArray[n5][3] = by;
                nArray[n5][4] = ar[by].length + 1;
                nArray[n5][5] = s2;
                return;
            }
            ++n5;
        }
    }

    public static final void a() {
        int[][] nArray = ac;
        int n2 = 49;
        while (n2 >= 0) {
            block72: {
                Object[] objectArray;
                int[] nArray2;
                block75: {
                    boolean bl;
                    int n3;
                    Object object;
                    block74: {
                        block73: {
                            nArray2 = nArray[n2];
                            if (nArray2[6] == 0) break block72;
                            nArray2[6] = nArray2[6] - 1;
                            if (nArray2[6] != 0) break block73;
                            ad = (short)(ad - 1);
                            break block72;
                        }
                        if (nArray2[9] > -2000) break block74;
                        if (nArray2[8] != 0) {
                            int[] nArray3 = c;
                            int n4 = nArray2[7];
                            int n5 = nArray2[3] * nArray2[8];
                            int n6 = nArray2[4] * nArray2[8];
                            int n7 = nArray2[5] * nArray2[8];
                            int n8 = n5 >> 16;
                            int n9 = n6 >> 16;
                            int n10 = n7 >> 16;
                            n7 -= 0x100000;
                            nArray2[10] = nArray2[10] + 20;
                            if (nArray2[10] > 359) {
                                nArray2[10] = nArray2[10] - 359;
                            }
                            nArray2[11] = nArray2[11] + 20;
                            if (nArray2[11] > 359) {
                                nArray2[11] = nArray2[11] - 359;
                            }
                            int n11 = n8 * n8 + n9 * n9 + n10 * n10;
                            n10 = 0x40000000;
                            n9 = 0;
                            while (n10 != 0) {
                                n8 = n9 | n10;
                                n9 >>= 1;
                                if (n11 >= n8) {
                                    n11 -= n8;
                                    n9 |= n10;
                                }
                                n10 >>= 2;
                            }
                            if (n9 > 100) {
                                n9 = 100;
                            }
                            int n12 = o[n9];
                            nArray2[3] = (int)((long)n5 * (long)n12 >> 16);
                            nArray2[4] = (int)((long)n6 * (long)n12 >> 16);
                            nArray2[5] = (int)((long)n7 * (long)n12 >> 16);
                            nArray2[8] = n9 > 100 ? 100 : n9;
                            n12 = nArray2[8];
                            n8 = nArray2[0] + nArray2[3] * n12;
                            n9 = nArray2[1] + nArray2[4] * n12;
                            n10 = nArray2[2] + nArray2[5] * n12;
                            object = g[n4];
                            int[] nArray4 = object.j;
                            objectArray = object.a;
                            n6 = nArray4.length - 2;
                            while (n6 >= 0) {
                                n3 = nArray4[n6 + 1];
                                n5 = nArray4[n6];
                                long l2 = (long)((n8 >> 16) - objectArray[n3]) * (long)nArray3[n5] + (long)((n9 >> 16) - objectArray[n3 + 1]) * (long)nArray3[n5 + 1] + (long)((n10 >> 16) - objectArray[n3 + 2]) * (long)nArray3[n5 + 2];
                                if (l2 < 0L) {
                                    n8 = (int)((long)n8 + -(l2 >> 16) * (long)nArray3[n5]);
                                    n9 = (int)((long)n9 + -(l2 >> 16) * (long)nArray3[n5 + 1]);
                                    n10 = (int)((long)n10 + -(l2 >> 16) * (long)nArray3[n5 + 2]);
                                    l2 = (long)nArray3[n5] * (long)nArray2[3] + (long)nArray3[n5 + 1] * (long)nArray2[4] + (long)nArray3[n5 + 2] * (long)nArray2[5] >> 16 << 1;
                                    nArray2[3] = (int)((long)nArray2[3] - ((long)nArray3[n5] * l2 >> 16));
                                    nArray2[4] = (int)((long)nArray2[4] - ((long)nArray3[n5 + 1] * l2 >> 16));
                                    nArray2[5] = (int)((long)nArray2[5] - ((long)nArray3[n5 + 2] * l2 >> 16));
                                    nArray2[8] = nArray2[9] > -2020 ? 0 : nArray2[8] >> 1;
                                }
                                n6 -= 2;
                            }
                            if (nArray2[8] < 3) {
                                int[] nArray5 = nArray2;
                                nArray4 = c;
                                c c2 = g[nArray5[7]];
                                int[] nArray6 = c2.j;
                                objectArray = c2.a;
                                int n13 = nArray6.length - 2;
                                while (n13 >= 0) {
                                    int n14 = nArray6[n13 + 1];
                                    n10 = nArray6[n13];
                                    long l3 = (long)((nArray5[0] >> 16) - objectArray[n14]) * (long)nArray4[n10] + (long)((nArray5[1] >> 16) - objectArray[n14 + 1]) * (long)nArray4[n10 + 1] + (long)((nArray5[2] >> 16) - objectArray[n14 + 2]) * (long)nArray4[n10 + 2];
                                    if (l3 <= 0L) {
                                        nArray5[0] = (int)((long)nArray5[0] + (-l3 * (long)nArray4[n10] >> 16));
                                        nArray5[1] = (int)((long)nArray5[1] + (-l3 * (long)nArray4[n10 + 1] >> 16));
                                        nArray5[2] = (int)((long)nArray5[2] + (-l3 * (long)nArray4[n10 + 2] >> 16));
                                    }
                                    n13 -= 2;
                                }
                                g.a(nArray2);
                                nArray2[8] = 0;
                            } else {
                                nArray2[0] = n8;
                                nArray2[1] = n9;
                                nArray2[2] = n10;
                            }
                        }
                        break block72;
                    }
                    objectArray = c;
                    object = x;
                    short s2 = nArray2[9];
                    if (s2 > 1) {
                        if (s2 == 2) {
                            int n15;
                            int n16 = (nArray2[11] >> 16 & 0xFF) - 20;
                            if (n16 < 0) {
                                n16 = 0;
                            }
                            if ((n15 = (nArray2[11] >> 8 & 0xFF) - 20) < 0) {
                                n15 = 0;
                            }
                            nArray2[11] = n16 << 16 | n15 << 8;
                            nArray2[5] = nArray2[5] - 524288;
                        }
                        nArray2[5] = nArray2[5] - 524288;
                        c c3 = g[nArray2[7]];
                        int[] nArray7 = c3.j;
                        short[] sArray = c3.a;
                        int n17 = nArray7.length - 2;
                        while (n17 >= 0) {
                            int n18 = nArray7[n17 + 1];
                            int n19 = nArray7[n17];
                            long l4 = (long)((nArray2[0] >> 16) - sArray[n18]) * (long)objectArray[n19] + (long)((nArray2[1] >> 16) - sArray[n18 + 1]) * (long)objectArray[n19 + 1] + (long)((nArray2[2] >> 16) - sArray[n18 + 2]) * (long)objectArray[n19 + 2];
                            if (l4 <= 0L) {
                                nArray2[0] = (int)((long)nArray2[0] + (-l4 * (long)objectArray[n19] >> 16));
                                nArray2[1] = (int)((long)nArray2[1] + (-l4 * (long)objectArray[n19 + 1] >> 16));
                                nArray2[2] = (int)((long)nArray2[2] + (-l4 * (long)objectArray[n19 + 2] >> 16));
                            }
                            n17 -= 2;
                        }
                    }
                    if (s2 > 1 && s2 != -1024) break block75;
                    objectArray = nArray2;
                    int n20 = nArray2[9];
                    Object[] objectArray2 = x;
                    n3 = objectArray[8] & 0xFF;
                    if (n20 != -2) {
                        Object object2 = objectArray2[0];
                        objectArray2[0].j = objectArray[0] >> 16;
                        ((e)object2).k = objectArray[1] >> 16;
                        ((e)object2).l = objectArray[2] >> 16;
                        ((e)object2).a = objectArray[3] >> n3;
                        ((e)object2).b = objectArray[4] >> n3;
                        ((e)object2).c = objectArray[5] >> n3;
                        object2 = objectArray2[1];
                        ((e)objectArray2[1]).j = objectArray[0] + objectArray[3] >> 16;
                        ((e)object2).k = objectArray[1] + objectArray[4] >> 16;
                        ((e)object2).l = objectArray[2] + objectArray[5] >> 16;
                        object2 = objectArray2[2];
                        ((e)objectArray2[2]).j = 0;
                        ((e)object2).k = 0;
                        ((e)object2).l = 0;
                    }
                    e[] eArray = object;
                    objectArray = nArray2;
                    int n21 = 0;
                    objectArray2 = i;
                    e e2 = eArray[2];
                    e e3 = eArray[0];
                    e e4 = eArray[1];
                    int n22 = objectArray[8] >> 8 & 0xFF;
                    bj = (short)objectArray[7];
                    int n23 = objectArray[9] == -2 ? objectArray[8] & 0xFF : 1 << (objectArray[8] & 0xFF);
                    bf = (short)-1;
                    block10: do {
                        Object object3;
                        short s3;
                        Object object4;
                        block76: {
                            object4 = eArray;
                            e e5 = eArray[0];
                            Object object5 = object4[1];
                            e e6 = object4[3];
                            h[] hArray = e;
                            short s4 = -1;
                            int n24 = -1;
                            e5.j <<= 16;
                            e5.k <<= 16;
                            e5.l <<= 16;
                            ((e)object5).j <<= 16;
                            ((e)object5).k <<= 16;
                            ((e)object5).l <<= 16;
                            e6.j = ((e)object5).j;
                            e6.k = ((e)object5).k;
                            e6.l = ((e)object5).l;
                            short s5 = 0;
                            while (s5 < hArray.length) {
                                h h2 = hArray[s5];
                                if (h2.t && h2.s != 31) {
                                    if (n24 == -1) {
                                        n24 = g.a(e6, e5, (e)object5, h2);
                                        if (n24 != -1) {
                                            s4 = s5;
                                        }
                                    } else if (g.a(e6, e5, (e)object5, h2) != -1) {
                                        s4 = s5;
                                    }
                                }
                                ++s5;
                            }
                            if (n24 >= 0) {
                                ((e)object5).j = e6.j;
                                ((e)object5).k = e6.k;
                                ((e)object5).l = e6.l;
                            }
                            e5.j >>= 16;
                            e5.k >>= 16;
                            e5.l >>= 16;
                            ((e)object5).j >>= 16;
                            ((e)object5).k >>= 16;
                            ((e)object5).l >>= 16;
                            s3 = s4;
                            s2 = 0;
                            while (s2 < ah) {
                                object5 = objectArray2[s2];
                                if (((p)object5).B == bj && !((p)object5).k && n22 != s2 && (((p)object5).N || ((p)object5).m == 0)) {
                                    e2.j = ((p)object5).w >> 16;
                                    e2.k = ((p)object5).x >> 16;
                                    e2.l = ((p)object5).y >> 16;
                                    e2.m = n23;
                                    if (g.a(e2, g.b[((p)object5).M], e3, e4)) {
                                        n21 = 1;
                                        s3 = s2;
                                    }
                                }
                                ++s2;
                            }
                            if (n21 == 0) break block76;
                            e4.j <<= 16;
                            e4.k <<= 16;
                            e4.l <<= 16;
                            if (((p)objectArray2[s3]).M != 3) {
                                int n25 = 0;
                                while (n25 < 4) {
                                    f.a(e4.j, e4.k, e4.l, (int)bj);
                                    ++n25;
                                }
                            } else {
                                n21 = 0;
                                while (n21 < 4) {
                                    f.b(e4.j, e4.k, e4.l, bj);
                                    ++n21;
                                }
                            }
                            if (objectArray[9] == 1) {
                                f.a(e4.j, e4.k, e4.l, (byte)0, bj);
                                f.a(e4, bj);
                            } else {
                                if ((objectArray[10] & 0xFF) == 4) {
                                    f.a(e4.j, e4.k, e4.l, (byte)0, bj);
                                }
                                if (s3 == 0) {
                                    f.a(e4.j, e4.k, e4.l, (byte)4, bj);
                                }
                            }
                            ad = (short)(ad - 1);
                            objectArray[6] = 0;
                            if (((p)objectArray2[s3]).k) break;
                            Object object6 = e4;
                            object3 = objectArray;
                            object4 = objectArray2[s3];
                            if (u.a) break;
                            s2 = object3[10] >> 8 & 0xFF;
                            s2 = q.a == 2 && object4.M != 0 ? (s2 += 5) : (s2 += Math.abs(aV.nextInt() & 0xF) + 1);
                            int n26 = object3[8] >> 8 & 0xFF;
                            if (n26 != 127) {
                                if (!f.i[n26].k) {
                                    f.i[n26].u = (byte)(f.i[n26].u - 1);
                                }
                                if (object4.n == 0 && f.i[n26].M == 1 && f.i[n26].K < 3 || f.i[n26].K == object4.K) {
                                    f.i[n26].u = (byte)(f.i[n26].u + 1);
                                    s2 >>= 2;
                                }
                                if (object4.M == f.i[n26].M && object4.K == f.i[n26].K) {
                                    f.i[n26].u = (byte)(f.i[n26].u + 1);
                                }
                            }
                            switch (object4.M) {
                                case 0: {
                                    r.h();
                                    if (!v.g) {
                                        s2 = q.a == 0 ? (s2 >>= 2) : (s2 >>= 1);
                                    }
                                    break block75;
                                }
                                case 1: 
                                case 2: {
                                    if (((e)object6).l - object4.y > 0x5F0000) {
                                        if (object4.n != 0) {
                                            r.a(300);
                                            object4.s = (short)-1;
                                        } else {
                                            object4.s = (short)(object4.s - (s2 << 1));
                                        }
                                        f.a(((e)object6).j, ((e)object6).k, ((e)object6).l, (int)object4.B, (byte)0);
                                        f.a(((e)object6).j, ((e)object6).k, ((e)object6).l, (int)object4.B, (byte)0);
                                    } else {
                                        object4.s = (short)(object4.s - s2);
                                    }
                                    if (n26 == 0 && object4.K > 2) {
                                        r.a(s2);
                                    }
                                    f.a(((e)object6).j, ((e)object6).k, ((e)object6).l, (int)object4.B, (byte)0);
                                    if (object4.s <= 0) {
                                        object4.k = true;
                                        object4.L = (byte)7;
                                        if (object4.M == 1 && (((e)object6).j - object4.w >> 16) * object4.E[0] + (((e)object6).k - object4.x >> 16) * object4.E[1] < 0) {
                                            object4.L = (byte)8;
                                        }
                                        if (object4.M == 2) {
                                            object4.L = (byte)6;
                                        }
                                        object4.j = 0;
                                        if (object3[10] != 20) {
                                            f.a((p)object4, true);
                                        }
                                        f.a((p)object4);
                                        if (object4.n != 0) break block10;
                                        z = (byte)-1;
                                        v.n = (byte)2;
                                        break;
                                    }
                                    if (n26 == 127 || object4.n == 0) break block10;
                                    if (object4.l == -1) {
                                        if (object4.K == f.i[n26].K) break block10;
                                        object4.a = (byte)2;
                                        object4.l = (byte)n26;
                                        object4.d = (byte)30;
                                        break;
                                    }
                                    if (object4.K == f.i[n26].K || Math.abs(f.i[n26].w - object4.w) + Math.abs(f.i[n26].x - object4.x) > Math.abs(f.i[object4.l].w - object4.w) + Math.abs(f.i[object4.l].x - object4.x)) break block10;
                                    object4.a = (byte)2;
                                    object4.l = (byte)n26;
                                    object4.d = (byte)30;
                                    break;
                                }
                                case 3: {
                                    object4.s = object4.m != -1 && f.i[object4.m].n != 0 ? (short)(object4.s - (s2 << 3)) : (short)(object4.s - (s2 >> 1));
                                    if (object4.s <= 0) {
                                        object4.k = true;
                                        object4.N = true;
                                        if (object4.m != -1) {
                                            object6 = i[object4.m];
                                            i[object4.m].m = (byte)-1;
                                            ((p)object6).N = true;
                                            ((p)object6).k = true;
                                            ((p)object6).s = 0;
                                            ((p)object6).L = (byte)7;
                                            ((p)object6).j = 0;
                                        }
                                        f.a(object4.w, object4.x, object4.y, (byte)0, object4.B);
                                        object4.m = (byte)-1;
                                        object4.f = f.h[4].b;
                                        object4.e = f.h[4].a;
                                        object4.v = f.h[4].c;
                                        object4.M = (byte)4;
                                        object4.L = 1;
                                        object4.j = (byte)-1;
                                        object4.h = 0;
                                    } else {
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                        if (s3 != -1) {
                            e e7 = e4;
                            short s6 = s3;
                            object4 = objectArray;
                            h h3 = e[s6];
                            e7.j <<= 16;
                            e7.k <<= 16;
                            e7.l <<= 16;
                            if (h3.s == 0 && !u.a) {
                                f.a(e7.j, e7.k, e7.l, (byte)0, h3.q);
                                h3.t = false;
                                f.a(e7, h3.q);
                                f.a((byte)s6);
                                break;
                            }
                            if (h3.s != 9) {
                                int n27 = 0;
                                while (n27 < 4) {
                                    f.b(e7.j, e7.k, e7.l, h3.q);
                                    ++n27;
                                }
                                f.a(e7.j, e7.k, e7.l, (byte)((object4[10] & 0xFF) != 4 ? 1 : 0), h3.q);
                                if (object4[9] == true) {
                                    f.a(e7.j, e7.k, e7.l, (byte)0, h3.q);
                                    f.a(e7, h3.q);
                                }
                                ad = (short)(ad - 1);
                                object4[6] = (e)false;
                                break;
                            }
                            f.a((byte)s6);
                            h3.t = false;
                            f.a(e7.j, e7.k, e7.l, (int)h3.q, (byte)3);
                            f.a(e7.j + 0x320000, e7.k + 0x140000, e7.l, (int)h3.q, (byte)3);
                            f.a(e7.j - 0x320000, e7.k + 0x280000, e7.l, (int)h3.q, (byte)3);
                            f.a(e7.j - 0x1E0000, e7.k + 0x500000, e7.l, (int)h3.q, (byte)3);
                            f.a(e7.j - 0x320000, e7.k - 0x320000, e7.l, (int)h3.q, (byte)3);
                            f.a(e7.j - 0x280000, e7.k - 0x280000, e7.l, (int)h3.q, (byte)3);
                            ad = (short)(ad - 1);
                            object4[6] = (e)false;
                            break;
                        }
                        e e8 = e4;
                        object3 = e3;
                        object4 = objectArray;
                        ((e)object3).j <<= 16;
                        ((e)object3).k <<= 16;
                        ((e)object3).l <<= 16;
                        e8.j <<= 16;
                        e8.k <<= 16;
                        e8.l <<= 16;
                        if ((bf = (short)g.a(bj, (e)object3, e8, (int)bf)) != -1) {
                            bj = f.f[f.bf].c == bj ? f.f[f.bf].d : f.f[f.bf].c;
                            ((e)object3).j >>= 16;
                            ((e)object3).k >>= 16;
                            ((e)object3).l >>= 16;
                            e8.j >>= 16;
                            e8.k >>= 16;
                            e8.l >>= 16;
                            bl = true;
                            continue;
                        }
                        object4[7] = (e)bj;
                        if (g.a(bj, (e)object3, e8) != -1) {
                            s2 = 0;
                            while (s2 < 4) {
                                f.b(e8.j, e8.k, e8.l, bj);
                                ++s2;
                            }
                            f.a(e8.j, e8.k, e8.l, (byte)((object4[10] & 0xFF) != 4 ? 1 : 0), bj);
                            if (object4[9] == true) {
                                f.a(e8.j, e8.k, e8.l, (byte)0, bj);
                                f.a(e8, bj);
                            }
                            ad = (short)(ad - 1);
                            object4[6] = (e)false;
                        }
                        bl = false;
                    } while (bl);
                }
                if (nArray2[9] != 1) {
                    nArray2[0] = nArray2[0] + nArray2[3];
                    nArray2[1] = nArray2[1] + nArray2[4];
                    nArray2[2] = nArray2[2] + nArray2[5];
                } else {
                    objectArray = nArray2;
                    p p2 = i[objectArray[8] >> 8 & 0xFF];
                    i[objectArray[8] >> 8 & 0xFF].C = (short)(objectArray[11] >> 16);
                    p2.D = (short)objectArray[11];
                    int n28 = p2.w;
                    int n29 = p2.x;
                    int n30 = p2.y;
                    p2.w = objectArray[0];
                    p2.x = objectArray[1];
                    p2.y = objectArray[2];
                    q.a(p2, p2.H, p2.I, 10);
                    q.b(p2, p2.H, p2.I, p2.J, 10);
                    objectArray[11] = p2.C << 16 | p2.D;
                    int n31 = objectArray[8] & 0xFF;
                    objectArray[3] = (int)((long)(-g.d[p2.D]) * (long)(-g.d[p2.C]) >> 16) << n31;
                    objectArray[4] = (int)((long)(-g.a[p2.D]) * (long)(-g.d[p2.C]) >> 16) << n31;
                    objectArray[5] = -g.a[p2.C] << n31;
                    objectArray[0] = objectArray[0] + objectArray[3];
                    objectArray[1] = objectArray[1] + objectArray[4];
                    objectArray[2] = objectArray[2] + objectArray[5];
                    p2.w = n28;
                    p2.x = n29;
                    p2.y = n30;
                }
            }
            --n2;
        }
    }

    public static final void b() {
        int[][] nArray = bE;
        int n2 = 0;
        int n3 = 0;
        while (n2 < bF) {
            if (nArray[n3][4] <= 0) {
                ++n3;
                continue;
            }
            int[] nArray2 = nArray[n3];
            nArray2[4] = nArray2[4] - 1;
            if (nArray[n3][4] <= 0) {
                bF = (short)(bF - 1);
                continue;
            }
            ++n2;
            ++n3;
        }
    }

    private static void a(byte by) {
        int n2 = 2;
        while (n2 >= 0) {
            f.C[n2 + 1] = C[n2];
            --n2;
        }
        f.C[0] = by;
    }

    static final void c() {
        p[] pArray;
        Object object;
        p[] pArray2 = i[0];
        if (z != -1) {
            h h2 = e[z];
            f.ab[0] = h2.l;
            f.ab[1] = h2.m;
            f.ab[2] = h2.n;
            g.a();
            if (bm > 0) {
                if (bH) {
                    --bm;
                } else if ((bm -= 8) < 0) {
                    bm = 0;
                }
            }
            if (bm < 0) {
                if (bH) {
                    ++bm;
                } else if ((bm += 8) > 0) {
                    bm = 0;
                }
            }
            if (bl > 0) {
                if (bI) {
                    --bl;
                } else if ((bl -= 8) < 0) {
                    bl = 0;
                }
            }
            if (bl < 0) {
                if (bI) {
                    ++bl;
                } else if ((bl += 8) > 0) {
                    bl = 0;
                }
            }
            if (!u.a) {
                h2.p += bm;
                Z += bl;
            }
            if (h2.p < 0) {
                h2.p += 360;
            }
            if (h2.p > 359) {
                h2.p -= 360;
            }
            if (Z > 329) {
                Z = 329;
            }
            if (Z < 210) {
                Z = 210;
            }
            bH = false;
            bI = false;
            aa = h2.p;
            return;
        }
        if (pArray2.m != -1) {
            object = pArray2 = i[pArray2.m];
            pArray = i[0];
            i[0].w = object.w;
            pArray.x = object.x;
            pArray.y = object.y;
            pArray.B = object.B;
        }
        if (!u.a) {
            int n2;
            if (!pArray2.k) {
                X = pArray2.B;
                pArray2.P = true;
                pArray2.O = (byte)aj;
                pArray2.E[0] = -g.d[aa];
                pArray2.E[1] = -g.a[aa];
                pArray2.D = (short)aa;
                pArray2.C = (short)Z;
                f.ab[0] = pArray2.w;
                f.ab[1] = pArray2.x;
                f.ab[2] = pArray2.y + 0x460000;
            } else {
                pArray = pArray2;
                pArray2.P = true;
                pArray.O = (byte)aj;
                pArray.D = (short)aa;
                pArray.C = (short)Z;
                if (Math.abs(aE) >= 500 || Math.abs(aE) <= 200) {
                    aw = -aw;
                }
                aE = (short)(aE + aw * 10);
                if (pArray.h == 20) {
                    f.ab[0] = pArray.w - pArray.E[0] * 160 + g.d[aa] * aE;
                    f.ab[1] = pArray.x - pArray.E[1] * 160 + g.a[aa] * aE;
                    f.ab[2] = pArray.y + 0x460000;
                } else {
                    f.ab[0] = pArray.w + pArray.E[0] * 200 + g.d[aa] * aE;
                    f.ab[1] = pArray.x + pArray.E[1] * 200 + g.a[aa] * aE;
                    f.ab[2] = pArray.y + 0x460000;
                }
                int n3 = pArray.w;
                int n4 = pArray.x;
                n2 = pArray.y - g.e[0];
                pArray.w = ab[0];
                pArray.x = ab[1];
                pArray.y = ab[2];
                q.b((p)pArray, n3, n4, n2, 20);
                pArray.w = n3;
                pArray.x = n4;
                pArray.y = n2 + g.e[0];
                Z = pArray.C;
                g.a(ab, X);
                g.a();
                aa += 4;
            }
            if (bJ) {
                if (16 <= (bK = (byte)(bK + bL)) || bK <= 0) {
                    bL = -bL;
                    bK = (byte)(bK + (bL << 1));
                }
                bJ = false;
            } else {
                if (bL < 0) {
                    bL = -bL;
                }
                if (bK > 0) {
                    bK = (byte)(bK - bL);
                }
                if (bK < 0) {
                    bK = 0;
                }
            }
            ab[2] = ab[2] + (bK << 16);
            if (r.h) {
                pArray = i;
                p p2 = i[0];
                int n5 = 0;
                int n6 = 0;
                boolean bl = false;
                int n7 = 1;
                while (n7 < ah) {
                    if (!pArray[n7].k && aA[n7] > 0 && pArray[n7].K > 2) {
                        object = pArray[n7];
                        n2 = Math.abs(object.w - p2.w) + Math.abs(object.x - p2.x) + Math.abs(object.y - p2.y);
                        if (!bl) {
                            n5 = n2;
                            n6 = aA[n7];
                            bl = true;
                        } else if (n2 < n5) {
                            n5 = n2;
                            n6 = aA[n7];
                        }
                    }
                    f.aA[n7] = 0;
                    ++n7;
                }
                if (n6 == 1) {
                    ++Z;
                }
                if (n6 == 2) {
                    --Z;
                }
                if (!bl) {
                    if (Z < bn && (Z += 2) > bn) {
                        Z = bn;
                    }
                    if (Z > bn && (Z -= 2) < bn) {
                        Z = bn;
                    }
                }
            }
            if (!r.h) {
                if (Z < bn && (Z += 2) > bn) {
                    Z = bn;
                }
                if (Z > bn && (Z -= 2) < bn) {
                    Z = bn;
                }
            }
        }
        if (bm > 0) {
            if (bH) {
                --bm;
            } else if ((bm -= 8) < 0) {
                bm = 0;
            }
        }
        if (bm < 0) {
            if (bH) {
                ++bm;
            } else if ((bm += 8) > 0) {
                bm = 0;
            }
        }
        if (bl > 0) {
            if (bI) {
                --bl;
            } else if ((bl -= 8) < 0) {
                bl = 0;
            }
        }
        if (bl < 0) {
            if (bI) {
                ++bl;
            } else if ((bl += 8) > 0) {
                bl = 0;
            }
        }
        if (!u.a) {
            aa += bm;
            Z += bl;
        }
        if (aa < 0) {
            aa += 360;
        }
        if (aa > 359) {
            aa -= 360;
        }
        if (Z > 359) {
            Z = 359;
        }
        if (Z < 180) {
            Z = 180;
        }
        bH = false;
        bI = false;
    }

    public static final void d() {
        if (bi != 0 || aC != 0) {
            return;
        }
        aC = (byte)8;
        int n2 = 0;
        do {
            if ((bz = (byte)(bz + 1)) <= 4) continue;
            bz = 0;
        } while ((by[bz] != 1 || bz == 0) && ++n2 < 10);
        aD = bz;
    }

    static void e() {
        int[][] nArray = ac;
        int[][] nArray2 = bE;
        int n2 = 0;
        while (n2 < 50) {
            nArray[n2][6] = 0;
            ++n2;
        }
        int n3 = 0;
        while (n3 < 15) {
            nArray2[n3][4] = 0;
            ++n3;
        }
        ad = 0;
        bF = 0;
    }

    static void f() {
        p[] pArray = i;
        switch (v.o) {
            case 0: {
                g.b();
                int n2 = 1;
                while (n2 < pArray.length) {
                    p p2 = pArray[n2];
                    if (p2.M == 1 && p2.K < 3 && q.a(i[0], p2)) {
                        p2.l = (byte)-1;
                        p2.a = 1;
                        p2.p = f.x[9].j;
                        p2.q = f.x[9].k;
                        p2.d = (byte)50;
                    }
                    ++n2;
                }
                return;
            }
            case 1: {
                int n3 = 1;
                while (n3 < pArray.length) {
                    p p3 = pArray[n3];
                    if (p3.M == 1 && p3.K < 3 && q.a(i[0], p3)) {
                        p3.l = (byte)-1;
                        p3.a = 1;
                        p3.d = (byte)50;
                        p3.p = f.i[0].w;
                        p3.q = f.i[0].x;
                    }
                    ++n3;
                }
                return;
            }
            case 2: {
                int n4 = 1;
                while (n4 < pArray.length) {
                    p p4 = pArray[n4];
                    if (p4.M == 1 && p4.K < 3 && q.a(i[0], p4)) {
                        p4.l = (byte)-1;
                        p4.d = 0;
                    }
                    ++n4;
                }
                break;
            }
        }
    }

    static final void a(byte[] byArray) {
        e e2 = x[0];
        int n2 = 0;
        while (n2 < 4) {
            byte by = byArray[n2];
            if (by >= 0) {
                h h2 = e[by];
                if (h2.t) {
                    if (h2.s == 9) {
                        h2.t = false;
                        e2.j = h2.l;
                        e2.k = h2.m;
                        e2.l = h2.n + (h2.g >> 1);
                        f.a(e2.j, e2.k, e2.l, (int)h2.q, (byte)3);
                        f.a(e2.j + 0x320000, e2.k + 0x140000, e2.l, (int)h2.q, (byte)3);
                        f.a(e2.j - 0x320000, e2.k + 0x280000, e2.l, (int)h2.q, (byte)3);
                        f.a(e2.j - 0x1E0000, e2.k + 0x500000, e2.l, (int)h2.q, (byte)3);
                        f.a(e2.j - 0x320000, e2.k - 0x320000, e2.l, (int)h2.q, (byte)3);
                        f.a(e2.j - 0x280000, e2.k - 0x280000, e2.l, (int)h2.q, (byte)3);
                    }
                    if (h2.s == 0) {
                        f.a(h2.l, h2.m, h2.n, (byte)0, h2.q);
                        h2.t = false;
                        e2.j = h2.l;
                        e2.k = h2.m;
                        e2.l = h2.n + (h2.g >> 1);
                        f.a(e2, h2.q);
                    }
                    byArray[n2] = -1;
                }
            }
            ++n2;
        }
    }

    private static void a(int n2, int n3, int n4, int n5) {
        g.a(ai, Math.abs(aV.nextInt() % 91) + 180, Math.abs(aV.nextInt() % 360));
        int[] nArray = aG;
        int[] nArray2 = aI;
        aI[0] = n2;
        nArray2[1] = n3;
        nArray2[2] = n4;
        nArray[0] = 2;
        nArray[1] = n5;
        nArray[2] = Math.abs(aV.nextInt() & 1) + 4;
        nArray[3] = 5;
        nArray[4] = 3;
        n5 = Math.abs(aV.nextInt() & 0xFF) + 70;
        if (n5 > 240) {
            n5 = 240;
        }
        nArray[5] = n5 << 16;
        g.a(nArray2, ai, nArray);
    }

    private static void b(int n2, int n3, int n4, int n5) {
        g.a(ai, Math.abs(aV.nextInt() % 91) + 180, Math.abs(aV.nextInt() % 360));
        int[] nArray = aG;
        int[] nArray2 = aI;
        aI[0] = n2;
        nArray2[1] = n3;
        nArray2[2] = n4;
        nArray[0] = 2;
        nArray[1] = n5;
        nArray[2] = Math.abs(aV.nextInt() & 1) + 4;
        nArray[3] = 10;
        nArray[4] = 2;
        n5 = Math.abs(aV.nextInt() & 0xFF) + 100;
        if (n5 > 255) {
            n5 = 255;
        }
        nArray[5] = 0xFF0000 | n5 << 8;
        g.a(nArray2, ai, nArray);
    }

    private static void a(int n2, int n3, int n4, int n5, byte by) {
        int n6 = 0;
        if (by == 0) {
            by = (byte)(9 + (aW & 3));
            aW = (byte)(aW + 1);
            g.a(ai, 270, Math.abs(aV.nextInt() % 360));
        } else {
            if (by > 10) {
                n6 = by - 10;
                by = 1;
            }
            if (by == 1) {
                by = (byte)(44 + (aX & 7));
                aX = (byte)(aX + 1);
                g.a(ai, Math.abs(aV.nextInt() % 91) + 180, Math.abs(aV.nextInt() % 360));
            } else if (by == 3) {
                aW = (byte)(aW + 1);
                by = (byte)(59 + (aW & 1));
                g.a(ai, Math.abs(aV.nextInt() % 91) + 180, Math.abs(aV.nextInt() % 360));
            } else {
                by = (byte)58;
            }
        }
        int[] nArray = aG;
        int[] nArray2 = aI;
        aI[0] = n2;
        nArray2[1] = n3;
        nArray2[2] = n4;
        nArray[0] = -2000 - by;
        nArray[1] = n5;
        nArray[2] = by < 20 || by > 57 ? 50 : 100;
        nArray[3] = by < 20 ? 250 : 400;
        nArray[4] = Math.abs(aV.nextInt() % 359);
        if (by == 58) {
            nArray[2] = 0;
        }
        nArray[5] = Math.abs(aV.nextInt() % 359);
        if (by > 43 && by < 52) {
            nArray[6] = n6;
        }
        g.b(nArray2, ai, nArray);
    }

    private static void J() {
        int n2 = 0;
        while (n2 < ah) {
            switch (f.i[n2].M) {
                case 1: {
                    f.i[n2].e[42] = null;
                    f.i[n2].v[42] = null;
                    f.i[n2].e[35] = null;
                    f.i[n2].v[35] = null;
                    f.i[n2].e[7] = null;
                    f.i[n2].v[7] = null;
                    f.i[n2].e[15] = null;
                    f.i[n2].v[15] = null;
                    break;
                }
                case 2: {
                    f.i[n2].e[9] = null;
                    f.i[n2].v[9] = null;
                    f.i[n2].e[19] = null;
                    f.i[n2].v[19] = null;
                    f.i[n2].e[29] = null;
                    f.i[n2].v[29] = null;
                    break;
                }
                case 3: {
                    f.i[n2].e[9] = null;
                    f.i[n2].v[9] = null;
                }
            }
            ++n2;
        }
        if (aO[1]) {
            f.h[1].a[42] = null;
            f.h[1].c[42] = null;
            f.h[1].a[35] = null;
            f.h[1].c[35] = null;
            f.h[1].a[7] = null;
            f.h[1].c[7] = null;
            f.h[1].a[15] = null;
            f.h[1].c[15] = null;
        }
        if (aO[2]) {
            f.h[2].a[9] = null;
            f.h[2].c[9] = null;
            f.h[2].a[19] = null;
            f.h[2].c[19] = null;
            f.h[2].a[29] = null;
            f.h[2].c[29] = null;
        }
        if (aO[3]) {
            f.h[3].a[9] = null;
            f.h[3].c[9] = null;
        }
    }

    public static final void g() {
        s = null;
        v.i.b(10);
        f.K();
        v.i.b(20);
        B = null;
        y = null;
        aI = null;
        aG = null;
        u = null;
        aH = null;
        x = null;
        o = null;
        t = null;
        K = null;
        ab = null;
        ai = null;
        ac = null;
        bE = null;
        aA = null;
        bc = null;
        v.i.b(30);
        bg = null;
        bG = null;
        Q = null;
        bb = null;
        c = null;
        g = null;
        aK = null;
        v.i.b(40);
        d = null;
        e = null;
        v.i.b(50);
        h = null;
        i = null;
        v.i.b(60);
        u.a();
        v.i.b(70);
        af = null;
        R = null;
        S = null;
        ag = null;
        q = null;
        v.i.b(80);
        ba = null;
        L = null;
        v.i.b(90);
        u.a();
        v.i.b(100);
        v.i.b(100);
        System.gc();
        System.gc();
    }

    private static void K() {
        aN = null;
        aL = null;
        aO = null;
    }

    static final void h() {
        switch (r.y) {
            case 2: {
                f.Q[f.n] = 0;
                break;
            }
            case 3: {
                if (I[2] == 0) {
                    f.I[2] = 1;
                    break;
                }
                f.Q[f.n] = 0;
                break;
            }
            case 4: {
                if (n == -1) {
                    f.I[2] = 1;
                    break;
                }
                f.Q[f.n] = 0;
                break;
            }
            case 5: {
                if (n != 18) break;
                f.Q[f.n] = 0;
                f.Q[21] = 0;
                break;
            }
            case 6: {
                if (n != -1) break;
                f.I[2] = 1;
                break;
            }
            case 8: {
                if (n != -1) break;
                f.I[2] = 1;
                break;
            }
            case 9: {
                if (n == 100) {
                    b = 0;
                    break;
                }
                if (n < 0) {
                    f.I[2] = (byte)Math.abs(n);
                    break;
                }
                f.Q[f.n] = 0;
                break;
            }
            case 10: {
                if (n < 0) {
                    n = (byte)Math.abs(n);
                    n = (byte)(n - 1);
                    f.I[f.n * 3 + 2] = 1;
                    break;
                }
                f.Q[f.n] = 0;
                break;
            }
            case 11: {
                if (n > 50) {
                    if (n == 64) {
                        b = (byte)(b | 1);
                    }
                    if (n == 65) {
                        b = (byte)(b | 2);
                    }
                    if (b != 3) break;
                    f.Q[65] = 0;
                    break;
                }
                if (n < 0) {
                    n = (byte)Math.abs(n);
                    if (I[(n = (byte)(n - 1)) * 3 + 1] != 0) {
                        f.I[f.n * 3 + 1] = 0;
                    }
                    f.I[f.n * 3 + 2] = 1;
                    break;
                }
                n = (byte)(n - 1);
                f.I[f.n * 3 + 2] = -1;
            }
        }
        G = n;
    }

    public static final void a(int[] nArray, int n2) {
        int[] nArray2 = new int[4];
        int n3 = f.g[n2].n;
        int[] nArray3 = u;
        while (--n3 >= 0) {
            int n4;
            int n5;
            Object[] objectArray = f.g[n2].m;
            int n6 = n2;
            int[] nArray4 = nArray3;
            int n7 = objectArray[n3];
            objectArray = nArray;
            j j2 = f[n7];
            if (f.f[n7].e) {
                n5 = -1;
            } else {
                e[] eArray = aH;
                e[] eArray2 = x;
                Object[] objectArray2 = ab;
                eArray[0] = j2.b[3];
                eArray[1] = j2.b[1];
                eArray[2] = j2.b[0];
                eArray[3] = j2.b[2];
                int n8 = j2.a;
                switch (n8) {
                    case 1: {
                        if (Math.max(eArray[0].k, Math.max(eArray[1].k, eArray[2].k)) > objectArray2[1] && Math.max(eArray[0].l, Math.max(eArray[1].l, eArray[2].l)) > objectArray2[2]) {
                            n8 = Math.abs(objectArray2[n8 - 1] - eArray[0].j);
                            break;
                        }
                        n8 = 9830401;
                        break;
                    }
                    case 2: {
                        if (Math.max(eArray[0].j, Math.max(eArray[1].j, eArray[2].j)) > objectArray2[0] && Math.max(eArray[0].l, Math.max(eArray[1].l, eArray[2].l)) > objectArray2[2]) {
                            n8 = Math.abs(objectArray2[n8 - 1] - eArray[0].k);
                            break;
                        }
                        n8 = 9830401;
                        break;
                    }
                    case 3: {
                        n8 = Math.max(eArray[0].k, Math.max(eArray[1].k, eArray[2].k)) > objectArray2[1] && Math.max(eArray[0].j, Math.max(eArray[1].j, eArray[2].j)) > objectArray2[0] ? Math.abs(objectArray2[n8 - 1] - eArray[0].l) : 9830401;
                    }
                }
                if (n8 <= 0x960000) {
                    j2.e = true;
                    nArray4[f.aF] = objectArray[0];
                    nArray4[f.aF + 1] = objectArray[1];
                    nArray4[f.aF + 2] = objectArray[2];
                    nArray4[f.aF + 3] = objectArray[3];
                    if (j2.c == n6) {
                        nArray4[f.aF + 4] = j2.d;
                        aF += 5;
                        n5 = j2.d;
                    } else {
                        nArray4[f.aF + 4] = j2.c;
                        aF += 5;
                        n5 = j2.c;
                    }
                } else {
                    long l2;
                    long l3;
                    Object object;
                    int n9;
                    int n10;
                    e e2;
                    e e3;
                    n8 = 3;
                    while (n8 >= 0) {
                        g.b(eArray[n8]);
                        --n8;
                    }
                    int n11 = 4;
                    short s2 = objectArray[2];
                    e[] eArray3 = eArray;
                    objectArray2 = eArray2;
                    int[] nArray5 = t;
                    int n12 = 0;
                    int[] nArray6 = U;
                    int n13 = O;
                    int n14 = 0;
                    while (n14 < 4) {
                        e3 = eArray3[n14];
                        e2 = eArray3[nArray6[n14 + 36]];
                        n10 = (int)((long)e3.a * (long)n13 + (long)e3.c * (long)s2 >> 24);
                        n9 = (int)((long)e2.a * (long)n13 + (long)e2.c * (long)s2 >> 24);
                        object = objectArray2[n12];
                        if (n10 >= 0) {
                            object.a = e3.a;
                            object.b = e3.b;
                            object.c = e3.c;
                            object.f = e3.f;
                            object.h = e3.h;
                            object = objectArray2[++n12];
                        }
                        if (n9 - n10 > 0) {
                            l3 = n9 * nArray5[n9 - n10];
                            l2 = -n10 * nArray5[n9 - n10];
                        } else {
                            l3 = -n9 * nArray5[n10 - n9];
                            l2 = n10 * nArray5[n10 - n9];
                        }
                        if (n10 > 0 && n9 < 0 || n9 > 0 && n10 < 0) {
                            object.a = (int)((long)e3.a * l3 + (long)e2.a * l2 >> 18);
                            object.b = (int)((long)e3.b * l3 + (long)e2.b * l2 >> 18);
                            object.c = (int)((long)e3.c * l3 + (long)e2.c * l2 >> 18);
                            object.f = (short)((long)e3.f * l3 + (long)e2.f * l2 >> 18);
                            object.h = (short)((long)e3.h * l3 + (long)e2.h * l2 >> 18);
                            ++n12;
                        }
                        ++n14;
                    }
                    int n15 = n12;
                    if (n15 == 0) {
                        n5 = -1;
                    } else {
                        n11 = n15;
                        s2 = objectArray[3];
                        eArray3 = eArray2;
                        e[] eArray4 = eArray;
                        nArray5 = t;
                        n12 = 0;
                        int n16 = n11 * 9;
                        nArray6 = U;
                        n13 = O;
                        n14 = 0;
                        while (n14 < n11) {
                            e3 = eArray3[n14];
                            e2 = eArray3[nArray6[n16 + n14]];
                            n10 = (int)((long)e3.a * (long)(-n13) + (long)e3.c * (long)s2 >> 24);
                            n9 = (int)((long)e2.a * (long)(-n13) + (long)e2.c * (long)s2 >> 24);
                            object = eArray4[n12];
                            if (n10 >= 0) {
                                object.a = e3.a;
                                object.b = e3.b;
                                object.c = e3.c;
                                object.f = e3.f;
                                object.h = e3.h;
                                object = eArray4[++n12];
                            }
                            if (n9 - n10 > 0) {
                                l3 = n9 * nArray5[n9 - n10];
                                l2 = -n10 * nArray5[n9 - n10];
                            } else {
                                l3 = -n9 * nArray5[n10 - n9];
                                l2 = n10 * nArray5[n10 - n9];
                            }
                            if (n10 > 0 && n9 < 0 || n9 > 0 && n10 < 0) {
                                object.a = (int)((long)e3.a * l3 + (long)e2.a * l2 >> 18);
                                object.b = (int)((long)e3.b * l3 + (long)e2.b * l2 >> 18);
                                object.c = (int)((long)e3.c * l3 + (long)e2.c * l2 >> 18);
                                object.f = (short)((long)e3.f * l3 + (long)e2.f * l2 >> 18);
                                object.h = (short)((long)e3.h * l3 + (long)e2.h * l2 >> 18);
                                ++n12;
                            }
                            ++n14;
                        }
                        int n17 = n12;
                        if (n17 == 0) {
                            n5 = -1;
                        } else {
                            n11 = n17;
                            s2 = objectArray[1];
                            eArray3 = eArray;
                            e[] eArray5 = eArray2;
                            nArray5 = t;
                            n12 = 0;
                            n16 = n11 * 9;
                            nArray6 = U;
                            n13 = O;
                            n14 = 0;
                            while (n14 < n11) {
                                e3 = eArray3[n14];
                                e2 = eArray3[nArray6[n16 + n14]];
                                n10 = (int)((long)e3.b * (long)n13 + (long)e3.c * (long)s2 >> 24);
                                n9 = (int)((long)e2.b * (long)n13 + (long)e2.c * (long)s2 >> 24);
                                object = eArray5[n12];
                                if (n10 >= 0) {
                                    object.a = e3.a;
                                    object.b = e3.b;
                                    object.c = e3.c;
                                    object.f = e3.f;
                                    object.h = e3.h;
                                    object = eArray5[++n12];
                                }
                                if (n9 - n10 > 0) {
                                    l3 = n9 * nArray5[n9 - n10];
                                    l2 = -n10 * nArray5[n9 - n10];
                                } else {
                                    l3 = -n9 * nArray5[n10 - n9];
                                    l2 = n10 * nArray5[n10 - n9];
                                }
                                if (n10 > 0 && n9 < 0 || n9 > 0 && n10 < 0) {
                                    object.a = (int)((long)e3.a * l3 + (long)e2.a * l2 >> 18);
                                    object.b = (int)((long)e3.b * l3 + (long)e2.b * l2 >> 18);
                                    object.c = (int)((long)e3.c * l3 + (long)e2.c * l2 >> 18);
                                    object.f = (short)((long)e3.f * l3 + (long)e2.f * l2 >> 18);
                                    object.h = (short)((long)e3.h * l3 + (long)e2.h * l2 >> 18);
                                    ++n12;
                                }
                                ++n14;
                            }
                            int n18 = n12;
                            if (n18 == 0) {
                                n5 = -1;
                            } else {
                                n11 = n18;
                                s2 = objectArray[0];
                                eArray3 = eArray2;
                                e[] eArray6 = eArray;
                                nArray5 = t;
                                n12 = 0;
                                n16 = n11 * 9;
                                nArray6 = U;
                                n13 = O;
                                n14 = 0;
                                while (n14 < n11) {
                                    e3 = eArray3[n14];
                                    e2 = eArray3[nArray6[n16 + n14]];
                                    n10 = (int)((long)e3.b * (long)(-n13) + (long)e3.c * (long)s2 >> 24);
                                    n9 = (int)((long)e2.b * (long)(-n13) + (long)e2.c * (long)s2 >> 24);
                                    object = eArray6[n12];
                                    if (n10 >= 0) {
                                        object.a = e3.a;
                                        object.b = e3.b;
                                        object.c = e3.c;
                                        object.f = e3.f;
                                        object.h = e3.h;
                                        object = eArray6[++n12];
                                    }
                                    if (n9 - n10 > 0) {
                                        l3 = n9 * nArray5[n9 - n10];
                                        l2 = -n10 * nArray5[n9 - n10];
                                    } else {
                                        l3 = -n9 * nArray5[n10 - n9];
                                        l2 = n10 * nArray5[n10 - n9];
                                    }
                                    if (n10 > 0 && n9 < 0 || n9 > 0 && n10 < 0) {
                                        object.a = (int)((long)e3.a * l3 + (long)e2.a * l2 >> 18);
                                        object.b = (int)((long)e3.b * l3 + (long)e2.b * l2 >> 18);
                                        object.c = (int)((long)e3.c * l3 + (long)e2.c * l2 >> 18);
                                        object.f = (short)((long)e3.f * l3 + (long)e2.f * l2 >> 18);
                                        object.h = (short)((long)e3.h * l3 + (long)e2.h * l2 >> 18);
                                        ++n12;
                                    }
                                    ++n14;
                                }
                                int n19 = n12;
                                if (n19 == 0) {
                                    n5 = -1;
                                } else {
                                    int n20 = n19 - 1;
                                    while (n20 >= 0) {
                                        g.a(eArray[n20]);
                                        --n20;
                                    }
                                    s2 = eArray[0].e;
                                    n11 = eArray[0].e;
                                    short s3 = eArray[0].d;
                                    short s4 = eArray[0].d;
                                    n20 = n19 - 1;
                                    while (n20 > 0) {
                                        if (s3 < eArray[n20].d) {
                                            s3 = eArray[n20].d;
                                        }
                                        if (s4 > eArray[n20].d) {
                                            s4 = eArray[n20].d;
                                        }
                                        if (s2 < eArray[n20].e) {
                                            s2 = eArray[n20].e;
                                        }
                                        if (n11 > eArray[n20].e) {
                                            n11 = eArray[n20].e;
                                        }
                                        --n20;
                                    }
                                    nArray4[f.aF] = 126 - n11;
                                    nArray4[f.aF + 1] = s2 - 126 + 1;
                                    nArray4[f.aF + 2] = 120 - s4 + 1;
                                    nArray4[f.aF + 3] = s3 - 120 + 1;
                                    if (j2.c == n6) {
                                        nArray4[f.aF + 4] = j2.d;
                                        aF += 5;
                                        j2.e = true;
                                        n5 = j2.d;
                                    } else {
                                        nArray4[f.aF + 4] = j2.c;
                                        aF += 5;
                                        j2.e = true;
                                        n5 = n4 = (int)j2.c;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (n5 < 0) continue;
            if (Q[n4] == 1 || Q[n4] < 0) {
                f.f[f.g[n4].m[0]].e = true;
                f.f[f.g[n4].m[1]].e = true;
            }
            n7 = aF - 5;
            nArray2[0] = nArray3[n7];
            nArray2[1] = nArray3[n7 + 1];
            nArray2[2] = nArray3[n7 + 2];
            nArray2[3] = nArray3[n7 + 3];
            if (nArray3[n7 + 4] == 999) {
                nArray3[n7 + 4] = -1;
                continue;
            }
            f.a(nArray2, n4);
        }
    }

    public static final void a(int[] nArray) {
        int n2;
        int n3;
        Object object = new int[][]{{0, 0, 1}, {0, -O, 0}, {0, O, 0}, {O, 0, 0}, {-O, 0, 0}};
        j[] jArray = f;
        int n4 = f.length - 1;
        while (n4 >= 0) {
            jArray[n4].e = false;
            --n4;
        }
        int n5 = aF - 5;
        while (n5 >= 0) {
            object[1][2] = nArray[n5];
            object[2][2] = nArray[n5 + 1];
            object[3][2] = nArray[n5 + 2];
            object[4][2] = nArray[n5 + 3];
            f.a(nArray[n5 + 4], object);
            n5 -= 5;
        }
        f.a(X, be);
        aF = 0;
        if (!u.a && !f.i[0].k) {
            if (f.i[0].m == -1 && z == -1) {
                int n6 = aj;
                int n7 = bA[aj << 1];
                n5 = bA[(aj << 1) + 1];
                n7 += bB;
                n5 += bC;
                if (aj != 0) {
                    if (aj == 1 && bi != 0) {
                        n6 = 5;
                        if (ap[5] == null) {
                            n6 = aj;
                        }
                    }
                    if (aj == 2 && ap[n6 = bv[bt]] == null) {
                        n6 = aj;
                    }
                    if (aj == 3 && bi != 0) {
                        n6 = 7;
                        if (ap[7] == null) {
                            n6 = aj;
                        }
                    }
                    if (aj == 6) {
                        n6 += ax[bt];
                        n7 = ay[bt << 1];
                        n5 = ay[(bt << 1) + 1];
                    }
                    if (aC > 0) {
                        n5 = Math.abs(4 - aC);
                        n5 <<= 6;
                    } else {
                        n5 -= bK << 2;
                    }
                    n4 = bk << 1;
                    n3 = bk * 3;
                    if (n4 >= 360) {
                        n4 -= 360;
                    }
                    if (n3 >= 360 && (n3 -= 360) >= 360) {
                        n3 -= 360;
                    }
                    n5 -= 13 + (g.a[n3] * 12 >> 16);
                    if ((n7 += 13 + (g.d[n4] * 12 >> 16)) < 0) {
                        n7 = 0;
                    }
                    if (n7 > 256) {
                        n7 = 256;
                    }
                    if (n5 < 0) {
                        n5 = 0;
                    }
                    if (n5 > 256) {
                        n5 = 256;
                    }
                    if (n6 == 5) {
                        n2 = n7 - bd[bi << 1];
                        if (n2 < 0) {
                            n2 = 0;
                        }
                        if ((n4 = n5 - bd[(bi << 1) + 1]) < 0) {
                            n4 = 0;
                        }
                        f.a(s, 10, n2, n4);
                    }
                    if (n6 == 7) {
                        n2 = n7 - aB[bi << 1];
                        if (n2 < 0) {
                            n2 = 0;
                        }
                        if ((n4 = n5 - aB[(bi << 1) + 1]) < 0) {
                            n4 = 0;
                        }
                        f.a(s, 11, n2, n4);
                    }
                    f.a(s, n6, n7, n5);
                }
            } else {
                object = s;
                if (aY <= 10) {
                    if (aY == 0) {
                        n5 = 0;
                        while (n5 < 59999) {
                            int n8 = n5++;
                            object[n8] = object[n8] & 0xFF0000;
                        }
                    } else if (Math.abs(aV.nextInt() & 1) != 0) {
                        n4 = 0;
                        while (n4 < 59999) {
                            int n9 = n4++;
                            object[n9] = object[n9] & 0xFF0000;
                        }
                    }
                }
                if (aY > 0) {
                    aY = (byte)(aY - 1);
                }
            }
        }
        if (ak != 255) {
            int n10 = ak;
            if (n10 > 255) {
                n10 = 255;
                ak = (short)255;
            }
            if (n10 < 0) {
                n10 = 0;
                ak = 0;
            }
            int n11 = 60000;
            int[] nArray2 = s;
            n3 = n10;
            n2 = 8;
            if (f.i[0].k) {
                n3 = 1;
                n2 = 0;
            }
            while (--n11 >= 0) {
                n4 = nArray2[n11];
                nArray2[n11] = (n4 >> 16 & 0xFF) * n3 >> n2 << 16 | (n4 >> 8 & 0xFF) * n10 >> 8 << 8 | (n4 & 0xFF) * n10 >> 8;
            }
            if (n2 != 0 && ak < 255) {
                ak = (short)(ak + 1);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void a(int[] var0, int var1_1, int var2_3, int var3_4) {
        var4_5 = f.bM[var1_1][0];
        var5_6 = f.bM[var1_1][1];
        var6_7 = var4_5;
        var3_4 = 252 - (var3_4 * var5_6 >> 8) - 2;
        var2_3 = var2_3 * (240 - var4_5) >> 8;
        f.al = (short)var2_3;
        f.am = (short)var3_4;
        if (var2_3 >= 240 || var2_3 + var4_5 < 0 || var3_4 >= 252 || var3_4 + var5_6 < 0) {
            return;
        }
        var7_8 = f.ao[var1_1];
        var1_2 = f.ap[var1_1];
        var8_10 = f.bc;
        var9_11 = f.i[0].t;
        if (var9_11 < 30) {
            var9_11 = 30;
        }
        var10_12 = var7_8.length;
        var11_13 = 0;
        while (var11_13 < var10_12) {
            var12_14 = var7_8[var11_13];
            var8_10[var11_13] = (var12_14 & -16777216) + ((var12_14 >> 16 & 255) * var9_11 >> 8 << 16) + ((var12_14 >> 8 & 255) * var9_11 >> 8 << 8) + ((var12_14 & 255) * var9_11 >> 8);
            ++var11_13;
        }
        var7_9 = 0;
        var9_11 = 0;
        var12_14 = 240 - var4_5;
        if (var2_3 < 0) {
            var7_9 = -var2_3;
            var12_14 -= var2_3;
            var2_3 = 0;
        }
        if (var3_4 < 0) {
            var9_11 = -var3_4;
            var3_4 = 0;
        }
        if (var2_3 + var4_5 > 240) {
            var4_5 = 240 - var2_3;
            var12_14 = 240 - var4_5;
        }
        if (var3_4 + var5_6 > 252) {
            var5_6 = 252 - var3_4;
        }
        var13_15 = 0;
        var14_16 = 0;
        var15_17 = 0;
        var2_3 = var3_4 * 240 + var2_3;
        var11_13 = var9_11;
        while (var11_13 < var5_6) {
            var10_12 = var7_9;
            while (var10_12 < var4_5) {
                if (var14_16 != 0) ** GOTO lbl-1000
                var15_17 = var1_2[var13_15];
                if (var15_17 < 0) {
                    var14_16 = -var15_17;
                    ++var13_15;
                }
                var15_17 = var8_10[var1_2[var13_15]];
                ++var13_15;
                if (var15_17 == 0 && var14_16 > 0) {
                    if (var10_12 + var14_16 < var6_7) {
                        var2_3 += var14_16 + 1;
                        var10_12 += var14_16;
                        var14_16 = 0;
                    } else {
                        var14_16 = var14_16 - (var6_7 - var10_12) + 1;
                        var2_3 += var6_7 - var10_12;
                        break;
                    }
                }
                ** GOTO lbl69
lbl-1000:
                // 1 sources

                {
                    if (var15_17 == 0 && var14_16 > 0 && var10_12 + var14_16 <= var6_7) {
                        var2_3 += var14_16;
                        var10_12 += var14_16 - 1;
                        var14_16 = 0;
                    } else {
                        --var14_16;
lbl69:
                        // 2 sources

                        if (var15_17 != 0) {
                            var0[var2_3] = var15_17;
                        }
                        ++var2_3;
                    }
                }
                ++var10_12;
            }
            var2_3 += var12_14;
            ++var11_13;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final void a(int var0, int[][] var1_1) {
        if (var1_1[1][2] > 126) {
            var1_1[1][2] = 126;
        }
        if (var1_1[2][2] > 126) {
            var1_1[2][2] = 126;
        }
        if (var1_1[3][2] > 120) {
            var1_1[3][2] = 120;
        }
        var3_3 /* !! */  = var1_1;
        var2_5 = var0 /* !! */ ;
        var4_7 /* !! */  = f.g[var2_5].a;
        var5_8 = f.g[var2_5].b;
        var6_11 = f.g[var2_5].l * 7;
        var7_13 = f.aH;
        var8_16 = f.x;
        var9_23 = var7_13[0];
        var10_26 = var7_13[1];
        var11_27 = var7_13[2];
        var12_28 = var8_16[0];
        var14_29 = f.bG;
        g.a(var4_7 /* !! */ , f.g[var2_5].k);
        var15_32 = f.K;
        var17_35 = f.bN >> 16;
        var18_40 = f.bO >> 16;
        var19_45 = 0;
        while (var19_45 < var6_11) {
            var16_48 = var5_8[var19_45];
            var9_23.a = var15_32[var16_48];
            var9_23.b = var15_32[++var16_48];
            var9_23.c = var15_32[++var16_48];
            var16_48 = var5_8[var19_45 + 1];
            var10_26.a = var15_32[var16_48];
            var10_26.b = var15_32[++var16_48];
            var10_26.c = var15_32[++var16_48];
            var16_48 = var5_8[var19_45 + 2];
            var11_27.a = var15_32[var16_48];
            var11_27.b = var15_32[++var16_48];
            var11_27.c = var15_32[++var16_48];
            var16_48 = var5_8[var19_45 + 3];
            var9_23.f = var14_29[var16_48];
            var9_23.h = var14_29[++var16_48];
            var16_48 = var5_8[var19_45 + 4];
            var10_26.f = var14_29[var16_48];
            var10_26.h = var14_29[++var16_48];
            var16_48 = var5_8[var19_45 + 5];
            var11_27.f = var14_29[var16_48];
            var11_27.h = var14_29[++var16_48];
            var13_46 = j.a(var8_16, var7_13, var3_3 /* !! */ );
            if (var13_46 > 0) {
                f.j = var5_8[var19_45 + 6] >> 8 & 255;
                if (f.v) {
                    var22_54 = f.j;
                    var20_50 = var17_35 - var4_7 /* !! */ [var5_8[var19_45]];
                    var21_52 = var18_40 - var4_7 /* !! */ [var5_8[var19_45] + 1];
                    var23_55 = (int)(65536L * (long)(var20_50 * var20_50 + var21_52 * var21_52) >> 28);
                    if (var23_55 > 255) {
                        var23_55 = 255;
                    }
                    if ((var22_54 += 255 - var23_55) > 255) {
                        var22_54 = 255;
                    }
                    f.j = var22_54;
                }
                if (r.y == 4) {
                    f.j = f.a(var4_7 /* !! */ , var5_8, var19_45, f.j, f.e[0]);
                    f.j = f.a(var4_7 /* !! */ , var5_8, var19_45, f.j, f.e[13]);
                }
            }
            if (var13_46-- > 0) {
                f.A = var5_8[var19_45 + 6] & 255;
                --var13_46;
                while (--var13_46 >= 0) {
                    l.a((e)var12_28, var8_16[var13_46 + 1], var8_16[var13_46 + 2]);
                }
            }
            var19_45 += 7;
        }
        var2_5 = var0 /* !! */ ;
        var3_3 /* !! */  = (int[][])f.aI;
        var4_7 /* !! */  = (short[])f.aG;
        var5_9 = f.ab[0];
        var6_11 = f.ab[1];
        var7_14 = f.ab[2];
        var8_17 = f.aZ;
        var9_24 = 0;
        var12_28 = (e[])f.bE;
        var13_47 /* !! */  = f.ac;
        var14_30 = 0;
        var15_33 = 0;
        var16_48 = 1;
        if (f.i[0].k) {
            var16_48 = 0;
        }
        var0 /* !! */  = f.ah - 1;
        while (var0 /* !! */  >= var16_48) {
            var11_27 = f.i[var0 /* !! */ ];
            if (var11_27.N && var2_5 == var11_27.B) {
                var3_3 /* !! */ [var9_24] = (int[])var0 /* !! */ ;
                var4_7 /* !! */ [var9_24] = Math.abs(var11_27.w - var5_9) + Math.abs(var11_27.x - var6_11) + Math.abs(var11_27.y - var7_14);
                ++var9_24;
            }
            --var0 /* !! */ ;
        }
        var0 /* !! */  = 0;
        while (var0 /* !! */  < f.N) {
            var10_26 = f.e[var0 /* !! */ ];
            if (var10_26.t && var10_26.q == var2_5) {
                var3_3 /* !! */ [var9_24] = (int[])(var0 /* !! */  + var8_17);
                var4_7 /* !! */ [var9_24] = Math.abs(var10_26.l - var5_9) + Math.abs(var10_26.m - var6_11) + Math.abs(var10_26.n - var7_14);
                ++var9_24;
            }
            ++var0 /* !! */ ;
        }
        var8_17 += f.N;
        while (var14_30 < f.bF) {
            if (var12_28[var15_33][4] == false) {
                ++var15_33;
                continue;
            }
            if (var12_28[var15_33][5] == var2_5) {
                var3_3 /* !! */ [var9_24] = (int[])(var15_33 + var8_17);
                var4_7 /* !! */ [var9_24] = Math.abs((int)(var12_28[var15_33][0] - var5_9)) + Math.abs((int)(var12_28[var15_33][1] - var6_11)) + Math.abs((int)(var12_28[var15_33][2] - var7_14));
                ++var9_24;
            }
            ++var14_30;
            ++var15_33;
        }
        var8_17 += 15;
        var14_30 = 0;
        var15_33 = 0;
        while (var14_30 < f.ad) {
            if (var13_47 /* !! */ [var15_33][6] == 0) {
                ++var15_33;
                continue;
            }
            if (var13_47 /* !! */ [var15_33][7] == var2_5) {
                var3_3 /* !! */ [var9_24] = (int[])(var15_33 + var8_17);
                var4_7 /* !! */ [var9_24] = Math.abs(var13_47 /* !! */ [var15_33][0] - var5_9) + Math.abs(var13_47 /* !! */ [var15_33][1] - var6_11) + Math.abs(var13_47 /* !! */ [var15_33][2] - var7_14);
                ++var9_24;
            }
            ++var14_30;
            ++var15_33;
        }
        g.a(var4_7 /* !! */ , (int[])var3_3 /* !! */ , 0, var9_24 - 1);
        var3_4 = var9_24;
        var2_6 = var1_1;
        var4_7 /* !! */  = (short[])f.bE;
        var5_10 = f.ac;
        var6_12 = f.ar;
        var7_15 = f.e;
        var9_25 = f.K;
        var11_27 = f.aH;
        var12_28 = f.x;
        var13_47 /* !! */  = (int[][])var11_27[0];
        var14_31 = var11_27[1];
        var15_34 = var11_27[2];
        var16_49 = var12_28[0];
        var20_51 = f.aI;
        var21_53 = f.B;
        var22_54 = f.aZ;
        var23_55 = f.bD;
        var1_2 = f.bs;
        var24_56 = g.a[f.aa];
        var25_57 = g.d[f.aa];
        var26_58 = g.a[f.Z];
        var27_59 = g.d[f.Z];
        var29_60 = var3_4 - 1;
        while (var29_60 >= 0) {
            block75: {
                block78: {
                    block81: {
                        block83: {
                            block82: {
                                block80: {
                                    block79: {
                                        block72: {
                                            block76: {
                                                block77: {
                                                    block73: {
                                                        block74: {
                                                            if (var20_51[var29_60] < var1_2) break block72;
                                                            var19_45 = var20_51[var29_60] - var1_2;
                                                            if (var5_10[var19_45][9] > -2000) break block73;
                                                            if (var5_10[var19_45][9] <= -2020) break block74;
                                                            l.a(-var5_10[var19_45][9] - 2000, var5_10[var19_45][0], var5_10[var19_45][1], var5_10[var19_45][2], var2_6);
                                                            break block75;
                                                        }
                                                        var8_18 = f.ba;
                                                        f.ba.s = (byte)(-var5_10[var19_45][9] - 2000);
                                                        if (var8_18.s > 58) {
                                                            var8_18.s = (byte)(var8_18.s - 49);
                                                        }
                                                        var8_18.b = f.d[var8_18.s].b;
                                                        var8_18.a = f.d[var8_18.s].a;
                                                        var10_26 = var8_18.b;
                                                        var0 /* !! */  = f.d[var8_18.s].b.length >> 4;
                                                        var8_18.l = var5_10[var19_45][0];
                                                        var8_18.m = var5_10[var19_45][1];
                                                        var8_18.n = var5_10[var19_45][2];
                                                        var8_18.o = var8_18.s == 58 ? 0 : var5_10[var19_45][11];
                                                        var8_18.p = var5_10[var19_45][10];
                                                        g.a(var8_18, 0);
                                                        var8_19 = true;
                                                        var28_61 = false;
                                                        break block76;
                                                    }
                                                    if (var5_10[var19_45][9] <= 1) break block77;
                                                    l.a(var5_10[var19_45], var2_6);
                                                    break block75;
                                                }
                                                var8_20 = f.ba;
                                                f.ba.s = (byte)(56 + var5_10[var19_45][9]);
                                                var8_20.b = f.d[var8_20.s].b;
                                                var8_20.a = f.d[var8_20.s].a;
                                                var10_26 = var8_20.b;
                                                var0 /* !! */  = f.d[var8_20.s].b.length >> 4;
                                                var8_20.l = var5_10[var19_45][0];
                                                var8_20.m = var5_10[var19_45][1];
                                                var8_20.n = var5_10[var19_45][2];
                                                var8_20.o = 359 - (var5_10[var19_45][11] >> 16);
                                                var8_20.p = 359 - (var5_10[var19_45][11] & 65535);
                                                g.b(var8_20);
                                                var28_61 = false;
                                                var8_19 = var5_10[var19_45][9] != 0;
                                            }
                                            var3_4 = 0;
                                            break block78;
                                        }
                                        if (var20_51[var29_60] < var23_55) break block79;
                                        var19_45 = var20_51[var29_60] - var23_55;
                                        l.a(var6_12[var4_7 /* !! */ [var19_45][3]][var4_7 /* !! */ [var19_45][4] - true], (int)var4_7 /* !! */ [var19_45][0], (int)var4_7 /* !! */ [var19_45][1], (int)var4_7 /* !! */ [var19_45][2], var2_6);
                                        break block75;
                                    }
                                    if (var20_51[var29_60] < var22_54) break block80;
                                    var19_45 = var20_51[var29_60] - var22_54;
                                    var8_21 = var7_15[var19_45];
                                    var3_4 = (int)var8_21.r;
                                    var10_26 = var8_21.b;
                                    var0 /* !! */  = var8_21.b.length >> 4;
                                    var18_41 = var8_21;
                                    var17_36 = var2_6;
                                    if (var18_41.s > 39 && var18_41.s < 44) ** GOTO lbl-1000
                                    var32_69 = f.d[var18_41.s];
                                    var28_62 = (int)((long)(f.ab[0] - var18_41.l) * (long)g.a[f.aa] - (long)(f.ab[1] - var18_41.m) * (long)g.d[f.aa] >> 16);
                                    var30_67 = (int)((long)(f.ab[0] - var18_41.l) * (long)g.d[f.aa] + (long)(f.ab[1] - var18_41.m) * (long)g.a[f.aa] >> 16);
                                    var31_68 = (int)((long)(f.ab[2] - var18_41.n) * (long)g.a[f.Z] - (long)var30_67 * (long)g.d[f.Z] >> 16);
                                    var30_67 = (int)((long)(f.ab[2] - var18_41.n) * (long)g.d[f.Z] + (long)var30_67 * (long)g.a[f.Z] >> 16);
                                    if ((long)(var31_68 >>= 16) * (long)var17_36[0][2] <= 0L || (long)(var30_67 >>= 16) * (long)var17_36[1][1] + (long)var31_68 * (long)var17_36[1][2] <= (long)(-var32_69.c) || (long)var30_67 * (long)var17_36[2][1] + (long)var31_68 * (long)var17_36[2][2] <= (long)(-var32_69.c) || (long)(var28_62 >>= 16) * (long)var17_36[3][0] + (long)var31_68 * (long)var17_36[3][2] <= (long)(-var32_69.d) || (long)var28_62 * (long)var17_36[4][0] + (long)var31_68 * (long)var17_36[4][2] <= (long)(-var32_69.d)) {
                                        v0 = true;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v0 = false;
                                    }
                                    if (v0) break block75;
                                    g.a(var8_21, 0);
                                    f.j = var8_21.d;
                                    if (f.v) {
                                        var30_67 = f.bN - var8_21.l >> 16;
                                        var31_68 = f.bO - var8_21.m >> 16;
                                        if ((var30_67 = (int)(65536L * (long)(var30_67 * var30_67 + var31_68 * var31_68) >> 28)) > 255) {
                                            var30_67 = 255;
                                        }
                                        if ((f.j += 255 - var30_67) > 255) {
                                            f.j = 255;
                                        }
                                    }
                                    var8_19 = var8_21.c;
                                    var28_61 = false;
                                    break block78;
                                }
                                var19_45 = var20_51[var29_60];
                                var10_26 = f.i[var19_45].f;
                                var0 /* !! */  = f.i[var19_45].M != 0 ? f.h[f.i[var19_45].M].e : f.h[1].e;
                                g.c(f.i[var19_45]);
                                if (f.i[var19_45].k || f.i[var19_45].M >= 3 || !f.i[var19_45].P || f.i[var19_45].O == 0) break block81;
                                var8_22 = f.ba;
                                var18_42 = f.i[var19_45];
                                var17_37 = var8_22;
                                if (var18_42.M >= 2) break block82;
                                switch (var18_42.O) {
                                    case 1: {
                                        if (var18_42.h < 8) {
                                            var17_37.l = var18_42.w + f.bp[var18_42.h << 1] * -g.d[var18_42.D];
                                            var17_37.m = var18_42.x + f.bp[var18_42.h << 1] * -g.a[var18_42.D];
                                            var17_37.n = var18_42.y + (f.bp[(var18_42.h << 1) + 1] << 16) - g.e[var18_42.M];
                                            break;
                                        }
                                        break block83;
                                    }
                                    case 2: {
                                        var28_63 = var18_42.h - 8;
                                        if (var28_63 >= 0 && var28_63 <= 7) {
                                            var17_37.l = var18_42.w + f.br[var28_63 <<= 1] * -g.d[var18_42.D] + -26 * g.a[var18_42.D];
                                            var17_37.m = var18_42.x + f.br[var28_63] * -g.a[var18_42.D] + -26 * -g.d[var18_42.D];
                                            var17_37.n = var18_42.y + (f.br[var28_63 + 1] << 16) - g.e[var18_42.M];
                                            break;
                                        }
                                        break block83;
                                    }
                                    case 3: {
                                        var30_67 = var18_42.h - 8;
                                        if (var30_67 >= 0 && var30_67 <= 7) {
                                            var17_37.l = var18_42.w + f.bo[var30_67 <<= 1] * -g.d[var18_42.D] + -26 * g.a[var18_42.D];
                                            var17_37.m = var18_42.x + f.bo[var30_67] * -g.a[var18_42.D] + -26 * -g.d[var18_42.D];
                                            var17_37.n = var18_42.y + (f.bo[var30_67 + 1] << 16) - g.e[var18_42.M];
                                            break;
                                        }
                                        break block83;
                                    }
                                    case 4: {
                                        var31_68 = var18_42.h - 8;
                                        if (var31_68 >= 0 && var31_68 <= 7) {
                                            var17_37.l = var18_42.w + f.bq[var31_68 <<= 1] * -g.d[var18_42.D] + -37 * g.a[var18_42.D];
                                            var17_37.m = var18_42.x + f.bq[var31_68] * -g.a[var18_42.D] + -37 * -g.d[var18_42.D];
                                            var17_37.n = var18_42.y + 0xB60000 - g.e[var18_42.M];
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                break block83;
                            }
                            if (var18_42.M == 2) {
                                switch (var18_42.O) {
                                    case 1: {
                                        var28_64 = var18_42.h - 10;
                                        var17_37.l = var18_42.w + f.aS[var28_64 << 1] * -g.d[var18_42.D] + f.aS[(var28_64 << 1) + 1] * g.a[var18_42.D];
                                        var17_37.m = var18_42.x + f.aS[var28_64 << 1] * -g.a[var18_42.D] + f.aS[(var28_64 << 1) + 1] * -g.d[var18_42.D];
                                        var17_37.n = var18_42.y + 0xB10000 - g.e[var18_42.M];
                                        break;
                                    }
                                    case 2: {
                                        var30_67 = var18_42.h - 20;
                                        if (var30_67 < 0 || var30_67 > 20) break;
                                        var17_37.l = var18_42.w + f.aU[var30_67 <<= 1] * -g.d[var18_42.D] + f.aU[var30_67 + 1] * g.a[var18_42.D];
                                        var17_37.m = var18_42.x + f.aU[var30_67] * -g.a[var18_42.D] + f.aU[var30_67 + 1] * -g.d[var18_42.D];
                                        var17_37.n = var18_42.y + 0xB40000 - g.e[var18_42.M];
                                        break;
                                    }
                                    case 3: {
                                        var31_68 = var18_42.h - 20;
                                        if (var31_68 < 0 || var31_68 > 20) break;
                                        var17_37.l = var18_42.w + f.aR[var31_68 <<= 1] * -g.d[var18_42.D] + f.aR[var31_68 + 1] * g.a[var18_42.D];
                                        var17_37.m = var18_42.x + f.aR[var31_68] * -g.a[var18_42.D] + f.aR[var31_68 + 1] * -g.d[var18_42.D];
                                        var17_37.n = var18_42.y + 0xAD0000 - g.e[var18_42.M];
                                        break;
                                    }
                                    case 4: {
                                        var32_70 = var18_42.h - 20;
                                        if (var32_70 < 0 || var32_70 > 20 || (var32_70 <<= 1) >= 10) break;
                                        var17_37.l = var18_42.w + f.aT[var32_70] * -g.d[var18_42.D] + -26 * g.a[var18_42.D];
                                        var17_37.m = var18_42.x + f.aT[var32_70] * -g.a[var18_42.D] + -26 * -g.d[var18_42.D];
                                        var17_37.n = var18_42.y + 0xB60000 - g.e[var18_42.M];
                                    }
                                }
                            }
                        }
                        var8_22.o = 0;
                        var8_22.p = 359 - f.i[var19_45].D;
                        var8_22.s = (byte)(f.i[var19_45].O + 51);
                        v1 = f.i[var19_45].M;
                        var30_67 = v1;
                        if (v1 == 0) {
                            var30_67 = 1;
                        }
                        var8_22.b = f.d[var8_22.s].b;
                        var8_22.a = f.d[var8_22.s].a;
                        g.a(var8_22, f.h[var30_67].d);
                        var31_68 = var8_22.b.length >> 4;
                        var3_4 = var0 /* !! */  << 4;
                        var17_35 = 0;
                        var18_40 = (short)(f.h[var30_67].d * 3);
                        var28_65 = 0;
                        while (var28_65 < var31_68) {
                            System.arraycopy(var8_22.b, var17_35, var10_26, var3_4, 16);
                            v2 = var10_26;
                            v3 = var3_4;
                            v2[v3] = (short)(v2[v3] + var18_40);
                            v4 = var10_26;
                            v5 = var3_4 + 1;
                            v4[v5] = (short)(v4[v5] + var18_40);
                            v6 = var10_26;
                            v7 = var3_4 + 2;
                            v6[v7] = (short)(v6[v7] + var18_40);
                            var3_4 += 16;
                            var17_35 = (short)(var17_35 + 16);
                            ++var28_65;
                        }
                        var0 /* !! */  += var31_68;
                    }
                    var3_4 = 0;
                    var28_61 = true;
                    var8_19 = true;
                }
                if (var28_61) {
                    g.a((short[])var10_26, var9_25, var0 /* !! */ );
                } else {
                    v8 = var10_26[9];
                    f.A = (int)v8;
                    if (v8 < 6) {
                        f.A += var5_10[var19_45][12] - 1;
                    }
                    g.a((short[])var10_26, var9_25);
                }
                var31_68 = var0 /* !! */  - 1;
                while (var31_68 >= 0) {
                    block85: {
                        block86: {
                            block84: {
                                var30_67 = var21_53[var31_68] << 4;
                                if (!var8_19) break block84;
                                var0 /* !! */  = (int)var10_26[var30_67 + 13];
                                var17_38 = var10_26[var30_67 + 14];
                                var18_43 = var10_26[var30_67 + 15];
                                var10_26[var30_67 + 13] = var0 /* !! */  * var24_56 - var17_38 * var25_57 >> 16;
                                var10_26[var30_67 + 14] = var0 /* !! */  * var25_57 + var17_38 * var24_56 >> 16;
                                var10_26[var30_67 + 15] = var18_43 * var26_58 - var10_26[var30_67 + 14] * var27_59 >> 16;
                                var10_26[var30_67 + 14] = var18_43 * var27_59 + var10_26[var30_67 + 14] * var26_58 >> 16;
                                var0 /* !! */  = (int)var10_26[var30_67];
                                if ((long)var10_26[var30_67 + 13] * (long)var9_25[var0 /* !! */ ] + (long)var10_26[var30_67 + 14] * (long)var9_25[var0 /* !! */  + 1] + (long)var10_26[var30_67 + 15] * (long)var9_25[var0 /* !! */  + 2] <= 0L) break block85;
                                break block86;
                            }
                            var0 /* !! */  = (int)var10_26[var30_67];
                        }
                        var13_47 /* !! */ .a = var9_25[var0 /* !! */ ];
                        var13_47 /* !! */ .b = var9_25[++var0 /* !! */ ];
                        var13_47 /* !! */ .c = var9_25[++var0 /* !! */ ];
                        var0 /* !! */  = (int)var10_26[var30_67 + 1];
                        var14_31.a = var9_25[var0 /* !! */ ];
                        var14_31.b = var9_25[++var0 /* !! */ ];
                        var14_31.c = var9_25[++var0 /* !! */ ];
                        var0 /* !! */  = (int)var10_26[var30_67 + 2];
                        var15_34.a = var9_25[var0 /* !! */ ];
                        var15_34.b = var9_25[++var0 /* !! */ ];
                        var15_34.c = var9_25[++var0 /* !! */ ];
                        var13_47 /* !! */ .f = (short)var10_26[var30_67 += 3];
                        var13_47 /* !! */ .h = (short)var10_26[++var30_67];
                        var14_31.f = (short)var10_26[++var30_67];
                        var14_31.h = (short)var10_26[++var30_67];
                        var15_34.f = (short)var10_26[++var30_67];
                        var15_34.h = (short)var10_26[++var30_67];
                        ++var30_67;
                        v9 = j.a(var12_28, var11_27, var2_6);
                        var0 /* !! */  = v9;
                        var0 /* !! */  = v9 - 1;
                        if (v9 != 0) {
                            if (var28_61) {
                                v10 = var10_26[var30_67];
                                f.A = (int)v10;
                                if (v10 > 6) {
                                    --var0 /* !! */ ;
                                    while (--var0 /* !! */  >= 0) {
                                        l.a(var16_49, var12_28[var0 /* !! */  + 1], var12_28[var0 /* !! */  + 2]);
                                    }
                                } else {
                                    f.A = f.i[var19_45].K;
                                    --var0 /* !! */ ;
                                    while (--var0 /* !! */  >= 0) {
                                        l.c(var16_49, var12_28[var0 /* !! */  + 1], var12_28[var0 /* !! */  + 2]);
                                    }
                                }
                            } else if (f.A > 6) {
                                if (var3_4 == 0) {
                                    --var0 /* !! */ ;
                                    while (--var0 /* !! */  >= 0) {
                                        l.b(var16_49, var12_28[var0 /* !! */  + 1], var12_28[var0 /* !! */  + 2]);
                                    }
                                } else {
                                    --var0 /* !! */ ;
                                    while (--var0 /* !! */  >= 0) {
                                        l.a(var16_49, var12_28[var0 /* !! */  + 1], var12_28[var0 /* !! */  + 2]);
                                    }
                                }
                            } else {
                                --var0 /* !! */ ;
                                while (--var0 /* !! */  >= 0) {
                                    l.c(var16_49, var12_28[var0 /* !! */  + 1], var12_28[var0 /* !! */  + 2]);
                                }
                            }
                        }
                    }
                    --var31_68;
                }
                if (var28_61) {
                    var17_39 = var19_45;
                    if (l.a != 0) {
                        var18_44 = f.i[var17_39];
                        if (var18_44.M != 4) {
                            var28_66 = new e();
                            new e().j = var18_44.w;
                            var28_66.k = var18_44.x;
                            var28_66.l = var18_44.y + (f.az[var18_44.M] << 16);
                            g.b(var28_66);
                            if (var28_66.c > 0) {
                                var28_66.d = (short)(120L + (long)var28_66.a * (long)f.O / (long)var28_66.c);
                                var28_66.e = (short)(126L - (long)var28_66.b * (long)f.O / (long)var28_66.c);
                                f.aA[var17_39] = 3;
                                if (var28_66.e - 5 >= 126) {
                                    f.aA[var17_39] = 1;
                                }
                                if (var28_66.e + 5 <= 126) {
                                    f.aA[var17_39] = 2;
                                }
                            }
                        }
                    }
                }
                l.a = 0;
            }
            --var29_60;
        }
    }

    static void a(p p2) {
        h[] hArray = e;
        int n2 = 0;
        while (n2 < N) {
            h h2 = hArray[n2];
            if (!h2.t && h2.s - 51 == p2.O) {
                h2.t = true;
                h2.l = p2.w;
                h2.m = p2.x;
                h2.n = p2.y - 0x640000;
                h2.q = p2.B;
                return;
            }
            ++n2;
        }
    }

    static final void i() {
        v.l = true;
        v.t = 0;
        f.g();
        v.n = (byte)15;
        v.l = false;
        r.g();
        r.f();
    }

    static final void a(int n2) {
        p p2 = i[0];
        if (p2.m >= 0) {
            f.i[p2.m].m = (byte)-1;
            f.i[p2.m].N = true;
            p2.m = (byte)-1;
            p2.N = true;
            aY = 0;
        }
    }

    private static boolean a(c c2) {
        if (u.a) {
            return false;
        }
        p[] pArray = i;
        int n2 = c2.g + c2.d >> 1;
        int n3 = c2.h + c2.e >> 1;
        int n4 = 0;
        while (n4 < pArray.length) {
            if (!pArray[n4].k) {
                int n5 = n2 - pArray[n4].w >> 16;
                int n6 = n3 - pArray[n4].x >> 16;
                if ((n5 = n5 * n5 + n6 * n6) < 202500) {
                    return true;
                }
            }
            ++n4;
        }
        return false;
    }

    static final void j() {
        if (p && !k.a) {
            return;
        }
        h[] hArray = e;
        int n2 = 0;
        while (n2 < N) {
            if (hArray[n2].s == 12) {
                h h2 = hArray[n2];
                if (Math.abs(h2.l - f.i[0].w >> 16) + Math.abs(h2.m - f.i[0].x >> 16) + Math.abs(h2.n - f.i[0].y >> 16) < 400) {
                    ae = (byte)n2;
                    v.n = (byte)25;
                    v.h = true;
                    r.d = true;
                    return;
                }
            }
            ++n2;
        }
    }

    static final void b(p p2) {
        block15: {
            block16: {
                block14: {
                    if (p2.M >= 2) break block14;
                    switch (p2.O) {
                        case 1: {
                            f.a(p2.w + 146 * -g.d[p2.D] + -1 * g.a[p2.D], p2.x + 146 * -g.a[p2.D] + -1 * -g.d[p2.D], p2.y + 0xC20000 - g.e[p2.M], (byte)3, p2.B);
                            break block15;
                        }
                        case 2: {
                            f.a(p2.w + 131 * -g.d[p2.D] + -26 * g.a[p2.D], p2.x + 131 * -g.a[p2.D] + -26 * -g.d[p2.D], p2.y + 0xC10000 - g.e[p2.M], (byte)3, p2.B);
                            break block15;
                        }
                        case 3: {
                            f.a(p2.w + 120 * -g.d[p2.D] + -26 * g.a[p2.D], p2.x + 120 * -g.a[p2.D] + -26 * -g.d[p2.D], p2.y + 0xC30000 - g.e[p2.M], (byte)3, p2.B);
                            break block15;
                        }
                        case 4: {
                            f.a(p2.w + 135 * -g.d[p2.D] + -37 * g.a[p2.D], p2.x + 135 * -g.a[p2.D] + -37 * -g.d[p2.D], p2.y + 0xC80000 - g.e[p2.M], (byte)9, p2.B);
                        }
                        default: {
                            return;
                        }
                    }
                }
                if (p2.M != 2) break block16;
                switch (p2.O) {
                    case 1: {
                        f.a(p2.w + 135 * -g.d[p2.D] + -5 * g.a[p2.D], p2.x + 135 * -g.a[p2.D] + -5 * -g.d[p2.D], p2.y + 0xC30000 - g.e[p2.M], (byte)3, p2.B);
                        break block15;
                    }
                    case 2: {
                        f.a(p2.w + 147 * -g.d[p2.D] + -13 * g.a[p2.D], p2.x + 147 * -g.a[p2.D] + -13 * -g.d[p2.D], p2.y + 0xC00000 - g.e[p2.M], (byte)3, p2.B);
                        break block15;
                    }
                    case 3: {
                        f.a(p2.w + 122 * -g.d[p2.D] + -12 * g.a[p2.D], p2.x + 122 * -g.a[p2.D] + -12 * -g.d[p2.D], p2.y + 0xBF0000 - g.e[p2.M], (byte)3, p2.B);
                        break block15;
                    }
                    case 4: {
                        f.a(p2.w + 133 * -g.d[p2.D] + -26 * g.a[p2.D], p2.x + 133 * -g.a[p2.D] + -26 * -g.d[p2.D], p2.y + 0xC80000 - g.e[p2.M], (byte)9, p2.B);
                    }
                    default: {
                        return;
                    }
                }
            }
            if (p2.L == 3) {
                f.a(p2.w + 100 * -g.d[p2.D] + 130 * g.a[p2.D], p2.x + 100 * -g.a[p2.D] + 130 * -g.d[p2.D], p2.y + 19595264 - g.e[p2.M], (byte)9, p2.B);
            }
            if (p2.L == 2) {
                f.a(p2.w + 100 * -g.d[p2.D] - 130 * g.a[p2.D], p2.x + 100 * -g.a[p2.D] - 130 * -g.d[p2.D], p2.y + 19595264 - g.e[p2.M], (byte)9, p2.B);
            }
        }
    }

    static boolean k() {
        if (u.a) {
            return false;
        }
        p[] pArray = i;
        p p2 = i[ah - 1];
        int n2 = ah;
        if (p) {
            n2 = ah - 1;
        }
        int n3 = 1;
        while (n3 < n2) {
            p p3 = pArray[n3];
            if (p3.M < 3 && p3.k && p3.s < p2.s) {
                p2 = pArray[n3];
            }
            ++n3;
        }
        if (p2.k && p2.s < -100) {
            short s2 = a;
            if (p2.K < 3) {
                s2 = an;
            }
            c c2 = g[m[s2]];
            short s3 = p2.B;
            n2 = p2.w;
            n3 = p2.x;
            int n4 = p2.y;
            p2.B = m[s2];
            p2.w = c2.g + g.a(c2.d - c2.g);
            p2.x = c2.h + g.a(c2.e - c2.h);
            p2.y = c2.i + g.a(c2.f - c2.i);
            g.b(p2);
            if (Math.abs(p2.w - f.i[0].w >> 16) + Math.abs(p2.x - f.i[0].x >> 16) < 700 || q.a(p2, i[0]) && !q.b(i[0], p2)) {
                p2.B = (byte)s3;
                p2.w = n2;
                p2.x = n3;
                p2.y = n4;
                return false;
            }
            f.f(p2);
            F = p2.n;
            if (p2.K < 3) {
                s2 = v.b;
                v.b = 1;
                f.f();
                v.b = s2;
            }
            return true;
        }
        return false;
    }

    private static int a(byte[] byArray, byte by) {
        short s2;
        int n2 = 0;
        if (byArray[3] == 1) {
            n2 = 1;
        }
        if (by == 2) {
            return byArray[4];
        }
        int n3 = byArray[5];
        if (n3 < 0) {
            n3 += 256;
        }
        n2 = n2 != 0 ? 5 + (n3 << 2) : 5 + n3 * 3;
        if (by == 0) {
            short s3 = byArray[++n2];
            n3 = s3;
            if (s3 < 0) {
                n3 = (short)(n3 + 256);
            }
            if ((s2 = (short)byArray[++n2]) < 0) {
                s2 = (short)(s2 + 256);
            }
            n3 = n3 << 8 | s2;
        }
        if (by == 1) {
            n2 += 2;
            short s4 = byArray[++n2];
            n3 = s4;
            if (s4 < 0) {
                n3 = (short)(n3 + 256);
            }
            if ((s2 = (short)byArray[++n2]) < 0) {
                s2 = (short)(s2 + 256);
            }
            n3 = n3 << 8 | s2;
        }
        return n3;
    }

    public static final void l() {
        p p2 = i[0];
        int n2 = p2.w;
        int n3 = p2.x;
        int n4 = p2.y;
        h[] hArray = e;
        int n5 = 0;
        while (n5 < N) {
            h h2 = hArray[n5];
            if (h2.t && h2.s > 51 && h2.s < 56 && Math.abs(h2.l - n2) + Math.abs(h2.m - n3) + Math.abs(h2.n - n4) < 0x1220000) {
                v0.t = false;
                int n6 = h2.s - 51;
                if (by[n6] == 0) {
                    f.by[n6] = 1;
                    f.l[n6] = aQ[n6];
                    f.k[n6] = aQ[n6];
                    f.d();
                } else {
                    int n7 = k[n6] + (aQ[n6] << 1);
                    if (n7 > aP[n6]) {
                        n7 = aP[n6];
                    }
                    f.k[n6] = (byte)n7;
                }
            }
            ++n5;
        }
    }

    static void c(p p2) {
        if (p2.k && p2.s > -600) {
            p2.s = (short)(p2.s - 1);
            if (p2.s <= -600) {
                p2.N = false;
            }
        }
    }

    static void a(p p2, byte by, byte by2) {
        if (!p2.k) {
            f.a(p2.w, p2.x, p2.y, (int)p2.B, (byte)0);
            p2.k = true;
            p2.L = (byte)(7 + (by & 1));
            if (p2.M == 2) {
                p2.L = (byte)7;
            }
            p2.j = 0;
            if ((by2 & 1) == 1) {
                p2.s = (short)-120;
                f.a(p2, true);
                return;
            }
            by = 0;
            while (by < 4) {
                f.a(p2.w, p2.x, p2.y, (int)p2.B);
                by = (byte)(by + 1);
            }
        }
    }

    static void a(p p2, boolean n2) {
        switch (p2.M) {
            case 0: 
            case 1: 
            case 2: {
                if (p2.s >= -30) break;
                p2.N = false;
                n2 = 0;
                while (n2 < 8) {
                    f.a(p2.w, p2.x, p2.y, (int)p2.B, (byte)(10 + p2.K));
                    ++n2;
                }
                n2 = 0;
                while (n2 < 7) {
                    f.a(p2.w, p2.x, p2.y, (int)p2.B, (byte)0);
                    ++n2;
                }
                f.a(p2.w, p2.x, p2.y - 0x400000, (byte)10, p2.B);
                f.a(p2.w, p2.x, p2.y, (byte)10, p2.B);
                f.a(p2.w, p2.x, p2.y - 0x800000, (int)p2.B, (byte)2);
            }
        }
    }

    static final void m() {
        if (I != null) {
            p p2 = i[0];
            int n2 = 0;
            while (n2 < I.length) {
                if (I[n2 + 2] != 0) {
                    h h2 = e[I[n2]];
                    if (p) {
                        p2 = i[ah - 1];
                    }
                    if (h2.l - h2.e < p2.w && h2.l + h2.e > p2.w && h2.m - h2.e < p2.x && h2.m + h2.e > p2.x && Math.abs(p2.y - h2.n) <= 0x1900000) {
                        if (I[n2 + 2] < 0) {
                            h2.n -= 655360;
                            byte by = g.a(h2);
                            if (by == 2) {
                                h2.n = f.g[h2.q].i;
                                f.I[n2 + 2] = 0;
                                f.I[n2 + 1] = 0;
                            }
                        } else if (I[n2 + 1] < 2) {
                            h2.n += 655360;
                            if (g.a(h2) == 1) {
                                int n3 = n2 + 1;
                                I[n3] = (short)(I[n3] + 1);
                                if (I[n2 + 1] >= 2) {
                                    f.I[n2 + 1] = 2;
                                    h2.n = f.g[h2.q].i;
                                }
                            }
                        }
                    }
                }
                n2 += 3;
            }
        }
    }

    public static final void n() {
        int n2;
        int n3;
        int n4 = aJ * 3;
        p p2 = i[0];
        short[] sArray = aK;
        int n5 = f.i[0].w >> 16;
        int n6 = f.i[0].x >> 16;
        int n7 = f.i[0].y >> 16;
        if (v) {
            p2.t = (short)255;
            return;
        }
        p2.t = 0;
        int n8 = 0;
        while (n8 < n4) {
            n3 = n5 - sArray[n8];
            n2 = n6 - sArray[n8 + 1];
            int n9 = n7 - sArray[n8 + 2];
            if ((n3 = (int)(65536L * (long)(n3 * n3 + n2 * n2 + n9 * n9) >> 30)) > 255) {
                n3 = 255;
            }
            p2.t = (short)(p2.t + (255 - n3));
            if (p2.t > 255) {
                p2.t = (short)255;
                break;
            }
            if (p2.t < 20) {
                p2.t = (short)30;
            }
            n8 += 3;
        }
        if (p2.t < 0) {
            p2.t = 0;
        }
        if (r.y == 4) {
            n3 = n5 - (f.e[0].l >> 16);
            n2 = n6 - (f.e[0].m >> 16);
            if ((n3 = (int)(65536L * (long)(n3 * n3 + n2 * n2) >> 28)) > 255) {
                n3 = 255;
            }
            p2.t = (short)(p2.t + (255 - n3));
            if (p2.t > 255) {
                p2.t = (short)255;
            }
            if (p2.t < 20) {
                p2.t = (short)20;
            }
            n3 = n5 - (f.e[13].l >> 16);
            n2 = n6 - (f.e[13].m >> 16);
            if ((n3 = (int)(65536L * (long)(n3 * n3 + n2 * n2) >> 28)) > 255) {
                n3 = 255;
            }
            p2.t = (short)(p2.t + (255 - n3));
            if (p2.t > 255) {
                p2.t = (short)255;
            }
            if (p2.t < 20) {
                p2.t = (short)30;
            }
        }
    }

    private static void L() {
        ap = new byte[12][];
        ao = new int[12][];
        bM = new short[36][3];
        int n2 = 1;
        while (n2 < 12) {
            byte[] byArray = o.d.b(o.a(au) + n2, -1);
            if (byArray != null) {
                f.ao[n2] = f.b(byArray);
                f.ap[n2] = f.a(byArray, false, 0, 0, 0, 0);
                f.bM[n2][0] = (short)f.a(byArray, (byte)0);
                f.bM[n2][1] = (short)f.a(byArray, (byte)1);
                f.bM[n2][2] = (short)f.a(byArray, (byte)2);
            }
            ++n2;
        }
    }

    private static int[] b(byte[] byArray) {
        int n2 = 3;
        int n3 = 0;
        if (byArray[3] == 1) {
            n3 = 1;
        }
        ++n2;
        ++n2;
        int n4 = byArray[5];
        if (n4 < 0) {
            n4 += 256;
        }
        int[] nArray = new int[n4];
        if (n3 == 0) {
            n3 = 0;
            while (n3 < n4) {
                nArray[n3] = (byArray[++n2] & 0xFF) << 16 | (byArray[++n2] & 0xFF) << 8 | byArray[++n2] & 0xFF;
                ++n3;
            }
        } else {
            n3 = 0;
            while (n3 < n4) {
                if (byArray[++n2] != 0) {
                    nArray[n3] = 0xFF000000 | (byArray[++n2] & 0xFF) << 16 | (byArray[++n2] & 0xFF) << 8 | byArray[++n2] & 0xFF;
                } else {
                    n2 += 3;
                    nArray[n3] = 0;
                }
                ++n3;
            }
        }
        return nArray;
    }

    private static byte[] a(byte[] byArray, boolean n2, int n3, int n4, int n5, int n6) {
        byte[] byArray2;
        int n7;
        int n8 = 0;
        if (byArray[3] == 1) {
            n8 = 1;
        }
        boolean bl = false;
        if (byArray[4] == 1) {
            bl = true;
        }
        if ((n7 = byArray[5]) < 0) {
            n7 += 256;
        }
        n8 = n8 != 0 ? 5 + (n7 << 2) : 5 + n7 * 3;
        if (n2 == 0) {
            n2 = byArray[++n8] << 8 | byArray[++n8];
            n3 = byArray[++n8] << 8 | byArray[++n8];
            if (n2 < 0) {
                n2 += 256;
            }
            if (n3 < 0) {
                n3 += 256;
            }
            ++n8;
            if (!bl) {
                byArray2 = new byte[n2 *= n3];
                n7 = 0;
                while (n7 < n2) {
                    byArray2[n7] = byArray[++n8];
                    ++n7;
                }
            } else {
                n2 = byArray.length - ++n8;
                byArray2 = new byte[n2];
                n7 = 0;
                while (n7 < n2) {
                    byArray2[n7] = byArray[n8++];
                    ++n7;
                }
            }
        } else {
            n2 = 0;
            n7 = byArray[++n8] << 8 | byArray[++n8];
            ++n8;
            ++n8;
            if (n7 < 0) {
                n7 += 256;
            }
            byArray2 = new byte[n5 * n6];
            n8 += n4 * n7 + n3;
            ++n8;
            ++n8;
            n4 = 0;
            while (n4 < n6) {
                n3 = n4 * n7 + n8;
                int n9 = 0;
                while (n9 < n5) {
                    byArray2[n2] = byArray[n3 + n9];
                    ++n2;
                    ++n9;
                }
                ++n4;
            }
        }
        return byArray2;
    }

    private static final int M() {
        byte[] byArray = o.d.b("cu", -1);
        int n2 = byArray.length / 6;
        short s2 = (short)n2;
        q = new short[n2][6];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3 * 6;
            int n5 = 0;
            while (n5 < 6) {
                f.q[n3][n5] = byArray[n4 + n5];
                if (q[n3][n5] < 0) {
                    short[] sArray = q[n3];
                    int n6 = n5;
                    sArray[n6] = (short)(sArray[n6] + 256);
                }
                ++n5;
            }
            ++n3;
        }
        return s2;
    }

    private static void i(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        b = 0;
        if (n2 == 9) {
            b = (byte)61;
        }
        int n7 = -2;
        byte[] byArray = o.d.b("lvl" + n2, -1);
        n7 += 2;
        int n8 = g.b(byArray[0], byArray[1]);
        if (n8 != 0) {
            bg = new byte[n8];
        }
        int n9 = 0;
        while (n9 < n8) {
            f.bg[n9] = (byte)g.b(byArray[n7 += 2], byArray[n7 + 1]);
            ++n9;
        }
        f.ab[0] = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
        f.ab[1] = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
        f.ab[2] = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
        Z = g.b(byArray[n7 += 2], byArray[n7 + 1]);
        if ((aa = g.b(byArray[n7 += 2], byArray[n7 + 1])) > 361) {
            aa -= 65536;
        }
        if (Z > 361) {
            Z -= 65536;
        }
        if ((aa = aa < 0 ? -aa : 360 - aa) == 360) {
            aa = 0;
        }
        if ((Z = Z < 0 ? 270 + Z : 270 - Z) == 360) {
            Z = 0;
        }
        bn = 270;
        Y = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
        n9 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
        c = new int[n9];
        n8 = 0;
        while (n8 < n9) {
            f.c[n8] = (int)((long)(65536 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 10000L);
            f.c[n8 + 1] = (int)((long)(65536 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 10000L);
            f.c[n8 + 2] = (int)((long)(65536 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 10000L);
            n8 += 3;
        }
        n9 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
        bG = new short[n9];
        n8 = 0;
        while (n8 < n9) {
            f.bG[n8] = (short)((long)(128 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 100L);
            f.bG[n8 + 1] = (short)((long)(128 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 100L);
            n8 += 2;
        }
        g = new c[Y];
        Q = new byte[Y];
        n9 = 0;
        while (n9 < Y) {
            f.g[n9] = new c();
            ++n9;
        }
        int n10 = 0;
        while (n10 < Y) {
            f.g[n10].d = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
            f.g[n10].e = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
            f.g[n10].f = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
            f.g[n10].g = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
            f.g[n10].h = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
            f.g[n10].i = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
            n8 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
            n9 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
            f.g[n10].a = new short[n8 * 3];
            f.g[n10].k = n8;
            f.g[n10].b = new short[n9 * 7];
            f.g[n10].l = n9;
            n6 = 0;
            while (n6 < n8) {
                f.g[n10].a[n6 * 3] = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                f.g[n10].a[n6 * 3 + 1] = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                f.g[n10].a[n6 * 3 + 2] = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                ++n6;
            }
            short[] sArray = f.g[n10].b;
            n6 = 0;
            while (n6 < n9) {
                n8 = n6 * 7;
                f.g[n10].b[n8] = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) * 3);
                f.g[n10].b[n8 + 1] = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) * 3);
                f.g[n10].b[n8 + 2] = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) * 3);
                ++n6;
            }
            n8 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
            f.g[n10].j = new int[n8 << 1];
            n6 = 0;
            while (n6 < n8) {
                f.g[n10].j[n6 << 1] = g.b(byArray[n7 += 2], byArray[n7 + 1]) * 3;
                f.g[n10].j[(n6 << 1) + 1] = sArray[g.b(byArray[n7 += 2], byArray[n7 + 1]) * 7];
                ++n6;
            }
            n5 = 0;
            while (n5 < n9) {
                n8 = n5 * 7;
                f.g[n10].b[n8 + 3] = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) << 1);
                f.g[n10].b[n8 + 4] = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) << 1);
                f.g[n10].b[n8 + 5] = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) << 1);
                ++n5;
            }
            ++n7;
            n8 = 0;
            while (n8 < n9) {
                if ((n4 = byArray[++n7]) < 0) {
                    n4 += 256;
                }
                f.g[n10].b[n8 * 7 + 6] = (short)n4;
                if (f.g[n10].b[n8 * 7 + 6] < 50) {
                    f.aN[f.g[n10].b[n8 * 7 + 6]] = true;
                }
                ++n8;
            }
            n5 = 0;
            while (n5 < n9) {
                n8 = g.b(byArray[++n7], byArray[n7 + 1]);
                if ((n8 &= 0xFF) < 70) {
                    n8 = 70;
                }
                n4 = f.g[n10].b[n5 * 7 + 6] & 0xFF;
                f.g[n10].b[n5 * 7 + 6] = (short)(n8 << 8 | n4);
                ++n5;
            }
            --n7;
            ++n10;
        }
        n9 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
        f = new j[n9];
        n6 = 0;
        while (n6 < n9) {
            f.f[n6] = new j();
            f.f[n6].b[0] = new e();
            f.f[n6].b[1] = new e();
            f.f[n6].b[2] = new e();
            f.f[n6].b[3] = new e();
            ++n6;
        }
        n5 = 0;
        while (n5 < n9) {
            n8 = 0;
            while (n8 < 4) {
                f.f[n5].b[n8].j = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                f.f[n5].b[n8].k = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                f.f[n5].b[n8].l = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                ++n8;
            }
            n8 = (int)((long)(65536 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 10000L);
            n10 = (int)((long)(65536 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 10000L);
            n6 = (int)((long)(65536 * g.b(byArray[n7 += 2], byArray[n7 + 1])) / 10000L);
            f.f[n5].c = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) - 1);
            f.f[n5].d = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) - 1);
            if (n8 != 0) {
                f.f[n5].a = 1;
            } else if (n10 != 0) {
                f.f[n5].a = (byte)2;
            } else if (n6 != 0) {
                f.f[n5].a = (byte)3;
            }
            ++n5;
        }
        n8 = 0;
        while (n8 < n9) {
            if (f.f[n8].c < 999) {
                f.g[f.f[n8].c].m[f.g[f.f[n8].c].n] = (byte)n8;
                ++f.g[f.f[n8].c].n;
            }
            if (f.f[n8].d < 999) {
                f.g[f.f[n8].d].m[f.g[f.f[n8].d].n] = (byte)n8;
                ++f.g[f.f[n8].d].n;
            }
            ++n8;
        }
        N = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
        e = new h[N];
        bb = new short[Y];
        n6 = 0;
        while (n6 < N) {
            f.e[n6] = new h();
            ++n6;
        }
        n6 = 0;
        n5 = 0;
        while (n5 < Y) {
            n8 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
            f.g[n5].o = (short)n6;
            f.g[n5].c = (short)(n6 + n8);
            n4 = 0;
            while (n4 < n8) {
                f.e[n6].q = (short)n5;
                f.e[n6].l = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                f.e[n6].m = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                f.e[n6].n = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                f.e[n6].o = g.b(byArray[n7 += 2], byArray[n7 + 1]);
                f.e[n6].p = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                if (f.e[n6].p > 360) {
                    f.e[n6].p = 65536 - f.e[n6].p;
                }
                if (f.e[n6].o > 360) {
                    f.e[n6].o = 65536 - f.e[n6].o;
                }
                if (f.e[n6].p < 0) {
                    f.e[n6].p = 360 + f.e[n6].p;
                }
                f.e[n6].o = f.e[n6].o < 0 ? 360 + f.e[n6].o : 360 - f.e[n6].o;
                if (f.e[n6].o == 360) {
                    f.e[n6].o = 0;
                }
                f.e[n6].s = (byte)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                if (f.e[n6].s > 2 && f.e[n6].s < 7 || f.e[n6].s > 33 && f.e[n6].s < 38) {
                    f.Q[n5] = 1;
                    f.bb[n5] = f.e[n6].s < 10 ? (short)((f.e[n6].n >> 16) + 150) : (f.e[n6].s < 36 ? (short)((f.e[n6].m >> 16) + 300) : (short)((f.e[n6].l >> 16) + 300));
                }
                f.aL[f.e[n6].s] = true;
                f.e[n6].d = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                if (f.e[n6].d < 0) {
                    f.e[n6].d = (short)(f.e[n6].d + 256);
                }
                f.e[n6].d = (short)(f.e[n6].d & 0xFF);
                if (f.e[n6].d < 70) {
                    f.e[n6].d = (short)70;
                }
                n7 += 2;
                ++n6;
                ++n4;
            }
            ++n5;
        }
        V = null;
        W = null;
        n4 = 0;
        n8 = 0;
        while (n8 < e.length) {
            if (f.e[n8].s == 31) {
                ++n4;
            }
            ++n8;
        }
        V = new byte[n4 * 5];
        W = new short[n4];
        n4 = 0;
        n8 = 0;
        while (n8 < e.length) {
            if (f.e[n8].s == 31) {
                f.V[n4 * 5] = (byte)n8;
                f.V[n4 * 5 + 1] = (byte)f.e[n8].q;
                f.V[n4 * 5 + 3] = 0;
                f.V[n4 * 5 + 4] = 1;
                ++n4;
            }
            ++n8;
        }
        n5 = 0;
        while (n5 < g.length) {
            byte[] byArray2 = f.g[n5].m;
            f.g[n5].m = null;
            n9 = f.g[n5].n;
            f.g[n5].m = new byte[n9];
            n10 = 0;
            while (n10 < n9) {
                f.g[n5].m[n10] = byArray2[n10];
                ++n10;
            }
            ++n5;
        }
        ah = (short)(g.b(byArray[n7 += 2], byArray[n7 + 1]) + 1);
        if (p) {
            ah = (short)(ah + 1);
        }
        aA = new byte[ah];
        i = new p[ah];
        n9 = 0;
        while (n9 < ah) {
            f.i[n9] = new p();
            f.i[n9].n = (byte)n9;
            ++n9;
        }
        n6 = 1;
        f.i[0].w = ab[0];
        f.i[0].x = ab[1];
        f.i[0].y = ab[2];
        int n11 = 0;
        while (n11 < Y) {
            n10 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
            n3 = 0;
            while (n3 < n10) {
                p p2 = i[n6];
                p2.w = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                p2.x = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                p2.y = g.b(byArray[n7 += 2], byArray[n7 + 1]) << 16;
                p2.M = (byte)g.b(byArray[n7 += 2], byArray[n7 + 1]);
                n4 = p2.M;
                n5 = 0;
                while (n5 < N) {
                    h h2 = e[n5];
                    if (h2.s > 51 && h2.s < 56 && h2.l == p2.w && h2.m == p2.x && Math.abs(h2.n - p2.y >> 16) <= 30) {
                        p2.O = (byte)(h2.s - 51);
                        h2.t = false;
                    }
                    ++n5;
                }
                if (n4 > 30) {
                    if ((n4 -= 30) == 1) {
                        p2.K = (byte)4;
                        f.aN[4] = true;
                    }
                } else if (n4 > 20) {
                    if ((n4 -= 20) == 1) {
                        p2.K = (byte)3;
                        f.aN[3] = true;
                    }
                } else if (n4 > 10 && (n4 -= 10) == 1) {
                    p2.K = (byte)2;
                    f.aN[2] = true;
                }
                if (n4 == 2) {
                    p2.K = (byte)5;
                }
                if (n4 == 3 || n4 == 4) {
                    p2.K = (byte)6;
                }
                p2.M = (byte)n4;
                f.aO[n4] = true;
                if ((n9 = g.b(byArray[n7 += 2], byArray[n7 + 1])) > 360) {
                    n9 -= 65536;
                }
                if ((n9 = n9 < 0 ? -n9 : 360 - n9) == 360) {
                    n9 = 0;
                }
                p2.E[0] = -g.d[n9];
                p2.E[1] = -g.a[n9];
                p2.D = (short)n9;
                p2.B = (short)n11;
                ++n6;
                ++n3;
            }
            ++n11;
        }
        n3 = 0;
        while (n3 < i.length) {
            f.i[n3].s = H[f.i[n3].M];
            ++n3;
        }
        byte by = (byte)g.b(byArray[n7 += 2], byArray[n7 + 1]);
        n4 = by;
        aJ = by;
        aK = new short[n4 * 3];
        n9 = 0;
        while (n9 < n4) {
            f.aK[n9 * 3] = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
            f.aK[n9 * 3 + 1] = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
            f.aK[n9 * 3 + 2] = (short)g.b(byArray[n7 += 2], byArray[n7 + 1]);
            ++n9;
        }
        n7 += 2;
        n4 = g.b(byArray[n7 += 2], byArray[n7 + 1]);
        m = new byte[n4];
        n9 = 0;
        while (n9 < n4) {
            f.m[n9] = (byte)g.b(byArray[n7 += 2], byArray[n7 + 1]);
            ++n9;
        }
        X = 0;
        int n12 = ah - 1;
        while (n12 >= 0) {
            g.a(i[n12]);
            g.b(i[n12]);
            if (n12 == 0) {
                X = f.i[n12].B;
                f.ab[0] = f.i[0].w;
                f.ab[1] = f.i[0].x;
                f.ab[2] = f.i[0].y + 0x460000;
                f.i[0].D = (short)aa;
            } else {
                f.i[n12].A = (byte)g.a(10);
            }
            --n12;
        }
        f.i[0].B = (short)X;
    }

    public static final void b(int n2) {
        r.M = 0;
        r.J = false;
        r.I = 5;
        r.e = false;
        r.y = (byte)n2;
        C = new byte[4];
        int n3 = 0;
        while (n3 < 4) {
            f.C[n3] = -1;
            ++n3;
        }
        D = new byte[4];
        n3 = 0;
        while (n3 < 4) {
            f.D[n3] = -1;
            ++n3;
        }
        s = new int[60960];
        v.i.b(10);
        f.O();
        v.i.b(15);
        B = new int[206];
        y = new int[206];
        u = new int[200];
        aH = new e[10];
        x = new e[10];
        n3 = 0;
        while (n3 < 10) {
            f.aH[n3] = new e();
            f.x[n3] = new e();
            ++n3;
        }
        o = new int[641];
        int n4 = 1;
        while (n4 < 641) {
            f.o[n4] = 65536 / n4;
            ++n4;
        }
        t = new int[33600];
        int n5 = 1;
        while (n5 < 33600) {
            f.t[n5] = 262144 / n5;
            ++n5;
        }
        K = new int[618];
        ab = new int[3];
        ai = new int[3];
        ac = new int[50][13];
        bE = new int[15][6];
        bc = new int[128];
        v.i.b(25);
        f.i(n2);
        v.i.b(40);
        r.d(n2);
        aI = new int[65 + ah + N];
        aG = new int[65 + ah + N];
        f.Q();
        f.P();
        v.i.b(45);
        f.i[0].F = 1;
        h = new s[5];
        int n6 = 0;
        while (n6 < 5) {
            if (aO[n6]) {
                int n7;
                n3 = -2;
                byte[] byArray = o.d.b("un" + n6, -1);
                f.h[n6] = new s();
                s s2 = h[n6];
                n3 += 2;
                n3 += 2;
                n3 += 2;
                n3 += 2;
                n3 += 2;
                n3 += 2;
                n3 += 2;
                int n8 = g.b(byArray[12], byArray[13]);
                n3 += 2;
                n5 = g.b(byArray[14], byArray[15]);
                n3 += 2;
                int n9 = g.b(byArray[16], byArray[17]);
                n3 += 2;
                int n10 = g.b(byArray[18], byArray[19]);
                s2.a = new short[n10][];
                s2.c = new byte[n10][];
                s2.d = n8;
                s2.e = n5;
                int n11 = 0;
                while (n11 < n10) {
                    s2.c[n11] = new byte[n5 * 3];
                    s2.a[n11] = new short[(n8 + 13) * 3];
                    ++n11;
                }
                s2.b = new short[n5 + 22 << 4];
                short[] sArray = new short[n9 <<= 1];
                int n12 = 1;
                int n13 = 1;
                if (n6 < 3) {
                    n12 = -1;
                }
                if (n6 < 3) {
                    n13 = -1;
                }
                int n14 = 0;
                while (n14 < n10) {
                    n7 = 0;
                    while (n7 < n8) {
                        s2.a[n14][n7 * 3] = (short)(g.b(byArray[n3 += 2], byArray[n3 + 1]) * n12);
                        s2.a[n14][n7 * 3 + 1] = (short)(g.b(byArray[n3 += 2], byArray[n3 + 1]) * n13);
                        s2.a[n14][n7 * 3 + 2] = (short)g.b(byArray[n3 += 2], byArray[n3 + 1]);
                        ++n7;
                    }
                    ++n14;
                }
                n8 = n5 << 4;
                n14 = 0;
                while (n14 < n8) {
                    s2.b[n14] = (short)(g.b(byArray[n3 += 2], byArray[n3 + 1]) * 3);
                    s2.b[n14 + 1] = (short)(g.b(byArray[n3 += 2], byArray[n3 + 1]) * 3);
                    s2.b[n14 + 2] = (short)(g.b(byArray[n3 += 2], byArray[n3 + 1]) * 3);
                    n14 += 16;
                }
                n8 = n5 * 3;
                ++n3;
                n14 = 0;
                while (n14 < n10) {
                    n7 = 0;
                    while (n7 < n8) {
                        s2.c[n14][n7] = (byte)(byArray[++n3] * n12);
                        s2.c[n14][n7 + 1] = (byte)(byArray[++n3] * n13);
                        s2.c[n14][n7 + 2] = byArray[++n3];
                        n7 += 3;
                    }
                    ++n14;
                }
                --n3;
                n8 = 0;
                while (n8 < n9) {
                    sArray[n8] = (short)(256L * (long)g.b(byArray[n3 += 2], byArray[n3 + 1]) / 1000L);
                    sArray[n8 + 1] = (short)(256L * (long)g.b(byArray[n3 += 2], byArray[n3 + 1]) / 1000L);
                    n8 += 2;
                }
                n5 <<= 4;
                n8 = 0;
                while (n8 < n5) {
                    s2.b[n8 + 3] = sArray[g.b(byArray[n3 += 2], byArray[n3 + 1]) << 1];
                    s2.b[n8 + 4] = sArray[(g.b(byArray[n3], byArray[n3 + 1]) << 1) + 1];
                    s2.b[n8 + 5] = sArray[g.b(byArray[n3 += 2], byArray[n3 + 1]) << 1];
                    s2.b[n8 + 6] = sArray[(g.b(byArray[n3], byArray[n3 + 1]) << 1) + 1];
                    s2.b[n8 + 7] = sArray[g.b(byArray[n3 += 2], byArray[n3 + 1]) << 1];
                    s2.b[n8 + 8] = sArray[(g.b(byArray[n3], byArray[n3 + 1]) << 1) + 1];
                    n8 += 16;
                }
                n8 = 0;
                while (n8 < n5) {
                    s2.b[n8 + 9] = (byte)g.b(byArray[n3 += 2], byArray[n3 + 1]);
                    f.aN[s2.b[n8 + 9]] = true;
                    n8 += 16;
                }
            }
            ++n6;
        }
        f.N();
        v.i.b(50);
        f.J();
        v.i.b(55);
        if (n2 != 0) {
            u.a(n2);
        }
        f.k(n2);
        if (n2 != 0) {
            f.L();
        }
        v.i.b(60);
        f.R();
        v.i.b(90);
        f.i[0].B = f.i[0].B;
        f.K();
        if (n2 != 0) {
            f.j(n2);
        }
        v.i.b(100);
        if (v.g) {
            n2 = 1;
            while (n2 < 7) {
                f.l[n2] = aQ[n2];
                f.k[n2] = aP[n2];
                f.by[n2] = 1;
                ++n2;
            }
        }
        if (p) {
            u.e();
            if (!k.a) {
                r.b.e[1] = 1;
                k.h = false;
                r.J = true;
            }
        }
    }

    private static void N() {
        int n2 = 0;
        while (n2 < i.length) {
            byte by = f.i[n2].M;
            if (by == 0) {
                by = 1;
            }
            if (h[by] != null) {
                f.i[n2].v = f.h[by].c;
                f.i[n2].e = f.h[by].a;
                f.i[n2].f = f.h[by].b;
            }
            ++n2;
        }
    }

    private static void O() {
        aN = new boolean[57];
        aL = new boolean[59];
        aO = new boolean[5];
    }

    private static void j(int n2) {
        String[][] stringArray = o.d.a("tg", 61);
        String[] stringArray2 = new String[stringArray[--n2].length];
        int n3 = 0;
        while (n3 < stringArray[n2].length) {
            stringArray2[n3] = new String(stringArray[n2][n3]);
            ++n3;
        }
        L = new String[stringArray2.length][];
        int n4 = 0;
        while (n4 < stringArray2.length) {
            String string = stringArray2[n4];
            f.L[n4] = o.d.a(string, r.o, 240, true);
            ++n4;
        }
    }

    private static final void P() {
        int n2;
        int n3;
        int n4;
        w w2;
        d = new w[59];
        int n5 = 0;
        while (n5 < 59) {
            if (aL[n5]) {
                int n6 = -2;
                byte[] byArray = o.d.b("o/o" + n5, -1);
                f.d[n5] = new w();
                w2 = d[n5];
                n6 += 2;
                w2.e = g.b(byArray[0], byArray[1]) << 16;
                n6 += 2;
                w2.f = g.b(byArray[2], byArray[3]) << 16;
                n6 += 2;
                w2.g = g.b(byArray[4], byArray[5]) << 16;
                n6 += 2;
                w2.h = g.b(byArray[6], byArray[7]) << 16;
                n6 += 2;
                w2.i = g.b(byArray[8], byArray[9]) << 16;
                n6 += 2;
                w2.j = g.b(byArray[10], byArray[11]) << 16;
                int n7 = w2.e >> 16;
                int n8 = w2.f >> 16;
                n4 = w2.g >> 16;
                n7 = n7 * n7 + n8 * n8 + n4 * n4;
                n8 = 65536;
                n4 = 0;
                while ((n8 >>= 1) > 0) {
                    if ((n4 + n8) * (n4 + n8) > n7) continue;
                    n4 += n8;
                }
                w2.d = (n4 << 3) * 240 << 1;
                w2.c = (n4 << 1) * 252;
                n6 += 2;
                n6 += 2;
                n6 += 2;
                n6 += 2;
                n6 += 2;
                n8 = g.b(byArray[20], byArray[21]);
                n6 += 2;
                n7 = g.b(byArray[22], byArray[23]);
                n6 += 2;
                n4 = g.b(byArray[24], byArray[25]);
                w2.k = n8;
                w2.a = new short[n8 * 3];
                w2.b = new short[n7 << 4];
                int[] nArray = new int[n4 <<= 1];
                n3 = 0;
                int n9 = 0;
                while (n9 < n8) {
                    w2.a[n3] = (short)g.b(byArray[n6 += 2], byArray[n6 + 1]);
                    w2.a[n3 + 1] = (short)g.b(byArray[n6 += 2], byArray[n6 + 1]);
                    w2.a[n3 + 2] = (short)g.b(byArray[n6 += 2], byArray[n6 + 1]);
                    n3 += 3;
                    ++n9;
                }
                n3 = 0;
                n8 = 0;
                while (n8 < n7) {
                    w2.b[n3] = (short)(g.b(byArray[n6 += 2], byArray[n6 + 1]) * 3);
                    w2.b[n3 + 1] = (short)(g.b(byArray[n6 += 2], byArray[n6 + 1]) * 3);
                    w2.b[n3 + 2] = (short)(g.b(byArray[n6 += 2], byArray[n6 + 1]) * 3);
                    n3 += 16;
                    ++n8;
                }
                n3 = 0;
                ++n6;
                n2 = 0;
                while (n2 < n7) {
                    w2.b[n3 + 10] = byArray[++n6];
                    w2.b[n3 + 11] = byArray[++n6];
                    w2.b[n3 + 12] = byArray[++n6];
                    n3 += 16;
                    ++n2;
                }
                --n6;
                n3 = 128;
                if (n5 >= 44 && n5 <= 51) {
                    n3 = 256;
                }
                n8 = 0;
                while (n8 < n4) {
                    nArray[n8] = (int)((long)(n3 * g.b(byArray[n6 += 2], byArray[n6 + 1])) / 100L);
                    nArray[n8 + 1] = (int)((long)(n3 * g.b(byArray[n6 += 2], byArray[n6 + 1])) / 100L);
                    n8 += 2;
                }
                n3 = 0;
                n4 = 0;
                while (n4 < n7) {
                    w2.b[n3 + 3] = (short)nArray[g.b(byArray[n6 += 2], byArray[n6 + 1]) << 1];
                    w2.b[n3 + 4] = (short)nArray[(g.b(byArray[n6], byArray[n6 + 1]) << 1) + 1];
                    w2.b[n3 + 5] = (short)nArray[g.b(byArray[n6 += 2], byArray[n6 + 1]) << 1];
                    w2.b[n3 + 6] = (short)nArray[(g.b(byArray[n6], byArray[n6 + 1]) << 1) + 1];
                    w2.b[n3 + 7] = (short)nArray[g.b(byArray[n6 += 2], byArray[n6 + 1]) << 1];
                    w2.b[n3 + 8] = (short)nArray[(g.b(byArray[n6], byArray[n6 + 1]) << 1) + 1];
                    n3 += 16;
                    ++n4;
                }
                n3 = 0;
                n6 += 2;
                n4 = 0;
                while (n4 < n7) {
                    w2.b[n3 + 9] = byArray[n6];
                    f.aN[w2.b[n3 + 9]] = true;
                    ++n6;
                    n3 += 16;
                    ++n4;
                }
            }
            ++n5;
        }
        byte[] byArray = o.d.b("oi", -1);
        n3 = 0;
        while (n3 < e.length) {
            h h2 = e[n3];
            if (h2.s < 120) {
                n2 = h2.s << 2;
                if (byArray[n2] == 1) {
                    h2.c = true;
                }
                if (byArray[n2 + 1] == 1) {
                    h2.r = true;
                }
                if (byArray[n2 + 3] == 1) {
                    h2.k = true;
                }
                w2 = d[h2.s];
                h2.a = w2.a;
                h2.b = w2.b;
                h2.e = w2.e;
                h2.h = w2.h;
                h2.f = w2.f;
                h2.i = w2.i;
                h2.g = w2.g;
                h2.j = w2.j;
            }
            ++n3;
        }
        int n10 = 0;
        n4 = 0;
        while (n4 < e.length) {
            if (f.e[n4].s > 39 && f.e[n4].s < 44) {
                ++n10;
            }
            ++n4;
        }
        I = new short[n10 * 3];
        n10 = 0;
        n4 = 0;
        while (n4 < e.length) {
            if (f.e[n4].s > 39 && f.e[n4].s < 44) {
                f.I[n10 * 3] = (short)n4;
                f.I[n10 * 3 + 1] = 0;
                f.I[n10 * 3 + 2] = 0;
                ++n10;
            }
            ++n4;
        }
    }

    static final void a(boolean n2, boolean bl) {
        o.b = true;
        o.a();
        if (r.m) {
            r.L = true;
            r.A = 0;
            r.m = false;
            r.h = true;
            x.c = 60;
            r.y = 1;
            r.E = 0;
            r.j = 0;
            n2 = 0;
            while (n2 < r.D.length) {
                r.D[n2] = 0;
                ++n2;
            }
            r.g = true;
            f.b(false, true);
            return;
        }
        if (bl) {
            x.c = o.a[0];
            r.g = o.a[1] == 1;
            r.r = o.a[2] != 1;
            r.h = o.a[3] == 1;
            r.E = o.a[11];
            r.n = o.a[13] == 0;
            r.L = o.a[16] == 1;
            r.j = o.a[20];
            r.h = o.a[21] == 1;
        }
        if (n2 == 0) {
            r.y = o.a[17];
        }
        if (r.y == 0) {
            r.y = 1;
        }
        q.a = o.a[18];
        r.A = o.a[19];
        n2 = 22 + 18 * (r.y - 1);
        bl = true;
        q.a = o.a[n2];
        ++n2;
        int n3 = 0;
        while (n3 < 7) {
            f.by[n3] = (o.a[n2] & bl) != 0 ? (byte)1 : 0;
            bl <<= 1;
            ++n3;
        }
        ++n2;
        n3 = 0;
        while (n3 < 7) {
            f.l[n3] = o.a[n2];
            ++n2;
            ++n3;
        }
        n3 = 0;
        while (n3 < 7) {
            f.k[n3] = o.a[n2];
            ++n2;
            ++n3;
        }
        f.by[0] = 1;
        bz = o.a[n2];
        aj = o.a[++n2];
        ++n2;
        n3 = 0;
        while (n3 < r.D.length) {
            r.D[n3] = (short)(o.a[n2] << 8 | o.a[n2 + 1]);
            n2 += 2;
            ++n3;
        }
    }

    private static void Q() {
        ba = new h();
    }

    private static void R() {
        byte[] byArray;
        av = 0;
        af = new byte[57][];
        R = new int[57][];
        int n2 = 0;
        int n3 = 0;
        while (n3 < 57) {
            if (aN[n3]) {
                av = (byte)(av + 1);
                try {
                    byArray = o.d.b(o.a(as) + n3, -1);
                    f.R[n3] = f.b(byArray);
                    f.af[n3] = f.a(byArray, false, 0, 0, 0, 0);
                    if (n3 * 30 / 57 > n2) {
                        n2 = n3 * 30 / 57;
                        v.i.b(n2 + 60);
                    }
                }
                catch (Exception exception) {}
            }
            ++n3;
        }
        ag = new byte[91][];
        byArray = o.d.b(o.a(at), -1);
        n2 = f.M();
        S = f.b(byArray);
        n3 = 0;
        while (n3 < n2) {
            f.ag[n3] = f.a(byArray, true, q[n3][0], q[n3][1], q[n3][2], q[n3][3]);
            ++n3;
        }
        v.e();
    }

    static final void o() {
        if (f.i[0].m == -1) {
            f.i[0].b[0] = g.d[aa];
            f.i[0].b[1] = g.a[aa];
        } else {
            f.i[f.i[0].m].b[0] = g.d[aa];
            f.i[f.i[0].m].b[1] = g.a[aa];
        }
        bJ = true;
    }

    static final void p() {
        if (f.i[0].m == -1) {
            f.i[0].b[0] = g.a[aa];
            f.i[0].b[1] = -g.d[aa];
        } else {
            f.i[f.i[0].m].b[0] = g.a[aa];
            f.i[f.i[0].m].b[1] = -g.d[aa];
        }
        bJ = true;
    }

    static final void q() {
        if (f.i[0].m == -1) {
            f.i[0].b[0] = -g.a[aa];
            f.i[0].b[1] = g.d[aa];
        } else {
            f.i[f.i[0].m].b[0] = -g.a[aa];
            f.i[f.i[0].m].b[1] = g.d[aa];
        }
        bJ = true;
    }

    static final void r() {
        if (f.i[0].m == -1) {
            f.i[0].b[0] = -g.d[aa];
            f.i[0].b[1] = -g.a[aa];
        } else {
            f.i[f.i[0].m].b[0] = -g.d[aa];
            f.i[f.i[0].m].b[1] = -g.a[aa];
        }
        bJ = true;
    }

    static final void s() {
        if (p && !k.a) {
            return;
        }
        p p2 = i[0];
        n = 0;
        switch (r.y) {
            case 2: {
                if (Q[9] == 10) {
                    if (p2.B == 8 && p2.w < 304742400) {
                        p2.w = 304742400;
                    }
                    if (Math.abs(p2.w - 284819456) + Math.abs(p2.x - 110755840) < 19660800) {
                        n = (byte)9;
                    }
                }
                if (Q[32] != 10) break;
                if (p2.B == 31 && p2.w < -285081600) {
                    p2.w = -285081600;
                }
                if (Math.abs(p2.w + 281280512) + Math.abs(p2.x - 0xE060000) < 19660800) {
                    n = (byte)32;
                }
                return;
            }
            case 3: {
                if (I[2] == 0) {
                    if (Math.abs(p2.w + 274595840) + Math.abs(p2.x - 0x7080000) < 19660800) {
                        n = 1;
                    }
                    return;
                }
                if (Q[39] == 10) {
                    if (p2.w > 0x640000) {
                        p2.w = 0x640000;
                    }
                    if (Math.abs(p2.w + 274595840) + Math.abs(p2.x + 0x980000) < 19660800) {
                        n = (byte)39;
                    }
                }
                return;
            }
            case 4: {
                if (Q[15] == 10) {
                    if (p2.B == 13 && p2.x > -134348800) {
                        p2.x = -134348800;
                    }
                    if (Math.abs(p2.w - 88473600) + Math.abs(p2.x - 38666240) < 19660800) {
                        n = (byte)15;
                    }
                }
                if (Q[30] == 10) {
                    if (p2.B == 29 && p2.x < 108134400) {
                        p2.x = 108134400;
                    }
                    if (Math.abs(p2.w) + Math.abs(p2.x - 108134400) < 19660800) {
                        n = (byte)30;
                    }
                    return;
                }
                if (I[2] == 0 && Math.abs(p2.w - 0x430000) + Math.abs(p2.x - 655360) < 19660800) {
                    n = (byte)-1;
                }
                return;
            }
            case 5: {
                if (Q[18] != 10) break;
                if ((p2.B == 13 || p2.B == 23) && p2.w > 68812800) {
                    p2.w = 68812800;
                }
                if (Math.abs(p2.w + 0xFA0000) + Math.abs(p2.x - 59441152) + Math.abs(p2.y - 0x2CC0000) < 19660800) {
                    n = (byte)18;
                }
                return;
            }
            case 6: {
                if (I[2] != 0) break;
                if (Math.abs(p2.w - 0x4B00000) + Math.abs(p2.x - 274595840) + Math.abs(p2.y - 65536000) < 19660800) {
                    n = (byte)-1;
                }
                return;
            }
            case 8: {
                if (I[2] != 0) break;
                if (Math.abs(p2.w - 39321600) + Math.abs(p2.x + 472514560) < 19660800) {
                    n = (byte)-1;
                }
                return;
            }
            case 9: {
                if (I[2] == 0 && Math.abs(p2.w - 77987840) + Math.abs(p2.x + 373555200) < 19660800) {
                    n = (byte)-1;
                }
                if (Q[44] == 10) {
                    if (p2.B == 45 && p2.x < -522649600) {
                        p2.x = -522649600;
                    }
                    if (Math.abs(p2.w + 0x8D0000) + Math.abs(p2.x + 530186240) < 19660800) {
                        n = (byte)44;
                    }
                }
                if (b == 0) break;
                if (Math.abs(p2.w + 29818880) + Math.abs(p2.x + 294256640) < 19660800) {
                    n = (byte)100;
                }
                return;
            }
            case 10: {
                if (I[2] == 0 && Math.abs(p2.w) + Math.abs(p2.x - 77660160) < 19660800) {
                    n = (byte)-1;
                }
                if (I[5] == 0 && Math.abs(p2.w - 176291840) + Math.abs(p2.x + 265420800) < 19660800) {
                    n = (byte)-2;
                }
                if (I[8] == 0 && Math.abs(p2.w + 176291840) + Math.abs(p2.x + 265420800) < 19660800) {
                    n = (byte)-3;
                }
                if (Q[42] == 10) {
                    if (p2.B == 41 && p2.w < -104857600) {
                        p2.w = -104857600;
                    }
                    if (Math.abs(p2.w + 28835840) + Math.abs(p2.x - 933888000) < 19660800) {
                        n = (byte)42;
                    }
                }
                if (Q[45] != 10) break;
                if (p2.B == 41 && p2.x > 792985600) {
                    p2.x = 792985600;
                }
                if (Math.abs(p2.w - 206438400) + Math.abs(p2.x - 737280000) < 19660800) {
                    n = (byte)45;
                }
                return;
            }
            case 11: {
                int n2 = 0;
                while (n2 < 11) {
                    if ((I[2 + n2 * 3] == 0 || I[2 + n2 * 3] == -1) && Math.abs(p2.w - (aM[n2 * 3] << 16)) + Math.abs(p2.x - (aM[n2 * 3 + 1] << 16)) + Math.abs(p2.y - (aM[n2 * 3 + 2] << 16)) < 19660800) {
                        n = (byte)(-(n2 + 1));
                    }
                    ++n2;
                }
                if (n == 0) {
                    n2 = 5;
                    while (n2 < 10) {
                        if ((I[2 + n2 * 3] == 0 || I[2 + n2 * 3] == 1) && Math.abs(p2.w - (aM[n2 * 3 + 15] << 16)) + Math.abs(p2.x - (aM[n2 * 3 + 1 + 15] << 16)) + Math.abs(p2.y - (aM[n2 * 3 + 2 + 15] << 16)) < 19660800) {
                            n = (byte)n2;
                        }
                        ++n2;
                    }
                }
                if (Q[65] == 10 && p2.B == 39 && p2.w > 128450560) {
                    p2.w = 128450560;
                }
                if ((b & 1) == 0 && Math.abs(p2.w - 30277632) + Math.abs(p2.x + 0x11C0000) + Math.abs(p2.y - 660471808) < 19660800) {
                    n = (byte)64;
                }
                if ((b & 2) != 0 || Math.abs(p2.w + 29294592) + Math.abs(p2.x + 39714816) + Math.abs(p2.y - 660471808) >= 19660800) break;
                n = (byte)65;
            }
        }
    }

    private static int a(short[] sArray, short[] sArray2, int n2, int n3, h h2) {
        int n4 = (h2.l >> 16) - (sArray[sArray2[n2]] + sArray[sArray2[n2 + 1]] + sArray[sArray2[n2 + 2]]) / 3;
        int n5 = (h2.m >> 16) - (sArray[sArray2[n2] + 1] + sArray[sArray2[n2 + 1] + 1] + sArray[sArray2[n2 + 2] + 1]) / 3;
        if ((n5 = (int)(65536L * (long)(n4 * n4 + n5 * n5) >> 28)) > 255) {
            n5 = 255;
        }
        if ((n3 += 255 - n5) > 255) {
            n3 = 255;
        }
        return n3;
    }

    static final boolean t() {
        if (r.y >= 12) {
            v.n = (byte)29;
            v.h = true;
            r.d = true;
            return true;
        }
        r.D[r.y - 1] = r.C;
        r.y = (byte)(r.y + 1);
        if (p && (r.y == 6 || r.y == 7)) {
            r.y = (byte)8;
        }
        if (r.A < r.y) {
            r.A = r.y;
        }
        f.b(true, false);
        v.h = true;
        r.d = true;
        v.l = true;
        v.t = 0;
        f.g();
        v.t = 0;
        f.b(r.y);
        v.b();
        v.n = (byte)2;
        v.l = false;
        v.h = false;
        r.d = false;
        return false;
    }

    static final boolean u() {
        boolean bl = false;
        if (X == bg[0]) {
            if (r.y == 6) {
                if (Math.abs(-345178112 - ab[0]) + Math.abs(-1060110336 - ab[1]) < 32768000) {
                    f.t();
                }
                return false;
            }
            if (r.y == 7) {
                if (Math.abs(-967966720 - ab[0]) + Math.abs(-452198400 - ab[1]) < 32768000) {
                    f.t();
                }
                return false;
            }
            if (!p) {
                bl = f.t();
            } else {
                r.M = (byte)2;
            }
        }
        return bl;
    }

    static void v() {
        if (a < m.length && f.i[0].B == m[a]) {
            an = (byte)(an + 1);
            a = (byte)(a + 1);
        }
    }

    public static final void w() {
        c[] cArray = g;
        h h2 = null;
        h[] hArray = e;
        int n2 = 0;
        while (n2 < Y) {
            block33: {
                int n3;
                int n4;
                int n5;
                h h3;
                c c2;
                block35: {
                    block34: {
                        c2 = cArray[n2];
                        if (c2.c - c2.o != 2 || Q[n2] == 10) break block33;
                        h3 = hArray[c2.o];
                        if (h3.s > 2 && h3.s < 7) break block34;
                        if (h3.s <= 33 || h3.s >= 38) break block33;
                        if (h3.s == 34) {
                            h3 = hArray[c2.o];
                            h2 = hArray[c2.o + 1];
                        }
                        if (h3.s == 35) {
                            h2 = hArray[c2.o];
                            h3 = hArray[c2.o + 1];
                        }
                        if (h3.s == 36) {
                            h2 = hArray[c2.o];
                            h3 = hArray[c2.o + 1];
                        }
                        if (h3.s == 37) {
                            h3 = hArray[c2.o];
                            h2 = hArray[c2.o + 1];
                        }
                        break block35;
                    }
                    if (hArray[c2.o].s == 3 || hArray[c2.o].s == 5) {
                        h2 = hArray[c2.o + 1];
                        h3 = hArray[c2.o];
                    } else {
                        h3 = hArray[c2.o + 1];
                        h2 = hArray[c2.o];
                    }
                }
                if (h2.s == 34 || h2.s == 35) {
                    n5 = h2.m;
                    n4 = 2;
                } else if (h2.s > 10) {
                    n5 = h2.l;
                    n4 = 2;
                } else {
                    n5 = h2.n;
                    n4 = 1;
                }
                if (f.a(c2)) {
                    if ((n5 -= 0x140000) >> 16 < bb[n2] - n4 * 300) {
                        n3 = n5 = (bb[n2] << 16) - n4 * 19660800;
                        n4 = n5 + n4 * 0x960000;
                    } else {
                        n3 = n5;
                        n4 = n3 + n4 * 0x960000;
                    }
                } else if ((n5 += 0x140000) >> 16 > bb[n2] - n4 * 150) {
                    n3 = n5 = (bb[n2] << 16) - n4 * 0x960000;
                    n4 = n5 + n4 * 0x960000;
                } else {
                    n3 = n5;
                    n4 = n3 + n4 * 0x960000;
                }
                if (h2.s == 34 || h2.s == 35) {
                    h2.i = n3;
                    h2.f = n4;
                    h2.m = n5;
                    n5 = h3.m;
                    n4 = 2;
                } else if (h2.s > 10) {
                    h2.h = n3;
                    h2.e = n4;
                    h2.l = n5;
                    n5 = h3.l;
                    n4 = 2;
                } else {
                    h2.j = n3;
                    h2.g = n4;
                    h2.n = n5;
                    n5 = h3.n;
                    n4 = 1;
                }
                if (Q[n2] >= 0) {
                    f.Q[n2] = 0;
                }
                if (f.a(c2)) {
                    if ((n5 += 0x140000) >> 16 > bb[n2]) {
                        n3 = n5 = bb[n2] << 16;
                        n4 = n5 + n4 * 0x960000;
                    } else {
                        n3 = n5;
                        n4 = n3 + n4 * 0x960000;
                    }
                } else if ((n5 -= 0x140000) >> 16 < bb[n2] - n4 * 150) {
                    n3 = n5 = (bb[n2] << 16) - n4 * 0x960000;
                    n4 = n5 + n4 * 0x960000;
                    if (Q[n2] >= 0) {
                        f.Q[n2] = 1;
                    }
                } else {
                    n3 = n5;
                    n4 = n3 + n4 * 0x960000;
                }
                if (h2.s == 34 || h2.s == 35) {
                    h3.i = n3;
                    h3.f = n4;
                    h3.m = n5;
                } else if (h2.s > 10) {
                    h3.h = n3;
                    h3.e = n4;
                    h3.l = n5;
                } else {
                    h3.j = n3;
                    h3.g = n4;
                    h3.n = n5;
                }
            }
            ++n2;
        }
    }

    static final void x() {
        if (!f.i[0].k && (aq = (short)(aq + 2)) >= 17) {
            aq = 0;
            f.i[0].s = (short)(f.i[0].s + 1);
            if (f.i[0].s > 100) {
                f.i[0].s = (short)100;
            }
        }
    }

    private static void g(p p2) {
        p2.z = p2.m == -1 ? (byte)(p2.z + bh[p2.M == 0 ? aj : (int)p2.O]) : (byte)(p2.z + bh[3]);
        if (p2.z > 15) {
            p2.z = (byte)15;
        }
    }

    static final void y() {
        if (bi > 0) {
            bi = (byte)(bi - 1);
            if ((aC = (byte)(aC + 1)) >= 4) {
                aC = (byte)4;
            }
            if (aj == 1 && ap[5] != null) {
                aC = 0;
            }
            if (aj == 3 && ap[7] != null) {
                aC = 0;
            }
        }
    }

    private static void k(int n2) {
        r.C = 0;
        G = 0;
        v.k = 0;
        v.d = 0;
        v.v = (byte)5;
        v.r = 0;
        v.j = 0;
        v.p = false;
        bz = 0;
        r.I = 5;
        if (r.b != null) {
            int n3 = r.b.e.length;
            int n4 = 0;
            while (n4 < n3) {
                r.b.e[n4] = 0;
                r.b.d[n4] = 0;
                ++n4;
            }
        }
        F = (byte)-1;
        z = (byte)-1;
        n = 0;
        an = 0;
        a = 1;
        r.k = 0;
        aY = 0;
        r.F = 0;
        r.K = 0;
        M = 0;
        short s2 = (short)i.length;
        aZ = s2;
        short s3 = (short)(s2 + N);
        bD = s3;
        bs = (short)(s3 + 15);
        if (n2 != 0) {
            u.c();
        }
        J = false;
        bF = 0;
        ad = 0;
        ai = new int[3];
        bi = 0;
        ak = (short)255;
        E = 0;
        aq = 0;
    }

    public static final void c(int n2) {
        r.M = 0;
        r.J = false;
        r.I = 5;
        r.e = false;
        v.l = true;
        v.t = 0;
        g = null;
        v.i.b(10);
        f = null;
        v.i.b(20);
        i = null;
        v.i.b(40);
        d = null;
        v.i.b(50);
        e = null;
        v.i.b(60);
        ai = null;
        bE = null;
        ai = new int[3];
        ac = new int[50][13];
        bE = new int[15][6];
        f.O();
        v.i.b(65);
        f.i(n2);
        v.i.b(70);
        f.i[0].F = 1;
        f.Q();
        f.P();
        v.i.b(80);
        f.N();
        v.i.b(90);
        f.J();
        f.k(n2);
        v.i.b(100);
        f.a(true, false);
        v.i.b(101);
        r.y = (byte)n2;
        if (v.g) {
            n2 = 1;
            while (n2 < 7) {
                f.l[n2] = aQ[n2];
                f.k[n2] = aP[n2];
                f.by[n2] = 1;
                ++n2;
            }
        }
        if (p) {
            u.e();
            if (!k.a) {
                r.b.e[1] = 1;
                k.h = false;
                r.J = true;
            }
        }
        v.l = false;
        r.d = false;
        v.h = false;
    }

    static final void z() {
        if ((bk = (short)(bk + 6)) >= 360) {
            bk = (short)(bk - 360);
        }
    }

    /*
     * WARNING - void declaration
     */
    static final void b(boolean bl, boolean n2) {
        int n3;
        if (n3 != 0) {
            o.a[0] = (byte)x.c;
            o.a[1] = r.g ? (byte)1 : 0;
            o.a[2] = r.r ? (byte)0 : 1;
            o.a[3] = r.h ? (byte)1 : 0;
            o.a[11] = r.E;
            o.a[12] = r.n ? (byte)0 : 1;
            o.a[13] = r.m ? (byte)0 : 1;
            o.a[15] = r.H ? (byte)1 : 0;
            o.a[16] = r.L ? (byte)1 : 0;
        }
        o.a[19] = (byte)r.A;
        if (o.a[19] > 15) {
            o.a[19] = 15;
        }
        if (bl) {
            void var0_7;
            void var0_3;
            o.a[17] = r.y;
            o.a[18] = q.a;
            o.a[20] = r.j;
            o.a[21] = r.h ? (byte)1 : 0;
            int n4 = 1;
            int n5 = 22 + 18 * (r.y - 1);
            o.a[n5] = q.a;
            o.a[++var0_2] = 0;
            n3 = 0;
            while (n3 < 7) {
                void var0_2;
                void v0 = var0_2;
                o.a[v0] = (byte)(o.a[v0] | (by[n3] == 0 ? 0 : n4));
                n4 <<= 1;
                ++n3;
            }
            ++var0_3;
            n3 = 0;
            while (n3 < 7) {
                void var0_4;
                o.a[var0_4] = l[n3];
                ++var0_4;
                ++n3;
            }
            n3 = 0;
            while (n3 < 7) {
                void var0_5;
                o.a[var0_5] = k[n3];
                ++var0_5;
                ++n3;
            }
            o.a[var0_5] = bz;
            o.a[++var0_6] = (byte)aj;
            ++var0_7;
            n3 = 0;
            while (n3 < r.D.length) {
                o.a[var0_8] = (byte)(r.D[n3] >> 8 & 0xFF);
                o.a[var0_8 + true] = (byte)r.D[n3];
                var0_8 += 2;
                ++n3;
            }
        }
        o.c = true;
        o.b();
    }

    public static final void A() {
        f.a(e[z], Z, aa, X);
    }

    public static final void B() {
        if (bt > 0) {
            bt = (byte)(bt - 1);
        }
    }

    static final void a(h h2, int n2, int n3, int n4) {
        int[] nArray = aG;
        int[] nArray2 = aI;
        g.a(ai, g.a(n2, 10), g.a(n3, 10));
        nArray2[0] = h2.l + ai[0];
        nArray2[1] = h2.m + ai[1];
        nArray2[2] = h2.n + ai[2];
        nArray[0] = 0;
        nArray[1] = n4;
        nArray[2] = 0x7F00 | bw[1];
        nArray[3] = bx[1];
        int n5 = bu[1] << 8 | 3;
        if (aj == 5) {
            n5 = bu[1] << 8 | 4;
        }
        nArray[4] = n5;
        nArray[5] = n2 << 16 | n3;
        g.a(nArray2, ai, nArray);
    }

    static final void d(p p2) {
        int[] nArray = aG;
        int[] nArray2 = aI;
        g.a(ai, g.a(p2.C, (int)p2.z), g.a(p2.D, (int)p2.z));
        f.g(p2);
        if (p2.M == 3) {
            p2.j = (byte)-1;
            p2.L = (byte)(2 + (p2.u & 1));
        }
        nArray2[0] = p2.w + ai[0];
        nArray2[1] = p2.x + ai[1];
        nArray2[2] = p2.y + 0x230000 + ai[2];
        f.b(p2);
        nArray[0] = p2.O == 4 ? 1 : 0;
        nArray[1] = p2.B;
        nArray[2] = p2.n << 8 | bw[p2.O];
        nArray[3] = bx[p2.O];
        int n2 = bu[p2.O] << 8 | 3;
        if (aj == 5) {
            n2 = bu[p2.O] << 8 | 4;
        }
        nArray[4] = n2;
        nArray[5] = p2.C << 16 | p2.D;
        g.a(nArray2, ai, nArray);
        if (p2.O == 2) {
            g.a(ai, g.a(p2.C, p2.z + 3), g.a(p2.D, p2.z + 3));
            g.a(nArray2, ai, nArray);
            g.a(ai, g.a(p2.C, p2.z + 3), g.a(p2.D, p2.z + 3));
            g.a(nArray2, ai, nArray);
        }
    }

    public static final void C() {
        if (aj == 0 && f.i[0].m == -1) {
            return;
        }
        if (bt == 0 && aC == 0 && bi == 0) {
            int n2;
            p p2 = i[0];
            if (p2.m == -1) {
                if (aj != 0) {
                    boolean bl;
                    n2 = aj;
                    if (l[n2] == 0) {
                        if (k[n2] == 0) {
                            bl = false;
                        } else {
                            if (aQ[n2] > k[n2]) {
                                f.l[n2] = k[n2];
                                f.k[n2] = 0;
                            } else {
                                int n3 = n2;
                                k[n3] = (byte)(k[n3] - aQ[n2]);
                                f.l[n2] = aQ[n2];
                            }
                            bi = (byte)20;
                            bl = false;
                        }
                    } else {
                        int n4 = n2;
                        l[n4] = (byte)(l[n4] - 1);
                        bl = true;
                    }
                    if (!bl) {
                        return;
                    }
                }
            } else {
                p2 = i[f.i[0].m];
            }
            int n5 = aj;
            if (p2.m != -1) {
                n5 = 3;
            }
            r.f(n5);
            bt = r[n5];
            g.a(ai, g.a(Z, (int)f.i[0].z), g.a(aa, (int)f.i[0].z));
            f.g(i[0]);
            bC = (byte)(bC + (-Math.abs(aV.nextInt() & 0xF) - 16));
            if (bC < -40) {
                bC = (byte)-40;
            }
            if (bC > 40) {
                bC = (byte)40;
            }
            n2 = 1;
            if (aj != 4 && (aV.nextInt() & 1) == 0) {
                n2 = -1;
            }
            if ((bB = (byte)(bB + n2 * ((aV.nextInt() & 0xF) + 16))) < -70) {
                bB = (byte)-70;
            }
            if (bB > 70) {
                bB = (byte)70;
            }
            int[] nArray = aG;
            aG[0] = n5 == 4 ? 1 : 0;
            nArray[1] = f.i[0].B;
            nArray[2] = p2.n << 8 | bw[n5];
            nArray[3] = bx[n5];
            int n6 = bu[n5] << 8 | 3;
            if (n5 == 5) {
                n6 = bu[n5] << 8 | 4;
            }
            nArray[4] = n6;
            nArray[5] = Z << 16 | aa;
            g.a(ab, ai, nArray);
            if (n5 == 2) {
                g.a(ai, g.a(Z, f.i[0].z + 3), g.a(aa, f.i[0].z + 3));
                g.a(ab, ai, nArray);
                g.a(ai, g.a(Z, f.i[0].z + 3), g.a(aa, f.i[0].z + 3));
                g.a(ab, ai, nArray);
            }
            bN = p2.w;
            bO = p2.x;
            bP = p2.y;
            v = true;
        }
    }

    public static final void D() {
        if (bB > 0 && (bB = (byte)(bB - 5)) < 0) {
            bB = 0;
        }
        if (bB < 0 && (bB = (byte)(bB + 5)) > 0) {
            bB = 0;
        }
        if (bC > 0 && (bC = (byte)(bC - 5)) < 0) {
            bC = 0;
        }
        if (bC < 0 && (bC = (byte)(bC + 5)) > 0) {
            bC = 0;
        }
    }

    public static final void e(p p2) {
        if (p2.z > 0) {
            p2.z = (byte)(p2.z - 1);
        }
    }

    static final void E() {
        if (aC > 0 && bi == 0 && (aC = (byte)(aC - 1)) == 4) {
            aj = aD;
        }
    }

    public static final void F() {
        Object object;
        h[] hArray = e;
        p[] pArray = i;
        int n2 = 0;
        while (n2 < N) {
            object = hArray[n2];
            if (((h)object).s == 29) {
                ((h)object).o += b;
                if (((h)object).o > 359) {
                    ((h)object).o -= 360;
                }
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < ah) {
            int n3;
            int n4;
            int n5;
            object = pArray[n2];
            if (!((p)object).k && ((p)object).y > 111411200 && ((p)object).y < 0x7D00000 && ((p)object).w > -137625600 && ((p)object).w < 275251200 && (n5 = (n4 = (((p)object).w >> 16) - 1800) * n4 + (n3 = (((p)object).x >> 16) + 3300) * n3) < 15210000) {
                int n6 = 0x40000000;
                int n7 = 0;
                while (n6 != 0) {
                    int n8 = n7 | n6;
                    n7 >>= 1;
                    if (n5 >= n8) {
                        n5 -= n8;
                        n7 |= n6;
                    }
                    n6 >>= 2;
                }
                if (n7 < 30 || ((p)object).w > 0x7080000) {
                    ((p)object).k = true;
                    ((p)object).L = (byte)7;
                    ((p)object).j = 0;
                    ((p)object).s = (short)-100;
                    f.a((p)object, true);
                } else {
                    ((p)object).g[0] = ((p)object).g[0] - (n4 << 16) / n7 * (3900 - n7 >> 7);
                    ((p)object).g[1] = ((p)object).g[1] - (n3 << 16) / n7 * (3900 - n7 >> 7);
                }
            }
            ++n2;
        }
    }

    static final void d(int n2) {
        p p2 = i[0];
        p[] pArray = i;
        if (r.y == 7 || r.y == 6) {
            int n3 = 0;
            while (n3 < ah) {
                if (pArray[n3].M == 3) {
                    p p3 = pArray[n3];
                    if (p3.m == -1 && Math.abs(p3.w - p2.w >> 16) + Math.abs(p3.x - p2.x >> 16) + Math.abs(p3.y - p2.y >> 16) < 400) {
                        p2.m = (byte)n3;
                        p3.m = 0;
                        p3.N = false;
                        p2.N = false;
                        aY = (byte)15;
                        return;
                    }
                }
                ++n3;
            }
        }
    }

    static final void G() {
        if ((bn -= 2) < 180) {
            bn = 180;
        }
    }

    static final void H() {
        if ((bn += 2) > 359) {
            bn = 359;
        }
    }

    static final void e(int n2) {
        bI = true;
        if ((bl += n2 + 2) > 5 << n2) {
            bl = 5 << n2;
        }
    }

    static final void f(int n2) {
        bH = true;
        if (r.r) {
            bm -= n2 + 1;
        }
        if (bm < -5 << n2) {
            bm = -5 << n2;
            return;
        }
        if ((aa -= n2) < 0) {
            aa += 360;
        }
    }

    static final void g(int n2) {
        bH = true;
        if (r.r) {
            bm += n2 + 1;
        }
        if (bm > 5 << n2) {
            bm = 5 << n2;
            return;
        }
        if ((aa += n2) > 359) {
            aa -= 360;
        }
    }

    static final void h(int n2) {
        bI = true;
        if ((bl -= n2 + 2) < -5 << n2) {
            bl = -5 << n2;
        }
    }

    static void f(p p2) {
        p2.p = 0;
        p2.q = 0;
        p2.k = false;
        p2.N = true;
        p2.i = true;
        p2.P = false;
        p2.s = H[p2.M];
        p2.a = 0;
        p2.L = 0;
        p2.j = 0;
        p2.h = 0;
        p2.l = (byte)-1;
    }

    static void I() {
        int n2 = 1;
        while (n2 < 7) {
            f.by[n2] = 0;
            f.l[n2] = 0;
            f.k[n2] = 0;
            ++n2;
        }
        aj = 0;
    }
}

