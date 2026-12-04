/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Random;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public final class r
extends m
implements Runnable {
    static k b;
    static byte c;
    private static int N;
    private int O;
    static boolean d;
    static boolean e;
    static int f;
    private static int[] P;
    private static int[] Q;
    private static int[] R;
    private static int[] S;
    private static int[] T;
    private static int[] U;
    private static int[] V;
    private static int[] W;
    static boolean g;
    private static Image[] X;
    static boolean h;
    private static byte Y;
    private boolean Z;
    static boolean i;
    static byte j;
    static byte k;
    static boolean l;
    static boolean m;
    static boolean n;
    static n o;
    static int p;
    static boolean q;
    private static Image aa;
    static boolean r;
    static boolean s;
    private boolean ab;
    private boolean ac;
    int t;
    private boolean ad;
    static boolean u;
    private static byte ae;
    static int v;
    private static Image af;
    static int w;
    private static String[] ag;
    private static boolean ah;
    static byte x;
    private static boolean ai;
    private static int aj;
    private static short ak;
    static byte y;
    private static Image al;
    static String z;
    static int A;
    static boolean B;
    static short C;
    static short[] D;
    static byte E;
    static int F;
    static String[] G;
    static boolean H;
    private static boolean am;
    static int I;
    static boolean J;
    private Thread an;
    static int K;
    static boolean L;
    static byte M;

    static {
        g = false;
        r = true;
        h = true;
        j = 0;
        f = 120;
        N = 160;
        w = 400;
        z = "clone";
        d = true;
        L = true;
        H = true;
        ae = (byte)6;
        Y = (byte)-1;
        E = 0;
        x = (byte)4;
        c = 0;
        A = 0;
        s = false;
        F = 0;
        ah = true;
        l = false;
        P = new int[]{1953300480};
        int[] nArray = new int[]{1296647276, 1702112586, 1634872659, 1769628928};
        (new int[1])[0] = 1836069120;
        (new int[1])[0] = 1836069376;
        (new int[1])[0] = 1836069632;
        R = new int[]{0x62000000};
        S = new int[]{1852571648};
        T = new int[]{1869742080};
        U = new int[]{1869766502};
        V = new int[]{1819934720};
        W = new int[]{795700480};
        Q = new int[]{778922340};
        p = 1;
        ag = null;
        am = false;
        M = 0;
        I = 5;
        e = false;
        J = false;
        k = 0;
        i = true;
        q = true;
        ai = false;
        u = false;
        v = 11;
    }

    public r() {
        new Random();
        this.O = 35;
        this.ac = false;
        this.ab = false;
        this.t = 0;
        this.Z = false;
        this.ad = true;
        this.an = new Thread(this);
    }

    private void i() {
        p[] pArray;
        block95: {
            boolean bl;
            block99: {
                block97: {
                    block96: {
                        block98: {
                            int n2;
                            int n3;
                            int n4;
                            p p2;
                            if (f.u()) {
                                return;
                            }
                            u.b();
                            f.M = (byte)(f.M + 1);
                            if (f.M >= f.ah) {
                                f.M = f.ah > 1 ? (byte)1 : 0;
                            }
                            f.s();
                            f.n();
                            u.d();
                            pArray = f.i;
                            int n5 = 0;
                            while (n5 < f.ah) {
                                p2 = pArray[n5];
                                if (!u.a) {
                                    q.a(p2);
                                } else if (p2.A > 0) {
                                    p2.A = (byte)(p2.A - 1);
                                }
                                if (n5 != 0 && !p2.k && p2.N) {
                                    g.a(p2, 0);
                                    g.a(pArray[n5], (int)f.M);
                                }
                                g.b(p2);
                                if (!p2.k) {
                                    g.b(n5);
                                }
                                if (p2.N) {
                                    f.c(p2);
                                }
                                f.e(p2);
                                ++n5;
                            }
                            if (!f.p) break block95;
                            ++aj;
                            if (!e) break block96;
                            if (k.c && !k.h) {
                                if (k.a) {
                                    byte by = r.b.d[10];
                                    p p3 = f.i[f.ah - 1];
                                    if (by != 0) {
                                        if (by == -1 || by == 1) {
                                            p3.b[0] = p3.E[0] * by;
                                            p3.b[1] = p3.E[1] * by;
                                        } else if (by == 2) {
                                            p3.b[0] = p3.E[1];
                                            p3.b[1] = -p3.E[0];
                                        } else {
                                            p3.b[0] = -p3.E[1];
                                            p3.b[1] = p3.E[0];
                                        }
                                    }
                                } else {
                                    n5 = 7;
                                    n4 = 0;
                                    while (n4 < f.ah) {
                                        p2 = f.i[n4];
                                        n3 = r.b.d[n5 + 10];
                                        if (n3 != 0) {
                                            if (n3 == -1 || n3 == 1) {
                                                p2.b[0] = p2.E[0] * n3;
                                                p2.b[1] = p2.E[1] * n3;
                                            } else if (n3 == 2) {
                                                p2.b[0] = p2.E[1];
                                                p2.b[1] = -p2.E[0];
                                            } else {
                                                p2.b[0] = -p2.E[1];
                                                p2.b[1] = p2.E[0];
                                            }
                                        }
                                        n5 += 19;
                                        ++n4;
                                    }
                                }
                            }
                            if (!k.c || !k.h) break block97;
                            aj = 0;
                            if (k.a) {
                                p p4;
                                p[] pArray2 = f.i;
                                p p5 = f.i[f.ah - 1];
                                if (I == 0) {
                                    byte by;
                                    p5.w = (r.b.d[0] << 8 | r.b.d[1] & 0xFF) << 16;
                                    p5.x = (r.b.d[2] << 8 | r.b.d[3] & 0xFF) << 16;
                                    p5.y = (r.b.d[4] << 8 | r.b.d[5] & 0xFF) << 16;
                                    if (!p5.k) {
                                        p5.D = (short)(r.b.d[6] << 8 | r.b.d[7] & 0xFF);
                                        p5.E[0] = -g.d[p5.D];
                                        p5.E[1] = -g.a[p5.D];
                                        p5.B = r.b.d[8];
                                        p5.L = r.b.d[9];
                                    }
                                    if ((by = r.b.d[10]) != 0) {
                                        if (by == -1 || by == 1) {
                                            p5.b[0] = p5.E[0] * by;
                                            p5.b[1] = p5.E[1] * by;
                                        } else if (by == 2) {
                                            p5.b[0] = p5.E[1];
                                            p5.b[1] = -p5.E[0];
                                        } else {
                                            p5.b[0] = -p5.E[1];
                                            p5.b[1] = p5.E[0];
                                        }
                                        p5.G = r.b.d[13];
                                        p5.g[0] = p5.G * p5.b[0];
                                        p5.g[1] = p5.G * p5.b[1];
                                    }
                                    p5.F = r.b.d[11];
                                    p5.O = r.b.d[12];
                                    p5.P = p5.O != 0;
                                    if (r.b.d[14] == 1) {
                                        f.b(pArray2[f.ah - 1]);
                                    }
                                    f.D[0] = r.b.d[15];
                                    f.D[1] = r.b.d[16];
                                    f.D[2] = r.b.d[17];
                                    f.D[3] = r.b.d[18];
                                    f.a(f.D);
                                    int n6 = 19;
                                    int n7 = 0;
                                    while (n7 < f.ah) {
                                        p4 = pArray2[n7];
                                        if (p4.k || p4.n == f.F) {
                                            ++n6;
                                        } else {
                                            by = r.b.d[n6];
                                            if (by <= 0) {
                                                p4.s = 0;
                                                if (by == -125) {
                                                    p4.s = (short)-31;
                                                    f.a(p4, true);
                                                } else {
                                                    p4.L = -by;
                                                }
                                            } else if (by < p4.s) {
                                                p4.s = by;
                                            }
                                            if (p4.s <= 0) {
                                                p4.k = true;
                                                p4.j = 0;
                                                f.a(p4);
                                            }
                                            ++n6;
                                        }
                                        ++n7;
                                    }
                                }
                                r.b.e[0] = 0;
                                r.b.e[0] = (byte)(r.b.e[0] | (f.v ? (byte)1 : 0));
                                r.b.e[1] = f.G;
                                r.b.e[3] = f.C[0];
                                r.b.e[4] = f.C[1];
                                r.b.e[5] = f.C[2];
                                r.b.e[6] = f.C[3];
                                int n8 = 7;
                                int n9 = 0;
                                while (n9 < f.ah) {
                                    p4 = pArray2[n9];
                                    if (n9 == 0) {
                                        p4 = pArray2[f.ah - 1];
                                    }
                                    if (n9 == f.ah - 1) {
                                        p4 = pArray2[0];
                                    }
                                    int n10 = p4.w >> 16;
                                    n2 = p4.x >> 16;
                                    int n11 = p4.y >> 16;
                                    r.b.e[n8] = (byte)(n10 >> 8 & 0xFF);
                                    r.b.e[n8 + 1] = (byte)n10;
                                    r.b.e[n8 + 2] = (byte)(n2 >> 8 & 0xFF);
                                    r.b.e[n8 + 3] = (byte)n2;
                                    r.b.e[n8 + 4] = (byte)(n11 >> 8 & 0xFF);
                                    r.b.e[n8 + 5] = (byte)n11;
                                    if (n9 == f.ah - 1) {
                                        r.b.e[n8 + 6] = (byte)(f.aa >> 8 & 0xFF);
                                        r.b.e[n8 + 7] = (byte)f.aa;
                                    } else {
                                        r.b.e[n8 + 6] = (byte)(p4.D >> 8 & 0xFF);
                                        r.b.e[n8 + 7] = (byte)p4.D;
                                    }
                                    r.b.e[n8 + 8] = (byte)p4.B;
                                    r.b.e[n8 + 9] = p4.L;
                                    if (p4.b[0] != 0 || p4.b[1] != 0 || p4.b[2] != 0) {
                                        r.b.e[n8 + 10] = 1;
                                        r.b.e[n8 + 10] = p4.b[0] != p4.E[0] ? (p4.b[0] == -p4.E[0] ? -1 : (p4.b[0] == p4.E[1] ? 2 : 3)) : 1;
                                        r.b.e[n8 + 17] = p4.G;
                                    } else {
                                        r.b.e[n8 + 10] = 0;
                                    }
                                    r.b.e[n8 + 11] = p4.F;
                                    r.b.e[n8 + 12] = p4.O;
                                    if (n9 == f.ah - 1) {
                                        r.b.e[n8 + 12] = (byte)f.aj;
                                        if (f.aj != 0) {
                                            int n12 = n8 + 12;
                                            r.b.e[n12] = (byte)(r.b.e[n12] | 0x80);
                                        }
                                    } else if (p4.P) {
                                        int n13 = n8 + 12;
                                        r.b.e[n13] = (byte)(r.b.e[n13] | 0x80);
                                    }
                                    if (p4.k) {
                                        if (r.b.e[n8 + 13] == 0) {
                                            r.b.e[n8 + 13] = p4.L;
                                            if (r.b.e[n8 + 13] == 9) {
                                                r.b.e[n8 + 13] = 8;
                                            }
                                            if (r.b.e[n8 + 13] == 10) {
                                                r.b.e[n8 + 13] = 7;
                                            }
                                            if (!p4.N) {
                                                r.b.e[n8 + 13] = -1;
                                            }
                                        }
                                    } else {
                                        r.b.e[n8 + 13] = 0;
                                    }
                                    r.b.e[n8 + 14] = p4.n != f.F ? (byte)(p4.s < -101 ? -101 : (byte)p4.s) : (byte)101;
                                    r.b.e[n8 + 15] = p4.a;
                                    r.b.e[n8 + 16] = p4.d;
                                    n8 += 19;
                                    ++n9;
                                }
                            } else {
                                p p6 = f.i[0];
                                int n14 = p6.w >> 16;
                                n3 = p6.x >> 16;
                                n4 = p6.y >> 16;
                                r.b.e[0] = (byte)(n14 >> 8 & 0xFF);
                                r.b.e[1] = (byte)n14;
                                r.b.e[2] = (byte)(n3 >> 8 & 0xFF);
                                r.b.e[3] = (byte)n3;
                                r.b.e[4] = (byte)(n4 >> 8 & 0xFF);
                                r.b.e[5] = (byte)n4;
                                r.b.e[6] = (byte)(f.aa >> 8 & 0xFF);
                                r.b.e[7] = (byte)f.aa;
                                r.b.e[8] = (byte)f.X;
                                r.b.e[9] = p6.L;
                                if (p6.b[0] != 0 || p6.b[1] != 0 || p6.b[2] != 0) {
                                    r.b.e[10] = 1;
                                    r.b.e[10] = p6.b[0] != p6.E[0] ? (p6.b[0] == -p6.E[0] ? -1 : (p6.b[0] == p6.E[1] ? 2 : 3)) : 1;
                                } else {
                                    r.b.e[10] = 0;
                                }
                                r.b.e[11] = p6.F;
                                r.b.e[12] = (byte)f.aj;
                                r.b.e[13] = p6.G;
                                p[] pArray3 = f.i;
                                r.b.e[14] = 0;
                                r.b.e[14] = (byte)(r.b.e[14] | (f.v ? (byte)1 : 0));
                                r.b.e[15] = f.C[0];
                                r.b.e[16] = f.C[1];
                                r.b.e[17] = f.C[2];
                                r.b.e[18] = f.C[3];
                                int n15 = 19;
                                n2 = 0;
                                while (n2 < f.ah) {
                                    p6 = pArray3[n2];
                                    if (n2 == 0) {
                                        p6 = pArray3[f.ah - 1];
                                    }
                                    if (n2 == f.ah - 1) {
                                        p6 = pArray3[0];
                                    }
                                    short s2 = p6.s;
                                    n14 = s2;
                                    if (s2 < 0) {
                                        n14 = -p6.L;
                                        if (!p6.N) {
                                            n14 = -125;
                                        }
                                    }
                                    r.b.e[n15] = (byte)n14;
                                    ++n15;
                                    ++n2;
                                }
                                if (I == 0) {
                                    if (r.b.d[0] == 1) {
                                        f.b(pArray3[f.ah - 1]);
                                    }
                                    f.D[0] = r.b.d[3];
                                    f.D[1] = r.b.d[4];
                                    f.D[2] = r.b.d[5];
                                    f.D[3] = r.b.d[6];
                                    f.a(f.D);
                                    n15 = 7;
                                    n4 = 0;
                                    while (n4 < f.ah) {
                                        p p7 = pArray3[n4];
                                        if (r.b.d[n15 + 14] < p7.s && !pArray3[n4].k) {
                                            p7.s = r.b.d[n15 + 14];
                                        }
                                        if (!(n4 == 0 || n4 == f.ah - 1 && pArray3[n4].k)) {
                                            if (p7.k && r.b.d[n15 + 14] == 101) {
                                                f.f(p7);
                                                r.b.e[n15 + p7.n] = (byte)p7.s;
                                            }
                                            p7.w = (r.b.d[n15] << 8 | r.b.d[n15 + 1] & 0xFF) << 16;
                                            p7.x = (r.b.d[n15 + 2] << 8 | r.b.d[n15 + 3] & 0xFF) << 16;
                                            p7.y = (r.b.d[n15 + 4] << 8 | r.b.d[n15 + 5] & 0xFF) << 16;
                                            p7.D = (short)(r.b.d[n15 + 6] << 8 | r.b.d[n15 + 7] & 0xFF);
                                            p7.E[0] = -g.d[p7.D];
                                            p7.E[1] = -g.a[p7.D];
                                            p7.B = r.b.d[n15 + 8];
                                            if (!p7.k) {
                                                p7.L = r.b.d[n15 + 9];
                                            }
                                            if ((n14 = r.b.d[n15 + 10]) != 0) {
                                                if (n14 == -1 || n14 == 1) {
                                                    p7.b[0] = p7.E[0] * n14;
                                                    p7.b[1] = p7.E[1] * n14;
                                                } else if (n14 == 2) {
                                                    p7.b[0] = p6.E[1];
                                                    p7.b[1] = -p6.E[0];
                                                } else {
                                                    p7.b[0] = -p6.E[1];
                                                    p7.b[1] = p6.E[0];
                                                }
                                                p7.G = r.b.d[n15 + 17];
                                                p7.g[0] = p7.G * p7.b[0];
                                                p7.g[1] = p7.G * p7.b[1];
                                            } else {
                                                p7.b[0] = 0;
                                                p7.b[1] = 0;
                                            }
                                            p7.F = r.b.d[n15 + 11];
                                            p7.O = (byte)(r.b.d[n15 + 12] & 0x7F);
                                            p7.P = r.b.d[n15 + 12] < 0;
                                        }
                                        if (r.b.d[n15 + 13] != 0 && !p7.k) {
                                            p7.k = true;
                                            p7.L = (byte)7;
                                            if (p7.M == 2) {
                                                p7.L = (byte)6;
                                            }
                                            p7.s = (short)-1;
                                            if (r.b.d[n15 + 13] >= 0) {
                                                p7.L = r.b.d[n15 + 13];
                                            } else {
                                                p7.s = (short)-31;
                                                f.a(p7, true);
                                            }
                                            p7.j = 0;
                                            f.a(p7);
                                        }
                                        p7.a = r.b.d[n15 + 15];
                                        p7.d = r.b.d[n15 + 16];
                                        n15 += 19;
                                        ++n4;
                                    }
                                    if (r.b.d[1] != 0 && f.n != r.b.d[1]) {
                                        f.n = r.b.d[1];
                                        f.h();
                                        if (f.i[0].B != f.i[f.ah - 1].B) {
                                            c c2 = f.g[f.i[f.ah - 1].B];
                                            f.i[0].w = c2.d + c2.g >> 1;
                                            f.i[0].x = c2.e + c2.h >> 1;
                                            f.i[0].y = c2.f + c2.i >> 1;
                                            f.i[0].B = f.i[f.ah - 1].B;
                                        }
                                    }
                                }
                            }
                            if (!r.j()) break block98;
                            bl = true;
                            break block99;
                        }
                        k.h = false;
                        if (I > 0) {
                            --I;
                        }
                        break block97;
                    }
                    if (k.c && k.h) {
                        r.b.e[0] = 1;
                        if (r.b.d[0] == 1) {
                            e = true;
                        }
                        k.h = false;
                    }
                }
                bl = false;
            }
            if (bl) {
                return;
            }
        }
        f.m();
        int n16 = 0;
        while (n16 < f.ah) {
            y.a(pArray[n16]);
            ++n16;
        }
        if (!f.p || k.a) {
            f.v();
            if (f.w <= 0) {
                if (f.a < f.m.length && f.k()) {
                    f.w = (short)100;
                }
            } else {
                f.w = (short)(f.w - 1);
            }
        }
        q.a();
        g.c();
        f.a();
        f.B();
        f.E();
        f.y();
        f.D();
        f.z();
        if (f.b != 0) {
            f.F();
        }
        f.l();
        f.x();
        f.w();
        f.b();
    }

    final void a() {
        long l2 = System.currentTimeMillis();
        if (s) {
            b.c();
        } else if (!f.p) {
            if (!d) {
                this.i();
                f.c();
                f.a(f.T, f.X);
                f.a(f.u);
            }
        } else if (k.c) {
            if (J) {
                this.i();
                f.c();
                f.a(f.T, f.X);
                f.a(f.u);
            } else if (r.b.d[1] == 1) {
                J = true;
            } else {
                k.h = false;
            }
        } else if (J) {
            v.a((byte)-1);
            f.p = false;
        }
        this.repaint();
        this.serviceRepaints();
        long l3 = System.currentTimeMillis();
        long l4 = l3 - l2;
        K = (int)((long)K + l4);
        if (l4 < 77L) {
            K = (int)((long)K + (77L - l4));
            try {
                Thread.sleep(77L - l4);
                return;
            }
            catch (Exception exception) {}
        }
    }

    static final void b() {
        try {
            i.a(0, 320);
        }
        catch (Exception exception) {}
        i.b(null);
    }

    static final void c() {
        try {
            i.a(0, 320);
        }
        catch (Exception exception) {}
        i.a(null);
    }

    static void a(int n2) {
        if (!f.p) {
            C = (short)(C + (n2 * (q.a + 1) >> 2));
        }
        if (C > 30000) {
            C = (short)30000;
        }
    }

    static final void a(Graphics graphics, boolean bl) {
        graphics.setColor(0);
        graphics.fillRect(0, 0, 240, 34);
        graphics.fillRect(0, 284, 240, 36);
        if (bl && ++F > 8) {
            F = 8;
        }
    }

    private static void a(Graphics graphics) {
        Object object = f.i[0];
        int n2 = 6 + ((p)object).z;
        int n3 = k != 0 ? 0xFF0000 : 0;
        graphics.setColor(n3);
        graphics.fillRect(0, 284, 240, 36);
        graphics.fillRect(0, 0, 240, 34);
        graphics.setColor(65280);
        graphics.fillRect(0, 284, 240, 1);
        graphics.fillRect(0, 34, 240, 1);
        graphics.setColor(0xFFFFFF);
        graphics.fillRect(f - 5 - n2, N - n2, 5, 1);
        graphics.fillRect(f - n2, N - 5 - n2, 1, 5);
        graphics.fillRect(f + n2, N - n2, 5, 1);
        graphics.fillRect(f + n2, N - 5 - n2, 1, 5);
        graphics.fillRect(f - 5 - n2, N + n2, 5, 1);
        graphics.fillRect(f - n2, N + n2, 1, 5);
        graphics.fillRect(f + n2, N + n2, 5, 1);
        graphics.fillRect(f + n2, N + n2, 1, 5);
        if (f.z != -1) {
            object = G[57] + " " + f.z;
            o.a(graphics, (String)object, 240 - o.a((String)object) >> 1, 34 - o.b() >> 1, 20);
            return;
        }
        object = f.i[((p)object).m];
        graphics.setColor(1024 - ((p)object).s >> 2 << 16 | ((p)object).s - 1 >> 2 << 8);
        n2 = ((p)object).s >> 6;
        if ((((p)object).s & 0x3FF) != 0) {
            ++n2;
        }
        int n4 = 0;
        while (n4 < n2) {
            graphics.fillRect(f + (n4 << 3), 295, 7, 17);
            graphics.fillRect(f - (n4 << 3), 295, 7, 17);
            ++n4;
        }
        n2 = 128 * ((p)object).s >> 10;
        graphics.setColor(n3);
        graphics.fillRect(f + n2, 295, 128 - n2, 17);
        graphics.fillRect(f - 128 + 7, 295, 128 - n2, 17);
        if (((p)object).s < 120) {
            k = (byte)(k - 1);
        }
        if (k < 0) {
            k = (byte)2;
        }
    }

    final void b(int n2) {
        v.t = (byte)n2;
        this.repaint();
        this.serviceRepaints();
    }

    final void d() {
        Display.getDisplay((MIDlet)NET_Lizard.a).setCurrent((Displayable)this);
        this.an.start();
    }

    public final void hideNotify() {
        super.hideNotify();
        if (!v.h && !d) {
            v.h = true;
            d = true;
        }
    }

    static final String e() {
        return "0";
    }

    static final int c(int n2) {
        return D[n2];
    }

    protected final void keyPressed(int n2) {
        int n3;
        n2 = n2;
        n2 = n2;
        if (d.a(n3)) {
            return;
        }
        if (i.a(n2)) {
            return;
        }
        this.Z = false;
        if (n2 == -1) {
            n2 = 50;
            this.Z = true;
        }
        if (n2 == -2) {
            n2 = 56;
            this.Z = true;
        }
        if (n2 == -3) {
            n2 = 52;
            this.Z = true;
        }
        if (n2 == -4) {
            n2 = 54;
            this.Z = true;
        }
        if (n2 == -6) {
            this.Z = true;
        }
        if (n2 == -6 || n2 == -5) {
            n2 = 53;
        }
        if (n2 == -7) {
            n2 = this.O;
            this.Z = true;
        }
        if (n2 == 50) {
            ak = (short)(ak | 1);
        }
        if (n2 == 56) {
            ak = (short)(ak | 2);
        }
        if (n2 == 52) {
            ak = (short)(ak | 4);
        }
        if (n2 == 54) {
            ak = (short)(ak | 8);
        }
        if (n2 == 49) {
            ak = (short)(ak | 0x10);
        }
        if (n2 == 51) {
            ak = (short)(ak | 0x20);
        }
        if (n2 == 53) {
            ak = (short)(ak | 0x40);
        }
        if (n2 == 55) {
            ak = (short)(ak | 0x80);
        }
        if (n2 == 57) {
            ak = (short)(ak | 0x100);
        }
        if (n2 == 42 || n2 == this.O || n2 == 48) {
            this.ab = true;
            this.ac = false;
        } else {
            this.ac = true;
            this.ab = false;
        }
        this.ad = false;
        this.t = n2;
    }

    protected final void keyReleased(int n2) {
        if (d.b()) {
            return;
        }
        if (this.ad) {
            this.t = 0;
        } else {
            u = true;
        }
        if (i.a()) {
            return;
        }
        switch (n2) {
            case -1: 
            case 50: {
                ak = (short)(ak & 0x1FE);
                return;
            }
            case -2: 
            case 56: {
                ak = (short)(ak & 0x1FD);
                return;
            }
            case -3: 
            case 52: {
                ak = (short)(ak & 0x1FB);
                return;
            }
            case -4: 
            case 54: {
                ak = (short)(ak & 0x1F7);
                return;
            }
            case 49: {
                ak = (short)(ak & 0x1EF);
                return;
            }
            case 51: {
                ak = (short)(ak & 0x1DF);
                return;
            }
            case -6: 
            case -5: 
            case 53: {
                ak = (short)(ak & 0x1BF);
                return;
            }
            case 55: {
                ak = (short)(ak & 0x152);
                return;
            }
            case 57: {
                ak = (short)(ak & 0xFF);
            }
        }
    }

    static void d(int n2) {
        if (!H) {
            return;
        }
        if (H && B) {
            block12: {
                try {
                    if (x.b == null) {
                        x.a(NET_Lizard.b);
                    }
                    x.a = B ? 0 : -1;
                    String string = o.a(W);
                    if (ae < 0) {
                        ae = 0;
                        while (o.d.b(string + ae + o.a(Q)) > 0) {
                            ae = (byte)(ae + 1);
                        }
                    }
                    if (ae <= 0) break block12;
                    int n3 = (n2 - 1) % 6;
                    if (n2 == 16) {
                        n3 = 5;
                    }
                    while (n3 >= ae) {
                        n3 -= ae;
                    }
                    try {
                        x.b(0);
                    }
                    catch (Exception exception) {}
                    x.a(string + n3 + o.a(Q), 0);
                }
                catch (Exception exception) {}
            }
            Y = (byte)-1;
        }
        if (B) {
            r.g(0);
        }
    }

    public static final void f() {
        r.a(v, true);
    }

    static final String e(int n2) {
        if (ag == null) {
            return "";
        }
        return ag[n2];
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void paint(Graphics object) {
        try {
            Object object2;
            if (d.a((Graphics)object)) {
                return;
            }
            if (i.a((Graphics)object)) {
                return;
            }
            if (Y > 0) {
                if (Y == 1) {
                    Object object3 = object;
                    object.setColor(0);
                    object3.fillRect(0, 0, 240, 320);
                    String[] stringArray = o.d.a(G[29], o, 240, true);
                    int n2 = o.b();
                    int n3 = f + (N - stringArray.length * n2 >> 1);
                    int n4 = 0;
                    while (n4 < stringArray.length) {
                        o.a((Graphics)object3, stringArray[n4], 240 - o.a(stringArray[n4]) >> 1, n3 + n4 * n2, 20);
                        ++n4;
                    }
                    o.a((Graphics)object3, G[13], 240 - o.a(G[13]) >> 1, 320 - o.b() >> 1, 20);
                    return;
                }
                Object object4 = object;
                String string = o.d.d("se");
                String[] stringArray = o.d.a(string, o, 240, true);
                int n5 = o.b();
                int n6 = 320 - stringArray.length * n5 >> 1;
                object4.setColor(0);
                object4.fillRect(0, 0, 240, 320);
                int n7 = 0;
                while (n7 < stringArray.length) {
                    o.a((Graphics)object4, stringArray[n7], 240 - o.a(stringArray[n7]) >> 1, n6 + n5 * n7, 20);
                    ++n7;
                }
                return;
            }
            if (ah) {
                Object object5 = object;
                if (v.t >= 100) {
                    int n8 = 0;
                    if (v.t > 105) {
                        n8 = v.t - 105;
                    }
                    if (al == null) return;
                    object5.drawImage(al, 0, 0, 20);
                    if (v.t == 100) {
                        o.a((Graphics)object5, G[49], 240 - o.a(G[49]) >> 1, 320 - o.b() >> 1, 20);
                    }
                    object5.setClip(0, 0, 240, 320);
                    if (v.t == 100) {
                        v.t = (byte)101;
                    } else if (v.t == 101) {
                        v.t = (byte)100;
                    }
                    if (v.t >= 102) {
                        object5.drawImage(af, 240 - af.getWidth() >> 1, 320 - (af.getHeight() + 5) + n8 * (af.getHeight() - 5) / 20, 20);
                    }
                    if (++F >= 4) {
                        F = 0;
                    }
                    if (X != null) {
                        object5.drawImage(X[F], 240 - X[F].getWidth(), 320 - X[F].getHeight(), 20);
                    }
                    if (v.t >= 102) return;
                    object5.drawImage(af, 240 - af.getWidth() >> 1, 320 - (af.getHeight() + 5) + n8 * (af.getHeight() - 5) / 20, 20);
                    return;
                }
                if (al != null) {
                    object5.setColor(0);
                    object5.fillRect(0, 0, 240, 320);
                    object5.drawImage(al, 240 - al.getWidth() >> 1, 320 - al.getHeight() >> 1, 20);
                    al = null;
                    return;
                }
                object5.setColor(48698);
                object5.fillRect(30, 302, 180, 1);
                object5.setColor(65280);
                object5.fillRect(30, 300, 180 * v.t / 100, 5);
                return;
            }
            if (v.h) {
                if (s) {
                    b.a((Graphics)object);
                    return;
                }
                r.a((Graphics)object, false);
                Object object6 = object;
                if (!v.l || v.t == 10) {
                    object6.setColor(0);
                    object6.fillRect(0, 34, 240, 252);
                }
                v.a((Graphics)object);
                return;
            }
            object.drawRGB(f.s, 0, 240, 0, 34, 240, 250, false);
            if (F != 0) {
                object2 = object;
                int n9 = 17 * F >> 3;
                object2.setColor(0);
                object2.fillRect(0, 34, 240, n9);
                object2.fillRect(0, 284 - n9, 240, n9);
            }
            if (u.a) {
                r.a((Graphics)object, true);
                v.c((Graphics)object);
                return;
            }
            if (f.i[0].m == -1 && f.z == -1) {
                Object object7;
                object2 = object;
                p p2 = f.i[0];
                if (F > 0) {
                    --F;
                }
                object2.setColor(0);
                object2.fillRect(0, 284, 240, 36);
                object2.fillRect(0, 0, 240, 34);
                if (p2.s > 0) {
                    o.a((Graphics)object2, "" + p2.s, 35, 320 - (34 + r.o.a >> 1), 20);
                }
                if (f.aj != 0) {
                    String string = f.l[f.aj] + "/" + f.k[f.aj];
                    o.a((Graphics)object2, string, 240 - o.a(string) - 2 - 27, 286 + (34 - o.b() >> 1), 20);
                }
                if (f.v) {
                    object7 = object2;
                    short s2 = f.al;
                    int n10 = f.am + 34;
                    if (f.aj != 0 && f.aj != 6 && v.s != null && v.c != null) {
                        v.a((Graphics)object7, f.aj, s2, n10);
                    }
                }
                object2.setClip(0, 0, 240, 320);
                object7 = object2;
                object2.setColor(0xFFFFFF);
                object2.setColor(0);
                object2.fillRect(0, 0, 240, 34);
                v.b((Graphics)object2, 1, 290, 27, 27);
                v.a((Graphics)object2, 212, 290, 27, 27);
                if (ai) {
                    v.b((Graphics)object2);
                }
                if (f.p && k.a && !J) {
                    o.a((Graphics)object2, G[62], 240 - o.a(G[62]) >> 1, 320 - r.o.a >> 1, 20);
                    return;
                }
                if (f.n != 0 && (!f.p || k.a)) {
                    o.a((Graphics)object2, G[26], 240 - o.a(G[26]) >> 1, 286 - r.o.a, 20);
                }
                if (f.p) {
                    object2.drawImage(aa, 240 - aa.getWidth(), 0, 20);
                }
                object2.setColor(0xFFFFFF);
                object2.fillRect(f, N + p2.z, 1, 1);
                object2.fillRect(f, N - p2.z, 1, 1);
                object2.fillRect(f + p2.z, N, 1, 1);
                object2.fillRect(f - p2.z, N, 1, 1);
                return;
            }
            r.a((Graphics)object);
            return;
        }
        catch (Exception exception) {}
    }

    private static boolean j() {
        if (k.a) {
            if (M == 1) {
                r.b.e[0] = 2;
                M = 0;
            }
            if (M == 2) {
                M = 0;
                r.b.e[0] = 3;
                k.h = false;
                do {
                    try {
                        Thread.sleep(20L);
                    }
                    catch (Exception exception) {}
                } while (!k.h && !k.c);
                f.t();
                return true;
            }
            if (r.b.d[14] == 3) {
                f.t();
                return true;
            }
            if (r.b.d[14] == 2) {
                int n2 = 0;
                while (n2 < r.b.e.length) {
                    r.b.e[n2] = 0;
                    ++n2;
                }
                n2 = 0;
                while (n2 < r.b.d.length) {
                    r.b.d[n2] = 0;
                    ++n2;
                }
                v.l = true;
                v.t = 0;
                v.h = true;
                f.c(y);
                v.l = false;
                d = false;
                return true;
            }
        } else {
            if (r.b.d[0] == 3) {
                f.t();
                return true;
            }
            if (M == 2) {
                M = 0;
                r.b.e[14] = 3;
                k.h = false;
                do {
                    try {
                        Thread.sleep(20L);
                    }
                    catch (Exception exception) {}
                } while (!k.h && !k.c);
                f.t();
                return true;
            }
            if (r.b.d[0] == 2) {
                r.b.e[14] = 2;
                k.h = false;
                do {
                    try {
                        Thread.sleep(20L);
                    }
                    catch (Exception exception) {}
                } while (!k.h && !k.c);
                v.l = true;
                v.t = 0;
                v.h = true;
                f.c(y);
                v.l = false;
                d = false;
                return true;
            }
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public final void run() {
        var1_1 = this;
        try {
            Thread.sleep(100L);
        }
        catch (Exception v0) {}
        var4_2 = var1_1;
        var5_4 = o.d.d(o.a(r.P));
        r.o = n.a();
        n.a().b = -1;
        r.G = o.d.a(var5_4, r.o, 0, false);
        v.i = var4_2;
        v.a = r.o;
        v.u = v.a.b();
        try {
            Class.forName("javax.microedition.io.Connector");
            Class.forName("javax.bluetooth.DiscoveryAgent");
            r.b = new k(385);
        }
        catch (Throwable v1) {
            r.b = null;
        }
        var4_2 = var1_1;
        try {
            r.al = o.a(o.a(r.V));
        }
        catch (Exception v2) {
            r.i = false;
        }
        var4_2.repaint();
        var4_2.serviceRepaints();
        var5_5 = 11;
        while (--var5_5 > 0) {
            var4_2.repaint();
            var4_2.serviceRepaints();
            v.t = (byte)(v.t + 10);
            try {
                Thread.sleep(200L);
            }
            catch (Exception v3) {}
        }
        r.al = null;
        try {
            Thread.sleep(100L);
        }
        catch (Exception v4) {}
        v.f();
        r.ag = new String[11];
        r.D = new short[11];
        var2_6 = 0;
        while (var2_6 < 10) {
            r.ag[var2_6] = r.G[var2_6 + 31];
            r.D[var2_6] = (byte)(var2_6 + 10);
            ++var2_6;
        }
        r.ag[10] = r.G[60];
        r.D[10] = 20;
        f.a(false, true);
        b.b();
        var4_2 = var1_1;
        try {
            r.al = o.a(o.a(r.T));
        }
        catch (Exception v5) {}
        r.X = new Image[4];
        try {
            var5_5 = 0;
            while (var5_5 < 4) {
                r.X[var5_5] = o.a(o.a(r.U) + var5_5);
                ++var5_5;
            }
        }
        catch (Exception v6) {
            r.X = null;
        }
        try {
            r.af = o.a(o.a(r.U));
        }
        catch (Exception v7) {
            r.af = null;
        }
        v.t = (byte)125;
        if (r.al != null) {
            var4_2.t = 0;
            while (true) {
                var4_2.repaint();
                var4_2.serviceRepaints();
                if (var4_2.t == 53) break;
                try {
                    Thread.sleep(200L);
                }
                catch (Exception v8) {}
                if (v.t > 102) {
                    v.t = (byte)(v.t - 1);
                    continue;
                }
                if (v.t != 102) continue;
                v.t = (byte)101;
            }
        }
        r.af = null;
        r.X = null;
        r.al = null;
        r.aa = o.a(o.a(r.R));
        try {
            r.af = o.a(o.a(r.S));
        }
        catch (Exception v9) {
            r.i = false;
        }
        r.d = true;
        v.h = true;
        r.ah = false;
        i.a(this, r.o);
        d.a(this, r.o);
        r.l = d.b(r.l);
        if (d.a()) {
            NET_Lizard.a();
            return;
        }
        this.t = 0;
        while (r.i) {
            block102: {
                block101: {
                    if (r.l && d.a((v.n != 2 && v.n != 6 && v.n != 7) & r.q | v.l)) {
                        v.m = (byte)-1;
                        if (r.y != 0) {
                            v.a((byte)-1);
                        }
                        r.q = true;
                    }
                    if (d.e()) {
                        this.repaint();
                        this.serviceRepaints();
                        try {
                            Thread.sleep(7L);
                        }
                        catch (Exception v10) {}
                        continue;
                    }
                    try {
                        Thread.sleep(7L);
                    }
                    catch (Exception v11) {}
                    if (!(r.ak == 0 || r.ai || v.h || u.a || f.i == null || f.i[0].k)) {
                        if ((r.ak & 1) != 0) {
                            if (f.z == -1) {
                                f.r();
                            } else {
                                f.h(r.E);
                            }
                        }
                        if ((r.ak & 2) != 0) {
                            if (f.z == -1) {
                                f.o();
                            } else {
                                f.e(r.E);
                            }
                        }
                        if ((r.ak & 4) != 0) {
                            f.f((byte)(r.E + 2));
                        }
                        if ((r.ak & 8) != 0) {
                            f.g((byte)(r.E + 2));
                        }
                        if ((r.ak & 16) != 0) {
                            if (r.j == 0) {
                                f.H();
                            } else {
                                f.p();
                            }
                        }
                        if ((r.ak & 32) != 0) {
                            if (r.j == 0) {
                                f.G();
                            } else {
                                f.q();
                            }
                        }
                        if ((r.ak & 64) != 0) {
                            if (f.z == -1) {
                                f.C();
                            } else {
                                f.A();
                            }
                        }
                        if ((r.ak & 128) != 0) {
                            if (r.j == 1) {
                                f.H();
                            } else {
                                f.p();
                            }
                        }
                        if ((r.ak & 256) != 0) {
                            if (r.j == 1) {
                                f.G();
                            } else {
                                f.q();
                            }
                        }
                    }
                    if (this.t == 0) break block101;
                    if (!this.ab && !this.ac) break block102;
                    var2_7 = var1_1 = this;
                    var1_1.ad = true;
                    var3_8 = false;
                    var4_3 = false;
                    var5_5 = 0;
                    var6_9 = false;
                    var7_10 = false;
                    if (v.n == 15) {
                        v.f = false;
                        if (var2_7.t == 35 && !var2_7.Z) {
                            v.e = v.e + "#";
                        } else if (!var2_7.Z) {
                            v.e = v.e + (var2_7.t - 48);
                            r.u = true;
                        }
                        if (v.e.length() >= 8) {
                            v.e = "";
                        }
                    }
                    switch (var2_7.t) {
                        case 49: {
                            break;
                        }
                        case 50: {
                            var5_5 = 1;
                            break;
                        }
                        case 52: {
                            var3_8 = true;
                            break;
                        }
                        case 53: {
                            var7_10 = true;
                            v.f = true;
                            break;
                        }
                        case 54: {
                            var4_3 = true;
                            break;
                        }
                        case 55: {
                            break;
                        }
                        case 56: {
                            var6_9 = true;
                        }
                    }
                    if (var2_7.t != 35) ** GOTO lbl223
                    if (r.s) {
                        r.s = false;
                    } else {
                        if (v.n != 15) {
                            v.d();
                        } else if (var2_7.Z) {
                            v.d();
                        }
lbl223:
                        // 5 sources

                        if (var2_7.t == 42 && !v.h && f.z == -1) {
                            v12 = r.ai = r.ai == false;
                        }
                        if (var2_7.t == 48 && !v.h && f.z == -1) {
                            if (f.n != 0) {
                                f.h();
                            } else {
                                if (f.i[0].m == -1) {
                                    f.d(0);
                                } else {
                                    f.a(0);
                                }
                                f.j();
                                f.d();
                            }
                        }
                        if (!v.h) {
                            if (r.ai) {
                                if (var7_10) {
                                    r.ai = false;
                                    f.f();
                                }
                                if (var6_9 && (v.o = (byte)(v.o + 1)) >= 3) {
                                    v.o = 0;
                                }
                                if (var5_5 != 0 && (v.o = (byte)(v.o - 1)) < 0) {
                                    v.o = (byte)2;
                                }
                                r.u = true;
                            }
                        } else if (r.s) {
                            if (var7_10) {
                                b.a();
                            }
                            if (var3_8) {
                                b.a(true);
                            }
                            if (var4_3) {
                                b.a(false);
                            }
                        } else {
                            if (var5_5 != 0) {
                                v.j();
                            }
                            if (var6_9) {
                                v.g();
                            }
                            if (var3_8) {
                                v.h();
                                r.u = true;
                            }
                            if (var4_3) {
                                v.i();
                                r.u = true;
                            }
                            if (var7_10) {
                                v.c();
                                r.u = true;
                            }
                        }
                    }
                    if (r.u) {
                        var1_1.t = 0;
                        r.u = false;
                    }
                    this.ab = false;
                    break block102;
                }
                r.c = 0;
                if (r.l && d.d()) continue;
            }
            v.a();
            this.a();
            f.v = false;
        }
        x.b();
        f.b(false, true);
        NET_Lizard.a();
    }

    public final void showNotify() {
        super.showNotify();
        try {
            this.a();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void a(int n2, boolean bl) {
        if (y <= 0 && n2 < v) {
            return;
        }
        if (!bl && n2 >= v) {
            return;
        }
        if (H) {
            if (x.b == null) {
                Y = 1;
                NET_Lizard.b.repaint();
                NET_Lizard.b.serviceRepaints();
                x.a(NET_Lizard.b);
                try {
                    Thread.sleep(3000L);
                }
                catch (Exception exception) {}
            }
            x.a = B ? 0 : -1;
            if (bl) {
                n2 = v;
            }
            x.a(n2);
            Y = (byte)-1;
        }
    }

    private static void g(int n2) {
        if (B && n2 != 0 && n2 < v) {
            return;
        }
        r.a(n2, false);
    }

    public static void g() {
        x.c();
    }

    static final void f(int n2) {
        if (n2 == 0) {
            return;
        }
        r.g(n2);
    }

    static final void h() {
        if (L) {
            try {
                x.d();
                return;
            }
            catch (Exception exception) {}
        }
    }
}

