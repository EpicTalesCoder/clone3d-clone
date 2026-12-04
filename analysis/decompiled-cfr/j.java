/*
 * Decompiled with CFR 0.152.
 */
public final class j {
    byte a;
    e[] b = new e[4];
    short c;
    short d;
    boolean e = false;

    public static final int a(e[] eArray, e[] eArray2, int[][] nArray) {
        int[] nArray2 = f.t;
        int n2 = -2097152;
        int n3 = 3;
        int n4 = 0;
        int[] nArray3 = f.U;
        int n5 = 0;
        while (n5 < 5) {
            int[] nArray4 = nArray[n5];
            int n6 = nArray4[0];
            int n7 = nArray4[1];
            int n8 = nArray4[2];
            n4 = 0;
            int n9 = n3 * 9;
            int n10 = 0;
            while (n10 < n3) {
                long l2;
                long l3;
                int n11;
                e e2 = eArray2[n10];
                e e3 = eArray2[nArray3[n9++]];
                e e4 = eArray[n4];
                int n12 = (int)((long)e2.a * (long)n6 + (long)e2.b * (long)n7 + (long)(e2.c + n2) * (long)n8 >> 22);
                int n13 = (int)((long)e3.a * (long)n6 + (long)e3.b * (long)n7 + (long)(e3.c + n2) * (long)n8 >> 22);
                if (n12 >= 0) {
                    e4.a = e2.a;
                    e4.b = e2.b;
                    e4.c = e2.c;
                    e4.f = e2.f;
                    e4.h = e2.h;
                    n4 = (byte)(n4 + 1);
                    e4 = eArray[n4];
                }
                if (n13 - n12 > 0) {
                    n11 = nArray2[n13 - n12];
                    l3 = n13 * n11;
                    l2 = -n12 * n11;
                } else {
                    n11 = nArray2[n12 - n13];
                    l3 = -n13 * n11;
                    l2 = n12 * n11;
                }
                if (n12 > 0 && n13 < 0 || n13 > 0 && n12 < 0) {
                    e4.a = (int)((long)e2.a * l3 + (long)e3.a * l2 >> 18);
                    e4.b = (int)((long)e2.b * l3 + (long)e3.b * l2 >> 18);
                    e4.c = (int)((long)e2.c * l3 + (long)e3.c * l2 >> 18);
                    e4.f = (short)((long)e2.f * l3 + (long)e3.f * l2 >> 18);
                    e4.h = (short)((long)e2.h * l3 + (long)e3.h * l2 >> 18);
                    n4 = (byte)(n4 + 1);
                }
                ++n10;
            }
            if (n4 == 0) {
                return 0;
            }
            if (n5 == 0) {
                n2 = 0;
            }
            e[] eArray3 = eArray;
            eArray = eArray2;
            eArray2 = eArray3;
            n3 = n4;
            ++n5;
        }
        return n4;
    }
}

