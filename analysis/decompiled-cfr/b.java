/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class b {
    private static int d;
    private static int e;
    private static int f;
    private static short g;
    private static int h;
    private static short i;
    private static short j;
    private static int k;
    private static int l;
    private static int m;
    private static byte[][] n;
    static byte a;
    static byte b;
    private static byte o;
    private static short p;
    private static short q;
    private static int r;
    private static int s;
    private static byte t;
    private static byte u;
    private static short[] v;
    private static byte w;
    private static int x;
    static byte c;
    private static byte y;
    private static byte[] z;
    private static short[] A;
    private static byte[] B;
    private static int C;

    static {
        l = 0;
        k = 34;
        C = 3;
        m = 3;
        s = 5;
        r = 4;
        f = 240;
        d = 320;
        B = new byte[]{11, 9, 9, 9, 5, 1};
        n = new byte[][]{{1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 0, 0, 1}, {1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 0, 0, 0, 1, 0, 1}, {0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1}, {0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0}, {1, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1}, {1, 1}};
        y = 0;
        h = f >> 1;
        x = 10;
        e = 0;
        i = 0;
        t = 0;
        u = 0;
        o = 0;
        b = 0;
        a = 0;
        c = 0;
    }

    static void a(Graphics graphics) {
        Object object = graphics;
        object.setColor(0);
        object.fillRect(0, k, f, d - (k << 1));
        r.a(object, false);
        object = graphics;
        r.o.a((Graphics)object, r.G[10], 240 - r.o.a(r.G[10]) - 1, 320 - (34 + r.o.a >> 1), 20);
        int n2 = n[2].length / B[2] * m >> 3;
        int n3 = B[2] * C >> 1;
        r.o.a((Graphics)object, "level: " + (a + 1), 1, 34 - r.o.a >> 1, 20);
        int n4 = 0;
        while (n4 < b) {
            b.a(object, 2, n3 + 1 + n4 * (B[2] + 1) * C, d - (n2 + 34 >> 1));
            ++n4;
        }
        object.setColor(48698);
        object.fillRect(0, 34, 240, 1);
        object.fillRect(0, 286, 240, 1);
        if (c == 0) {
            if (a == 0) {
                object = "start game";
                r.o.a(graphics, (String)object, f - r.o.a((String)object) >> 1, d - r.o.b() >> 1, 20);
                return;
            }
            object = "level " + (a + 1);
            r.o.a(graphics, (String)object, f - r.o.a((String)object) >> 1, d - r.o.b() >> 1, 20);
            return;
        }
        if (c == 2) {
            object = "game over";
            r.o.a(graphics, (String)object, f - r.o.a((String)object) >> 1, d - r.o.b() >> 1, 20);
            return;
        }
        if (c == 3) {
            object = "you won!!!";
            r.o.a(graphics, (String)object, f - r.o.a((String)object) >> 1, d - r.o.b() >> 1, 20);
            return;
        }
        int n5 = 0;
        while (n5 < 20) {
            if (z[n5] > 0) {
                b.a(graphics, (int)y, A[n5 << 1], A[(n5 << 1) + 1]);
            } else if (z[n5] != 0) {
                b.a(graphics, -z[n5] + 2, A[n5 << 1], A[(n5 << 1) + 1]);
                int n6 = n5;
                z[n6] = (byte)(z[n6] + 1);
            }
            ++n5;
        }
        n5 = 0;
        while (n5 < 10) {
            if ((v[n5 * 3 + 2] & 0x100) != 0) {
                b.a(graphics, 5, v[n5 * 3], v[n5 * 3 + 1]);
            }
            ++n5;
        }
        if (o > 0) {
            b.a(graphics, 2, h, d - k - (n[2].length / B[2] * m >> 1));
            return;
        }
        if (o != 0) {
            if (o >= -30 && o <= -28) {
                b.a(graphics, -o + 2 - 27, h, d - k - (n[2].length / B[2] * m >> 1));
            }
            o = (byte)(o + 1);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4) {
        byte[] byArray = n[n2];
        int n5 = B[n2];
        int n6 = byArray.length / n5;
        int n7 = n5 * C >> 1;
        int n8 = n6 * m >> 1;
        n4 -= n2;
        n2 = 0;
        while (n2 < n6) {
            int n9 = 0;
            while (n9 < n5) {
                if (byArray[n2 * n5 + n9] != 0) {
                    int n10 = n4 + m * n2 - n8;
                    int n11 = n3 + C * n9 - n7;
                    Graphics graphics2 = graphics;
                    graphics2.setColor(48698);
                    graphics2.fillRect(n11, n10, C, m);
                    graphics2.setColor(21274);
                    graphics2.drawRect(n11, n10, C, m);
                }
                ++n9;
            }
            ++n2;
        }
    }

    static void a() {
        if (c != 1) {
            if (c == 2 || c == 3) {
                c = 0;
                b = (byte)3;
                b.b();
                a = 0;
            } else {
                c = 1;
            }
            r.u = true;
            return;
        }
        if (o <= 0) {
            return;
        }
        if (t == 0) {
            b.a(h, d - (k << 1) - (n[2].length / B[2] * m >> 1), (byte)(-d >> 5), (byte)0);
            t = (byte)10;
        }
    }

    static void b() {
        int n2;
        c = 0;
        t = 0;
        u = 0;
        o = 1;
        b = (byte)3;
        if (A == null) {
            a = 0;
        }
        q = 0;
        p = 0;
        w = (byte)-1;
        if (A == null) {
            A = new short[40];
        }
        if (z == null) {
            z = new byte[20];
        }
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        e = B[2] * C;
        if (v == null) {
            v = new short[30];
        } else {
            n2 = 0;
            while (n2 < v.length) {
                b.v[n2] = 0;
                ++n2;
            }
        }
        int n8 = 3;
        while (n8 > 0) {
            n3 = B[0] * C;
            n4 = n[0].length / B[0] * m;
            n5 = n3 >> 2;
            n6 = n4;
            n7 = (n5 + n3) * s;
            n2 = (n6 + n4) * r;
            if (n2 - 5 <= d - (k << 1) >> 1) break;
            --C;
            --m;
            --n8;
        }
        i = (short)(f - n7 >> 1);
        j = (short)(f - n7 >> 1);
        g = (short)(n5 + n3);
        n3 = 0;
        n5 = 0;
        while (n5 < 20) {
            b.z[n5] = 1;
            b.A[n5 << 1] = (short)(0 + j + n5 % s * g + (g >> 1));
            b.A[(n5 << 1) + 1] = (short)(k + n3 * (n6 + n4) + (n6 + n4 >> 1));
            if ((n5 + 1) % s == 0) {
                ++n3;
            }
            ++n5;
        }
    }

    static void c() {
        int n2;
        int n3;
        int n4;
        if (c <= 0) {
            return;
        }
        if (p >= r) {
            p = 0;
            if (Math.abs(q / r) >= 7) {
                w = -w;
            }
        }
        int n5 = p * s;
        int n6 = 0;
        int n7 = 0;
        if (u == 0) {
            n4 = 19;
            while (n4 >= 0) {
                if (z[n4] == 0) {
                    ++n7;
                }
                if (z[n4] > 0 && h < A[n4 << 1] + (B[0] * C >> 1) && h > A[n4 << 1] - (B[0] * C >> 1)) {
                    n3 = n4 + s;
                    n2 = 0;
                    while (n3 < 19) {
                        if (z[n3] == 1) {
                            n2 = 1;
                            break;
                        }
                        n3 += s;
                    }
                    if (n2 == 0 && o == 1) {
                        b.a(h, A[(n4 << 1) + 1] + (n[0].length / B[0] * m >> 1), (byte)(d >> 5), (byte)1);
                        u = (byte)(20 - a);
                        break;
                    }
                }
                --n4;
            }
        }
        if (n7 == s * r) {
            b.b();
            c = 0;
            a = (byte)(a + 1);
            if (a >= 21) {
                c = (byte)3;
            }
        }
        n4 = n5;
        while (n4 < n5 + 5) {
            b.A[n4 << 1] = (short)(j + g * n6 + (g >> 1) + (q / r * i >> 3));
            ++n6;
            ++n4;
        }
        p = (short)(p + 1);
        q = (short)(q + w);
        n3 = n[0].length / B[0];
        n2 = 0;
        while (n2 < 10) {
            n6 = n2 * 3;
            if ((v[n6 + 2] & 0x100) != 0) {
                int n8 = n6 + 1;
                v[n8] = (short)(v[n8] + (byte)v[n6 + 2]);
                if (v[n6 + 1] < m + 2 + k || v[n6 + 1] > d - k - m - 1) {
                    b.v[n6 + 2] = 0;
                } else {
                    n5 = 0;
                    while (n5 < 20) {
                        if (z[n5] > 0 && v[n6] > A[n5 << 1] - (B[0] * C >> 1) && v[n6] < A[n5 << 1] + (B[0] * C >> 1) && v[n6 + 1] >= A[(n5 << 1) + 1] - (n3 * m >> 1) && v[n6 + 1] <= A[(n5 << 1) + 1] + (n3 * m >> 1) && (byte)v[n6 + 2] < 0) {
                            b.z[n5] = -3;
                            b.v[n6 + 2] = 0;
                            break;
                        }
                        ++n5;
                    }
                    if ((byte)v[n6 + 2] > 0 && o > 0 && v[n6 + 1] < d - k - m - 1 && v[n6 + 1] > d - k - m - 1 - n[2].length / B[2] * m && v[n6] > h - (B[2] * C >> 1) && v[n6] < h + (B[2] * C >> 1)) {
                        o = (byte)-30;
                        b = (byte)(b - 1);
                        b.v[n6 + 2] = 0;
                    }
                }
            }
            ++n2;
        }
        if ((y = (byte)(y + 1)) >= 2) {
            y = 0;
        }
        if (t > 0) {
            t = (byte)(t - 1);
        }
        if (u > 0) {
            u = (byte)(u - 1);
        }
        if (o == 0) {
            if (b != 0) {
                o = 1;
                return;
            }
            c = (byte)2;
        }
    }

    static void a(boolean bl) {
        if (o <= 0) {
            return;
        }
        if (bl) {
            if (e > (h -= x)) {
                h = e;
            }
            return;
        }
        if (f - e < (h += x)) {
            h = f - e;
        }
    }

    private static void a(int n2, int n3, byte by, byte n4) {
        int n5 = n4;
        while (n5 < 10) {
            n4 = n5 * 3;
            if ((v[n4 + 2] & 0x100) == 0) {
                b.v[n4] = (short)n2;
                b.v[n4 + 1] = (short)n3;
                b.v[n4 + 2] = (short)(0x100 | (short)(by & 0xFF));
                return;
            }
            ++n5;
        }
    }
}

