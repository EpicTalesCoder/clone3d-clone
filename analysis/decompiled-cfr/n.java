/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class n {
    int a;
    private int d;
    private boolean e = true;
    private short[][] f;
    private Image g;
    int b = 1;
    int c = 1;
    private byte[] h = new byte[]{0, 4, 0, 0, 0, 0, 0, 0, 0, 8, 0, 0, 0, 10, 0, 0, 0, 0, 0, 12, 0, 0, 2, 0, 0, 0, 16, 0, 3, 17, 0, 1, 0, -4, 0, 0, 0, 0, 0, 0, 0, -8, 0, 0, 0, -10, 0, 0, 0, 0, 0, -12, 0, 0, -2, 0, 0, 0, -16, 0, -3, -17, -1, 0, 0, 0, 5, -5, 19, -19, 20, -20, 0, 0, 0, 0, 6, -6, 7, -7, 0, 0, 0, 0, 0, 0, 0, 0, 21, -21, 9, -9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 22, -22, 23, -23, 0, 0, 11, -11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 13, -13, 24, -24, 0, 0, 0, 0, 14, -14, 0, 0, 15, -15, 0, 0, 0, 0, 0, 0, 0, 0, 27, -27, 0, 0, 0, 0, 0, 0, 0, 0, 0, 25, -25, 26, -26, 18, -18, 0, 0, 0};
    private int i = 127;
    private String j = "";
    private String k = "";
    private boolean l = true;
    private boolean m = true;

    public final int a(char c2) {
        if (c2 == '\n' || c2 == '\r') {
            return 0;
        }
        int n2 = this.b + this.f[this.a((int)c2)][2];
        c2 = (char)n2;
        return n2;
    }

    private final void c() {
        int n2;
        byte[] byArray = o.d.b("cf" + this.j, -1);
        int n3 = byArray.length / 6;
        if (this.i < n3) {
            this.i = n3;
        }
        this.f = new short[this.i + 2][6];
        int n4 = 0;
        int n5 = 0;
        while (n5 < this.i) {
            n2 = 0;
            while (n2 < 6) {
                this.f[n5][n2] = byArray[n4];
                ++n4;
                ++n2;
            }
            if (this.f[n5][0] < 0) {
                short[] sArray = this.f[n5];
                sArray[0] = (short)(sArray[0] + 256);
            }
            if (this.f[n5][1] < 0) {
                short[] sArray = this.f[n5];
                sArray[1] = (short)(sArray[1] + 256);
            }
            if (n4 >= byArray.length) break;
            ++n5;
        }
        if (this.f[0][2] == 0) {
            this.f[0][2] = this.f[16][2];
        }
        if (this.f[0][2] == 0) {
            this.f[0][2] = this.f[33][2];
        }
        this.f[0][3] = 0;
        if (n3 < 146) {
            this.l = false;
            this.m = false;
            this.e = false;
        } else {
            this.l = true;
            this.m = true;
            this.e = true;
        }
        this.d = this.f[this.a(1062)][3];
        n2 = 0;
        long l2 = 0L;
        n5 = 65;
        while (n5 <= 90) {
            l2 += (long)this.f[this.a(n5)][3];
            if (n2 < this.f[this.a(n5)][3]) {
                n2 = this.f[this.a(n5)][3];
            }
            ++n5;
        }
        this.d = (int)(l2 / 26L);
        this.d = n2;
        n2 = 100;
        n5 = -100;
        n4 = 0;
        while (n4 < this.f.length) {
            int n6 = -this.f[n4][5];
            n3 = -(this.f[n4][3] + this.f[n4][5]);
            if (n5 < n6) {
                n5 = n6;
            }
            if (n2 > n3) {
                n2 = n3;
            }
            ++n4;
        }
        int n7 = n5 - n2;
        if (this.d > n7) {
            this.d = n7;
        }
        if ((n2 = (n3 = n7 - this.d >> 1) - n5) != 0) {
            n5 = 0;
            while (n5 < this.f.length) {
                short[] sArray = this.f[n5];
                sArray[5] = (short)(sArray[5] - n2);
                ++n5;
            }
        }
        n2 = 100;
        n5 = -100;
        n4 = 65;
        while (n4 <= 90) {
            n7 = this.a(n4);
            n3 = -this.f[n7][5];
            n7 = -(this.f[n7][3] + this.f[n7][5]);
            if (n5 < n3) {
                n5 = n3;
            }
            if (n2 > n7) {
                n2 = n7;
            }
            ++n4;
        }
        n7 = n5 - n2;
        n3 = this.d - n7 >> 1;
        if ((n2 = n3 - n5) != 0) {
            n7 = 0;
            while (n7 < this.f.length) {
                short[] sArray = this.f[n7];
                sArray[5] = (short)(sArray[5] - n2);
                ++n7;
            }
        }
        this.a = this.d;
    }

    private final void d() {
        try {
            this.g = o.a("/fnt" + this.k + ".png");
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final int a(Graphics graphics, char c2, int n2, int n3, int n4) {
        n3 += this.d;
        String cfr_ignored_0 = "" + c2;
        n4 = graphics.getClipX();
        int n5 = graphics.getClipY();
        int n6 = graphics.getClipWidth();
        int n7 = graphics.getClipHeight();
        int n8 = this.a((int)c2);
        int n9 = this.f[n8][3];
        n3 -= this.f[n8][5] + n9;
        n9 = this.f[n8][2];
        int n10 = this.f[n8][3];
        int n11 = n2 += this.f[n8][4];
        int n12 = n3;
        if (n2 < n4) {
            n9 -= n4 - n2;
            n11 = n4;
        }
        if (n3 < n5) {
            n10 -= n5 - n3;
            n12 = n5;
        }
        if (n11 + n9 > n4 + n6) {
            n9 = n4 + n6 - n11;
        }
        if (n12 + n10 > n5 + n7) {
            n10 = n5 + n7 - n12;
        }
        if (n9 > 0 && n10 > 0 && n2 >= -n9) {
            graphics.setClip(n11, n12, n9, n10);
            graphics.drawImage(this.g, n2 - this.f[n8][0], n3 - this.f[n8][1], 20);
        }
        graphics.setClip(n4, n5, n6, n7);
        return this.a(c2);
    }

    public final int a(Graphics graphics, char c2, int n2, int n3) {
        int n4 = graphics.getClipX();
        int n5 = graphics.getClipY();
        int n6 = graphics.getClipWidth();
        int n7 = graphics.getClipHeight();
        int n8 = this.a((int)c2);
        short[] sArray = this.f[n8];
        int n9 = sArray[3];
        n3 -= sArray[5] + n9;
        n9 = sArray[2];
        int n10 = sArray[3];
        int n11 = n2 += sArray[4];
        int n12 = n3;
        if (n2 < n4) {
            n9 -= n4 - n2;
            n11 = n4;
        }
        if (n3 < n5) {
            n10 -= n5 - n3;
            n12 = n5;
        }
        if (n11 + n9 > n4 + n6) {
            n9 = n4 + n6 - n11;
        }
        if (n12 + n10 > n5 + n7) {
            n10 = n5 + n7 - n12;
        }
        if (n9 > 0 && n10 > 0) {
            graphics.setClip(n11, n12, n9, n10);
            graphics.drawImage(this.g, n2 - sArray[0], n3 - sArray[1], 20);
        }
        graphics.setClip(n4, n5, n6, n7);
        return this.a(c2);
    }

    public final void a(Graphics graphics, String string, int n2, int n3, int n4) {
        this.a(graphics, string, 0, string.length(), n2, n3, n4);
    }

    public final void a(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13 = n4;
        n5 += this.d;
        if (n6 != 0 && n6 != 20) {
            n12 = n3;
            n11 = n2;
            n10 = n6;
            String string2 = string;
            n n14 = this;
            int[] nArray = new int[2];
            n9 = n14.d + n14.c;
            n8 = 0;
            n7 = 0;
            while (n7 < n12) {
                n8 += n14.a(string2.charAt(n7 + n11));
                ++n7;
            }
            int n15 = n8;
            if ((n10 & 0x20) > 0) {
                nArray[1] = nArray[1] - n9;
            }
            if ((n10 & 2) > 0) {
                nArray[1] = nArray[1] - (n9 >> 1);
            }
            if ((n10 & 8) > 0) {
                nArray[0] = nArray[0] - n15;
            }
            if ((n10 & 1) > 0) {
                nArray[0] = nArray[0] - (n15 >> 1);
            }
            int[] nArray2 = nArray;
            n13 = n4 + nArray2[0];
            n5 += nArray2[1];
        }
        n6 = graphics.getClipX();
        n4 = graphics.getClipY();
        n10 = graphics.getClipWidth();
        n11 = graphics.getClipHeight();
        n12 = n2;
        while (n12 < n2 + n3) {
            char c2 = string.charAt(n12);
            n9 = this.a((int)c2);
            short[] sArray = this.f[n9];
            n8 = sArray[3];
            n7 = n13 + sArray[4];
            n8 = n5 - (sArray[5] + n8);
            int n16 = sArray[2];
            int n17 = sArray[3];
            int n18 = n7;
            int n19 = n8;
            if (n18 < n6) {
                n16 -= n6 - n18;
                n18 = n6;
            }
            if (n19 < n4) {
                n17 -= n4 - n19;
                n19 = n4;
            }
            if (n18 + n16 > n6 + n10) {
                n16 = n6 + n10 - n18;
            }
            if (n19 + n17 > n4 + n11) {
                n17 = n4 + n11 - n19;
            }
            if (n16 > 0 && n17 > 0) {
                graphics.setClip(n18, n19, n16, n17);
                graphics.drawImage(this.g, n7 - sArray[0], n8 - sArray[1], 20);
            }
            if (c2 != '\n' && c2 != '\r') {
                n13 += n16 + this.b;
            }
            ++n12;
        }
        graphics.setClip(n6, n4, n10, n11);
    }

    public static n a(String string, String string2) {
        n n2 = new n();
        new n().k = string;
        n2.j = string2;
        n2.f = null;
        n2.c();
        n2.g = null;
        n2.d();
        return n2;
    }

    public static n a() {
        n n2 = new n();
        new n().f = null;
        n2.c();
        n2.g = null;
        n2.d();
        return n2;
    }

    public final int b() {
        return this.c + this.d;
    }

    private int a(int n2) {
        int n3 = n2;
        if (n2 == 946) {
            n3 = 223;
        }
        if (n3 >= 192 && n3 - 192 < this.h.length) {
            n2 = this.h[n3 - 192];
            if (n2 < 0) {
                n2 = -n2;
                n3 = 100;
                if (this.e) {
                    n3 = 201;
                }
                return n3 + n2;
            }
            n3 = 100;
            if (this.e) {
                n3 = 165;
            }
            return n3 + n2;
        }
        if (n3 > 848) {
            n3 = n2 - 848;
        }
        if (n3 >= 97 && n3 <= 122) {
            n3 = this.l ? (n3 += 35) : (n3 -= 32);
        } else if (n3 >= 192 && n3 <= 223) {
            n3 -= 96;
        } else if (n3 >= 224 && n3 <= 255) {
            n3 = this.m ? (n3 -= 61) : (n3 -= 128);
        } else if (n3 >= 154 && n3 <= 191) {
            n3 -= 26;
        }
        if ((n3 -= 32) < 0 || n3 >= this.i) {
            n3 = 0;
        }
        return n3;
    }

    public final int a(String string) {
        int n2 = 0;
        int n3 = string.length();
        int n4 = 0;
        while (n4 < n3) {
            n2 += this.a(string.charAt(n4));
            ++n4;
        }
        return n2;
    }
}

