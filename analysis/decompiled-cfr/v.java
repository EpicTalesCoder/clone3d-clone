/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class v {
    static n a;
    static short b;
    private static String w;
    private static byte[] x;
    static byte[][] c;
    static short d;
    static String e;
    static boolean f;
    private static boolean y;
    private static boolean z;
    static boolean g;
    private static boolean A;
    private static byte[] B;
    static boolean h;
    static r i;
    static byte j;
    private static short C;
    private static short D;
    private static short E;
    private static short F;
    static byte k;
    static boolean l;
    private static int G;
    private static int H;
    private static short I;
    private static short J;
    private static int K;
    static byte m;
    static byte n;
    static byte o;
    private static byte L;
    private static String[] M;
    private static String N;
    static boolean p;
    static int q;
    static short r;
    private static short O;
    private static short P;
    static Image s;
    private static short Q;
    static byte t;
    static int u;
    static byte v;
    private static byte[] R;
    private static byte S;

    static {
        G = 0;
        L = 0;
        A = false;
        z = false;
        g = false;
        l = false;
        m = (byte)-1;
        n = 0;
        E = 0;
        F = 0;
        q = 0;
        S = 0;
        N = "";
    }

    private static void a(int n2, int n3, int n4) {
        w = w + (char)n2;
        w = w + (char)n3;
        w = w + (char)n4;
        ++K;
    }

    static final void a() {
        if (m != n) {
            m = n;
            byte by = n;
            short s2 = b;
            if (L < 0) {
                b = s2;
                q = 0;
            } else {
                b = 0;
                q = 0;
            }
            M = null;
            B = null;
            K = 0;
            w = "";
            A = false;
            switch (by) {
                case 0: {
                    G = 15;
                    v.a(0, 0, -1);
                    v.a(1, 0, -2);
                    break;
                }
                case 1: {
                    G = 5;
                    v.a(2, 1, 0);
                    if (r.l) {
                        v.a(4, 35, 0);
                    }
                    if (r.A > 0) {
                        v.a(3, 9, 120);
                    }
                    if (r.A > 0 || z) {
                        v.a(6, 7, 0);
                    }
                    if (r.b != null) {
                        v.a(50, 21, 0);
                    }
                    v.a(68, 32, 0);
                    v.a(7, 2, 0);
                    v.a(8, 4, 0);
                    v.a(9, 5, 0);
                    v.a(10, 14, 0);
                    break;
                }
                case 2: {
                    G = -1;
                    v.a(3, 6, 0);
                    if (!f.p) {
                        v.a(24, 17, 0);
                    } else if (k.a) {
                        v.a(24, 17, 0);
                    }
                    v.a(16, 0, 1);
                    v.a(17, 0, 2);
                    v.a(41, 0, 4);
                    v.a(61, 0, 6);
                    v.a(67, 0, 8);
                    v.a(58, 0, 9);
                    v.a(25, 12, 0);
                    v.a(10, 13, 0);
                    break;
                }
                case 3: {
                    G = 7;
                    v.a(16, 0, 1);
                    v.a(44, 0, 3);
                    v.a(17, 0, 2);
                    v.a(41, 0, 4);
                    v.a(61, 0, 6);
                    v.a(67, 0, 8);
                    v.a(58, 0, 9);
                    v.a(42, 15, 0);
                    v.a(23, 0, 0);
                    E = s2;
                    break;
                }
                case 4: {
                    if (z) {
                        int n2 = 0;
                        while (n2 < 12) {
                            v.a(n2 < 10 ? n2 + 31 : (n2 != 11 ? n2 + 31 + 19 : 10), 9, n2 + 100);
                            ++n2;
                        }
                    } else {
                        int n3 = r.A;
                        if (n3 > 12) {
                            n3 = 12;
                        }
                        int n4 = 0;
                        while (n4 < n3) {
                            v.a(n4 < 10 ? n4 + 31 : (n4 != 11 ? n4 + 31 + 19 : 10), 9, n4 + 100);
                            ++n4;
                        }
                    }
                    v.a(23, 0, 0);
                    E = s2;
                    break;
                }
                case 5: {
                    G = 22;
                    v.a(20, 9, 11);
                    v.a(21, 9, 12);
                    v.a(23, 0, 0);
                    E = s2;
                    break;
                }
                case 6: {
                    G = 47;
                    v.a(0, 3, 0);
                    v.a(1, 10, 0);
                    break;
                }
                case 7: {
                    G = 47;
                    v.a(0, 3, 0);
                    v.a(1, 11, 0);
                    break;
                }
                case 8: {
                    G = 47;
                    v.a(0, 0, 0);
                    v.a(1, 11, 0);
                    E = s2;
                    break;
                }
                case 9: {
                    G = 43;
                    v.a(0, 2, 0);
                    v.a(1, 16, 0);
                    break;
                }
                case 10: {
                    return;
                }
                case 12: {
                    break;
                }
                case 13: {
                    break;
                }
                case 14: {
                    G = 8;
                    M = v.a("he");
                    K = M.length;
                    A = true;
                    E = s2;
                    break;
                }
                case 15: {
                    G = 9;
                    M = v.a("ab");
                    K = M.length;
                    A = true;
                    E = s2;
                    break;
                }
                case 16: {
                    G = 48;
                    v.a(23, 2, 0);
                    break;
                }
                case 17: {
                    v.a(58, 101, 0);
                    v.a(59, 102, 0);
                    v.a(60, 103, 0);
                    break;
                }
                case 18: {
                    break;
                }
                case 19: {
                    G = 28;
                    E = s2;
                    break;
                }
                case 20: {
                    v.a(51, 22, 0);
                    v.a(52, 23, 0);
                    v.a(23, 0, 0);
                    E = s2;
                    break;
                }
                case 21: {
                    break;
                }
                case 22: {
                    break;
                }
                case 25: {
                    G = f.ae;
                    v.a(53, 24, 0);
                    v.a(54, 30, 0);
                    v.a(55, 29, 0);
                    break;
                }
                case 26: {
                    G = 53;
                    int n5 = 0;
                    while (n5 < f.N) {
                        if (f.e[n5].s == 31) {
                            v.a(57, 25, n5 + 20);
                        }
                        ++n5;
                    }
                    v.a(23, 27, 0);
                    break;
                }
                case 27: {
                    int n6;
                    G = n6 = R[s2];
                    v.a(58, 28, 0);
                    v.a(59, 0, n6);
                    v.a(23, 24, 0);
                    break;
                }
                case 28: {
                    G = 54;
                    String[][] stringArray = o.d.c("tg");
                    int n7 = r.y - 1 + 11;
                    if (n7 > 18) {
                        n7 = 18;
                    }
                    String[] stringArray2 = o.d.a(stringArray[n7][0], a, 219, true);
                    M = new String[stringArray2.length];
                    int n8 = 0;
                    while (n8 < M.length) {
                        v.M[n8] = new String(stringArray2[n8]);
                        ++n8;
                    }
                    K = M.length;
                    A = true;
                    break;
                }
                case 29: {
                    v.a(10, 31, 0);
                    break;
                }
                case 30: {
                    v.a(68, 33, 0);
                    v.a(69, 34, 0);
                    v.a(23, 0, 0);
                    E = s2;
                }
            }
            v.k();
            if (by == 1) {
                b = E;
                if (K < b) {
                    b = (byte)(K - 1);
                }
                if (H <= b) {
                    q = b - H + 1;
                }
            }
        }
    }

    private static void k() {
        v.f();
        if (!A) {
            int n2 = K * 3;
            int n3 = 0;
            String[] stringArray = r.G;
            M = new String[K];
            B = new byte[K];
            R = new byte[K];
            int n4 = 0;
            while (n4 < n2) {
                v.M[n3] = stringArray[w.charAt(n4)];
                v.B[n3] = (byte)w.charAt(n4 + 1);
                v.R[n3] = (byte)w.charAt(n4 + 2);
                ++n3;
                n4 += 3;
            }
        }
    }

    static void b() {
        try {
            v.i.t = 0;
            while (v.i.t == 0) {
                try {
                    Thread.sleep(77L);
                }
                catch (Exception exception) {}
                i.a();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static void a(Graphics graphics) {
        if (l) {
            int n2;
            if (t == 101) {
                graphics.setColor(0);
                graphics.fillRect(0, 286, 240, 34);
                return;
            }
            graphics.setColor(48698);
            graphics.fillRect(0, 34, 240, 1);
            graphics.fillRect(0, 286, 240, 1);
            if (t == 15) {
                String[][] stringArray = o.d.c("hh");
                stringArray = o.d.a(stringArray[r.y - 1][0], r.o, 240, true);
                n2 = 0;
                while (n2 < stringArray.length) {
                    a.a(graphics, (String)stringArray[n2], 240 - a.a((String)stringArray[n2]) >> 1, 34 + n2 * v.a.a + 3, 20);
                    ++n2;
                }
            }
            graphics.setColor(48698);
            graphics.fillRect(30, 302, 180, 2);
            if (t <= 100) {
                graphics.setColor(65280);
                graphics.fillRect(30, 300, 180 * t / 100, 6);
                if (t == 100) {
                    t = (byte)102;
                }
            } else if (t == 102) {
                t = (byte)100;
            }
            if (r.y != 0) {
                String string = r.G[r.y <= 10 ? 30 + r.y : 49 + r.y];
                if (r.y == 12) {
                    string = r.G[10];
                }
                n2 = 320 - a.b() >> 1;
                graphics.setColor(0);
                graphics.fillRect(0, n2 - 2, 240, a.b() + 4);
                graphics.setColor(48698);
                graphics.fillRect(0, n2 - 2, 240, 1);
                graphics.fillRect(0, n2 + a.b() + 2, 240, 1);
                a.a(graphics, string, 240 - a.a(string) >> 1, n2, 20);
            }
            return;
        }
        if (n == 10) {
            v.c(graphics);
            return;
        }
        if (n == 22) {
            v.a(graphics, true);
            int n3 = k.i ? 63 : (k.b == null ? 64 : 65);
            graphics.setColor(48698);
            graphics.fillRect(0, 34, 240, 1);
            graphics.fillRect(0, 286, 240, 1);
            if (n3 == 65) {
                a.a(graphics, r.b.j, 240 - a.a(r.b.j) >> 1, 320 - v.a.a >> 1, 20);
                a.a(graphics, r.G[65], 0, 320 - (34 + v.a.a >> 1), 20);
            } else {
                a.a(graphics, r.G[n3], 240 - a.a(r.G[n3]) >> 1, 320 - v.a.a >> 1, 20);
                if (n3 == 64) {
                    a.a(graphics, r.G[66], 0, 320 - (34 + v.a.a >> 1), 20);
                }
            }
            a.a(graphics, r.G[23], 240 - a.a(r.G[23]), 320 - (34 + v.a.a >> 1), 20);
            return;
        }
        if (!A) {
            int n4;
            int n5;
            n n6 = a;
            v.a(graphics, true);
            int n7 = q;
            while (n7 < H + q) {
                String string = M[n7];
                if (R[n7] != 0) {
                    switch (R[n7]) {
                        case 1: {
                            string = string + " " + (x.c != 0 && r.H ? x.c + "%" : r.G[12]);
                            break;
                        }
                        case 2: {
                            string = string + " " + (r.L ? r.G[11] : r.G[12]);
                            break;
                        }
                        case 3: {
                            string = string + " " + (!r.B ? r.G[45] : r.G[46]);
                            break;
                        }
                        case 4: {
                            string = string + " " + r.E;
                            break;
                        }
                        case 5: {
                            string = string + " " + (r.g ? r.G[11] : r.G[12]);
                            break;
                        }
                        case 6: {
                            string = string + " " + (r.r ? r.G[11] : r.G[12]);
                            break;
                        }
                        case 8: {
                            string = string + " " + (r.h ? r.G[11] : r.G[12]);
                            break;
                        }
                        case 9: {
                            string = string + " " + (r.j == 0 ? "A" : "B");
                        }
                    }
                    if (n == 26) {
                        string = string + " " + (R[n7] - 20);
                    }
                    if (n == 27 && R[n7] != 0) {
                        n5 = f.V.length / 5;
                        n4 = 0;
                        while (n4 < n5) {
                            if (f.V[n4 * 5] == R[n7] - 20) {
                                string = string + " " + (f.V[n4 * 5 + 4] == 1 ? r.G[11] : r.G[12]);
                            }
                            ++n4;
                        }
                    }
                }
                n5 = 0;
                if (n7 == b) {
                    n5 = 10;
                    v.a(graphics, Q + (b - q) * C);
                    if (x[n7] < 8) {
                        int n8 = n7;
                        x[n8] = (byte)(x[n8] + 1);
                    }
                } else if (x[n7] > 0) {
                    int n9 = n7;
                    x[n9] = (byte)(x[n9] - 1);
                }
                graphics.setColor(48698);
                graphics.fillRect(0, Q + (n7 - q) * C + P, n5 + 180, (int)D);
                graphics.setColor(0);
                graphics.fillRect(n5 + 10, Q + (n7 - q) * C + P + 1, 170, D - 2);
                n4 = Q + (n7 - q) * C + P + D;
                graphics.setColor(48698);
                graphics.drawLine(n5 += 180, n4 - 1, n5 + (D >> 1), n4 - (D >> 1) - 1);
                graphics.drawRect(n5, Q + (n7 - q) * C + P, D >> 1, D >> 1);
                graphics.fillRect(0, 34, 240, 1);
                graphics.fillRect(0, 286, 240, 1);
                graphics.setColor(0);
                graphics.fillRect(n5, Q + (n7 - q) * C + P + 1, D >> 1, (D >> 1) - 2);
                v.b(graphics, n5, n4 - (D >> 1) - 1, (D >> 1) + 1);
                n5 = (240 - n6.a(string) >> 1) - 20;
                n5 = 20 + (n5 * x[n7] >> 3);
                n6.a(graphics, string, n5, Q + (n7 - q) * C + O, 20);
                ++n7;
            }
            n5 = 23;
            if (n == 1) {
                n5 = 10;
            }
            if (n == 2) {
                n5 = 3;
            }
            if (n != 29) {
                n6.a(graphics, r.G[n5], 240 - a.a(r.G[n5]) - 1, 320 - (34 + v.a.a >> 1), 20);
            }
            n4 = r.f - 5;
            if (q > 0) {
                graphics.fillTriangle(n4, (int)Q, n4 + 10, (int)Q, n4 + 5, Q - 10);
            }
            if (H + q < K) {
                graphics.fillTriangle(n4, 320 - Q, n4 + 10, 320 - Q, n4 + 5, 320 - Q + 10);
            }
            return;
        }
        v.d(graphics);
    }

    private static void a(Graphics graphics, int n2) {
        graphics.setColor(26112);
        int n3 = 0;
        while (n3 < C) {
            if ((n3 & 1) == 0) {
                graphics.drawLine(0, n2, 240, n2);
            }
            ++n2;
            ++n3;
        }
    }

    static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(48698);
        graphics.fillRect(212, 290, 27, 27);
        graphics.setColor(27937);
        graphics.drawRect(212, 290, 27, 27);
        graphics.setColor(0);
        graphics.fillRect(212, 290, 1, 1);
        graphics.fillRect(239, 290, 1, 1);
        graphics.fillRect(212, 317, 1, 1);
        graphics.fillRect(239, 317, 1, 1);
        graphics.fillRect(216, 294, 19, 19);
        graphics.setColor(48698);
        graphics.fillRect(222, 294, 1, 19);
        graphics.fillRect(228, 294, 1, 19);
        graphics.fillRect(216, 298, 19, 1);
    }

    private static void d(Graphics graphics) {
        graphics.setColor(0);
        int n2 = 0;
        while (n2 < 252) {
            graphics.fillRect(0, n2 + 34, 240, 1);
            n2 += 2;
        }
        n2 = q;
        while (n2 < H + q) {
            if (M[n2].length() > 0 && M[n2].charAt(0) == '|') {
                a.a(graphics, M[n2], 1, M[n2].length() - 1, 240 - a.a(M[n2]) >> 1, Q + (n2 - q) * C + O, 20);
            } else {
                a.a(graphics, M[n2], 10, Q + (n2 - q) * C + O, 20);
            }
            ++n2;
        }
        n2 = H * C;
        int n3 = q;
        int n4 = K - H;
        int n5 = H * n2 / K;
        n2 = Q + n3 * (n2 - n5) / n4;
        graphics.setColor(30464);
        graphics.fillRect(233, (int)Q, 5, 320 - (Q << 1));
        graphics.setColor(65280);
        graphics.fillRect(233, n2, 5, n5);
        graphics.setColor(48698);
        graphics.fillRect(0, (int)O, 190, (int)D);
        graphics.setColor(0);
        graphics.fillRect(20, 1 + O, 170, D - 2);
        n2 = D + O;
        graphics.setColor(48698);
        graphics.drawLine(190, n2 - 1, 190 + (D >> 1), n2 - (D >> 1) - 1);
        graphics.drawRect(190, (int)O, D >> 1, D >> 1);
        graphics.setColor(0);
        graphics.fillRect(190, 1 + O, D >> 1, (D >> 1) - 2);
        v.b(graphics, 190, n2 - (D >> 1) - 1, (D >> 1) + 1);
        graphics.setColor(48698);
        graphics.fillRect(0, 34, 240, 1);
        graphics.fillRect(0, 286, 240, 1);
        a.a(graphics, r.G[23], 240 - a.a(r.G[23]) - 1, 320 - (34 + v.a.a >> 1), 20);
        v.a(graphics, false);
    }

    static void b(Graphics graphics) {
        int n2 = (C >> 1) + (C >> 2);
        graphics.setColor(0);
        graphics.fillRect(0, 34, (int)S, n2 * 3);
        graphics.setColor(65280);
        graphics.drawRect(0, 34 + n2 * o, (int)S, n2);
        graphics.setColor(21760);
        graphics.fillRect(2, 36 + n2 * o, S - 3, n2 - 3);
        int n3 = n2 - u >> 1;
        a.a(graphics, r.G[14], S - a.a(r.G[14]) >> 1, n3 += 34, 20);
        a.a(graphics, r.G[27], S - a.a(r.G[27]) >> 1, n3 += n2, 20);
        a.a(graphics, r.G[28], S - a.a(r.G[28]) >> 1, n3 += n2, 20);
    }

    public static final void a(Graphics graphics, int n2, int n3, int n4) {
        graphics.setClip(n3 += c[n2][4], n4 += c[n2][5], (int)c[n2][2], (int)c[n2][3]);
        graphics.drawImage(s, n3 - (c[n2][0] & 0xFF), n4 - (c[n2][1] & 0xFF), 20);
        graphics.setClip(0, 0, 240, 320);
    }

    /*
     * Enabled aggressive block sorting
     */
    static final void c(Graphics graphics) {
        if (!p) {
            return;
        }
        String[] stringArray = f.L[j];
        int n2 = k;
        int n3 = 51 / v.a.a;
        if (n2 > n3 - 1) {
            n2 = n3 - 1;
        }
        int n4 = 0;
        while (n4 < n2) {
            a.a(graphics, stringArray[n4 + r], 0, 269 + v.a.a * n4, 20);
            ++n4;
        }
        if (k >= stringArray.length) {
            if (v != 0) {
                v = (byte)(v - 1);
                return;
            }
            if (f.L.length <= j) return;
            j = (byte)(j + 1);
            k = 0;
            d = 0;
            v = (byte)5;
            r = 0;
            return;
        }
        d = (short)(d + 1);
        if (stringArray[k].length() > d) {
            a.a(graphics, stringArray[k], 0, d, 0, 269 + v.a.a * n2, 20);
            return;
        }
        if (v != 0) {
            v = (byte)(v - 1);
            a.a(graphics, stringArray[k], 0, d, 0, 269 + v.a.a * n2, 20);
            return;
        }
        v = (byte)5;
        if (f.L.length == j) {
            v = (byte)15;
        }
        d = 0;
        if (n2 < n3 - 1) {
            n4 = 0;
            while (n4 < n2 + 1) {
                a.a(graphics, stringArray[n4], 0, 269 + v.a.a * n4, 20);
                ++n4;
            }
        }
        if ((k = (byte)(k + 1)) < n3) return;
        r = (short)(r + 1);
    }

    private static void a(Graphics graphics, boolean bl) {
        if (bl) {
            graphics.setColor(0);
            graphics.fillRect(0, 0, 240, 34);
        }
        if (G < 0) {
            return;
        }
        String string = n == 27 ? r.G[57] + " " + (G - 20) : (n == 25 ? r.G[56] + " " + G : r.G[G]);
        a.a(graphics, string, 240 - a.a(string) >> 1, bl ? 34 - a.b() >> 1 : O + (D - v.a.a >> 1), 20);
    }

    static void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(48698);
        graphics.fillRect(1, 290, 27, 27);
        graphics.setColor(27937);
        graphics.drawRect(1, 290, 27, 27);
        graphics.setColor(0);
        graphics.fillRect(1, 290, 1, 1);
        graphics.fillRect(28, 290, 1, 1);
        graphics.fillRect(1, 317, 1, 1);
        graphics.fillRect(28, 317, 1, 1);
        graphics.fillRect(12, 295, 6, 18);
        graphics.fillRect(6, 301, 18, 6);
    }

    private static void b(Graphics graphics, int n2, int n3, int n4) {
        --n4;
        while (n4 >= 0) {
            graphics.fillRect(n2, n3, n4, 1);
            ++n3;
            --n4;
        }
    }

    private static void l() {
        r.b.j = null;
        k.b = null;
        k.a = false;
        k.i = true;
        r.b.f = true;
        r.b.b();
    }

    static void c() {
        int n2;
        int n3;
        L = 1;
        if (n == 22) {
            if (!k.i) {
                if (k.b == null) {
                    v.l();
                    return;
                }
                k.a = false;
                k.i = true;
                r.b.f = false;
                r.b.g = 0;
                r.b.b();
                boolean bl = false;
                do {
                    try {
                        Thread.sleep(7L);
                    }
                    catch (Exception exception) {}
                    if (r.b.g != 1) continue;
                    bl = true;
                    break;
                } while (r.b.g != -1);
                if (bl) {
                    f.p = true;
                    l = true;
                    t = 0;
                    f.b(r.y);
                    l = false;
                    n = (byte)2;
                    r.d = false;
                    h = false;
                }
            }
            return;
        }
        if (n == 19) {
            if (f.i.length != 1) {
                n = (byte)2;
                r.d = false;
                h = false;
                f.c(r.y);
                return;
            }
            n = 1;
            return;
        }
        if (n == 18) {
            if (b == 29) {
                if (N.length() == 0 || N == "") {
                    return;
                }
                N = N.substring(0, N.length() - 1);
                return;
            }
            if (N.length() > 9) {
                return;
            }
            char c2 = (char)(97 + b);
            if (b == 26) {
                c2 = ' ';
            }
            if (b == 27) {
                c2 = '(';
            }
            if (b == 28) {
                c2 = ')';
            }
            N = N + c2;
            return;
        }
        if (A) {
            if (f && n == 15 && e != null && e != "") {
                if (e.charAt(0) == '#' && e.charAt(1) == '2' && e.charAt(2) == '2' && e.charAt(3) == '2' && e.charAt(4) == '5') {
                    boolean bl = z = !z;
                }
                if (e.charAt(0) == '#' && e.charAt(1) == '7' && e.charAt(2) == '7' && e.charAt(3) == '7' && e.charAt(4) == '5') {
                    boolean bl = y = !y;
                }
                if (e.charAt(0) == '#' && e.charAt(1) == '8' && e.charAt(2) == '8' && e.charAt(3) == '8' && e.charAt(4) == '5') {
                    g = !g;
                }
            }
            v.d();
            return;
        }
        if (n == 10) {
            v.m();
            return;
        }
        if (R[b] != 0 && B[b] != 10) {
            switch (R[b]) {
                case -3: {
                    r.i = false;
                    break;
                }
                case -2: {
                    r.H = true;
                    r.f();
                    x.c = 60;
                    break;
                }
                case -1: {
                    r.H = false;
                    x.c = 0;
                    break;
                }
                case 1: {
                    v.i();
                    return;
                }
                case 2: {
                    if (r.L = !r.L) {
                        r.h();
                    }
                    return;
                }
                case 3: {
                    r.B = !r.B;
                    return;
                }
                case 4: {
                    r.E = (byte)(r.E + 1);
                    if (r.E > r.x) {
                        r.E = 0;
                    }
                    return;
                }
                case 5: {
                    r.g = !r.g;
                    return;
                }
                case 6: {
                    r.r = !r.r;
                    return;
                }
                case 7: {
                    if (f.V[b * 5 + 4] == 1) {
                        f.V[v.b * 5 + 4] = 0;
                        return;
                    }
                    f.V[v.b * 5 + 4] = 1;
                    return;
                }
                case 8: {
                    r.h = !r.h;
                    return;
                }
                case 9: {
                    r.j = (byte)(r.j + 1);
                    if (r.j >= 2) {
                        r.j = 0;
                    }
                    return;
                }
            }
            if (n == 27 && R[b] != 0) {
                n3 = f.V.length / 5;
                n2 = 0;
                while (n2 < n3) {
                    if (f.V[n2 * 5] == R[b] - 20) {
                        if (f.V[n2 * 5 + 4] == 1) {
                            f.V[n2 * 5 + 4] = 0;
                            return;
                        }
                        f.V[n2 * 5 + 4] = 1;
                        return;
                    }
                    ++n2;
                }
            }
        }
        n3 = B[b];
        switch (n3) {
            case 0: {
                n = 1;
                return;
            }
            case 1: {
                n = (byte)5;
                return;
            }
            case 2: {
                n = (byte)3;
                return;
            }
            case 3: {
                n = (byte)2;
                return;
            }
            case 4: {
                n = (byte)14;
                return;
            }
            case 5: {
                n = (byte)15;
                e = "";
                return;
            }
            case 6: {
                v.m();
                return;
            }
            case 7: {
                n = (byte)4;
                return;
            }
            case 9: {
                n2 = 1;
                f.aj = 0;
                if (R[b] == 120) {
                    f.a(false, false);
                    n2 = r.y;
                }
                if (R[b] >= 100 && R[b] != 120) {
                    n2 = b + 1;
                    r.y = (byte)n2;
                    f.a(true, false);
                }
                if (R[b] <= 12 && R[b] >= 10) {
                    q.a = (byte)(R[b] - 11);
                    f.I();
                }
                r.y = (byte)n2;
                l = true;
                t = 0;
                f.b(n2);
                v.b();
                l = false;
                n = (byte)2;
                r.d = false;
                h = false;
                return;
            }
            case 10: {
                v.a((byte)-1);
                return;
            }
            case 11: {
                r.i = false;
                return;
            }
            case 12: {
                n = (byte)6;
                return;
            }
            case 13: {
                n = (byte)7;
                return;
            }
            case 14: {
                n = (byte)8;
                return;
            }
            case 15: {
                n = (byte)9;
                return;
            }
            case 16: {
                n = (byte)16;
                n3 = 0;
                while (n3 < o.a.length) {
                    o.a[n3] = 0;
                    ++n3;
                }
                o.c = true;
                o.b();
                return;
            }
            case 17: {
                if (!f.p) {
                    l = true;
                    t = 0;
                    f.c(r.y);
                    l = false;
                    r.d = false;
                    h = false;
                    return;
                }
                if (!k.a) break;
                r.M = 1;
                return;
            }
            case 18: {
                f.I();
                q.a = 1;
                l = true;
                t = 0;
                f.b(1);
                l = false;
                n = (byte)2;
                r.d = false;
                h = false;
                return;
            }
            case 19: {
                n = (byte)19;
                return;
            }
            case 20: {
                h = false;
                r.y = (byte)-1;
                return;
            }
            case 21: {
                n = (byte)20;
                return;
            }
            case 22: {
                k.a = true;
                r.b.b();
                f.p = true;
                l = true;
                t = 0;
                f.b(1);
                l = false;
                n = (byte)2;
                r.d = false;
                h = false;
                return;
            }
            case 23: {
                n = (byte)22;
                v.l();
                return;
            }
            case 24: {
                n = (byte)26;
                return;
            }
            case 25: {
                n = (byte)27;
                return;
            }
            case 27: {
                n = (byte)25;
                return;
            }
            case 28: {
                h = false;
                r.d = false;
                f.z = (byte)(G - 20);
                f.e[f.z].t = false;
                return;
            }
            case 29: {
                r.s = true;
                b.c = 0;
                b.b = (byte)3;
                b.b();
                b.a = 0;
                return;
            }
            case 30: {
                n = (byte)28;
                return;
            }
            case 31: {
                v.a((byte)15);
                return;
            }
            case 32: {
                n = (byte)30;
                return;
            }
            case 33: {
                r.b();
                return;
            }
            case 34: {
                r.c();
                return;
            }
            case 35: {
                r.q = false;
                d.c();
            }
        }
    }

    private static void m() {
        if (n == 2 || n == 25) {
            r.d = !r.d;
            boolean bl = h = !h;
        }
        if (n == 27 && !r.d) {
            r.d = !r.d;
            h = !h;
            f.e[f.z].t = true;
            f.z = (byte)-1;
        }
    }

    static void d() {
        if (n == 29) {
            return;
        }
        if (u.a) {
            u.e();
            return;
        }
        v.m();
        switch (n) {
            case 0: 
            case 3: 
            case 4: 
            case 5: 
            case 8: 
            case 14: 
            case 15: 
            case 20: 
            case 30: {
                n = 1;
                return;
            }
            case 6: 
            case 7: 
            case 25: {
                n = (byte)2;
                return;
            }
            case 26: 
            case 28: {
                n = (byte)25;
                return;
            }
            case 27: {
                n = (byte)26;
                return;
            }
            case 1: {
                n = (byte)8;
                return;
            }
            case 22: {
                n = (byte)20;
            }
        }
    }

    public static final void e() {
        if (c != null || s != null) {
            return;
        }
        try {
            byte[] byArray = o.d.b("ccc", -1);
            int n2 = byArray.length / 6;
            c = new byte[n2][6];
            int n3 = 0;
            while (n3 < n2) {
                int n4 = n3 * 6;
                int n5 = 0;
                while (n5 < 6) {
                    v.c[n3][n5] = byArray[n4 + n5];
                    ++n5;
                }
                ++n3;
            }
            s = o.a("ccu");
            return;
        }
        catch (Exception exception) {
            s = null;
            c = null;
            return;
        }
    }

    static final void f() {
        if (x == null) {
            x = new byte[20];
        }
        n n2 = a;
        if (!A) {
            S = (byte)a.a(r.G[5]);
            S = (byte)Math.max(a.a(r.G[14]), S);
            S = (byte)Math.max(a.a(r.G[27]), S);
            S = (byte)Math.max(a.a(r.G[28]), S);
            S = (byte)(S + 5);
            I = (short)160;
            J = (short)208;
            C = (short)(n2.b() + 20);
            D = (short)(n2.b() + 10);
            O = (short)(C - n2.b() >> 1);
            P = (short)(C - D >> 1);
            H = J / C;
            if (H > K) {
                H = K;
            }
            Q = (short)(I - (H * C >> 1));
            return;
        }
        I = (short)160;
        J = (short)230;
        C = (short)(n2.b() + 4);
        O = (short)(C - n2.b() >> 1);
        H = J / C;
        if (H > K) {
            H = K;
        }
        Q = (short)(I - (H * C >> 1));
    }

    private static boolean n() {
        if (r.c <= 0) {
            r.c = (byte)13;
        } else if (r.c != 10) {
            r.c = (byte)(r.c - 1);
            return false;
        }
        return true;
    }

    static final void g() {
        if (!v.n()) {
            return;
        }
        if (n == 18) {
            if ((b = (short)(b + 6)) > 29) {
                b = (short)(b - 6);
            }
            return;
        }
        if (n == 10) {
            ++q;
            return;
        }
        if (!A) {
            if ((b = (short)(b + 1)) >= K) {
                b = 0;
                q = 0;
            }
            if (b >= H + q) {
                ++q;
            }
            return;
        }
        if (H < K && H + q < K) {
            ++q;
        }
    }

    static final void h() {
        if (n == 18) {
            if ((b = (short)(b - 1)) < 0) {
                b = 0;
            }
            return;
        }
        if (R == null || R.length == 0) {
            return;
        }
        if (R[b] == 1) {
            if (x.c != 0) {
                if ((x.c -= 10) == 0) {
                    r.H = false;
                    r.g();
                }
                x.a();
            } else {
                r.H = true;
                r.f();
                x.c = 100;
                x.a();
            }
        }
        if (R[b] == 2) {
            boolean bl = r.L = !r.L;
        }
        if (R[b] == 3) {
            boolean bl = r.B = !r.B;
        }
        if (R[b] == 4 && (r.E = (byte)(r.E - 1)) < 0) {
            r.E = r.x;
        }
    }

    static final void i() {
        if (n == 18) {
            if ((b = (short)(b + 1)) > 29) {
                b = (short)29;
            }
            return;
        }
        if (R == null || R.length == 0) {
            return;
        }
        if (R[b] == 1) {
            if (x.c != 100) {
                if ((x.c += 10) == 10) {
                    r.H = true;
                    r.f();
                }
                x.a();
            } else {
                r.H = false;
                x.c = 0;
                x.a();
                r.g();
            }
        }
        if (R[b] == 2) {
            boolean bl = r.L = !r.L;
        }
        if (R[b] == 3) {
            boolean bl = r.B = !r.B;
        }
        if (R[b] == 4 && (r.E = (byte)(r.E + 1)) > r.x) {
            r.E = 0;
        }
    }

    static final void j() {
        if (!v.n()) {
            return;
        }
        if (n == 18) {
            if ((b = (short)(b - 6)) < 0) {
                b = (short)(b + 6);
            }
            return;
        }
        if (n == 10) {
            if (q > 0) {
                --q;
            }
            return;
        }
        if (!A) {
            if ((b = (short)(b - 1)) < 0) {
                b = (short)(K - 1);
                q = K - H;
            }
            if (b < q) {
                --q;
            }
            return;
        }
        if (q > 0) {
            --q;
        }
    }

    static void a(byte by) {
        h = true;
        r.d = true;
        if (f.p) {
            r.b.a();
            f.p = false;
        }
        l = true;
        t = 0;
        f.g();
        n = 1;
        l = false;
        if (by >= 0) {
            n = by;
        }
        r.g();
        r.f();
    }

    private static final String[] a(String string) {
        string = o.d.d(string);
        return o.d.a(string, a, 219, true);
    }
}

