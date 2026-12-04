/*
 * Decompiled with CFR 0.152.
 */
public final class u {
    private static boolean b;
    static boolean a;
    private static short c;
    private static short d;
    private static short e;
    private static byte f;
    private static short[][] g;
    private static short h;

    static {
        f = (byte)-1;
        a = false;
        h = 0;
        d = 0;
        b = false;
    }

    private static final void a(boolean bl, boolean bl2) {
        p[] pArray = f.i;
        int n2 = 1;
        while (n2 < f.i.length) {
            if (!pArray[n2].k) {
                pArray[n2].N = bl2;
            }
            ++n2;
        }
    }

    private static final void a(int n2, boolean bl, boolean bl2) {
        f.i[n2].N = bl2;
    }

    private static boolean a(byte n2, short[] sArray) {
        switch (n2) {
            case 97: {
                f.ab[0] = sArray[1] << 16;
                f.ab[1] = sArray[2] << 16;
                f.ab[2] = sArray[3] << 16;
                f.Z = sArray[4];
                f.aa = sArray[5];
                g.a();
                break;
            }
            case 98: {
                p p2 = f.i[sArray[1]];
                f.i[sArray[1]].w = sArray[2] << 16;
                p2.x = sArray[3] << 16;
                p2.y = sArray[4] << 16;
                f.ai[0] = 0;
                f.ai[1] = 0;
                f.ai[2] = 0;
                p2.g[0] = 0;
                p2.g[1] = 0;
                p2.g[2] = 0;
                g.a(p2);
                break;
            }
            case 99: {
                n2 = f.e.length;
                int n3 = 0;
                while (n3 < n2) {
                    if (f.e[n3].s == sArray[1]) {
                        if (sArray[2] == 0) {
                            f.e[n3].l += sArray[3] << 16;
                        }
                        if (sArray[2] == 1) {
                            f.e[n3].m += sArray[3] << 16;
                        }
                        if (sArray[2] == 2) {
                            f.e[n3].n += sArray[3] << 16;
                        }
                    }
                    ++n3;
                }
                break;
            }
            case 100: {
                if (r.y != 16) {
                    f.u();
                    return false;
                }
                f.i();
                break;
            }
            case 101: {
                p p3 = f.i[sArray[1]];
                f.i[sArray[1]].k = false;
                p3.N = true;
                p3.s = f.H[p3.M];
                p3.L = 0;
                p3.i = true;
                break;
            }
            case 102: {
                if (r.y == 16) {
                    if ((f.aa += sArray[1]) < 0) {
                        f.aa += 360;
                    }
                    if (f.aa > 359) {
                        f.aa -= 360;
                    }
                    f.ab[0] = f.e[sArray[3]].l;
                    f.ab[1] = f.e[sArray[3]].m;
                    f.ab[2] = f.e[sArray[3]].n;
                    f.ab[0] = f.ab[0] + g.d[f.aa] * sArray[2];
                    f.ab[1] = f.ab[1] + g.a[f.aa] * sArray[2];
                    break;
                }
                f.a(f.T, f.X);
                f.a(f.u);
                break;
            }
            case 103: {
                f.a(sArray[1] << 16, sArray[2] << 16, sArray[3] << 16, (byte)sArray[4], (short)((byte)sArray[5]));
                break;
            }
            case 104: {
                c c2 = f.g[sArray[1]];
                int n4 = c2.o;
                while (n4 < c2.c) {
                    if (f.e[n4].s == sArray[2]) {
                        f.e[n4].t = false;
                    }
                    ++n4;
                }
                break;
            }
            case 105: {
                n2 = f.e.length;
                int n5 = 0;
                while (n5 < n2) {
                    if (f.e[n5].s == sArray[1]) {
                        f.e[n5].t = false;
                    }
                    ++n5;
                }
                break;
            }
            case 106: {
                b = true;
                d = sArray[1];
                c = (short)(sArray[2] + h);
                break;
            }
            case 107: {
                p p4 = f.i[0];
                if (sArray[1] == 0) {
                    if ((f.Z += sArray[2]) >= 360) {
                        f.Z -= 360;
                    }
                    if (f.Z >= 0) break;
                    f.Z += 360;
                    break;
                }
                if ((f.aa += sArray[2]) >= 360) {
                    f.aa -= 360;
                }
                if (f.aa < 0) {
                    f.aa += 360;
                }
                p4.E[0] = -g.d[f.aa];
                p4.E[1] = -g.a[f.aa];
                break;
            }
            case 108: {
                switch (sArray[1]) {
                    case 0: {
                        f.ab[0] = f.ab[0] + (int)((long)(-g.d[f.aa]) * (long)(-g.d[f.Z]) >> 16) * sArray[2];
                        f.ab[1] = f.ab[1] + (int)((long)(-g.a[f.aa]) * (long)(-g.d[f.Z]) >> 16) * sArray[2];
                        f.ab[2] = f.ab[2] + -g.a[f.Z] * sArray[2];
                        break;
                    }
                    case 1: {
                        f.ab[0] = f.ab[0] - g.a[f.aa] * sArray[2];
                        f.ab[1] = f.ab[1] - g.d[f.aa] * sArray[2];
                        break;
                    }
                    case 2: {
                        f.ab[2] = f.ab[2] + (sArray[2] << 16);
                        break;
                    }
                    case 3: {
                        f.ab[0] = f.ab[0] + (sArray[2] << 16);
                        break;
                    }
                    case 4: {
                        f.ab[1] = f.ab[1] + (sArray[2] << 16);
                        break;
                    }
                    case 5: {
                        f.ab[2] = f.ab[2] + (sArray[2] << 16);
                    }
                }
                break;
            }
            case 109: {
                n2 = 0;
                while (n2 < f.ah) {
                    if (f.i[n2].B == sArray[1] && f.i[n2].M == sArray[2]) {
                        f.i[n2].w += sArray[3] << 16;
                    }
                    n2 = n2 + 1;
                }
                break;
            }
            case 110: {
                l.b = (short)(l.b + sArray[1]);
                if (l.b > 256) {
                    l.b = (short)256;
                }
                if (l.b >= 0) break;
                l.b = 0;
                break;
            }
            case 111: {
                q.a(f.i[sArray[1]], sArray[2] << 16, sArray[3] << 16, 45, 0);
                if (f.i[sArray[1]].M != 4) break;
                f.i[sArray[1]].c = false;
                break;
            }
            case 112: {
                v.p = true;
                break;
            }
            case 113: {
                f.ak = sArray[1] == 0 ? sArray[2] : (short)(f.ak + sArray[2]);
                if (f.ak < 0) {
                    f.ak = 0;
                }
                if (f.ak <= 255) break;
                f.ak = (short)255;
                break;
            }
            case 114: {
                f = (byte)sArray[1];
                e = sArray[2];
                a = false;
                break;
            }
            case 115: {
                f.e();
                break;
            }
            case 116: {
                if (sArray[1] > 0) {
                    u.a(false, true);
                    break;
                }
                u.a(true, false);
                break;
            }
            case 117: {
                if (sArray[2] > 0) {
                    u.a(sArray[1], false, true);
                    break;
                }
                u.a(sArray[1], true, false);
                break;
            }
            case 118: {
                n2 = f.g[sArray[1]].o;
                while (n2 < f.g[sArray[1]].c) {
                    f.e[n2].t = !f.e[n2].t;
                    ++n2;
                }
                break;
            }
            case 119: {
                f.Q[sArray[1]] = (byte)sArray[3];
                n2 = f.g[sArray[1]].o;
                while (n2 < f.g[sArray[1]].c) {
                    f.e[n2].n = f.e[n2].s == 3 ? (f.e[n2].n += sArray[2] << 16) : (f.e[n2].n -= sArray[2] << 16);
                    ++n2;
                }
                break;
            }
            case 120: {
                if (sArray[1] == -40) {
                    int n6 = Math.abs(sArray[2]);
                    int n7 = 1;
                    int n8 = 1;
                    while (n8 < f.ah) {
                        p p5 = f.i[n8];
                        if (!p5.k && p5.K == n6) {
                            boolean bl = false;
                            if (sArray[3] == 0 && p5.w > sArray[4] << 16) {
                                bl = true;
                            }
                            if (sArray[3] == 1 && p5.x > sArray[4] << 16) {
                                bl = true;
                            }
                            if (sArray[3] == 2 && p5.y > sArray[4] << 16) {
                                bl = true;
                            }
                            if (bl) {
                                n7 = (byte)(-n7);
                                p5.D = (short)(p5.D + n7 * 9);
                                if (p5.D > 359) {
                                    p5.D = (short)(p5.D - 360);
                                }
                                if (p5.D < 0) {
                                    p5.D = (short)(p5.D + 360);
                                }
                                p5.E[0] = -g.d[p5.D];
                                p5.E[1] = -g.a[p5.D];
                            }
                        }
                        ++n8;
                    }
                    break;
                }
                if (sArray[1] == -30) {
                    int n9 = Math.abs(sArray[2]);
                    int n10 = 1;
                    while (n10 < f.ah) {
                        p p6 = f.i[n10];
                        if (!p6.k && p6.K == n9) {
                            boolean bl = false;
                            if (sArray[3] == 0 && p6.w > sArray[4] << 16) {
                                bl = true;
                            }
                            if (sArray[3] == 1 && p6.w < sArray[4] << 16) {
                                bl = true;
                            }
                            if (sArray[3] == 2 && p6.x > sArray[4] << 16) {
                                bl = true;
                            }
                            if (sArray[3] == 3 && p6.x < sArray[4] << 16) {
                                bl = true;
                            }
                            if (bl) {
                                p6.b[0] = -g.d[p6.D];
                                p6.b[1] = -g.a[p6.D];
                            }
                        }
                        ++n10;
                    }
                    break;
                }
                if (sArray[1] == -20) {
                    if (sArray[2] < 0) {
                        int n11 = Math.abs(sArray[2]);
                        int n12 = 1;
                        while (n12 < f.ah) {
                            p p7 = f.i[n12];
                            if (!p7.k && p7.K == n11) {
                                if (sArray[4] == 0) {
                                    p7.b[0] = -g.d[p7.D] * sArray[3];
                                    p7.b[1] = -g.a[p7.D] * sArray[3];
                                } else {
                                    p7.b[0] = -g.a[p7.D] * sArray[4];
                                    p7.b[1] = g.d[p7.D] * sArray[4];
                                }
                            }
                            ++n12;
                        }
                        break;
                    }
                    f.d(f.i[sArray[2]]);
                    break;
                }
                if (sArray[1] == -10) {
                    if (sArray[2] < 0) {
                        int n13 = Math.abs(sArray[2]);
                        int n14 = 1;
                        while (n14 < f.ah) {
                            p p8 = f.i[n14];
                            if (!(p8.k || p8.K != n13 || sArray[4] < 0 && p8.B != Math.abs(sArray[4]))) {
                                p8.P = true;
                                if (p8.A == 0) {
                                    f.d(p8);
                                    p8.A = f.r[p8.O];
                                }
                            }
                            ++n14;
                        }
                        break;
                    }
                    f.d(f.i[sArray[2]]);
                    break;
                }
                if (sArray[1] < 0) {
                    if (sArray[2] < 0) {
                        int n15 = Math.abs(sArray[2]);
                        int n16 = 1;
                        while (n16 < f.ah) {
                            if (f.i[n16].K == n15) {
                                f.a(f.i[n16], (byte)sArray[3], (byte)sArray[4]);
                            }
                            ++n16;
                        }
                        break;
                    }
                    f.a(f.i[sArray[2]], (byte)sArray[3], (byte)sArray[4]);
                    break;
                }
                if (sArray[2] < 0) {
                    int n17 = Math.abs(sArray[2]);
                    int n18 = 1;
                    while (n18 < f.ah) {
                        if (f.i[n18].K == n17 && f.i[n18].B == sArray[1]) {
                            f.a(f.i[n18], (byte)sArray[3], (byte)sArray[4]);
                        }
                        ++n18;
                    }
                    break;
                }
                f.a(f.i[sArray[2]], (byte)sArray[3], (byte)sArray[4]);
                break;
            }
            case 121: {
                f.a(f.T, f.X);
                f.a(f.u);
                NET_Lizard.b.repaint();
                NET_Lizard.b.serviceRepaints();
                break;
            }
            case 122: {
                if (sArray[1] < 0) {
                    v.h = true;
                    v.n = (byte)17;
                    r.d = true;
                    v.q = 0;
                }
                h = (short)(h + 1);
                a = false;
                return false;
            }
        }
        return true;
    }

    static final void a() {
        g = null;
    }

    static final void a(int n2) {
        String string = new String();
        string = string + 's';
        string = string + n2;
        byte[] byArray = o.d.b(string, -1);
        int n3 = 0;
        int n4 = 0;
        while (n4 < byArray.length) {
            if (byArray[n4] == 13) {
                n3 = (short)(n3 + 1);
            }
            ++n4;
        }
        g = new short[n3][];
        n4 = 0;
        int n5 = 1;
        int n6 = 0;
        while (n6 < n3) {
            int n7 = 1;
            int n8 = n4;
            while (n8 < byArray.length) {
                if (byArray[n8] == 13) break;
                if (byArray[n8] == 44) {
                    ++n7;
                }
                ++n8;
            }
            u.g[n6] = new short[n7 + 1];
            u.g[n6][0] = byArray[n4];
            n4 += 2;
            int n9 = 0;
            n8 = 0;
            n7 = 1;
            while (true) {
                if (byArray[n4] == 44 || byArray[n4] == 13) {
                    int n10 = 1;
                    int n11 = Math.abs(n9 - n8);
                    n8 = 0;
                    while (--n11 > 0) {
                        n10 *= 10;
                    }
                    n11 = n4 - n9;
                    int n12 = 0;
                    while (n12 < n9) {
                        if (byArray[n11 + n12] == 45) {
                            ++n12;
                            n5 = -1;
                        }
                        if (byArray[n11 + n12] < 48 || byArray[n11 + n12] > 57) {
                            ++n11;
                            --n12;
                        } else {
                            n8 += (byArray[n11 + n12] - 48) * n10;
                            n10 /= 10;
                        }
                        ++n12;
                    }
                    u.g[n6][n7] = (short)(n8 * n5);
                    n5 = 1;
                    ++n7;
                    n9 = -1;
                    n8 = -1;
                    if (byArray[n4] == 13) {
                        n4 += 2;
                        break;
                    }
                }
                if (byArray[n4] < 48 || byArray[n4] > 57) {
                    ++n8;
                }
                if (n8 == -1) {
                    n8 = 0;
                }
                n9 = (byte)(n9 + 1);
                ++n4;
            }
            ++n6;
        }
    }

    public static final void b() {
        if (f >= 0) {
            h[] hArray = f.e;
            p[] pArray = f.i;
            block0 : switch (f) {
                case 0: {
                    if (f.X != e) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 1: {
                    if (!pArray[u.e].k) break;
                    a = true;
                    f = (byte)-1;
                    int n2 = 0;
                    while (n2 < hArray.length) {
                        if (hArray[n2].s >= 120) {
                            hArray[n2].l = pArray[u.e].w;
                            hArray[n2].m = pArray[u.e].x;
                            hArray[n2].n = pArray[u.e].y;
                            hArray[n2].q = pArray[u.e].B;
                            break block0;
                        }
                        ++n2;
                    }
                    return;
                }
                case 2: {
                    e = (short)(e - 1);
                    if (e > 0) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 3: {
                    if (hArray[u.e].t) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 4: {
                    if (f.i[0].x >= e << 16) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 5: {
                    if (f.i[0].x <= e << 16) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 6: {
                    if (f.i[0].y <= e << 16) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 7: {
                    if (e != 0) break;
                    a = true;
                    f = (byte)-1;
                    return;
                }
                case 8: {
                    if (f.i[0].w <= e << 16) break;
                    a = true;
                    f = (byte)-1;
                }
            }
        }
    }

    static void c() {
        f = (byte)-1;
        a = true;
        h = 0;
        d = 0;
        c = 0;
        b = false;
    }

    public static final void d() {
        if (v.n == 10 || v.n == 17) {
            return;
        }
        if (!a || g == null) {
            return;
        }
        int n2 = g.length;
        if (d < 0) {
            d = 0;
            h = (short)(h + (g[h][2] + 1));
            b = false;
        }
        if (!b) {
            while (h < n2) {
                if (!u.a((byte)g[h][0], g[h])) {
                    f.i[0].B = f.i[0].B;
                    return;
                }
                if (b) break;
                if (f >= 0) {
                    h = (short)(h + 1);
                    break;
                }
                h = (short)(h + 1);
            }
        } else {
            int n3 = h + 1;
            while (n3 <= c) {
                u.a((byte)g[n3][0], g[n3]);
                ++n3;
            }
            d = (short)(d - 1);
        }
        if (h >= n2 - 1) {
            a = false;
        }
        g.a();
    }

    public static final void e() {
        while (a) {
            u.d();
            int n2 = 0;
            while (n2 < f.ah) {
                if (f.i[n2].M != 5) {
                    g.b(f.i[n2]);
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < f.ah) {
                y.a(f.i[n2]);
                ++n2;
            }
            g.c();
            f.a();
            f.B();
            f.E();
            f.y();
            f.D();
            f.z();
            f.F();
            f.l();
            f.w();
            f.b();
        }
    }
}

