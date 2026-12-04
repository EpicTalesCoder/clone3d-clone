/*
 * Decompiled with CFR 0.152.
 */
public final class q {
    private static byte b;
    static byte a;
    private static boolean c;

    static {
        c = true;
        a = 0;
        b = 0;
    }

    public static final void a(p p2) {
        if (c && !p2.k) {
            block0 : switch (p2.M) {
                case 1: {
                    switch (p2.K) {
                        case 1: 
                        case 2: 
                        case 3: 
                        case 4: {
                            if (f.p) {
                                if (r.I != 0) break block0;
                                q.c(p2);
                                break block0;
                            }
                            if ((r.y == 6 || r.y == 7) && p2.m == -1) {
                                p p3 = p2;
                                p[] pArray = f.i;
                                int n2 = 1;
                                while (n2 < f.ah) {
                                    if (pArray[n2].M == 3 && pArray[n2].m == -1 && Math.abs(pArray[n2].w - p3.w >> 16) + Math.abs(pArray[n2].x - p3.x >> 16) + Math.abs(pArray[n2].y - p3.y >> 16) < 400) {
                                        p3.m = (byte)n2;
                                        pArray[n2].m = p3.n;
                                        p3.N = false;
                                        break;
                                    }
                                    ++n2;
                                }
                            }
                            if (p2.m == -1) {
                                q.c(p2);
                            }
                        }
                        default: {
                            return;
                        }
                    }
                }
                case 2: {
                    q.c(p2);
                    return;
                }
                case 3: {
                    if (p2.m <= 0) break;
                    q.c(p2);
                }
            }
        }
    }

    public static final boolean a(p p2, int n2, int n3, int n4, int n5) {
        n2 = p2.w - n2 >> 16;
        n3 = p2.x - n3 >> 16;
        int n6 = n2 * n2 + n3 * n3;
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
        if (n8 == 0) {
            n8 = 1;
        }
        n2 = (-n2 << 16) / n8;
        n3 = (-n3 << 16) / n8;
        p2.E[0] = n2;
        p2.E[1] = n3;
        if (n8 > n4) {
            p2.b[0] = n2;
            p2.b[1] = n3;
            return true;
        }
        if (n8 < n5) {
            p2.b[0] = -n2;
            p2.b[1] = -n3;
            return true;
        }
        return false;
    }

    public static final void a() {
        c[] cArray = f.g;
        byte[] byArray = f.V;
        short[] sArray = f.W;
        h h2 = null;
        h h3 = null;
        h[] hArray = f.e;
        int n2 = f.V.length;
        e e2 = f.x[0];
        e e3 = f.x[1];
        p p2 = f.i[0];
        if (f.p && k.a) {
            p2 = f.i[f.ah - 1];
        }
        e2.j = p2.w;
        e2.k = p2.x;
        e2.l = p2.y;
        int n3 = 0;
        while (n3 < n2) {
            if (byArray[n3 + 4] != 0) {
                int n4;
                c c2 = cArray[byArray[n3 + 1]];
                byte by = f.f[c2.m[0]].c == byArray[n3 + 1] ? (byte)f.f[c2.m[0]].d : (byte)f.f[c2.m[0]].c;
                h h4 = hArray[byArray[n3]];
                e3.j = h4.l;
                e3.k = h4.m;
                e3.l = h4.n - 0x640000;
                int n5 = 0;
                if (!p2.k && q.a(e3, e2, (int)by, (int)p2.B)) {
                    n5 = 1;
                } else if (f.p) {
                    p2 = k.a ? f.i[0] : f.i[f.ah - 1];
                    e2.j = p2.w;
                    e2.k = p2.x;
                    e2.l = p2.y;
                    if (!p2.k && q.a(e3, e2, (int)by, (int)p2.B)) {
                        n5 = 1;
                    }
                }
                switch (byArray[n3 + 3]) {
                    case 0: {
                        if (n5 != 0 || f.z == byArray[n3]) {
                            byArray[n3 + 3] = 1;
                        }
                        if (byArray[n3 + 2] <= 0) break;
                        int n6 = n3 + 2;
                        byArray[n6] = (byte)(byArray[n6] - 1);
                        break;
                    }
                    case 1: {
                        if (byArray[n3 + 2] < 32) {
                            int n7 = n3 + 2;
                            byArray[n7] = (byte)(byArray[n7] + 1);
                        }
                        if (byArray[n3 + 2] != 32) break;
                        byArray[n3 + 3] = 127;
                        break;
                    }
                    default: {
                        if (n5 != 0) {
                            byArray[n3 + 3] = 127;
                            e3.j = p2.w;
                            e3.k = p2.x;
                            e3.l = p2.y;
                            p2.w = h4.l;
                            p2.x = h4.m;
                            p2.y = h4.n - 0x640000;
                            p2.D = (short)(359 - h4.p);
                            p2.C = sArray[n3 >> 4];
                            n4 = p2.E[0];
                            n5 = p2.E[1];
                            short s2 = p2.C;
                            short s3 = p2.D;
                            if (q.a(p2, e3.j, e3.k, 10) && q.b(p2, e3.j, e3.k, e3.l, 10)) {
                                f.a(h4, (int)p2.C, (int)p2.D, (int)by);
                                if (b == 0) {
                                    f.a(h4.l + -g.d[p2.D] * 155, h4.m + -g.a[p2.D] * 155, h4.n - 0x140000, (byte)3, (short)by);
                                }
                            }
                            p2.E[0] = n4;
                            p2.E[1] = n5;
                            h4.p = 359 - p2.D;
                            sArray[n3 >> 4] = p2.C;
                            p2.C = s2;
                            p2.D = s3;
                            p2.w = e3.j;
                            p2.x = e3.k;
                            p2.y = e3.l;
                        }
                        int n8 = n3 + 3;
                        byArray[n8] = (byte)(byArray[n8] - 1);
                        if (byArray[n3 + 3] != 1) break;
                        byArray[n3 + 3] = 0;
                    }
                }
                n5 = c2.e + c2.h >> 1;
                n4 = c2.o;
                while (n4 < c2.c) {
                    if (hArray[n4].s == 32) {
                        h2 = hArray[n4];
                    }
                    if (hArray[n4].s == 33) {
                        h3 = hArray[n4];
                    }
                    ++n4;
                }
                if (byArray[n3 + 2] < 17) {
                    h2.m = n5 + (byArray[n3 + 2] * 150 >> 4 << 16);
                    h3.m = n5 - (byArray[n3 + 2] * 150 >> 4 << 16);
                } else {
                    h4.n = c2.i + 0x2C0000 - ((byArray[n3 + 2] - 16) * 100 >> 4 << 16);
                    h4.q = h4.n < c2.i ? (short)by : (short)byArray[n3 + 1];
                }
            }
            n3 += 5;
        }
        if ((b = (byte)(b + 1)) > 1) {
            b = 0;
        }
    }

    private static int b(p p2) {
        p[] pArray = f.i;
        if (p2.K > 2) {
            int n2 = 0;
            while (n2 < pArray.length) {
                if (!pArray[n2].k && pArray[n2].K < 3 && q.a(p2, pArray[n2])) {
                    p2.l = (byte)n2;
                    break;
                }
                ++n2;
            }
        } else {
            int n3 = 1;
            while (n3 < pArray.length) {
                if (!pArray[n3].k && pArray[n3].K > 2 && q.a(p2, pArray[n3])) {
                    p2.l = (byte)n3;
                    break;
                }
                ++n3;
            }
        }
        return 0;
    }

    static final boolean a(p p2, e e2, int n2) {
        if (p2.B == n2) {
            return true;
        }
        int n3 = -1;
        e e3 = f.x[0];
        e e4 = f.x[1];
        e3.j = p2.w;
        e3.k = p2.x;
        e3.l = p2.y;
        e4.j = e2.j;
        e4.k = e2.k;
        e4.l = e2.l;
        short s2 = p2.B;
        while ((n3 = g.a(s2, e3, e4, n3)) != -1) {
            if (n2 == (s2 = f.f[n3].c == s2 ? f.f[n3].d : f.f[n3].c)) {
                return true;
            }
            if (f.Q[s2] != 1) continue;
            return false;
        }
        return false;
    }

    static final boolean a(p p2, p p3) {
        if (p2.B == p3.B) {
            return true;
        }
        int n2 = -1;
        e e2 = f.x[0];
        e e3 = f.x[1];
        e2.j = p2.w;
        e2.k = p2.x;
        e2.l = p2.y;
        if (p3.n == 0) {
            e3.j = f.ab[0];
            e3.k = f.ab[1];
            e3.l = f.ab[2];
        } else {
            e3.j = p3.w;
            e3.k = p3.x;
            e3.l = p3.y;
        }
        short s2 = p2.B;
        while ((n2 = g.a(s2, e2, e3, n2)) != -1) {
            if (p3.B == (s2 = f.f[n2].c == s2 ? f.f[n2].d : f.f[n2].c)) {
                return true;
            }
            if (f.Q[s2] != 1) continue;
            return false;
        }
        return false;
    }

    private static boolean a(e e2, e e3, int n2, int n3) {
        if (n2 == n3) {
            return true;
        }
        int n4 = -1;
        while ((n4 = g.a(n2, e2, e3, n4)) != -1) {
            if (n3 == (n2 = f.f[n4].c == n2 ? (int)f.f[n4].d : (int)f.f[n4].c)) {
                return true;
            }
            if (f.Q[n2] != 1) continue;
            return false;
        }
        return false;
    }

    private static void c(p p2) {
        p p3 = null;
        short s2 = 0;
        if (p2.l < 0) {
            q.b(p2);
        } else if (f.i[p2.l].k) {
            p2.l = (byte)-1;
            q.b(p2);
        }
        if (p2.l >= 0) {
            p3 = f.i[p2.l];
            s2 = q.a(p2, p3);
            if (p2.a < 2) {
                s2 &= !q.b(p2, p3) ? (short)1 : 0;
            }
        }
        p2.P = p2.a != 0;
        switch (p2.a) {
            case 0: 
            case 1: {
                if (s2 != 0) {
                    p2.a = (byte)2;
                    p2.d = (byte)35;
                    break;
                }
                if (p2.p == 0 && p2.q == 0) {
                    q.d(p2);
                }
                if (!q.a(p2, p2.p, p2.q, 320, 200)) break;
                q.a(p2, p2.p, p2.q, 10);
                p2.b[0] = p2.E[0];
                p2.b[1] = p2.E[1];
                break;
            }
            case 2: {
                if (s2 != 0) {
                    p2.p = p3.w;
                    p2.q = p3.x;
                    p2.r = p3.y;
                    if (!q.a(p2, p3.w, p3.x, 10) || !q.b(p2, p3.w, p3.x, p3.y, 10) || p2.A != 0) break;
                    f.d(p2);
                    p2.A = f.r[p2.O];
                    p2.u = (byte)(p2.u + 1);
                    break;
                }
                if (s2 == 0 || !q.a(p2, p2.p, p2.q, 10) || !q.b(p2, p2.p, p2.q, p2.r, 10) || p2.A != 0) break;
                f.d(p2);
                p2.A = f.r[p2.O];
                p2.A = (byte)10;
                break;
            }
            case 3: {
                if (s2 == 0) {
                    if (!q.a(p2, p2.p, p2.q, 200, 30)) break;
                    q.a(p2, p2.p, p2.q, 10);
                    p2.b[0] = p2.E[0];
                    p2.b[1] = p2.E[1];
                    break;
                }
                if (!q.a(p2, p2.p, p2.q, 200, 30)) break;
                if (q.a(p2, p3.w, p3.x, 10) && q.b(p2, p3.w, p3.x, p3.y, 10) && p2.A == 0) {
                    f.d(p2);
                    p2.A = f.r[p2.O];
                    p2.u = (byte)(p2.u + 1);
                }
                p2.b[0] = p2.E[0];
                p2.b[1] = p2.E[1];
                break;
            }
            case 4: {
                if (s2 == 0 || !q.a(p2, p2.p, p2.q, 200, 30)) break;
                q.a(p2, p2.p, p2.q, 10);
                p2.b[0] = p2.E[1];
                p2.b[1] = -p2.E[0];
                break;
            }
            case 5: {
                if (s2 == 0 || !q.a(p2, p2.p, p2.q, 200, 30)) break;
                q.a(p2, p2.p, p2.q, 10);
                p2.b[0] = -p2.E[1];
                p2.b[1] = p2.E[0];
                break;
            }
            case 6: {
                if (p3 == null || !q.a(p2, p3.w, p3.x, 200, 30)) break;
                if (s2 != 0 && q.a(p2, p3.w, p3.x, 10) && q.b(p2, p3.w, p3.x, p3.y, 10) && p2.A == 0) {
                    f.d(p2);
                    p2.A = f.r[p2.O];
                    p2.u = (byte)(p2.u + 1);
                }
                p2.b[0] = -p2.E[0];
                p2.b[1] = -p2.E[1];
                break;
            }
            case 7: {
                q.a(p2, p2.p, p2.q, 10);
                p2.b[0] = p2.E[0];
                p2.b[1] = p2.E[1];
            }
        }
        if (p2.d == 0) {
            switch (p2.a) {
                case 0: {
                    p2.d = (byte)50;
                    if (q.a(p2, p2.p, p2.q, 320, 200)) break;
                    q.d(p2);
                    break;
                }
                case 1: {
                    p2.d = (byte)30;
                    if (q.a(p2, p2.p, p2.q, 320, 200)) break;
                    q.d(p2);
                    break;
                }
                case 2: {
                    if (p2.s < 40) {
                        if (Math.abs(g.c.nextInt() & 1) == 1) {
                            s2 = p2.B;
                            if (p3 != null) {
                                short s3;
                                p p4 = p3;
                                p p5 = p2;
                                short s4 = s3 = p2.B;
                                byte[] byArray = f.g[s3].m;
                                int n2 = f.g[s3].n;
                                j[] jArray = f.f;
                                int n3 = p5.w;
                                int n4 = p5.x;
                                int n5 = p5.y;
                                int n6 = 0;
                                while (n6 < n2) {
                                    c c2;
                                    if (jArray[byArray[n6]].c != s3) {
                                        c2 = f.g[jArray[byArray[n6]].c];
                                        p5.w = c2.d + c2.g >> 1;
                                        p5.x = c2.e + c2.h >> 1;
                                        p5.y = c2.f + c2.i >> 1;
                                        if (!q.a(p5, p4)) {
                                            s4 = jArray[byArray[n6]].c;
                                            break;
                                        }
                                    } else {
                                        c2 = f.g[jArray[byArray[n6]].d];
                                        p5.w = c2.d + c2.g >> 1;
                                        p5.x = c2.e + c2.h >> 1;
                                        p5.y = c2.f + c2.i >> 1;
                                        if (!q.a(p5, p4)) {
                                            s4 = jArray[byArray[n6]].d;
                                            break;
                                        }
                                    }
                                    ++n6;
                                }
                                p5.w = n3;
                                p5.x = n4;
                                p5.y = n5;
                                s2 = s4;
                            }
                            if (s2 != p2.B) {
                                p2.o = p2.B;
                                p2.p = f.g[s2].d + f.g[s2].g >> 1;
                                p2.q = f.g[s2].e + f.g[s2].h >> 1;
                                p2.r = f.g[s2].f + f.g[s2].i >> 1;
                                p2.a = (byte)7;
                                p2.d = (byte)30;
                            }
                        } else {
                            p2.a = (byte)6;
                            p2.d = (byte)20;
                        }
                    } else if (s2 != 0) {
                        p2.d = (byte)30;
                        if (p2.u > 4) {
                            if (Math.abs(p3.w - p2.w) + Math.abs(p3.x - p2.x) > 98304000) {
                                p2.d = (byte)50;
                            }
                            p2.a = (byte)3;
                        }
                        if (p2.u > 2) {
                            p2.d = (byte)8;
                            p2.a = (byte)(4 + Math.abs(g.c.nextInt() & 1));
                        }
                    } else {
                        p2.d = (byte)35;
                        if (Math.abs(g.c.nextInt() & 1) == 1) {
                            p2.a = (byte)3;
                        }
                        if (p2.u > 12) {
                            p2.a = (byte)3;
                        }
                    }
                    p2.u = 0;
                    break;
                }
                case 3: {
                    p2.a = 0;
                    if (s2 != 0) {
                        p2.a = (byte)2;
                        break;
                    }
                    if (q.a(p2, p2.p, p2.q, 200, 30)) break;
                    p2.a = 1;
                    break;
                }
                case 4: {
                    p2.a = 0;
                    if (s2 == 0) break;
                    p2.a = (byte)2;
                    break;
                }
                case 5: {
                    p2.a = 0;
                    if (s2 == 0) break;
                    p2.a = (byte)2;
                    break;
                }
                case 6: {
                    p2.a = (byte)2;
                    p2.d = (byte)10;
                    break;
                }
                case 7: {
                    p2.p = f.g[p2.o].d + f.g[p2.o].g >> 1;
                    p2.q = f.g[p2.o].e + f.g[p2.o].h >> 1;
                    p2.r = f.g[p2.o].f + f.g[p2.o].i >> 1;
                    p2.a = (byte)3;
                    p2.d = (byte)30;
                }
            }
        }
        p2.E[0] = -g.d[p2.D];
        p2.E[1] = -g.a[p2.D];
        if (p2.d > 0) {
            p2.d = (byte)(p2.d - 1);
        }
        if (p2.A > 0) {
            p2.A = (byte)(p2.A - 1);
        }
    }

    private static void d(p p2) {
        short s2 = p2.B;
        byte[] byArray = f.g[s2].m;
        int n2 = f.g[s2].n;
        j[] jArray = f.f;
        int n3 = Math.abs(g.c.nextInt() % n2);
        if (jArray[byArray[n3]].c == s2) {
            if (jArray[byArray[n3]].d != p2.o) {
                c c2 = f.g[jArray[byArray[n3]].d];
                p2.o = p2.B;
                p2.p = c2.d + c2.g >> 1;
                p2.q = c2.e + c2.h >> 1;
                p2.r = c2.f + c2.i >> 1;
                return;
            }
        } else if (jArray[byArray[n3]].c != p2.o) {
            c c3 = f.g[jArray[byArray[n3]].c];
            p2.o = p2.B;
            p2.p = c3.d + c3.g >> 1;
            p2.q = c3.e + c3.h >> 1;
            p2.r = c3.f + c3.i >> 1;
            return;
        }
        s2 = 0;
        n3 = 0;
        while (n3 < n2) {
            if (jArray[byArray[n3]].c != p2.B) {
                s2 = jArray[byArray[n3]].c;
                if (jArray[byArray[n3]].c != p2.o) {
                    c c4 = f.g[jArray[byArray[n3]].c];
                    p2.o = p2.B;
                    p2.p = c4.d + c4.g >> 1;
                    p2.q = c4.e + c4.h >> 1;
                    return;
                }
            } else {
                s2 = jArray[byArray[n3]].d;
                if (jArray[byArray[n3]].d != p2.o) {
                    c c5 = f.g[jArray[byArray[n3]].d];
                    p2.o = p2.B;
                    p2.p = c5.d + c5.g >> 1;
                    p2.q = c5.e + c5.h >> 1;
                    return;
                }
            }
            ++n3;
        }
        c c6 = f.g[s2];
        p2.o = p2.B;
        p2.p = c6.d + c6.g >> 1;
        p2.q = c6.e + c6.h >> 1;
    }

    public static final boolean b(p p2, p p3) {
        int n2;
        int n3;
        if (p2.n == 0) {
            n3 = f.ab[0] - p3.w >> 16;
            n2 = f.ab[1] - p3.x >> 16;
        } else {
            n3 = p2.w - p3.w >> 16;
            n2 = p2.x - p3.x >> 16;
        }
        return (long)n3 * (long)p2.E[0] + (long)n2 * (long)p2.E[1] > 0L;
    }

    static final boolean b(p p2, int n2, int n3, int n4, int n5) {
        n4 = p2.y - n4 >> 16;
        n2 = (p2.w - n2 >> 16) * g.d[p2.D] + g.a[p2.D] * (p2.x - n3 >> 16) >> 16;
        n3 = g.d[p2.C];
        int n6 = g.a[p2.C];
        boolean bl = false;
        if ((long)(-n3) * (long)n4 - (long)n2 * (long)n6 >> 16 > 0L) {
            p2.C = (short)(p2.C + n5);
            if (p2.C > 359) {
                p2.C = (short)(p2.C - 360);
            }
            n3 = g.d[p2.C];
            n6 = g.a[p2.C];
            while ((long)(-n3) * (long)n4 - (long)n2 * (long)n6 >> 16 <= 0L) {
                p2.C = (short)(p2.C - 1);
                if (p2.C < 0) {
                    p2.C = (short)(p2.C + 360);
                }
                n3 = g.d[p2.C];
                n6 = g.a[p2.C];
                bl = true;
            }
        } else {
            p2.C = (short)(p2.C - n5);
            if (p2.C < 0) {
                p2.C = (short)(p2.C + 360);
            }
            n3 = g.d[p2.C];
            n6 = g.a[p2.C];
            while ((long)(-n3) * (long)n4 - (long)n2 * (long)n6 >> 16 > 0L) {
                p2.C = (short)(p2.C + 1);
                if (p2.C > 359) {
                    p2.C = (short)(p2.C - 360);
                }
                n3 = g.d[p2.C];
                n6 = g.a[p2.C];
                bl = true;
            }
        }
        return bl;
    }

    static final boolean a(p p2, int n2, int n3, int n4) {
        n2 = p2.w - n2 >> 16;
        n3 = p2.x - n3 >> 16;
        n4 = 0;
        p2.E[0] = -g.d[p2.D];
        p2.E[1] = -g.a[p2.D];
        if ((long)n3 * (long)p2.E[0] - (long)n2 * (long)p2.E[1] >> 16 < 0L) {
            p2.D = (short)(p2.D - 10);
            if (p2.D < 0) {
                p2.D = (short)(p2.D + 360);
            }
            p2.E[0] = -g.d[p2.D];
            p2.E[1] = -g.a[p2.D];
            while ((long)n3 * (long)p2.E[0] - (long)n2 * (long)p2.E[1] >> 16 >= 0L) {
                p2.D = (short)(p2.D + 1);
                if (p2.D > 359) {
                    p2.D = (short)(p2.D - 360);
                }
                p2.E[0] = -g.d[p2.D];
                p2.E[1] = -g.a[p2.D];
                n4 = 1;
            }
        } else {
            p2.D = (short)(p2.D + 10);
            if (p2.D > 359) {
                p2.D = (short)(p2.D - 360);
            }
            p2.E[0] = -g.d[p2.D];
            p2.E[1] = -g.a[p2.D];
            while ((long)n3 * (long)p2.E[0] - (long)n2 * (long)p2.E[1] >> 16 < 0L) {
                p2.D = (short)(p2.D - 1);
                if (p2.D < 0) {
                    p2.D = (short)(p2.D + 360);
                }
                p2.E[0] = -g.d[p2.D];
                p2.E[1] = -g.a[p2.D];
                n4 = 1;
            }
        }
        return n4 != 0;
    }
}

