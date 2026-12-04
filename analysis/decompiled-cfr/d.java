/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 *  javax.microedition.rms.RecordStore
 */
import GlomoReg.GlomoCountry;
import GlomoReg.GlomoRegistrator;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.rms.RecordStore;

public final class d {
    private static int[] a;
    private static int[] b;
    private static int[] c;
    private static int d;
    private static int e;
    private static String[][] f;
    private static int g;
    private static byte[] h;
    private static boolean i;
    private static boolean j;
    private static int k;
    private static int l;
    private static boolean m;
    private static boolean n;
    private static long o;
    private static long p;
    private static int[] q;
    private static int[] r;
    private static String[][] s;
    private static String[][] t;
    private static boolean u;
    private static int v;
    private int w = 2;
    private char[] x;
    private static int y;
    private static long z;
    private static int A;
    private static int B;
    private static boolean C;
    private static n D;
    private static n E;
    private static String[] F;
    private static r G;
    private static int[] H;
    private static int[] I;
    private static int[] J;
    private static int[] K;
    private static int[] L;
    private static int[] M;
    private static int[] N;
    private static int[] O;
    private static int P;
    private static int[] Q;
    private static int[] R;
    private int S;
    private int T;
    private int U;
    private n V;
    private int W = 6;
    private int X = 5;
    private String Y;
    private boolean Z = false;
    private boolean aa = false;
    private static String ab;
    private int ac;
    private int ad;
    private int ae;
    private static int af;
    private static boolean ag;
    private static boolean ah;
    private static int ai;
    private static int aj;
    private static boolean ak;
    private static boolean al;
    private int[] am = new int[]{1668050798, 1696609092};
    private static String[] an;
    private static int[] ao;
    private static int ap;
    private static int aq;
    private static int[] ar;
    private static int[] as;
    private static int[] at;
    private static int[][] au;
    private static Player av;
    private static GlomoRegistrator aw;
    private static d ax;
    private static boolean ay;
    private int az = 6;
    private int aA = 6;
    private static int aB;
    private static int[][] aC;
    private static String[][] aD;
    private static int aE;
    private static long aF;
    private static long aG;
    private static int[] aH;
    private static int[] aI;
    private static int aJ;
    private static byte aK;
    private static byte aL;

    static {
        int[] nArray = new int[]{1296389185, 759778886, 793592142, 1229342035, 1412320582};
        int[] nArray2 = new int[]{1399874915, 0x69666963, 1635019119, 0x6E000000};
        int[] nArray3 = new int[]{1296647248, 758263344};
        a = new int[]{1684368640};
        (new int[1])[0] = 1819934720;
        b = new int[]{1684890368};
        int[] nArray4 = new int[]{1296647276, 1702112586, 1634872661, 1380712448};
        u = true;
        aH = new int[]{1296647276, 1702112598, 1701733487, 0x72000000};
        aI = new int[]{1313166368, 1281981025, 1919156224};
        ar = new int[]{1296647276, 1702112590, 1634559232};
        i = true;
        Q = new int[32];
        R = new int[Q.length];
        ap = 0;
        aJ = 0;
        P = d;
        aB = 0;
        af = 0;
        aj = 894;
        aE = 32;
        aL = (byte)-58;
        aK = (byte)2;
        C = true;
        ay = false;
        au = new int[][]{{83, 104, 111, 114, 116, 45, 78, 117, 109, 98, 101, 114}, {67, 111, 100, 101}, {80, 97, 121, 109, 101, 110, 116, 45, 84, 101, 120, 116}};
        c = new int[]{71, 97, 109, 101, 45};
        F = new String[au.length];
        aC = new int[][]{{110, 111, 116, 83, 77, 83}, {106, 97, 118, 97, 120, 46, 119, 105, 114, 101, 108, 101, 115, 115, 46, 109, 101, 115, 115, 97, 103, 105, 110, 103, 46, 77, 101, 115, 115, 97, 103, 101}};
        B = 3;
        A = e - 4;
        v = d - 10 - B;
        y = 2;
        ao = new int[]{1296647276, 1702112595, 761491300, 0x65000000};
        g = 0;
        at = new int[]{1869753968, 1852243968};
        q = new int[]{1684368689};
        r = new int[]{1684368690};
        h = new byte[64];
        as = new int[]{1852990573};
        H = new int[]{1835623282, 1868915817, 1953066862, 779119713, 1952870258, 0x6D000000};
        I = new int[]{1885892462, 1697540461, 1701380096};
        J = new int[]{1668246830, 1852795753, 1630423373, 1162412032};
        K = new int[]{1668246830, 1936682617, 1701996899, 1936945006, 778661221, 0x69000000};
        L = new int[]{1229800777};
        M = new int[]{1668246830, 1836020847, 1919904865, 776555845, 0x49000000};
        N = new int[]{1668246830, 1935764851, 1970169646, 1768777065};
        O = new int[]{1668246830, 1936287085, 1701737262, 1768777065};
        ab = "";
    }

    private d(r r2, n n2) {
        this.T = e / 2;
        this.S = d / 2;
        G = r2;
        D = n2;
        if (D == null) {
            D = n.a();
        }
        if (D == null) {
            D = n.a("0", "0");
        }
        if (D == null) {
            D = n.a("1", "1");
        }
        e = G.getWidth();
        P = d = G.getHeight();
        A = e - 4;
        v = d - 10 - B;
    }

    private static String f() {
        String string = null;
        try {
            string = NET_Lizard.a.getAppProperty(d.a(ao));
        }
        catch (Exception exception) {}
        return string;
    }

    private final void a(String string) {
        if (string == null) {
            return;
        }
        int n2 = string.length();
        this.x = new char[n2];
        n2 = 0;
        while (n2 < string.length()) {
            this.x[n2] = string.charAt(n2);
            ++n2;
        }
    }

    public static d a(r object, n n2) {
        if (ax != null && G != null) {
            return ax;
        }
        object = new d((r)object, n2);
        ax = object;
        return object;
    }

    private static byte[] a(String string, byte[] byArray) {
        boolean bl = false;
        try {
            string = RecordStore.openRecordStore((String)string, (boolean)true);
            if (string.getNumRecords() == 1) {
                string.getRecord(1, byArray, 0);
                bl = true;
            }
            string.closeRecordStore();
        }
        catch (Exception exception) {}
        if (!bl) {
            int n2 = 0;
            while (n2 < byArray.length) {
                byArray[n2] = 0;
                ++n2;
            }
        }
        return byArray;
    }

    private static final String b(String string) {
        if (string != null) {
            while (string.length() > 0 && string.charAt(0) == ' ') {
                string = string.substring(1, string.length());
            }
            while (string.length() > 0 && string.charAt(string.length() - 1) == ' ') {
                string = string.substring(0, string.length() - 1);
            }
        }
        return string;
    }

    private static void c(String string) {
        try {
            an = o.d.a(string, E, A, true);
            return;
        }
        catch (Exception exception) {
            an = null;
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    static final boolean a(boolean var0) {
        block13: {
            block14: {
                v0 = var0;
                var0 = 1;
                var0 = v0;
                if (v0 != 0) {
                    d.z = 0L;
                    d.k = 0;
                    d.an = null;
                    return false;
                }
                d.j = d.j == false;
                var3_1 = System.currentTimeMillis();
                if (d.an == null && d.n) {
                    d.z = var3_1 - d.o;
                    d.n = false;
                }
                if (d.an != null) {
                    if (d.ai != 0) {
                        var5_2 = System.currentTimeMillis();
                        if ((d.ag || d.ah) && var5_2 - d.aF >= 88L && (d.ag || var5_2 - d.aG >= 500L)) {
                            var0 = d.k();
                            d.ag = false;
                            return (boolean)var0;
                        }
                    }
                    return false;
                }
                var8_3 = var3_1;
                if (d.z == 0L || d.z > var8_3) {
                    d.z = var8_3;
                    d.k = 0;
                }
                if (d.j || var3_1 - d.p > 80L) {
                    ++d.k;
                    d.p = var3_1;
                }
                if (!((var8_3 = var3_1) < d.z + (long)d.aE)) break block13;
                var9_6 = var8_4 = d.k;
                var0 = 0;
                var1_7 = 0;
                while (var9_6 > 0) {
                    var9_6 >>= 1;
                    ++var0;
                }
                if (var0 <= 20) ** GOTO lbl42
                v1 = false;
                break block14;
lbl-1000:
                // 1 sources

                {
                    var0 >>= 1;
                    ++var1_7;
lbl42:
                    // 2 sources

                    ** while (var0 > 0)
                }
lbl43:
                // 1 sources

                v1 = var1_7 <= 4;
            }
            if (v1) {
                return false;
            }
        }
        var8_5 = var3_1;
        if (d.z > 2L) {
            ++d.af;
        }
        if (d.z > 2L) {
            d.c(18);
        } else {
            d.c(3);
        }
        d.z = 0L;
        d.h();
        d.C = true;
        d.g();
        return false;
    }

    static boolean a() {
        return !i;
    }

    private static final void g() {
        int n2;
        if (E == null) {
            E = D;
        }
        if (E == null) {
            E = n.a();
        }
        ay = false;
        d.h();
        String string = d.b(c);
        an = null;
        m = d < 127;
        A = e - 8;
        v = d - 5 - 2 * B - (E.b() + y);
        if (!m) {
            v -= 2 * (E.b() + y);
        }
        String[] stringArray = new String[3];
        boolean bl = false;
        int n3 = 0;
        while (n3 < 3) {
            if (u) {
                stringArray[n3] = NET_Lizard.a.getAppProperty(string + (n3 + 1));
            }
            if (stringArray[n3] != null) {
                bl = true;
            }
            ++n3;
        }
        int n4 = 0;
        while (n4 < F.length) {
            try {
                d.F[n4] = null;
                if (u) {
                    d.F[n4] = NET_Lizard.a.getAppProperty(d.b(au[n4]));
                }
            }
            catch (Exception exception) {
                d.F[n4] = null;
            }
            ++n4;
        }
        n4 = F[0] == null || F[1] == null ? 1 : 0;
        String string2 = null;
        if (n4 != 0) {
            n4 = 0;
            while (n4 < F.length) {
                try {
                    d.F[n4] = t[4][n4 + 1];
                }
                catch (Exception exception) {
                    d.F[n4] = null;
                }
                ++n4;
            }
            try {
                string2 = t[4][F.length + 1];
            }
            catch (Exception exception) {}
            if (C && F[0] != null && F[1] != null) {
                aq = 0;
                ay = true;
                n4 = 0;
                while (n4 < F.length) {
                    d.F[n4] = null;
                    ++n4;
                }
                string2 = null;
            }
        }
        String string3 = t[0][0] + '\r' + t[0][1];
        if (!C) {
            string3 = t[0][1];
        }
        if (F[0] != null && F[0].length() > 0 && F[1] != null && F[1].length() > 0) {
            string3 = string3 + t[0][2] + F[0] + t[0][3] + F[1] + '\r';
        } else if (ay) {
            string3 = string3 + t[2][3] + '\r' + '\r' + t[2][4] + '\r' + '\r';
            n2 = 0;
            while (n2 < t.length) {
                block31: {
                    try {
                        if (t[n2 + 4] == null || t[n2 + 4].length < 3 || t[n2 + 4][0] == null || t[n2 + 4][0].charAt(0) != '*') break block31;
                        string3 = string3 + t[n2 + 4][0] + '\r' + '\r';
                    }
                    catch (Exception exception) {
                        break;
                    }
                }
                ++n2;
            }
        } else {
            string3 = string3 + t[3][0] + '\r' + t[3][1];
        }
        if (F[2] != null && F[2].length() > 0) {
            string3 = string3 + '\r' + F[2] + '\r';
        }
        if (string2 != null) {
            string3 = string3 + '\r' + string2 + '\r';
        }
        if (bl) {
            string3 = string3 + '\r' + t[1][0] + t[1][1] + t[1][2] + NET_Lizard.a.getAppProperty(d.b(au[0])) + t[1][3] + '\r' + '\r';
            n2 = 0;
            while (n2 < 3) {
                if (stringArray[n2] != null) {
                    string3 = string3 + stringArray[n2] + '\r';
                }
                ++n2;
            }
        }
        d.c(string3);
    }

    private static boolean h() {
        boolean bl = d.p() > 0;
        if (bl && u && NET_Lizard.a.getAppProperty(d.b(aC[0])) != null) {
            bl = false;
        }
        return bl;
    }

    private final char b(int n2) {
        if (n2 < this.x.length) {
            return this.x[n2];
        }
        if (n2 == this.x.length) {
            return ' ';
        }
        return '<';
    }

    private final void i() {
        this.Z = false;
        ai = 0;
        if (aw.checkSerial(ab)) {
            d.c(12);
            return;
        }
        d.c(21);
    }

    private final int a(Graphics graphics, String string, int n2, boolean bl) {
        int n3 = this.V.a(string);
        if (n3 < e / 3) {
            n3 = e / 3;
        }
        int n4 = e - n3 >> 1;
        int n5 = 1;
        int n6 = this.V.b() - this.V.c + 2;
        if (bl) {
            graphics.setClip(0, 0, e, d);
            ++n6;
            if (e >= 240) {
                ++n6;
            }
            n5 = n6 + 2 - (this.V.b() - this.V.c) >> 1;
            graphics.setColor(0, 0, 0);
            graphics.drawRect(n4 - 5 - 1, n2 - 1, n3 + 10 - 1 - 1 + 2, n6 + 2 - 1 + 2);
            graphics.setColor(0, 190, 58);
            graphics.drawRect(n4 - 5 - 2, n2 - 2, n3 + 10 - 1 - 1 + 4, n6 + 2 - 1 + 4);
        } else {
            ++n6;
            if (e >= 240) {
                ++n6;
            }
        }
        graphics.setColor(255, 255, 255);
        D.a(graphics, string, e - this.V.a(string) >> 1, n2 + n5, 20);
        return n2 + n6 + 4 + 1;
    }

    private final void a(boolean n2, String string) {
        this.aA = aw.getActivationKeySize();
        this.az = aw.getActivationKeySize();
        this.T = e - 4 - (e >> 4);
        this.S = d - 4 - (d >> 4);
        if (D == null) {
            D = E;
        }
        this.V = D;
        this.aa = true;
        this.Z = true;
        if (this.aa) {
            this.ac = 48;
            this.U = 57;
            this.a(s[33][0]);
            this.Y = s[32][0];
            this.ac = 0;
            this.U = this.ac + this.x.length - 1;
        } else {
            this.Y = s[32][0];
            this.ac = 65;
            this.U = 90;
            this.a(s[33][0]);
            this.ac = 0;
            this.U = this.ac + this.x.length - 1;
        }
        int n3 = n2 = this.U - this.ac + this.w + 1;
        int n4 = 0;
        int n5 = 0;
        while (n5 * n5 <= n3) {
            n4 = n5++;
        }
        this.W = n4;
        if (this.W <= 0) {
            this.W = 1;
        }
        if (this.W * (n3 = this.V.a('W') + 2) > this.T) {
            this.W = this.T / n3;
        }
        if (this.W <= 0) {
            this.W = 1;
        }
        this.X = n2 / this.W;
        this.W = (this.T * this.W << 1) / (this.T + this.S);
        this.X = (this.S * this.X << 1) / (this.T + this.S);
        if (this.W <= 0) {
            this.W = 1;
        }
        if (this.X <= 0) {
            this.X = 1;
        }
        n3 = 0;
        while (n3 < 3) {
            if (this.X > 1) {
                ++this.W;
                --this.X;
            }
            ++n3;
        }
        while (this.W * this.X > n2 & this.X > 1) {
            --this.X;
        }
        while (this.W * this.X < n2) {
            ++this.X;
        }
        this.ad = 0;
        this.ae = 0;
        ab = "";
        ai = 0;
    }

    private static String a(int[] nArray) {
        String string = new String();
        int n2 = 0;
        while (n2 < nArray.length) {
            long l2 = nArray[n2];
            if (l2 < 0L) {
                l2 += 0x100000000L;
            }
            string = string + (char)((l2 & 0xFF000000L) >> 24);
            byte by = (byte)((l2 & 0xFF0000L) >> 16);
            if (by == 0) break;
            string = string + (char)by;
            by = (byte)((l2 & 0xFF00L) >> 8);
            if (by == 0) break;
            string = string + (char)by;
            by = (byte)(l2 & 0xFFL);
            if (by == 0) break;
            string = string + (char)by;
            ++n2;
        }
        return string;
    }

    private static String b(int[] nArray) {
        char[] cArray = new char[nArray.length];
        int n2 = 0;
        while (n2 < cArray.length) {
            cArray[n2] = (char)nArray[n2];
            ++n2;
        }
        return new String(cArray);
    }

    protected static final boolean a(int n2) {
        if (d.e()) {
            ai = n2;
            ak = false;
            if (n2 == 42 || n2 == -6 || n2 == -7 || n2 == -5 || n2 == 48) {
                ag = true;
                ah = false;
            } else {
                ah = true;
                ag = false;
            }
            ag = true;
            aG = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    protected static final boolean b() {
        if (d.e()) {
            if (ak) {
                ai = 0;
            } else {
                al = true;
            }
            return true;
        }
        return false;
    }

    private static boolean j() {
        if (an == null) {
            return false;
        }
        if (d.ax.Z) {
            int n2;
            d d2 = ax;
            int n3 = 0;
            boolean bl = false;
            boolean bl2 = false;
            boolean bl3 = false;
            switch (ai) {
                case -3: 
                case 52: {
                    --d2.ad;
                    n3 = 1;
                    break;
                }
                case -4: 
                case 54: {
                    ++d2.ad;
                    bl = true;
                    break;
                }
                case -1: 
                case 50: {
                    --d2.ae;
                    bl2 = true;
                    break;
                }
                case -2: 
                case 56: {
                    ++d2.ae;
                    bl3 = true;
                }
            }
            if (d2.ad < 0) {
                d2.ad = d2.W - 1;
            }
            if (d2.ad >= d2.W) {
                d2.ad = 0;
            }
            if (d2.ae < 0) {
                d2.ae = d2.X - 1;
            }
            if (d2.ae >= d2.X) {
                d2.ae = 0;
            }
            if ((n2 = d2.ac + d2.ad + d2.W * d2.ae) > d2.U + d2.w) {
                if (bl) {
                    d2.ad = 0;
                }
                if (bl3) {
                    d2.ae = 0;
                }
                if (bl2) {
                    d2.ae = d2.X - 2;
                }
                if (n3 != 0) {
                    d2.ad = d2.U - d2.ac + d2.w - d2.W * (d2.X - 1);
                }
            }
            if (ai == 53 || ai == -6 || ai == -5) {
                if (n2 <= d2.U || d2.b(n2) == ' ') {
                    if (!d2.aa & ab.length() > 0 || d2.b(n2) != ' ') {
                        n3 = d2.T;
                        if (ab != null && ab.length() > 0 && (D.a(ab + "  ") > n3 || ab.length() >= d2.az)) {
                            ab = ab.substring(0, ab.length() - 1);
                        }
                        ab = ab + d2.b(n2);
                    }
                } else if (ab != null && ab.length() > 0) {
                    ab = ab.substring(0, ab.length() - 1);
                }
            }
            if (ai == -7 || ai == 35) {
                while (ab.length() > 0) {
                    if (ab.charAt(ab.length() - 1) != ' ') break;
                    ab = ab.substring(0, ab.length() - 1);
                }
                if (ab.length() > 0 && ab.length() >= d2.aA) {
                    d2.i();
                }
            }
            return false;
        }
        switch (ai) {
            case -1: 
            case 50: {
                if (l <= 0) break;
                --l;
                break;
            }
            case -2: 
            case 56: {
                try {
                    if (l >= aD[1].length - 1) break;
                    ++l;
                }
                catch (Exception exception) {}
                break;
            }
            case -6: 
            case -5: 
            case 53: {
                switch (ap) {
                    case 0: {
                        if (!aw.setCountry(l)) break;
                        d.c(3);
                        break;
                    }
                    case 3: {
                        if (l == 0) {
                            d.c(15);
                        }
                        if (l == 1) {
                            ax.a(true, null);
                        }
                        if (l != 2) break;
                        d.c(0);
                        break;
                    }
                    case 15: {
                        if (aw.requestSerial()) {
                            d.c(6);
                            break;
                        }
                        d.c(9);
                        break;
                    }
                    default: {
                        d.c(3);
                        break;
                    }
                    case 12: {
                        r.l = false;
                    }
                    case 24: {
                        an = null;
                        ai = 0;
                        al = false;
                        return true;
                    }
                }
                ai = 0;
                al = false;
                break;
            }
            case -7: 
            case 35: {
                an = null;
                ai = 0;
                al = false;
                return true;
            }
        }
        return false;
    }

    private static boolean k() {
        aF = System.currentTimeMillis();
        ak = true;
        boolean bl = d.j();
        if (al) {
            ai = 0;
            al = false;
        }
        return bl;
    }

    private static final void c(int n2) {
        int n3;
        aJ = 0;
        P = d;
        if (E == null) {
            E = D;
        }
        if (E == null) {
            E = n.a();
        }
        int n4 = aw.getCountryInfo().id_int();
        Vector vector = aw.getCountriesList();
        if (n2 == 3 && n4 < 0) {
            n2 = 0;
        }
        int n5 = vector.size();
        int n6 = 0;
        while (n6 < n5) {
            ((GlomoCountry.GlomoCountryShort)vector.elementAt(n6)).id();
            ++n6;
        }
        d.R[d.ap] = aB;
        d.Q[d.ap] = l;
        ap = n2;
        aB = R[n2];
        l = Q[n2];
        aD = null;
        aD = new String[3][];
        String string = "";
        if (s[n2] != null) {
            n3 = 0;
            while (n3 < s[n2].length) {
                string = string + s[n2][n3];
                if (n2 == 15) {
                    if (n3 == 0) {
                        string = string + " " + aw.getCountryInfo().srvNumReg();
                    }
                    if (n3 == 1) {
                        string = string + " " + aw.getActivationKey();
                    }
                    if (n3 == 2) {
                        string = string + '\r' + aw.getCountryInfo().priceReg();
                    }
                }
                if (n3 < s[n2].length - 1) {
                    string = string + '\r';
                }
                ++n3;
            }
        }
        if (n2 == 3) {
            n3 = 0;
            while (n3 < n5) {
                int n7 = ((GlomoCountry.GlomoCountryShort)vector.elementAt(n3)).id();
                if (n7 == n4) {
                    string = ((GlomoCountry.GlomoCountryShort)vector.elementAt(n3)).name();
                    d.aD[0] = new String[]{string};
                }
                ++n3;
            }
        }
        d.aD[0] = o.d.a(string, E, e - E.a(" "), true);
        d.aD[1] = s[n2 + 1];
        if (n2 == 0) {
            d.aD[1] = new String[n5];
            n3 = 0;
            while (n3 < n5) {
                d.aD[1][n3] = ((GlomoCountry.GlomoCountryShort)vector.elementAt(n3)).name();
                ++n3;
            }
        }
    }

    private boolean l() {
        if (E == null) {
            E = D;
        }
        if (E == null) {
            E = n.a();
        }
        ay = false;
        g = 0;
        try {
            f = o.d.c(d.a(r));
        }
        catch (Exception exception) {}
        if (f == null) {
            return false;
        }
        int n2 = 0;
        String[] stringArray = f[n2 << 1];
        String string = "";
        if (stringArray != null) {
            int n3 = 0;
            while (n3 < stringArray.length) {
                if (stringArray[n3] != null) {
                    string = string + stringArray[n3];
                }
                string = string + '\r';
                ++n3;
            }
        }
        d.c(string);
        while (true) {
            if (an != null && ai != 0) {
                long l2 = System.currentTimeMillis();
                if ((ag || ah) && l2 - aF >= 88L && (ag || l2 - aG >= 500L)) {
                    d.k();
                    ag = false;
                }
            }
            if (!d.e()) break;
            G.repaint();
            G.serviceRepaints();
            try {
                Thread.sleep(7L);
            }
            catch (Exception exception) {}
        }
        an = null;
        return false;
    }

    private static String m() {
        String string = "";
        String string2 = null;
        try {
            string2 = System.getProperty(d.a(I));
            if (string2 != null) {
                string = string + string2;
            }
        }
        catch (Exception exception) {}
        if (string2 == null) {
            try {
                string2 = System.getProperty(d.a(J));
                if (string2 != null) {
                    string = string + string2;
                }
            }
            catch (Exception exception) {}
        }
        if (string2 == null) {
            try {
                string2 = System.getProperty(d.a(K));
                if (string2 != null) {
                    string = string + string2;
                }
            }
            catch (Exception exception) {}
        }
        if (string2 == null) {
            try {
                string2 = System.getProperty(d.a(L));
                if (string2 != null) {
                    string = string + string2;
                }
            }
            catch (Exception exception) {}
        }
        if (string2 == null) {
            try {
                string2 = System.getProperty(d.a(M));
                if (string2 != null) {
                    string = string + string2;
                }
            }
            catch (Exception exception) {}
        }
        if (string2 == null) {
            try {
                string2 = System.getProperty(d.a(N));
                if (string2 != null) {
                    string = string + string2;
                }
            }
            catch (Exception exception) {}
        }
        if (string2 == null) {
            try {
                string2 = System.getProperty(d.a(O));
                if (string2 != null) {
                    string = string + string2;
                }
            }
            catch (Exception exception) {}
        }
        try {
            string = string + System.getProperty(d.a(H));
        }
        catch (Exception exception) {}
        if (string == null || string.length() <= 0) {
            string = "phoneNull";
        }
        return string;
    }

    private static int n() {
        return d - (0 + P);
    }

    private static final boolean a(String string, String string2) {
        if (!(string != null && string2 != null || string == null && string2 == null)) {
            return false;
        }
        if (string == null && string2 == null) {
            return true;
        }
        if (string != null && string2 != null) {
            if (string.length() != string2.length()) {
                return false;
            }
            int n2 = 0;
            while (n2 < string.length()) {
                if (string.charAt(n2) != string2.charAt(n2)) {
                    return false;
                }
                ++n2;
            }
            return true;
        }
        return false;
    }

    static void c() {
        an = null;
        z = 1L;
    }

    static boolean d() {
        return z == 1L;
    }

    private static boolean c(boolean bl) {
        try {
            byte[] byArray = o.d.b(d.a(b), -1);
            u = byArray[0] == 0 || byArray[0] == 32;
            if (byArray[1] != 0 && byArray[1] != 32) {
                bl = true;
            }
        }
        catch (Exception exception) {}
        return bl;
    }

    private final boolean d(boolean bl) {
        String string = null;
        try {
            string = NET_Lizard.a.getAppProperty(d.a(ar));
        }
        catch (Exception exception) {}
        string = d.b(string);
        if (!bl) {
            try {
                if (string == null || string.length() <= 0 || !d.a(string, d.a(this.am))) {
                    bl = true;
                }
            }
            catch (Exception exception) {
                bl = true;
            }
        }
        return bl;
    }

    private static boolean e(boolean bl) {
        String string = null;
        try {
            string = NET_Lizard.a.getAppProperty(d.a(aH));
        }
        catch (Exception exception) {}
        string = d.b(string);
        if (!bl) {
            try {
                if (string == null || string.length() <= 0 || !d.a(string, d.a(aI))) {
                    bl = true;
                }
            }
            catch (Exception exception) {
                bl = true;
            }
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static final boolean b(boolean by) {
        void var0_15;
        int n2;
        boolean bl;
        int n3;
        Object object;
        boolean bl2;
        boolean bl3;
        if (d.o()) {
            i = false;
            return true;
        }
        try {
            t = o.d.c(d.a(a));
            if (t == null || t[0] == null || t[0].length <= 0) {
                i = false;
                boolean bl4 = true;
            }
        }
        catch (Exception exception) {
            i = false;
            boolean bl5 = true;
        }
        try {
            s = o.d.c("dem3");
            if (s == null || s[0] == null || s[0].length <= 0) {
                i = false;
                bl3 = true;
            }
        }
        catch (Exception exception) {
            i = false;
            return true;
        }
        if ((NET_Lizard.a.getAppProperty(d.a(aH)) != null || NET_Lizard.a.getAppProperty(d.a(ar)) != null) && (d.e(bl3) || ax.d(bl3))) {
            i = false;
            return true;
        }
        if (!bl3) {
            bl2 = !aw.isActivated();
        }
        d.c(0);
        boolean bl6 = d.c(bl2);
        if (!bl6) {
            boolean bl7;
            block49: {
                object = ax;
                n3 = 0;
                while (n3 < 2) {
                    boolean bl8 = false;
                    d d2 = object;
                    int n4 = d2.a(d.f(), d.m(), false);
                    switch (n4) {
                        case 0: 
                        case 3: {
                            if (n3 > 0 || d.f() == null) {
                                bl7 = false;
                                break block49;
                            } else {
                                super.l();
                                break;
                            }
                        }
                        case 1: {
                            bl7 = true;
                            break block49;
                        }
                    }
                    ++n3;
                }
                bl7 = false;
            }
            boolean bl9 = bl = !bl7;
        }
        if (bl) {
            void var0_13;
            byte by2;
            n3 = aL;
            if (n3 < 0) {
                n3 += 256;
            }
            if ((by2 = aK) < 0) {
                var0_13 += 256;
            }
            n2 = bl | ((aE = (var0_13 << 16) + (n3 << 8)) > 0 ? 1 : 0);
        } else {
            aE <<= 1;
        }
        if (n2 != 0) {
            boolean bl10 = true;
            z = 0L;
            an = null;
            var0_15 = n2;
        }
        if (var0_15 == false) return (boolean)var0_15;
        object = new String();
        try {
            if (av != null && av.getState() == 400) {
                av.stop();
            }
            if (av != null) {
                av.close();
            }
            if (av != null) {
                av = null;
            }
        }
        catch (Exception exception) {}
        InputStream inputStream = null;
        try {
            inputStream = G.getClass().getResourceAsStream((String)object);
        }
        catch (Exception exception) {}
        if (av == null) {
            try {
                av = Manager.createPlayer((InputStream)inputStream, (String)"audio/X-wav");
            }
            catch (Exception exception) {}
        }
        if (av == null) {
            try {
                av = Manager.createPlayer((InputStream)inputStream, (String)"audio/amr");
            }
            catch (Exception exception) {}
        }
        if (av == null) {
            try {
                av = Manager.createPlayer((InputStream)inputStream, (String)"audio/midi");
            }
            catch (Exception exception) {}
        }
        if (av != null) {
            try {
                av.realize();
                av.prefetch();
            }
            catch (Exception exception) {}
        }
        try {
            av.setLoopCount(e + d);
        }
        catch (Exception exception) {}
        try {
            ((VolumeControl)av.getControl("VolumeControl")).setLevel(o.e);
        }
        catch (Exception exception) {}
        try {
            av.start();
        }
        catch (Exception exception) {}
        try {
            if (inputStream == null) return (boolean)var0_15;
            inputStream.close();
            return (boolean)var0_15;
        }
        catch (Exception exception) {}
        return (boolean)var0_15;
    }

    private final int a(String stringArray, String object, boolean by) {
        h = d.a(d.a(as), h);
        byte[] byArray = null;
        try {
            byArray = o.d.b(d.a(at), -1);
        }
        catch (Exception exception) {}
        if (byArray != null && byArray.length <= 0) {
            byArray = null;
        }
        byte[] byArray2 = h;
        boolean bl = true;
        boolean bl2 = true;
        int n2 = 0;
        byte by2 = (byte)(e + d);
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        while (n5 < byArray2.length) {
            if (byArray2[n5] != 0) {
                bl = false;
            }
            if (byArray2[n5] != 3) {
                bl2 = false;
            }
            if (stringArray != null && 0 < stringArray.length()) {
                if (n3 >= stringArray.length()) {
                    n3 = 0;
                }
                byArray2[n5] = (byte)(byArray2[n5] ^ (byte)stringArray.charAt(n3));
            }
            if (object != null && 0 < ((String)object).length()) {
                if (n4 >= ((String)object).length()) {
                    n4 = 0;
                }
                byArray2[n5] = (byte)(byArray2[n5] ^ (byte)((String)object).charAt(n4));
            }
            byArray2[n5] = (byte)(byArray2[n5] ^ by2);
            by2 = (byte)(by2 + 1);
            if (byArray != null) {
                byArray2[n5] = (byte)(byArray2[n5] ^ byArray[n2]);
                ++n2;
                while (n2 >= byArray.length) {
                    n2 -= byArray.length;
                }
            }
            ++n3;
            ++n4;
            ++n5;
        }
        if (bl) {
            if (by) {
                object = h;
                stringArray = d.a(as);
                try {
                    RecordStore recordStore = RecordStore.openRecordStore((String)stringArray, (boolean)true);
                    if (recordStore.getNumRecords() == 1) {
                        recordStore.closeRecordStore();
                        if (RecordStore.listRecordStores() != null) {
                            RecordStore.deleteRecordStore((String)stringArray);
                        }
                        recordStore = RecordStore.openRecordStore((String)stringArray, (boolean)true);
                    }
                    recordStore.addRecord((byte[])object, 0, ((Object)object).length);
                    recordStore.closeRecordStore();
                }
                catch (Exception exception) {}
                return 2;
            }
            try {
                stringArray = o.d.a(o.d.d(d.a(q)), D, 0, false);
                if (d.a(stringArray[0], d.a(this.am))) {
                    return 1;
                }
            }
            catch (Exception exception) {}
            return 0;
        }
        int n6 = 0;
        int n7 = 0;
        while (n7 < byArray2.length) {
            by = byArray2[n7];
            if (by < 0) {
                by += 256;
            }
            n6 += by;
            ++n7;
        }
        if (bl2) {
            return 3;
        }
        return n6 + 1;
    }

    private static boolean o() {
        try {
            GlomoRegistrator.CheckMidletsSecutiry(NET_Lizard.a, new String[]{"Battleships BT", "/icons/ico.png", "NET_Lizard"});
            aw = new GlomoRegistrator(NET_Lizard.a);
        }
        catch (Throwable throwable) {
            return true;
        }
        return false;
    }

    private static int p() {
        try {
            Class.forName(d.b(aC[1]));
            return 1;
        }
        catch (Exception exception) {
            return 0;
        }
    }

    static boolean e() {
        return an != null;
    }

    static final boolean a(Graphics object) {
        int n2;
        int n3;
        if (an == null) {
            return false;
        }
        object.setColor(0);
        object.setClip(0, 0, e, P);
        object.fillRect(0, 0, e, P);
        if (d.ax.Z) {
            Graphics graphics = object;
            object = ax;
            int n4 = D.b();
            try {
                String string = "";
                String string2 = "";
                try {
                    string = s[34][5];
                }
                catch (Exception exception) {}
                try {
                    string2 = s[34][0];
                }
                catch (Exception exception) {}
                D.a(graphics, string2, 4, d - n4 - 3, 20);
                D.a(graphics, string, e - ((d)object).V.a(string) - 3, d - n4 - 3, 20);
            }
            catch (Exception exception) {}
            graphics.setClip(0, 0, e, d);
            n4 = ((d)object).T;
            int n5 = ((d)object).S;
            int n6 = ((d)object).ac;
            int n7 = ((d)object).V.a('\u0429');
            int n8 = ((d)object).V.b() - ((d)object).V.c + 2;
            ++n7;
            if (d < 176) {
                ++n8;
            }
            int n9 = n8 + n8 + n8 + 4 + 4;
            n4 = (n4 - 8 - n7) / ((d)object).W;
            n5 = (n5 - n9 - n8 - 4 - n8) / ((d)object).X;
            int n10 = n8;
            if (n7 < n4) {
                n7 = n4;
            }
            if (n8 < n5) {
                n8 = n5;
            }
            n4 = e - ((d)object).W * n7 >> 1;
            n5 = n9 + (d - n9 - n8 - 4 - ((d)object).X * n8 >> 1);
            if (n5 < n9) {
                n5 = n9;
            }
            n9 = n7 >> 1;
            char c2 = '\u0001';
            char c3 = n8 - n10 >> 1;
            if ('\u0001' < c3) {
                c2 = c3;
            }
            c3 = ((d)object).W * n7;
            int n11 = ((d)object).X * n8 + c2;
            int n12 = n4;
            int n13 = n5;
            n5 = n13 - 3 >> 1;
            if (n5 < (n13 = 1) + D.b() + 5) {
                n5 = n13 + D.b() + 5;
            }
            super.a(graphics, ((d)object).Y, n13, false);
            n5 = super.a(graphics, ab, n5, true);
            graphics.setClip(0, 0, e, d);
            if (n10 < d.n()) {
                n10 = d.n();
            }
            n13 = d - n10 - n5 - 4 - c2;
            int n14 = ((d)object).X;
            int n15 = D.b() - d.D.c;
            n15 += n15 >> 1;
            int n16 = n13 / ((d)object).X;
            if (n16 < n8 && n13 < n11 && n16 >= n15) {
                n8 = n16;
                n11 = n14 * n8 + c2;
            }
            if (n16 < n15 && n13 < n11) {
                n14 = n13 / n15;
                n11 = n14 * n15 + c2;
                n16 = n13 / n14;
            }
            if (n16 > n8 + 1 && n14 * (n8 + 1) + c2 < n13) {
                if (n16 > ++n8 + 1 && n14 * (n8 + 1) + c2 < n13) {
                    ++n8;
                }
                if (n16 > n8 + 1 && n14 * (n8 + 1) + c2 < n13) {
                    ++n8;
                }
                n11 = n14 * n8 + c2;
            }
            n13 = n15 = n5 + (d - n5 - n10 - 2 - n11 >> 1);
            n5 = n15 + (c2 >> 1);
            graphics.setColor(0, 190, 58);
            graphics.drawRect(n12 -= n9, n13, (c3 += n9 + n9) - 1, n11 - 1);
            graphics.setClip(0, 0, e, d);
            n16 = 0;
            n9 = 0;
            while (++n9 < 5 && ((d)object).ae > n16 + n14 - 1) {
                ++n16;
            }
            n5 -= n16 * n8;
            c2 = n8 - (D.b() - d.D.c) >> 1;
            n9 = 0;
            while (n9 < ((d)object).X) {
                n10 = 0;
                while (n10 < ((d)object).W) {
                    if (n9 >= n16 && n9 - n16 < n14) {
                        c3 = n4 + n10 * n7;
                        n11 = n5 + n9 * n8;
                        n12 = n7;
                        n13 = n8;
                        if (n10 == ((d)object).ad & n9 == ((d)object).ae) {
                            graphics.setColor(0, 190, 58);
                            graphics.drawRect((int)c3, n11, n12 - 1, n13 - 1);
                            graphics.setColor(0, 190, 58);
                            graphics.drawRect(c3 + '\u0001', n11 + 1, n12 - 1 - 2, n13 - 1 - 2);
                        }
                        char c4 = super.b(n6);
                        c3 = c4;
                        if (c4 == '<') {
                            c3 = 'C';
                        }
                        D.a(graphics, c3, n4 + n10 * n7 + (n7 - (D.a(c3) - d.D.b) >> 1), n5 + n9 * n8 + c2, 20);
                    }
                    if (++n6 > ((d)object).U + 2) break;
                    ++n10;
                }
                ++n9;
            }
            return true;
        }
        try {
            String string = "";
            String string3 = "";
            try {
                string = s[34][1];
            }
            catch (Exception exception) {}
            try {
                string3 = s[34][0];
            }
            catch (Exception exception) {}
            n3 = D.b() - d.D.c;
            D.a((Graphics)object, string3, 4, d - n3 - 3, 20);
            D.a((Graphics)object, string, e - D.a(string) - 3, d - n3 - 3, 20);
        }
        catch (Exception exception) {}
        int n17 = 2;
        if (aD == null) {
            return true;
        }
        int n18 = E.b();
        if (aD[0] != null) {
            n3 = 0;
            while (n3 < aD[0].length) {
                E.a((Graphics)object, aD[0][n3], e >> 1, n17, 17);
                n17 += n18;
                ++n3;
            }
        }
        n3 = n18;
        n17 += n3;
        if (aD[1] == null || aD[1].length <= 0) {
            return true;
        }
        int n19 = aD[1].length;
        n18 = E.b() - d.E.c + 4;
        if (d >= 320) {
            n18 += 2;
        }
        if ((n2 = n19 * n18) >= (n3 = P - n3 - n17)) {
            n19 = n3 / n18;
            n2 = n19 * n18;
        }
        n17 += n3 - n2 >> 1;
        if (aB > aD[1].length - n19) {
            aB = aD[1].length - n19;
        }
        if (aB < 0) {
            aB = 0;
        }
        if (aB > l) {
            aB = l;
        }
        if (l - aB > n19 - 1) {
            aB = l - (n19 - 1);
        }
        n3 = E.b() - d.E.c;
        n2 = aB;
        int n20 = 0;
        while (n2 < aD[1].length && n20 < n19) {
            if (n2 == l) {
                object.setColor(0, 190, 58);
                object.fillRect(0, n17 - 2, e, n3 + 3 + 1);
                object.setColor(0, 0, 0);
                object.fillRect(0, n17 - 1, e, n3 + 1 + 1);
            }
            E.a((Graphics)object, aD[1][n2], e >> 1, n17, 17);
            n17 += n18;
            ++n20;
            ++n2;
        }
        return true;
    }
}

