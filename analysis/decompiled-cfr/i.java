/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.HttpConnection
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
 */
import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class i {
    private static int a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private static r f;
    private static boolean g;
    private int h = 2;
    private char[] i;
    private static n j;
    private static n k;
    private static n l;
    private static r m;
    private boolean n = false;
    private int o = 100;
    private int p = 2;
    private Image q;
    private int r;
    private int s = d / 2;
    private int t;
    private n u;
    private int v = 6;
    private int w = 5;
    private String x;
    private boolean y = false;
    private boolean z = false;
    private static String A;
    private int B;
    private int C;
    private int D;
    private static int E;
    private static boolean F;
    private static boolean G;
    private static boolean H;
    private static boolean I;
    private boolean J = false;
    private int K;
    private static String L;
    private int M;
    private int N;
    private String O;
    private boolean P;
    private int[] Q;
    private String[] R;
    private int S;
    private static String T;
    private static long U;
    private static long V;
    private static long W;
    private boolean X = false;
    private static i Y;
    private static String[] Z;
    private static String[][] aa;
    private boolean ab = false;
    private static byte[] ac;
    private int ad = 1;
    private int ae;
    private int af = 4;
    private static int ag;
    private static int ah;
    private int ai = 3;
    private int aj = 1;
    private int ak;
    private int al = 100;

    static {
        A = "";
        ag = 0;
        c = -100;
        U = 7L;
        V = 70L;
        W = 20L;
        g = false;
        G = false;
        H = false;
        I = false;
        F = false;
        ah = -1;
        T = "rnms";
        ac = new byte[256];
    }

    private i(r r2, n n2) {
        this.r = a / 2;
        m = r2;
        f = r2;
        j = n2;
        l = n2;
        k = n2;
        d = m.getWidth();
        a = m.getHeight();
        e = d >> 1;
        b = a >> 1;
        i.b();
    }

    private static byte[] a(String object) {
        int n2 = 0;
        byte[] byArray = new byte[2048];
        try {
            int n3;
            object = (HttpConnection)Connector.open((String)object, (int)1, (boolean)true);
            InputStream inputStream = object.openInputStream();
            while ((n3 = inputStream.read()) != -1) {
                byArray[n2] = (byte)n3;
                if (++n2 < byArray.length) continue;
                byte[] byArray2 = byArray;
                byArray = new byte[byArray.length + 1024];
                System.arraycopy(byArray2, 0, byArray, 0, byArray2.length);
            }
            inputStream.close();
            object.close();
            n3 = n2;
            object = new byte[n3];
            System.arraycopy(byArray, 0, object, 0, n3);
            return object;
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final String a(String object, boolean bl, int n2) {
        void string7;
        String string = Z[0];
        String string2 = Z[1];
        if (bl) {
            String string3 = Z[2];
        }
        String string3 = Z[3];
        String string4 = Z[4];
        String string5 = Z[5];
        String string6 = Z[6];
        object = string + i.f((String)string7 + 10 + string6 + string3 + (String)object + string6 + string4 + n2 + string6 + string5 + aa[0][r.p - 1]);
        this.X = true;
        boolean bl2 = g;
        g = true;
        try {
            void var5_16;
            object = i.a((String)object);
            this.X = false;
            g = bl2;
            char[] cArray = new char[((Object)object).length];
            int n3 = 0;
            while (n3 < cArray.length) {
                reference var5_13 = object[n3];
                if (var5_13 < 0) {
                    var5_13 += 256;
                }
                if (var5_13 >= 192) {
                    var5_13 += 848;
                }
                cArray[n3] = (char)var5_13;
                ++n3;
            }
            String string8 = new String(cArray);
            boolean bl3 = true;
            n3 = 0;
            while (n3 < cArray.length) {
                char c2 = cArray[n3];
                if (c2 >= '0' && c2 <= '9' || c2 >= 'a' && c2 <= 'f' || c2 >= 'A' && c2 <= 'F') {
                    bl3 = true;
                } else if (c2 > 'f' && c2 <= 'z' || c2 > 'F' && c2 <= 'Z' || c2 == ' ') {
                    bl3 = false;
                    break;
                }
                ++n3;
            }
            if (bl3) {
                String string9 = i.c(string8);
            }
            return var5_16;
        }
        catch (Exception exception) {
            this.X = false;
            g = bl2;
            return null;
        }
    }

    private final String a(String string, boolean bl) {
        int[] nArray = new int[10];
        int n2 = 0;
        int n3 = 0;
        while (n3 < nArray.length) {
            try {
                nArray[n3] = r.c(n3);
            }
            catch (Exception exception) {}
            n2 += nArray[n3];
            ++n3;
        }
        return this.a(string, bl, n2);
    }

    private final void b(String string) {
        if (string == null) {
            return;
        }
        int n2 = string.length();
        this.i = new char[n2];
        n2 = 0;
        while (n2 < string.length()) {
            this.i[n2] = string.charAt(n2);
            ++n2;
        }
    }

    public static i a(r object, n n2) {
        if (Y != null && m != null) {
            return Y;
        }
        object = new i((r)object, n2);
        if (Z == null || aa == null) {
            object = null;
        }
        Y = object;
        return object;
    }

    private static void b() {
        try {
            if (Z == null) {
                Z = o.d.a(o.d.d("rcd"), k, 10000, false);
            }
            if (aa == null) {
                aa = o.d.c("rcd1");
            }
            return;
        }
        catch (Exception exception) {
            Z = null;
            aa = null;
            return;
        }
    }

    private String c() {
        int n2;
        int n3;
        String string;
        String string2;
        block26: {
            string2 = '\r' + "|" + aa[6][4] + '\r';
            string2 = string2 + '\r';
            string = "";
            try {
                if (aa.length <= 7 || aa[7] == null || aa[7].length <= 0 || aa[7][0] == null || (string = new String(aa[7][r.p])).length() <= 2) break block26;
                n3 = 2;
                while (n3 < string.length()) {
                    if (string.charAt(n3) >= '0' && string.charAt(n3) <= '9') {
                        string = string.substring(0, n3);
                        break;
                    }
                    ++n3;
                }
            }
            catch (Exception exception) {}
        }
        string2 = string2 + "|" + string + '\r' + '\r';
        if (this.n) {
            return string2 + "|" + i.e() + '\r' + '\r' + L;
        }
        n3 = e;
        try {
            n3 = this.a(null, l, "", 0, 0) - this.af;
            n3 -= l.a("  ");
        }
        catch (Exception exception) {}
        int n4 = n3 - l.a("...");
        int[] nArray = new int[11];
        String[] stringArray = new String[nArray.length];
        int n5 = 0;
        while (n5 < nArray.length) {
            try {
                stringArray[n5] = r.e(n5);
            }
            catch (Exception exception) {}
            if (stringArray[n5] != null) {
                n2 = 0;
                if (l.a(stringArray[n5]) > n3) {
                    int n6 = 0;
                    while (n6 < stringArray[n5].length()) {
                        if ((n2 += l.a(stringArray[n5].charAt(n6))) >= n4) {
                            stringArray[n5] = stringArray[n5].substring(0, n6) + "...";
                            break;
                        }
                        ++n6;
                    }
                }
            }
            try {
                if (stringArray[n5] == null || stringArray[n5].length() <= 0) {
                    stringArray[n5] = r.e();
                }
            }
            catch (Exception exception) {}
            if (stringArray[n5] == null || stringArray[n5].length() <= 0) {
                stringArray[n5] = "---";
            }
            try {
                nArray[n5] = r.c(n5);
            }
            catch (Exception exception) {}
            ++n5;
        }
        n2 = 0;
        while (n2 < nArray.length) {
            n4 = n2;
            if (n4 >= 0) {
                String string3 = stringArray[n4];
                n5 = nArray[n4];
                String string4 = "" + n5;
                if (n5 < 10000) {
                    string4 = "0" + string4;
                }
                if (n5 < 1000) {
                    string4 = "0" + string4;
                }
                if (n5 < 100) {
                    string4 = "0" + string4;
                }
                if (n5 < 10) {
                    string4 = "0" + string4;
                }
                string3 = string3 + " *" + string4;
                string2 = string2 + string3 + '\r';
                nArray[n4] = -1;
            }
            ++n2;
        }
        return string2;
    }

    private static byte[] a(String string, byte[] byArray, boolean bl) {
        bl = false;
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)string, (boolean)true);
            if (recordStore.getNumRecords() == 1) {
                recordStore.getRecord(1, byArray, 0);
                bl = true;
            }
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {}
        if (!bl) {
            i.a(string, byArray);
        }
        return byArray;
    }

    private static void a(String string, byte[] byArray) {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)string, (boolean)true);
            if (recordStore.getNumRecords() == 1) {
                recordStore.closeRecordStore();
                if (RecordStore.listRecordStores() != null) {
                    RecordStore.deleteRecordStore((String)string);
                }
                recordStore = RecordStore.openRecordStore((String)string, (boolean)true);
            }
            recordStore.addRecord(byArray, 0, byArray.length);
            recordStore.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private final void d() {
        g = false;
        this.R = null;
        this.P = false;
        E = 0;
        G = false;
        H = false;
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (n4 <= 0 || n5 <= 0) {
            return;
        }
        try {
            n6 = graphics.getClipX();
            n7 = graphics.getClipY();
            int n8 = graphics.getClipWidth();
            int n9 = graphics.getClipHeight();
            int n10 = n2;
            int n11 = n3;
            if (n2 < n6) {
                n4 -= n6 - n2;
                n10 = n6;
            }
            if (n3 < n7) {
                n5 -= n7 - n3;
                n11 = n7;
            }
            if (n10 + n4 > n6 + n8) {
                n4 = n6 + n8 - n10;
            }
            if (n11 + n5 > n7 + n9) {
                n5 = n7 + n9 - n11;
            }
            if (n4 > 0 && n5 > 0 && n2 >= -n4) {
                int n12;
                graphics.setClip(n10, n11, n4, n5);
                n10 = 0;
                n11 = 0;
                if (n2 != n2 >> 1 << 1 ^ n3 != n3 >> 1 << 1) {
                    ++n10;
                    ++n11;
                }
                if ((n12 = n4) > n5) {
                    n12 = n5;
                }
                graphics.setColor(0);
                n10 = n2 + n10;
                while (n10 < n2 + n4) {
                    graphics.drawLine(n10, n3, n10 + n12, n3 + n12);
                    n10 += 2;
                }
                n4 = n3 + n11;
                while (n4 < n3 + n5) {
                    graphics.drawLine(n2, n4, n2 + n12, n4 + n12);
                    n4 += 2;
                }
            }
            graphics.setClip(n6, n7, n8, n9);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static String c(String string) {
        if (string == null || string.length() <= 0) {
            return "";
        }
        char[] cArray = new char[string.length() >> 1];
        byte by = 0;
        byte by2 = 1;
        try {
            by = (byte)(Z[8].charAt(2) - 48);
            by2 = (byte)(Z[8].charAt(3) - 48);
        }
        catch (Exception exception) {}
        int n2 = 0;
        int n3 = 0;
        while (n3 < cArray.length) {
            int n4 = string.charAt(n2);
            char c2 = string.charAt(++n2);
            ++n2;
            int n5 = 0;
            if (n4 >= 48 && n4 <= 57) {
                n5 = n4 - 48;
            }
            if (n4 >= 97 && n4 <= 102) {
                n5 = n4 + 10 - 97;
            }
            if (n4 >= 65 && n4 <= 70) {
                n5 = n4 + 10 - 65;
            }
            n4 = 0;
            if (c2 >= '0' && c2 <= '9') {
                n4 = c2 - 48;
            }
            if (c2 >= 'a' && c2 <= 'f') {
                n4 = c2 + 10 - 97;
            }
            if (c2 >= 'A' && c2 <= 'F') {
                n4 = c2 + 10 - 65;
            }
            n4 = (n5 << 4) + n4;
            byte by3 = (byte)((byte)n4 ^ by);
            n4 = by3;
            if (by3 < 0) {
                n4 += 256;
            }
            cArray[n3] = (char)n4;
            by = (byte)(by + by2);
            if (cArray[n3] >= '\u00c0') {
                int n6 = n3;
                cArray[n6] = (char)(cArray[n6] + 848);
            }
            ++n3;
        }
        String string2 = new String(cArray);
        return string2;
    }

    private final char b(int n2) {
        if (n2 < this.i.length) {
            return this.i[n2];
        }
        if (n2 == this.i.length) {
            return ' ';
        }
        return '<';
    }

    private final int a(Graphics graphics, String string, int n2, boolean bl) {
        int n3 = this.u.a(string);
        if (n3 < d / 3) {
            n3 = d / 3;
        }
        int n4 = d - n3 >> 1;
        int n5 = 1;
        int n6 = this.u.b() - this.u.c + 2;
        ++n6;
        if (bl) {
            graphics.setColor(0);
            graphics.setClip(0, 0, d, a);
            n5 = n6 + 2 - (this.u.b() - this.u.c) >> 1;
            graphics.fillRect(n4 - 5, n2, n3 + 10 - 1, n6 + 2);
            graphics.setColor(0);
            graphics.drawRect(n4 - 5 - 1, n2 - 1, n3 + 10 - 1 - 1 + 2, n6 + 2 - 1 + 2);
            graphics.drawRect(n4 - 5 - 3, n2 - 3, n3 + 10 - 1 - 1 + 6, n6 + 2 - 1 + 6);
            graphics.setColor(0, 190, 58);
            graphics.drawRect(n4 - 5 - 2, n2 - 2, n3 + 10 - 1 - 1 + 4, n6 + 2 - 1 + 4);
        } else {
            r.a(graphics, 0, 0, d, n2 + 1 + (this.u.b() - this.u.c) + 1 + n2, 0, 128);
        }
        graphics.setColor(255, 255, 255);
        k.a(graphics, string, d - this.u.a(string) >> 1, n2 + n5, 20);
        return n2 + n6 + 4;
    }

    private final void a(boolean n2, String string) {
        this.s = d - 4 - (d >> 4);
        this.r = a - 4 - (a >> 4);
        this.u = k;
        this.z = false;
        this.y = true;
        if (this.z) {
            this.B = 48;
            this.t = 57;
            this.b(Z[9]);
            this.x = aa[6][0];
            this.B = 0;
            this.t = this.B + this.i.length - 1;
        } else {
            this.x = aa[6][1];
            this.B = 65;
            this.t = 90;
            this.b(Z[7]);
            this.B = 0;
            this.t = this.B + this.i.length - 1;
        }
        int n3 = n2 = this.t - this.B + this.h + 1;
        int n4 = 0;
        int n5 = 0;
        while (n5 * n5 <= n3) {
            n4 = n5++;
        }
        this.v = n4;
        if (this.v <= 0) {
            this.v = 1;
        }
        if (this.v * (n3 = this.u.a('W') + 2) > this.s) {
            this.v = this.s / n3;
        }
        if (this.v <= 0) {
            this.v = 1;
        }
        this.w = n2 / this.v;
        this.v = (this.s * this.v << 1) / (this.s + this.r);
        this.w = (this.r * this.w << 1) / (this.s + this.r);
        if (this.v <= 0) {
            this.v = 1;
        }
        if (this.w <= 0) {
            this.w = 1;
        }
        n3 = 0;
        while (n3 < 3) {
            if (this.w > 1) {
                ++this.v;
                --this.w;
            }
            ++n3;
        }
        while (this.v * this.w > n2 & this.w > 1) {
            --this.w;
        }
        while (this.v * this.w < n2) {
            ++this.w;
        }
        this.C = 0;
        this.D = 0;
        A = "";
        E = 0;
        this.h();
    }

    protected static final boolean a(int n2) {
        if (i.g()) {
            E = n2;
            G = false;
            U = 0L;
            I = true;
            F = true;
            return true;
        }
        return false;
    }

    protected static final boolean a() {
        if (i.g() && F) {
            if (G) {
                E = 0;
            } else {
                H = true;
            }
            U = 0L;
            I = false;
            return true;
        }
        return false;
    }

    private static String e() {
        int n2 = r.p - 1;
        n2 = 64 + n2 * 64;
        byte[] byArray = ac;
        Object object = T;
        ac = i.a((String)object, byArray, true);
        object = ac;
        int n3 = 64;
        int n4 = 0;
        while (n4 < 64) {
            if (object[n2 + n4] == false) {
                n3 = n4;
                break;
            }
            ++n4;
        }
        if (n3 <= 0) {
            return null;
        }
        char[] cArray = new char[n3];
        int n5 = 0;
        while (n5 < n3) {
            reference var5_7 = object[n2 + n5];
            if (var5_7 < 0) {
                var5_7 += 256;
            }
            if (var5_7 >= 192) {
                var5_7 += 848;
            }
            cArray[n5] = (char)var5_7;
            ++n5;
        }
        String string = new String(cArray);
        return string;
    }

    public static boolean a(Graphics graphics) {
        if (i.g()) {
            block67: {
                try {
                    int n2;
                    int n3;
                    int n4;
                    int n5;
                    int n6;
                    int n7;
                    int n8;
                    int n9;
                    int n10;
                    int n11;
                    int n12;
                    int n13;
                    Object object;
                    i i2;
                    Graphics graphics2;
                    block66: {
                        if (i.Y.X) {
                            graphics.setClip(0, 0, d, a);
                            graphics.setColor(0);
                            graphics.fillRect(0, 0, d, a);
                            if (i.Y.q != null) {
                                graphics.drawImage(i.Y.q, e, b, 3);
                            }
                            graphics.setClip(0, 0, d, a);
                            int n14 = j.b();
                            if (i.Y.q != null) {
                                int n15 = n14 + 4;
                                r.a(graphics, 0, b - (n15 >> 1), d, n15, 0, 128);
                            }
                            j.a(graphics, aa[6][5], e, b - (n14 >> 1), 17);
                            return true;
                        }
                        if (i.Y.P) {
                            graphics2 = graphics;
                            i2 = Y;
                            try {
                                if (graphics2 != null) {
                                    if (i2.q == null || i2.q.getWidth() < d || i2.q.getHeight() < a) {
                                        graphics2.setColor(0);
                                        graphics2.fillRect(0, 0, d, a);
                                    }
                                    if (i2.q != null) {
                                        graphics2.drawImage(i2.q, e, b, 3);
                                    }
                                }
                            }
                            catch (Exception exception) {}
                            graphics2.setClip(0, 0, d, a);
                            object = l;
                            try {
                                int n16 = ag;
                                int n17 = a;
                                if (c > 0) {
                                    n17 = c;
                                }
                                if (c == 0) break block66;
                                if (n16 + n17 > a) {
                                    n17 = a - n16;
                                }
                                n13 = d - i2.ai - i2.aj - 1;
                                n12 = ((n)object).b() + 1;
                                n11 = ((n)object).b() - ((n)object).c + 2 + 3;
                                n10 = n17;
                                i2.J = true;
                                n9 = i2.R.length - 1;
                                i2.al = i2.o = n17 - ++n11 * 2;
                                n8 = n17;
                                if (graphics2 != null) {
                                    graphics2.setClip(0, 0, d, a);
                                    n7 = n8;
                                    n6 = n8 - i2.ak;
                                    if (i2.q != null) {
                                        if (i.j()) {
                                            r.a(graphics2, 0, ag + (n17 - n6 >> 1), d, n6, 0, 128);
                                        } else {
                                            i.a(graphics2, 0, ag + (n17 - n6 >> 1), d, n6, 0, 128);
                                        }
                                    }
                                    i2.ak -= n7 >> 3;
                                    if (i2.ak > 0) break block66;
                                    i2.ak = 0;
                                    i2.al = i2.o;
                                    i2.ak = 0;
                                }
                                n7 = n8;
                                graphics2.setClip(0, n16 + n11, d, n17 - n11 * 2);
                                n6 = i2.ae - n7;
                                i2.ad = 1;
                                if (n6 >= n12) {
                                    n5 = n6 / n12;
                                    n6 -= n5 * n12;
                                    i2.ad += n5;
                                }
                                n16 -= n6;
                                if (n7 > 0) {
                                    i2.J = i2.ad >= i2.R.length;
                                }
                                n4 = 0;
                                n3 = i2.ad;
                                while (n3 < i2.R.length) {
                                    n2 = i2.af;
                                    if (graphics2 != null) {
                                        n5 = 0;
                                        try {
                                            n5 = i2.R[n3].charAt(0);
                                        }
                                        catch (Exception exception) {}
                                        n6 = 1;
                                        switch (n5) {
                                            case 47: {
                                                n2 = n13 - 1;
                                                n6 = 0;
                                                break;
                                            }
                                            case 124: {
                                                n2 = (n13 - k.a(i2.R[n3]) >> 1) + i2.af;
                                                n6 = 0;
                                            }
                                        }
                                        if (i2.Q != null && n4 < i2.Q.length) {
                                            while (n4 < i2.Q.length && n3 > i2.Q[n4]) {
                                                ++n4;
                                            }
                                            if (n4 < i2.Q.length && n3 == i2.Q[n4]) {
                                                graphics2.setColor(255, 255, 255);
                                                n5 = i2.af >> 1;
                                                graphics2.fillRect(n5, n16 - 1, d - n5 * 2, ((n)object).b() - ((n)object).c + 2);
                                                ++n4;
                                            }
                                        }
                                        if (n6 != 0) {
                                            if (i2.S == 8) {
                                                i2.a(graphics2, (n)object, i2.R[n3], n2, n16);
                                            } else {
                                                ((n)object).a(graphics2, i2.R[n3], n2, n16, 20);
                                            }
                                        } else {
                                            ((n)object).a(graphics2, i2.R[n3], 1, i2.R[n3].length() - 1, n2, n16, 20);
                                        }
                                    }
                                    if ((n16 += n12) >= ag + n10) {
                                        i2.J = false;
                                        break;
                                    }
                                    ++n3;
                                }
                                graphics2.setClip(0, 0, d, a);
                                n3 = i2.ae;
                                n11 = ag + (n17 - i2.o >> 1);
                                n6 = n9 * n12;
                                n5 = 0;
                                if (n6 <= 0) {
                                    n6 = 1;
                                    n5 = 1;
                                }
                                if ((n12 = i2.o * n8 / n6) > i2.o >> 3) {
                                    n12 = i2.o >> 3;
                                }
                                if (n12 < i2.p) {
                                    n12 = i2.p;
                                }
                                if (n12 > i2.o) {
                                    n12 = i2.o;
                                }
                                if ((n10 = n6 - n8 + n7 * 2) <= 0) {
                                    n10 = 1;
                                    n5 = 1;
                                }
                                n16 = i2.al - n12;
                                n10 = n16 * n3 / n10;
                                if (n5 != 0) {
                                    n12 = i2.o;
                                    n10 = 0;
                                }
                                if (n10 < 0) {
                                    n10 = 0;
                                }
                                if (n10 > n16) {
                                    n10 = n16;
                                }
                                if (i2.S != 2) {
                                    graphics2.setColor(255, 255, 255);
                                    graphics2.fillRect(d - i2.ai - i2.aj, n11, i2.ai - 1, i2.o - 1);
                                    graphics2.setColor(0);
                                    graphics2.drawRect(d - i2.ai - i2.aj, n11, i2.ai - 1, i2.o - 1);
                                    graphics2.setColor(0, 255, 0);
                                    graphics2.fillRect(d - i2.ai - i2.aj, n11 + n10 + 1, i2.ai, n12 - 2);
                                    graphics2.setColor(0);
                                    graphics2.fillRect(d - i2.ai - i2.aj + 1, n11 + n10 + 1 + 1, i2.ai - 1 - 1, n12 - 2 - 2);
                                }
                            }
                            catch (Exception exception) {}
                        }
                    }
                    if (!i.Y.y) break block67;
                    graphics2 = graphics;
                    i2 = Y;
                    boolean bl = true;
                    object = graphics2;
                    i i3 = i2;
                    object.setClip(0, 0, d, a);
                    object.setColor(0);
                    if (i3.q != null) {
                        object.drawImage(i3.q, 0, 0, 20);
                    } else {
                        object.fillRect(0, 0, d, a);
                    }
                    int n18 = k.b();
                    try {
                        String string = aa[6][3];
                        String string2 = aa[6][2];
                        k.a(graphics2, string2, 4, a - n18 - 3, 20);
                        k.a(graphics2, string, d - i2.u.a(string) - 3, a - n18 - 3, 20);
                    }
                    catch (Exception exception) {}
                    graphics2.setClip(0, 0, d, a);
                    n18 = i2.s;
                    int n19 = i2.r;
                    int n20 = i2.B;
                    n13 = i2.u.a('\u0429');
                    n2 = i2.u.b() - i2.u.c + 2;
                    ++n13;
                    if (a < 176) {
                        ++n2;
                    }
                    n12 = n2 + n2 + n2 + 4 + 4;
                    n11 = (n18 - 8 - n13) / i2.v;
                    n10 = (n19 - n12 - n2 - 4 - n2) / i2.w;
                    int n21 = n2;
                    if (n13 < n11) {
                        n13 = n11;
                    }
                    if (n2 < n10) {
                        n2 = n10;
                    }
                    n9 = d - i2.v * n13 >> 1;
                    n3 = n12 + (a - n12 - n2 - 4 - i2.w * n2 >> 1);
                    if (n3 < n12) {
                        n3 = n12;
                    }
                    n18 = n13 >> 1;
                    n11 = 1;
                    n8 = n2 - n21 >> 1;
                    if (1 < n8) {
                        n11 = n8;
                    }
                    n7 = i2.v * n13;
                    n6 = i2.w * n2 + n11;
                    n5 = n9;
                    n19 = n3;
                    n4 = n19 - 3 >> 1;
                    if (n4 < 1 + k.b() + 5) {
                        n4 = 1 + k.b() + 5;
                    }
                    if (n19 < n4 + 2) {
                        n19 = n4 + 2;
                    }
                    i2.a(graphics2, i2.x, 1, false);
                    n12 = i2.a(graphics2, A, n4, true);
                    graphics2.setClip(0, 0, d, a);
                    n5 -= n18;
                    n7 += n18 + n18;
                    if ((n19 -= n11 >> 1) < n12 + 5) {
                        n19 = n12 + 5;
                    }
                    if (n19 < (n10 = n12 + (a - n12 - n21 - 2 - n6 >> 1))) {
                        n19 = n10;
                    }
                    n3 = n19 + (n11 >> 1);
                    if (i.j()) {
                        r.a(graphics2, n5, n19, n7, n6, 0, 128);
                    } else {
                        i.a(graphics2, n5, n19, n7, n6, 0, 128);
                    }
                    graphics2.setColor(0, 190, 58);
                    graphics2.drawRect(n5, n19, n7 - 1, n6 - 1);
                    graphics2.setClip(0, 0, d, a);
                    n19 = 0;
                    while (n19 < i2.w) {
                        n10 = 0;
                        while (n10 < i2.v) {
                            if (n10 == i2.C & n19 == i2.D) {
                                graphics2.setColor(0, 209, 27);
                                n21 = n9 + n10 * n13;
                                n12 = n3 + n19 * n2;
                                n11 = n13;
                                n8 = n2;
                                graphics2.setColor(31, 0, 0);
                                graphics2.drawRect(n21, n12, n11 - '\u0001', n8 - '\u0001');
                                graphics2.setColor(255, 234, 0);
                                graphics2.drawRect(n21 + '\u0001', n12 + '\u0001', n11 - '\u0001' - 2, n8 - '\u0001' - 2);
                            }
                            char c2 = i2.b(n20);
                            n21 = c2;
                            if (c2 == '<') {
                                n21 = 67;
                            }
                            n12 = k.b() - i.k.c;
                            k.a(graphics2, (char)n21, n9 + n10 * n13 + (n18 + k.a((char)n21) - k.a((char)n21) >> 1), n3 + n19 * n2 + (n2 - n12 >> 1) + n12);
                            if (++n20 > i2.t + 2) break;
                            ++n10;
                        }
                        ++n19;
                    }
                }
                catch (Exception exception) {}
            }
            return true;
        }
        return false;
    }

    private final int a(Graphics graphics, n n2, String string, int n3, int n4) {
        n4 = n4 + n2.b() - n2.c;
        int n5 = string.length();
        int n6 = 0;
        boolean[] blArray = new boolean[]{true};
        int[] nArray = new int[]{n2.a("28. "), d >> 1};
        char[] cArray = new char[]{' ', '*'};
        int n7 = 0;
        int n8 = 48;
        while (n8 <= 57) {
            if (n7 < n2.a((char)n8)) {
                n7 = n2.a((char)n8);
            }
            n8 = (char)(n8 + '\u0001');
        }
        if (n7 < n2.a('-')) {
            n7 = n2.a('-');
        }
        n8 = d - this.af - this.ai - this.aj - 1 - n7 * 5 - 2;
        if (graphics == null) {
            return n8;
        }
        boolean bl = false;
        int n9 = 0;
        while (n9 < n5 + 0) {
            if (string.charAt(n9) == '*') {
                if (n3 < n8) {
                    n3 = n8;
                }
                ++n9;
                bl = true;
            }
            if (bl) {
                n2.a(graphics, string.charAt(n9), n3 + (n7 - n2.a(string.charAt(n9)) >> 1), n4);
                n3 += n7;
            } else {
                n3 += n2.a(graphics, string.charAt(n9), n3, n4);
            }
            if (n6 < blArray.length && string.charAt(n9) == cArray[n6]) {
                if (nArray[n6] > 0 && n3 < nArray[n6]) {
                    n3 = nArray[n6];
                }
                while (n9 + 1 < string.length() && string.charAt(n9 + 1) == ' ') {
                    ++n9;
                }
                ++n6;
            }
            ++n9;
        }
        return n8;
    }

    private void f() {
        i i2 = this;
        boolean bl = false;
        String string = null;
        try {
            if (i2.S == 8) {
                string = i2.c();
            } else if (i2.S == 9) {
                string = i2.O;
            }
            if (string == null) {
                bl = true;
            } else if (string.length() <= 0) {
                bl = true;
            }
        }
        catch (Exception exception) {
            bl = true;
        }
        if (!bl) {
            block33: {
                i2.R = o.d.a(string, l, d - 2 * i2.af - i2.ai - i2.aj - 1, true);
                i2.ad = 1;
                i2.ae = 0;
                i2.P = true;
                E = 0;
                G = false;
                H = false;
                i2.Q = null;
                if (i2.S == 8 && i2.n) {
                    try {
                        String string2 = i.e();
                        if (string2 == null || string2.length() <= 0) break block33;
                        i2.Q = new int[2];
                        int n2 = 0;
                        while (n2 < i2.Q.length) {
                            i2.Q[n2] = -1;
                            ++n2;
                        }
                        n2 = 0;
                        int n3 = 0;
                        while (n3 < i2.R.length) {
                            boolean bl2;
                            block35: {
                                int n4;
                                String string3;
                                String string4;
                                block34: {
                                    String string5 = i2.R[n3];
                                    string4 = string5;
                                    string4 = string5;
                                    if (string5 == null || string4.length() <= 0) {
                                        string3 = string4;
                                    } else {
                                        n4 = string4.charAt(0);
                                        if (n4 == 47 | n4 == 124) {
                                            string3 = string4.substring(1, string4.length());
                                        } else {
                                            boolean bl3 = false;
                                            int n5 = string4.length();
                                            int n6 = string4.length() - 1;
                                            while (n6 >= 0) {
                                                char c2 = string4.charAt(n6);
                                                n4 = c2;
                                                if (c2 == '*') {
                                                    n5 = n6;
                                                    if (n6 <= 0 || string4.charAt(n6 - 1) != ' ') break;
                                                    n5 = n6 - 1;
                                                    break;
                                                }
                                                --n6;
                                            }
                                            n6 = 0;
                                            while (n6 < n5) {
                                                char c3 = string4.charAt(n6);
                                                n4 = c3;
                                                if (c3 == ' ') {
                                                    bl3 = true;
                                                } else if (bl3) {
                                                    string3 = string4.substring(n6, n5);
                                                    break block34;
                                                }
                                                ++n6;
                                            }
                                            string3 = string4;
                                        }
                                    }
                                }
                                String string6 = string3;
                                string4 = string2;
                                if (string4 == null || string6 == null) {
                                    bl2 = string4 == null && string6 == null;
                                } else if (string4.length() != string6.length()) {
                                    bl2 = false;
                                } else {
                                    n4 = 0;
                                    while (n4 < string4.length()) {
                                        if (string4.charAt(n4) != string6.charAt(n4)) {
                                            bl2 = false;
                                            break block35;
                                        }
                                        ++n4;
                                    }
                                    bl2 = true;
                                }
                            }
                            if (bl2) {
                                i2.Q[n2] = n3;
                                if (++n2 >= i2.Q.length) break;
                            }
                            ++n3;
                        }
                    }
                    catch (Exception exception) {}
                }
            }
            i2.ak = b;
        }
    }

    private static boolean g() {
        return g && Y != null;
    }

    private final void h() {
        block23: {
            if (f != null) {
                try {
                    long l2 = System.currentTimeMillis();
                    boolean bl = g;
                    g = true;
                    try {
                        f.repaint();
                        f.serviceRepaints();
                    }
                    catch (Exception exception) {}
                    g = bl;
                    long l3 = System.currentTimeMillis();
                    long l4 = l3 - l2;
                    long l5 = 64L;
                    if (this.P) {
                        l5 = 47L;
                    }
                    if (l4 < l5) {
                        Thread.sleep(l5 - l4);
                    }
                    if (this.P) {
                        l4 = System.currentTimeMillis() - l2;
                        this.N = (int)(l4 * (long)l.b() / 50L);
                        this.M = (int)(l4 * (long)l.b() / 350L);
                        if (this.M <= 0) {
                            this.M = 1;
                        }
                        if (this.M > l.b()) {
                            this.M = l.b();
                        }
                        if (this.N <= 0) {
                            this.N = 1;
                        }
                        if (this.ak > 0) {
                            return;
                        }
                        int n2 = this.M;
                        if (E != 0) {
                            n2 = 0;
                            switch (E) {
                                case -1: 
                                case 50: {
                                    n2 = -this.N;
                                    break;
                                }
                                case -2: 
                                case 56: {
                                    n2 = this.N;
                                }
                            }
                        }
                        if (this.K != n2) {
                            int n3 = Math.abs(this.K - n2);
                            if (n3 > 1) {
                                n3 = 1;
                            }
                            this.K = this.K < n2 ? (this.K += n3) : (this.K -= n3);
                        }
                        if (this.K < 0) {
                            if (this.ae > 0) {
                                this.ae += this.K;
                            }
                            if (this.ae < 0) {
                                this.ae = 0;
                            }
                            break block23;
                        }
                        if (!this.J) {
                            this.ae += this.K;
                            break block23;
                        }
                        this.ae = 0;
                    }
                    return;
                }
                catch (Exception exception) {}
            }
        }
    }

    private void i() {
        g = true;
        E = 0;
        H = false;
        F = false;
        long l2 = 0L;
        while (g) {
            try {
                block52: {
                    block53: {
                        i i2;
                        block55: {
                            i i3;
                            block54: {
                                if (E == 0) break block52;
                                long l3 = System.currentTimeMillis() - l2;
                                U = l3 >= U * 3L ? 0L : (U * 3L - l3) / 3L;
                                if (!this.P) {
                                    int n2 = 0;
                                    while ((long)n2 < U) {
                                        try {
                                            Thread.sleep(3L);
                                        }
                                        catch (Exception exception) {}
                                        if (E == 0 || I) break;
                                        ++n2;
                                    }
                                }
                                if (E == 0) break block53;
                                i3 = i2 = this;
                                G = true;
                                if (!i3.P) break block54;
                                switch (E) {
                                    case -1: 
                                    case 50: {
                                        break;
                                    }
                                    case -2: 
                                    case 56: {
                                        break;
                                    }
                                    case 35: {
                                        if (i3.S == 1) break block55;
                                    }
                                    case -7: {
                                        break;
                                    }
                                    {
                                    }
                                    case -6: 
                                    case -5: 
                                    case 53: {
                                        i3.d();
                                    }
                                }
                                break block55;
                            }
                            if (i3.y) {
                                int n3;
                                int n4 = 0;
                                boolean bl = false;
                                int n5 = 0;
                                boolean bl2 = false;
                                switch (E) {
                                    case -3: 
                                    case 52: {
                                        --i3.C;
                                        n4 = 1;
                                        break;
                                    }
                                    case -4: 
                                    case 54: {
                                        ++i3.C;
                                        bl = true;
                                        break;
                                    }
                                    case -1: 
                                    case 50: {
                                        --i3.D;
                                        n5 = 1;
                                        break;
                                    }
                                    case -2: 
                                    case 56: {
                                        ++i3.D;
                                        bl2 = true;
                                    }
                                }
                                if (i3.C < 0) {
                                    i3.C = i3.v - 1;
                                }
                                if (i3.C >= i3.v) {
                                    i3.C = 0;
                                }
                                if (i3.D < 0) {
                                    i3.D = i3.w - 1;
                                }
                                if (i3.D >= i3.w) {
                                    i3.D = 0;
                                }
                                if ((n3 = i3.B + i3.C + i3.v * i3.D) > i3.t + i3.h) {
                                    if (bl) {
                                        i3.C = 0;
                                    }
                                    if (bl2) {
                                        i3.D = 0;
                                    }
                                    if (n5 != 0) {
                                        i3.D = i3.w - 2;
                                    }
                                    if (n4 != 0) {
                                        i3.C = i3.t - i3.B + i3.h - i3.v * (i3.w - 1);
                                    }
                                }
                                if (E == 53 || E == -6 || E == -5) {
                                    if (n3 <= i3.t || i3.b(n3) == ' ') {
                                        if (!i3.z & A.length() > 0 || i3.b(n3) != ' ') {
                                            n4 = i3.s;
                                            if (A != null && A.length() > 0 && (k.a(A + "  ") > n4 || A.length() >= 22)) {
                                                A = A.substring(0, A.length() - 1);
                                            }
                                            A = A + i3.b(n3);
                                        }
                                    } else if (A != null && A.length() > 0) {
                                        A = A.substring(0, A.length() - 1);
                                    }
                                }
                                if (E == -7 || E == 35) {
                                    while (A.length() > 0) {
                                        if (A.charAt(A.length() - 1) != ' ') break;
                                        A = A.substring(0, A.length() - 1);
                                    }
                                    if (A.length() > 0) {
                                        v1.y = false;
                                        E = 0;
                                        if (i3.n) {
                                            String string = A;
                                            String string2 = i3.a(string, true);
                                            n5 = i3.g(string2);
                                            if (n5 == 0) {
                                                i.d(string);
                                                L = i.h(string2);
                                                i3.n = true;
                                                i3.S = 8;
                                                i3.f();
                                                i3.h();
                                            } else {
                                                i3.O = n5 == 1 ? '\r' + aa[4][0] : '\r' + aa[5][0];
                                                i3.S = 9;
                                                i3.f();
                                                i3.h();
                                            }
                                        } else {
                                            i3.d();
                                        }
                                    }
                                }
                            }
                        }
                        switch (E) {
                            case -7: 
                            case -6: 
                            case -5: 
                            case 35: 
                            case 53: {
                                E = 0;
                            }
                        }
                        if (H || !i2.P) {
                            E = 0;
                            H = false;
                            U = 0L;
                        }
                    }
                    U = W;
                    if (I) {
                        I = false;
                        U = V;
                    }
                    l2 = System.currentTimeMillis();
                }
                if (g) {
                    this.h();
                }
                Thread.sleep(3L);
            }
            catch (Exception exception) {}
        }
        r.a = null;
        this.R = null;
        this.q = null;
        g = false;
    }

    static void a(Image object) {
        if (Y == null) {
            return;
        }
        i.Y.q = null;
        object = Y;
        i.b();
        if (Z != null) {
            ((i)object).n = true;
            String string = "";
            try {
                string = i.e();
            }
            catch (Exception exception) {}
            if (string != null && string.length() > 0) {
                int n2 = super.g(string = super.a(string, false));
                if (n2 == 0) {
                    L = i.h(string);
                    ((i)object).n = true;
                    ((i)object).S = 8;
                    super.f();
                    super.h();
                } else {
                    ((i)object).O = n2 == 1 ? '\r' + aa[4][0] : '\r' + aa[5][0];
                    ((i)object).S = 9;
                    super.f();
                    super.h();
                    if (n2 == 1) {
                        i.d("");
                    }
                }
            } else {
                super.a(false, null);
            }
        }
        Y.i();
    }

    static void b(Image image) {
        if (Y == null) {
            return;
        }
        i.Y.q = null;
        i.Y.n = false;
        i.Y.S = 8;
        Y.f();
        Y.i();
    }

    private static void d(String string) {
        int n2 = r.p - 1;
        n2 = 64 + n2 * 64;
        byte[] byArray = ac;
        int n3 = 0;
        while (n3 < 64) {
            if (n3 < string.length()) {
                int n4 = string.charAt(n3);
                if (n4 >= 848) {
                    n4 -= 848;
                }
                byArray[n2 + n3] = (byte)n4;
            } else {
                byArray[n2 + n3] = 0;
            }
            ++n3;
        }
        ac = byArray;
        i.a(T, ac);
    }

    static final void a(int n2, int n3) {
        ag = 0;
        c = 320;
    }

    private static String e(String string) {
        try {
            Object object = new char[string.length()];
            int n2 = 0;
            while (n2 < ((char[])object).length) {
                object[n2] = string.charAt(n2);
                if (object[n2] >= 'a' && object[n2] <= 'z') {
                    object[n2] = (char)(object[n2] - 97 + 65);
                }
                ++n2;
            }
            String string2 = new String((char[])object);
            object = string2;
            return string2;
        }
        catch (Exception exception) {
            return string;
        }
    }

    private static String f(String string) {
        if (string == null || string.length() <= 0) {
            return "";
        }
        char[] cArray = new char[string.length() << 1];
        byte by = 0;
        byte by2 = 1;
        try {
            by = (byte)(Z[8].charAt(0) - 48);
            by2 = (byte)(Z[8].charAt(1) - 48);
        }
        catch (Exception exception) {}
        int n2 = 0;
        int n3 = 0;
        while (n3 < string.length()) {
            int n4 = string.charAt(n3);
            if (n4 >= 848) {
                n4 -= 848;
            }
            if (n4 > 255) {
                n4 = 255;
            }
            byte by3 = (byte)((byte)n4 ^ by);
            n4 = by3;
            if (by3 < 0) {
                n4 += 256;
            }
            by = (byte)(by + by2);
            int n5 = n4 >> 4;
            cArray[n2] = n5 < 10 ? (char)(n5 + 48) : (char)(65 + (n5 - 10));
            cArray[++n2] = n4 < 10 ? (char)(n4 + 48) : (char)(65 + ((n4 -= n5 << 4) - 10));
            ++n2;
            ++n3;
        }
        String string2 = new String(cArray);
        return string2;
    }

    private static boolean j() {
        if (ah < 0) {
            ah = 0;
            try {
                Image image = Image.createImage((int)1, (int)1);
                Object object = image.getGraphics();
                object.setColor(0xFFFFFF);
                object.fillRect(0, 0, 1, 1);
                r.a(object, 0, 0, 1, 1, 0, 127);
                object = new int[1];
                image.getRGB((int[])object, 0, 1, 0, 0, 1, 1);
                int n2 = object[0] & 0xFF;
                if (n2 > 96 && n2 < 160) {
                    ah = 1;
                }
            }
            catch (Exception exception) {}
        }
        return ah > 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final int g(String string) {
        try {
            if (string == null) return -1;
            if (string.length() <= 0) {
                return -1;
            }
            string = i.e(string);
            String[] stringArray = aa[1];
            int n2 = 0;
            while (true) {
                if (n2 >= stringArray.length) {
                    return 0;
                }
                String string2 = stringArray[n2];
                boolean bl = true;
                int n3 = 0;
                while (n3 < string2.length()) {
                    if (n3 >= string.length() || string.charAt(n3) != string2.charAt(n3)) {
                        bl = false;
                        break;
                    }
                    ++n3;
                }
                if (bl) {
                    if (n2 == 0) {
                        return 0;
                    }
                    if (n2 == 1) {
                        try {
                            n3 = string2.length();
                            int n4 = string2.length();
                            while (n4 < string.length()) {
                                if (string.charAt(n4) >= 'A' && string.charAt(n4) <= 'Z') {
                                    n3 = n4;
                                    break;
                                }
                                ++n4;
                            }
                            String[] stringArray2 = aa[2];
                            n2 = 0;
                            while (true) {
                                if (n2 >= stringArray2.length) {
                                    return 10;
                                }
                                string2 = stringArray2[n2];
                                bl = true;
                                int n5 = 0;
                                while (n5 < string2.length()) {
                                    if (n5 + n3 >= string.length() || string.charAt(n5 + n3) != string2.charAt(n5)) {
                                        bl = false;
                                        break;
                                    }
                                    ++n5;
                                }
                                if (bl) {
                                    return n2 + 1;
                                }
                                ++n2;
                            }
                        }
                        catch (Exception exception) {
                            return 20;
                        }
                    }
                }
                ++n2;
            }
        }
        catch (Exception exception) {
            return -1;
        }
    }

    private static String h(String string) {
        try {
            char[] cArray = new char[string.length()];
            int n2 = 0;
            while (n2 < cArray.length) {
                cArray[n2] = string.charAt(n2);
                if (cArray[n2] == '/') {
                    cArray[n2] = 13;
                }
                ++n2;
            }
            string = new String(cArray);
            return string;
        }
        catch (Exception exception) {
            return "";
        }
    }
}

