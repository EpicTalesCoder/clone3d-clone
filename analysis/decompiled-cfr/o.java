/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
 */
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class o {
    static byte[] a;
    private static int[] f;
    private static int g;
    private static int[] h;
    static boolean b;
    static boolean c;
    private static String i;
    public static o d;
    static int e;

    static {
        e = 100;
        g = r.w;
        i = r.z;
        a = new byte[g];
        c = false;
        b = true;
        f = new int[]{1668246830, 1852795753, 1630432617, 1680766313, 776369516, 1816355182, 1986097920};
        h = new int[]{779120231};
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static final Image a(String var0) {
        var0 = o.d.b((String)var0, -1);
        try {
            return Image.createImage((byte[])var0, (int)0, (int)((Object)var0).length);
        }
        catch (Exception v0) {
            try {
                return Image.createImage((byte[])o.a((byte[])var0, o.e), (int)0, (int)((Object)var0).length);
            }
            catch (Exception v1) {
                o.a((byte[])var0, o.e);
                var2_1 = var0[2] - 3;
                var1_2 = var0;
                var3_3 = ((Object)var1_2).length;
                var4_4 = (byte)var2_1;
                var2_1 = (reference)false;
                ** while (var2_1 < var3_3)
            }
        }
lbl-1000:
        // 1 sources

        {
            var1_2[var2_1] = (byte)(var1_2[var2_1] ^ var4_4);
            var4_4 = (byte)(var4_4 + 1);
            ++var2_1;
            continue;
        }
lbl20:
        // 1 sources

        return Image.createImage((byte[])var1_2, (int)3, (int)(((Object)var0).length - 3));
    }

    private static byte[] a(String string, byte[] byArray) {
        boolean bl = false;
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
            r.m = true;
            o.b(string, byArray);
        }
        return byArray;
    }

    private static final void b(String string, byte[] byArray) {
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

    private static byte[] a(byte[] byArray, int n2) {
        int n3 = byArray.length;
        int n4 = 0;
        while (n4 < n3) {
            byArray[n4] = (byte)(byArray[n4] ^ n2);
            if (++n2 > 255) {
                n2 = 0;
            }
            ++n4;
        }
        return byArray;
    }

    private static String e(String string) {
        try {
            if (string.length() > 0) {
                if (string.charAt(0) != '/') {
                    string = new String('/' + string);
                }
            } else {
                string = new String('/' + string);
            }
            boolean bl = true;
            int n2 = 0;
            while (n2 < string.length()) {
                if (string.charAt(n2) == '.') {
                    bl = false;
                }
                ++n2;
            }
            if (bl) {
                string = string + o.a(h);
            }
        }
        catch (Exception exception) {}
        return string;
    }

    static final void a() {
        if (b) {
            a = o.a(i, a);
        }
        b = false;
        byte[] byArray = a;
    }

    static final void b() {
        byte[] byArray = a;
        if (c) {
            o.b(i, a);
        }
        c = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final int b(String object) {
        object = o.e((String)object);
        int n2 = 0;
        int n3 = -1;
        try {
            object = this.getClass().getResourceAsStream((String)object);
            if (object == null) {
                return -1;
            }
            while (true) {
                if (n2 == -1) {
                    ((InputStream)object).close();
                    return n3;
                }
                n2 = ((InputStream)object).read();
                ++n3;
            }
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static final String a(int[] nArray) {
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

    public final String[][] c(String string) {
        return this.a(string, 61);
    }

    public final String[][] a(String stringArray, int n2) {
        String[][] stringArray2 = stringArray;
        stringArray = this;
        stringArray2 = stringArray.a((String)stringArray2, ' ');
        stringArray = o.a((String)stringArray2, null, 0, false, false);
        stringArray2 = new String[stringArray.length][];
        int n3 = 0;
        while (n3 < stringArray2.length) {
            if (stringArray[n3] != null) {
                String string = stringArray[n3];
                int n4 = string.length();
                if (n4 > 256) {
                    n4 = 256;
                }
                String[] stringArray3 = new String[n4];
                int n5 = 0;
                int n6 = 0;
                int n7 = 0;
                while (n7 <= string.length()) {
                    int n8 = 61;
                    if (n7 < string.length()) {
                        n8 = string.charAt(n7);
                    }
                    if (n8 == 61 && n5 < n4) {
                        stringArray3[n5] = string.substring(n6, n7);
                        n6 = n7 + 1;
                        ++n5;
                    }
                    ++n7;
                }
                stringArray2[n3] = new String[n5];
                System.arraycopy(stringArray3, 0, stringArray2[n3], 0, n5);
            }
            ++n3;
        }
        return stringArray2;
    }

    protected final byte[] b(String object, int n2) {
        if (n2 < 0) {
            n2 = this.b((String)object);
        }
        object = o.e((String)object);
        if (n2 <= 0) {
            return null;
        }
        try {
            Class.forName(o.a(f));
            return this.c((String)object, n2);
        }
        catch (Exception exception) {
            byte[] byArray = new byte[n2];
            try {
                object = this.getClass().getResourceAsStream((String)object);
                ((InputStream)object).read(byArray);
                ((InputStream)object).close();
            }
            catch (Exception exception2) {}
            return byArray;
        }
    }

    private final byte[] c(String object, int n2) {
        byte[] byArray = new byte[n2];
        try {
            int n3;
            object = this.getClass().getResourceAsStream((String)object);
            if (object == null) {
                return byArray;
            }
            object = new DataInputStream((InputStream)object);
            int n4 = 0;
            while ((n3 = ((DataInputStream)object).read(byArray, n4, byArray.length - n4)) != -1 && (n4 += n3) < byArray.length) {
            }
            ((FilterInputStream)object).close();
        }
        catch (Exception exception) {}
        return byArray;
    }

    private String a(String object, char c2) {
        c2 = (char)this.b((String)object);
        String string = new String();
        byte[] byArray = this.b((String)object, c2);
        object = byArray;
        if (byArray == null || ((Object)object).length <= 0) {
            return null;
        }
        if (((Object)object).length > 1 && object[0] == 59 && object[1] == 67) {
            object = o.a((byte[])object, e);
        } else if (((Object)object).length > 1 && object[0] == -101 && object[1] == -101) {
            object = o.a((byte[])object, e);
        }
        int n2 = 0;
        if (((Object)object).length > 0 && object[0] == 95) {
            n2 = 2;
        }
        if (((Object)object).length >= 2 && object[0] == -1 && object[1] == -2) {
            return o.a((byte[])object);
        }
        int n3 = n2;
        int n4 = ((Object)object).length - n2;
        Object object2 = n4 + n2;
        int n5 = n2;
        while (n5 < object2) {
            if (object[n5] == false) {
                n4 = n5 - n2;
                c2 = (char)n5;
                break;
            }
            ++n5;
        }
        char[] cArray = new char[n4];
        int n6 = 0;
        while (n6 < n4) {
            Object object3 = object[n6 + n2];
            object2 = object3;
            if (object3 < 0) {
                object2 += 256;
            }
            cArray[n6] = (char)object2;
            ++n6;
        }
        while (n3 < c2) {
            Object object4 = object[n3];
            object2 = object4;
            if (object4 < 0) {
                object2 += 256;
            }
            if (object2 == 0) break;
            if (object2 == 32) {
                cArray[n3 - n2] = 32;
            }
            if (object2 < 10) {
                cArray[n3 - n2] = 32;
            }
            if (object2 >= 192 && object2 <= 255) {
                cArray[n3 - n2] = (char)(object2 += 848);
            }
            ++n3;
        }
        try {
            string = new String(cArray);
        }
        catch (Exception exception) {}
        return string;
    }

    public final String d(String string) {
        return this.a(string, ' ');
    }

    private static String[] a(String string, n stringArray, int n2, boolean bl, boolean bl2) {
        int n3 = string.length();
        String[] stringArray2 = new String[n3];
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 1;
        int n10 = 0;
        int n11 = 0;
        while (n11 < n3 + 1) {
            int n12 = n11 >= n3 ? 10 : (int)string.charAt(n11);
            int n13 = n12;
            int n14 = bl ? stringArray.a((char)n12) : 5;
            if (n12 != 10 && n12 != 13) {
                n5 += n14;
                n4 += n14;
            }
            switch (n13) {
                case 32: {
                    n9 = n11 + 1;
                    n4 = 0;
                    break;
                }
                case 10: 
                case 13: {
                    n9 = n11;
                    n5 = n2 + 1;
                    n4 = 0;
                    if (n11 < n3) {
                        if (++n11 < n3) {
                            n14 = n12;
                            char c2 = string.charAt(n11);
                            n12 = c2;
                            if (c2 != '\n' && n12 != 13 || n12 != n14) {
                                // empty if block
                            }
                        }
                        n10 = ++n11;
                        --n11;
                    } else {
                        n10 = n3;
                    }
                    n12 = 10;
                }
            }
            if (!(n5 > n2 && bl || n12 == 10)) {
                ++n6;
            } else {
                if (n9 == n8 && n6 > 0) {
                    n9 = n8 + n6;
                    n4 = 0;
                    if (n11 < n3 && n11 + 1 > n9) {
                        n4 = stringArray.a(string.substring(n9, n11 + 1));
                    }
                }
                stringArray2[n7] = n9 > n8 ? string.substring(n8, n9) : "";
                n8 = n9;
                if (n8 < n10) {
                    n8 = n10;
                }
                n9 = n8;
                n5 = n4;
                n6 = n11 - n9 + 1;
                if (bl2 && stringArray2[n7] != null && stringArray2[n7].length() > 0) {
                    while (stringArray2[n7].length() > 0 && stringArray2[n7].charAt(stringArray2[n7].length() - 1) == ' ') {
                        stringArray2[n7] = stringArray2[n7].substring(0, stringArray2[n7].length() - 1);
                    }
                }
                ++n7;
            }
            ++n11;
        }
        int n15 = n7;
        stringArray = new String[n15];
        System.arraycopy(stringArray2, 0, stringArray, 0, n15);
        return stringArray;
    }

    final String[] a(String string, n n2, int n3, boolean bl) {
        return o.a(string, n2, n3, bl, true);
    }

    private static String a(byte[] object) {
        int n2 = 0;
        if (((byte[])object).length >= 2 && object[0] == -1 && object[1] == -2) {
            n2 = 2;
        }
        int n3 = 0;
        int n4 = n2;
        while (n4 < ((byte[])object).length) {
            if (object[n4] == 0 && (n4 + 1 >= ((byte[])object).length || object[n4 + 1] == 0)) break;
            ++n3;
            n4 += 2;
        }
        char[] cArray = new char[n3];
        int n5 = n2;
        int n6 = 0;
        while (n6 < n3) {
            int n7;
            n2 = object[n5];
            if (n2 < 0) {
                n2 += 256;
            }
            if ((n7 = object[++n5]) < 0) {
                n7 += 256;
            }
            ++n5;
            cArray[n6] = (char)((n7 << 8) + n2);
            ++n6;
        }
        String string = new String(cArray);
        object = string;
        if (string.length() >= 2 && ((String)object).charAt(0) == '_' && ((String)object).charAt(1) == '&') {
            object = ((String)object).substring(2, ((String)object).length());
        }
        return object;
    }

    public static final void c() {
        d = null;
    }

    public static final void d() {
        d = new o();
    }
}

