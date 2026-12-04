/*
 * Decompiled with CFR 0.152.
 */
public final class l {
    static int a;
    static short b;

    static {
        b = 0;
        a = 0;
    }

    private static final int a(int n2) {
        int n3 = n2 >> 16 << 16;
        if (n3 < n2) {
            return (n3 >> 16) + 1;
        }
        return n3 >> 16;
    }

    /*
     * Unable to fully structure code
     */
    private static void a(e var0, e var1_5, e var2_6, int var3_7, int var4_8) {
        var5_9 = f.af[f.A];
        var6_10 = f.R[f.A];
        var7_11 = f.s;
        var8_12 = f.o;
        var9_17 = var0.e * 240;
        var12_18 = var0.d << 16;
        var13_19 = var1_5.d << 16;
        var14_20 = var0.d << 16;
        var15_21 = var0.f << 16;
        var16_22 = var1_5.f << 16;
        var17_23 = var0.f << 16;
        var18_24 = var0.h << 16;
        var19_25 = var1_5.h << 16;
        var20_26 = var0.h << 16;
        var21_27 = (var2_6.d - var0.d) * var8_12[var2_6.e - var0.e];
        var22_28 = (var1_5.d - var0.d) * var8_12[var1_5.e - var0.e];
        var23_29 = (var2_6.d - var1_5.d) * var8_12[var2_6.e - var1_5.e];
        var24_30 = (var2_6.f - var0.f) * var8_12[var2_6.e - var0.e];
        var25_31 = (var1_5.f - var0.f) * var8_12[var1_5.e - var0.e];
        var26_32 = (var2_6.f - var1_5.f) * var8_12[var2_6.e - var1_5.e];
        var27_33 = (var2_6.h - var0.h) * var8_12[var2_6.e - var0.e];
        var28_34 = (var1_5.h - var0.h) * var8_12[var1_5.e - var0.e];
        var29_35 = (var2_6.h - var1_5.h) * var8_12[var2_6.e - var1_5.e];
        if (var21_27 < var22_28) {
            var11_36 = var0.e;
            while (var11_36 <= var1_5.e) {
                var17_23 = var15_21;
                var20_26 = var18_24;
                var10_37 = var9_17 + (var12_18 >> 16);
                var8_13 = l.a(var14_20 - var12_18);
                while (--var8_13 >= 0) {
                    var0_1 = var6_10[var5_9[((var20_26 += var4_8) >> 16 << 7) + ((var17_23 += var3_7) >> 16) & 16383]];
                    if (var0_1 != 0) {
                        var7_11[var10_37] = var0_1;
                    }
                    ++var10_37;
                }
                var12_18 += var21_27;
                var14_20 += var22_28;
                var15_21 += var24_30;
                var18_24 += var27_33;
                var9_17 += 240;
                ++var11_36;
            }
        } else {
            var11_36 = var0.e;
            while (var11_36 <= var1_5.e) {
                var30_38 = var17_23;
                var31_39 = var20_26;
                var10_37 = var9_17 + (var14_20 >> 16);
                var8_14 = l.a(var12_18 - var14_20);
                while (--var8_14 >= 0) {
                    var0_2 = var6_10[var5_9[((var31_39 += var4_8) >> 16 << 7) + ((var30_38 += var3_7) >> 16) & 16383]];
                    if (var0_2 != 0) {
                        var7_11[var10_37] = var0_2;
                    }
                    ++var10_37;
                }
                var12_18 += var21_27;
                var14_20 += var22_28;
                var17_23 += var25_31;
                var20_26 += var28_34;
                var9_17 += 240;
                ++var11_36;
            }
        }
        if (var21_27 + var12_18 >= var23_29 + var13_19) ** GOTO lbl100
        while (var11_36 < var2_6.e) {
            var17_23 = var15_21;
            var20_26 = var18_24;
            var10_37 = var9_17 + (var12_18 >> 16);
            var8_15 = l.a(var13_19 - var12_18);
            while (--var8_15 >= 0) {
                var0_3 = var6_10[var5_9[((var20_26 += var4_8) >> 16 << 7) + ((var17_23 += var3_7) >> 16) & 16383]];
                if (var0_3 != 0) {
                    var7_11[var10_37] = var0_3;
                }
                ++var10_37;
            }
            var12_18 += var21_27;
            var13_19 += var23_29;
            var15_21 += var24_30;
            var18_24 += var27_33;
            var9_17 += 240;
            ++var11_36;
        }
        return;
lbl-1000:
        // 1 sources

        {
            var30_38 = var16_22;
            var31_39 = var19_25;
            var10_37 = var9_17 + (var13_19 >> 16);
            var8_16 = l.a(var12_18 - var13_19);
            while (--var8_16 >= 0) {
                var0_4 = var6_10[var5_9[((var31_39 += var4_8) >> 16 << 7) + ((var30_38 += var3_7) >> 16) & 16383]];
                if (var0_4 != 0) {
                    var7_11[var10_37] = var0_4;
                }
                ++var10_37;
            }
            var12_18 += var21_27;
            var13_19 += var23_29;
            var16_22 += var26_32;
            var19_25 += var29_35;
            var9_17 += 240;
            ++var11_36;
lbl100:
            // 2 sources

            ** while (var11_36 < var2_6.e)
        }
lbl101:
        // 1 sources

    }

    /*
     * Unable to fully structure code
     */
    private static void b(e var0, e var1_5, e var2_6, int var3_7, int var4_8) {
        var5_9 = f.af[f.A];
        var6_10 = f.R[f.A];
        var7_11 = f.s;
        var8_12 = f.o;
        var9_17 = var0.e * 240;
        var11_18 = var0.d << 16;
        var12_19 = var1_5.d << 16;
        var13_20 = var0.d << 16;
        var14_21 = var0.f << 16;
        var15_22 = var1_5.f << 16;
        var16_23 = var0.f << 16;
        var17_24 = var0.h << 16;
        var18_25 = var1_5.h << 16;
        var19_26 = var0.h << 16;
        var20_27 = (var2_6.d - var0.d) * var8_12[var2_6.e - var0.e];
        var21_28 = (var1_5.d - var0.d) * var8_12[var1_5.e - var0.e];
        var22_29 = (var2_6.d - var1_5.d) * var8_12[var2_6.e - var1_5.e];
        var23_30 = (var2_6.f - var0.f) * var8_12[var2_6.e - var0.e];
        var24_31 = (var1_5.f - var0.f) * var8_12[var1_5.e - var0.e];
        var25_32 = (var2_6.f - var1_5.f) * var8_12[var2_6.e - var1_5.e];
        var26_33 = (var2_6.h - var0.h) * var8_12[var2_6.e - var0.e];
        var27_34 = (var1_5.h - var0.h) * var8_12[var1_5.e - var0.e];
        var28_35 = (var2_6.h - var1_5.h) * var8_12[var2_6.e - var1_5.e];
        if (var20_27 < var21_28) {
            var10_36 = var0.e;
            while (var10_36 <= var1_5.e) {
                var16_23 = var14_21;
                var19_26 = var17_24;
                var8_13 = var9_17 + (var11_18 >> 16);
                var0_1 = l.a(var13_20 - var11_18);
                while (--var0_1 >= 0) {
                    var7_11[var8_13++] = var6_10[var5_9[((var19_26 += var4_8) >> 16 << 8) + ((var16_23 += var3_7) >> 16) & 65535]];
                }
                var11_18 += var20_27;
                var13_20 += var21_28;
                var14_21 += var23_30;
                var17_24 += var26_33;
                var9_17 += 240;
                ++var10_36;
            }
        } else {
            var10_36 = var0.e;
            while (var10_36 <= var1_5.e) {
                var29_37 = var16_23;
                var30_38 = var19_26;
                var8_14 = var9_17 + (var13_20 >> 16);
                var0_2 = l.a(var11_18 - var13_20);
                while (--var0_2 >= 0) {
                    var7_11[var8_14++] = var6_10[var5_9[((var30_38 += var4_8) >> 16 << 8) + ((var29_37 += var3_7) >> 16) & 65535]];
                }
                var11_18 += var20_27;
                var13_20 += var21_28;
                var16_23 += var24_31;
                var19_26 += var27_34;
                var9_17 += 240;
                ++var10_36;
            }
        }
        if (var20_27 + var11_18 >= var22_29 + var12_19) ** GOTO lbl88
        while (var10_36 < var2_6.e) {
            var16_23 = var14_21;
            var19_26 = var17_24;
            var8_15 = var9_17 + (var11_18 >> 16);
            var0_3 = l.a(var12_19 - var11_18);
            while (--var0_3 >= 0) {
                var7_11[var8_15++] = var6_10[var5_9[((var19_26 += var4_8) >> 16 << 8) + ((var16_23 += var3_7) >> 16) & 65535]];
            }
            var11_18 += var20_27;
            var12_19 += var22_29;
            var14_21 += var23_30;
            var17_24 += var26_33;
            var9_17 += 240;
            ++var10_36;
        }
        return;
lbl-1000:
        // 1 sources

        {
            var29_37 = var15_22;
            var30_38 = var18_25;
            var8_16 = var9_17 + (var12_19 >> 16);
            var0_4 = l.a(var11_18 - var12_19);
            while (--var0_4 >= 0) {
                var7_11[var8_16++] = var6_10[var5_9[((var30_38 += var4_8) >> 16 << 8) + ((var29_37 += var3_7) >> 16) & 65535]];
            }
            var11_18 += var20_27;
            var12_19 += var22_29;
            var15_22 += var25_32;
            var18_25 += var28_35;
            var9_17 += 240;
            ++var10_36;
lbl88:
            // 2 sources

            ** while (var10_36 < var2_6.e)
        }
lbl89:
        // 1 sources

    }

    public static final void a(e e2, e e3, e e4) {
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
        int n14;
        int n15;
        int n16;
        int n17;
        int n18;
        int n19;
        int n20;
        int[] nArray;
        int[] nArray2;
        int[] nArray3;
        int[] nArray4;
        byte[] byArray;
        e e5;
        e e6;
        e e7;
        int n21;
        int n22;
        int n23;
        int n24;
        int n25;
        int n26;
        e e8;
        int[] nArray5 = f.o;
        int[] nArray6 = f.t;
        e2.d = (short)(0x780000L + (long)e2.a * 0xF00000L / (long)e2.c >> 16);
        e2.e = (short)(0x7E0000L - (long)e2.b * 0xF00000L / (long)e2.c >> 16);
        e3.d = (short)(0x780000L + (long)e3.a * 0xF00000L / (long)e3.c >> 16);
        e3.e = (short)(0x7E0000L - (long)e3.b * 0xF00000L / (long)e3.c >> 16);
        e4.d = (short)(0x780000L + (long)e4.a * 0xF00000L / (long)e4.c >> 16);
        e4.e = (short)(0x7E0000L - (long)e4.b * 0xF00000L / (long)e4.c >> 16);
        if (e2.e > e3.e) {
            e8 = e2;
            e2 = e3;
            e3 = e8;
        }
        if (e2.e > e4.e) {
            e8 = e2;
            e2 = e4;
            e4 = e8;
        }
        if (e3.e > e4.e) {
            e8 = e3;
            e3 = e4;
            e4 = e8;
        }
        e2.m = (n26 = e2.c >> 16) < 0 ? -nArray6[-n26] : nArray6[n26];
        e2.g = e2.f * e2.m;
        e2.i = e2.h * e2.m;
        n26 = e3.c >> 16;
        e3.m = n26 < 0 ? -nArray6[-n26] : nArray6[n26];
        e3.g = e3.f * e3.m;
        e3.i = e3.h * e3.m;
        n26 = e4.c >> 16;
        e4.m = n26 < 0 ? -nArray6[-n26] : nArray6[n26];
        e4.g = e4.f * e4.m;
        e4.i = e4.h * e4.m;
        int n27 = (e3.e - e2.e) * nArray5[e4.e - e2.e];
        n26 = e2.d + (int)((long)(e4.d - e2.d) * (long)n27 >> 16) - e3.d;
        if (n26 < 0) {
            n26 = nArray5[-n26];
            n25 = -((int)((long)(e2.g + (int)((long)(e4.g - e2.g) * (long)n27 >> 16) - e3.g) * (long)n26 >> 12));
            n24 = -((int)((long)(e2.i + (int)((long)(e4.i - e2.i) * (long)n27 >> 16) - e3.i) * (long)n26 >> 12));
            n27 = -((int)((long)(e2.m + (int)((long)(e4.m - e2.m) * (long)n27 >> 16) - e3.m) * (long)n26 >> 12));
        } else {
            n26 = nArray5[n26];
            n25 = (int)((long)(e2.g + (int)((long)(e4.g - e2.g) * (long)n27 >> 16) - e3.g) * (long)n26 >> 12);
            n24 = (int)((long)(e2.i + (int)((long)(e4.i - e2.i) * (long)n27 >> 16) - e3.i) * (long)n26 >> 12);
            n27 = (int)((long)(e2.m + (int)((long)(e4.m - e2.m) * (long)n27 >> 16) - e3.m) * (long)n26 >> 12);
        }
        if ((e4.d - e2.d) * nArray6[e4.e - e2.e] < (e3.d - e2.d) * nArray6[e3.e - e2.e]) {
            n23 = n27;
            n22 = n24;
            n21 = n25;
            e7 = e4;
            e6 = e3;
            e5 = e2;
            byArray = f.af[f.A];
            nArray4 = f.R[f.A];
            nArray3 = f.t;
            nArray2 = f.o;
            nArray = f.s;
            n20 = f.j;
            n19 = nArray2[e7.e - e5.e];
            n18 = nArray2[e6.e - e5.e];
            n17 = e5.e;
            while (n17 < e6.e) {
                n16 = (n17 - e5.e) * n19;
                n15 = e5.d + (int)((long)(e7.d - e5.d) * (long)n16 >> 16);
                n14 = e5.g + (int)((long)(e7.g - e5.g) * (long)n16 >> 16);
                n13 = e5.i + (int)((long)(e7.i - e5.i) * (long)n16 >> 16);
                n12 = e5.m + (int)((long)(e7.m - e5.m) * (long)n16 >> 16);
                n16 = (n17 - e5.e) * n18;
                n11 = e5.m + (int)((long)(e6.m - e5.m) * (long)n16 >> 16);
                n10 = n17 * 240 + n15;
                n9 = e5.d + (int)((long)(e6.d - e5.d) * (long)n16 >> 16) - n15;
                n15 = nArray3[n12];
                n8 = n14 * n15;
                n7 = n13 * n15;
                while (n9 >= 16) {
                    n15 = nArray3[n12 += n23];
                    n6 = (n14 += n21) * n15;
                    n5 = (n13 += n22) * n15;
                    n4 = n6 - n8 >> 4;
                    n3 = n5 - n7 >> 4;
                    n2 = 16;
                    while (n2-- > 0) {
                        n15 = nArray4[byArray[(n7 >> 18 << 7) + (n8 >> 18) & 0x3FFF]];
                        nArray[n10++] = ((n15 >> 16 & 0xFF) * n20 >> 8 << 16) + ((n15 >> 8 & 0xFF) * n20 >> 8 << 8) + ((n15 & 0xFF) * n20 >> 8);
                        n8 += n4;
                        n7 += n3;
                    }
                    n9 -= 16;
                    n8 = n6;
                    n7 = n5;
                }
                if (n9 > 0) {
                    n15 = nArray3[n11];
                    n2 = nArray2[n9];
                    n4 = (int)((long)((e5.g + (int)((long)(e6.g - e5.g) * (long)n16 >> 16)) * n15 - n8) * (long)n2 >> 16);
                    n3 = (int)((long)((e5.i + (int)((long)(e6.i - e5.i) * (long)n16 >> 16)) * n15 - n7) * (long)n2 >> 16);
                    while (n9-- > 0) {
                        n15 = nArray4[byArray[(n7 >> 18 << 7) + (n8 >> 18) & 0x3FFF]];
                        nArray[n10++] = ((n15 >> 16 & 0xFF) * n20 >> 8 << 16) + ((n15 >> 8 & 0xFF) * n20 >> 8 << 8) + ((n15 & 0xFF) * n20 >> 8);
                        n8 += n4;
                        n7 += n3;
                    }
                }
                ++n17;
            }
        } else {
            n23 = n27;
            n22 = n24;
            n21 = n25;
            e7 = e4;
            e6 = e3;
            e5 = e2;
            byArray = f.af[f.A];
            nArray4 = f.R[f.A];
            nArray3 = f.t;
            nArray2 = f.o;
            nArray = f.s;
            n20 = f.j;
            n19 = nArray2[e6.e - e5.e];
            n18 = nArray2[e7.e - e5.e];
            n17 = e5.e;
            while (n17 < e6.e) {
                n16 = (n17 - e5.e) * n19;
                n15 = e5.d + (int)((long)(e6.d - e5.d) * (long)n16 >> 16);
                n14 = e5.g + (int)((long)(e6.g - e5.g) * (long)n16 >> 16);
                n13 = e5.i + (int)((long)(e6.i - e5.i) * (long)n16 >> 16);
                n11 = e5.m + (int)((long)(e6.m - e5.m) * (long)n16 >> 16);
                n16 = (n17 - e5.e) * n18;
                n12 = e5.m + (int)((long)(e7.m - e5.m) * (long)n16 >> 16);
                n10 = n17 * 240 + n15;
                n9 = e5.d + (int)((long)(e7.d - e5.d) * (long)n16 >> 16) - n15;
                n15 = nArray3[n11];
                n8 = n14 * n15;
                n7 = n13 * n15;
                while (n9 >= 16) {
                    n15 = nArray3[n11 += n23];
                    n6 = (n14 += n21) * n15;
                    n5 = (n13 += n22) * n15;
                    n4 = n6 - n8 >> 4;
                    n3 = n5 - n7 >> 4;
                    n2 = 16;
                    while (n2-- > 0) {
                        n15 = nArray4[byArray[(n7 >> 18 << 7) + (n8 >> 18) & 0x3FFF]];
                        nArray[n10++] = ((n15 >> 16 & 0xFF) * n20 >> 8 << 16) + ((n15 >> 8 & 0xFF) * n20 >> 8 << 8) + ((n15 & 0xFF) * n20 >> 8);
                        n8 += n4;
                        n7 += n3;
                    }
                    n9 -= 16;
                    n8 = n6;
                    n7 = n5;
                }
                if (n9 > 0) {
                    n15 = nArray3[n12];
                    n2 = nArray2[n9];
                    n4 = (int)((long)((e5.g + (int)((long)(e7.g - e5.g) * (long)n16 >> 16)) * n15 - n8) * (long)n2 >> 16);
                    n3 = (int)((long)((e5.i + (int)((long)(e7.i - e5.i) * (long)n16 >> 16)) * n15 - n7) * (long)n2 >> 16);
                    while (n9-- > 0) {
                        n15 = nArray4[byArray[(n7 >> 18 << 7) + (n8 >> 18) & 0x3FFF]];
                        nArray[n10++] = ((n15 >> 16 & 0xFF) * n20 >> 8 << 16) + ((n15 >> 8 & 0xFF) * n20 >> 8 << 8) + ((n15 & 0xFF) * n20 >> 8);
                        n8 += n4;
                        n7 += n3;
                    }
                }
                ++n17;
            }
        }
        if ((e4.d - e2.d) * nArray6[e4.e - e2.e] > (e4.d - e3.d) * nArray6[e4.e - e3.e]) {
            n23 = n27;
            n22 = n24;
            n21 = n25;
            e7 = e4;
            e6 = e3;
            e5 = e2;
            byArray = f.af[f.A];
            nArray4 = f.R[f.A];
            nArray3 = f.t;
            nArray2 = f.o;
            nArray = f.s;
            n20 = f.j;
            n19 = nArray2[e7.e - e5.e];
            n18 = nArray2[e7.e - e6.e];
            n17 = e6.e;
            while (n17 < e7.e) {
                n16 = (n17 - e5.e) * n19;
                n15 = e5.d + (int)((long)(e7.d - e5.d) * (long)n16 >> 16);
                n14 = e5.g + (int)((long)(e7.g - e5.g) * (long)n16 >> 16);
                n13 = e5.i + (int)((long)(e7.i - e5.i) * (long)n16 >> 16);
                n12 = e5.m + (int)((long)(e7.m - e5.m) * (long)n16 >> 16);
                n16 = (n17 - e6.e) * n18;
                n11 = e6.m + (int)((long)(e7.m - e6.m) * (long)n16 >> 16);
                n10 = n17 * 240 + n15;
                n9 = e6.d + (int)((long)(e7.d - e6.d) * (long)n16 >> 16) - n15;
                n15 = nArray3[n12];
                n8 = n14 * n15;
                n7 = n13 * n15;
                while (n9 >= 16) {
                    n15 = nArray3[n12 += n23];
                    n6 = (n14 += n21) * n15;
                    n5 = (n13 += n22) * n15;
                    n4 = n6 - n8 >> 4;
                    n3 = n5 - n7 >> 4;
                    n2 = 16;
                    while (n2-- > 0) {
                        n15 = nArray4[byArray[(n7 >> 18 << 7) + (n8 >> 18) & 0x3FFF]];
                        nArray[n10++] = ((n15 >> 16 & 0xFF) * n20 >> 8 << 16) + ((n15 >> 8 & 0xFF) * n20 >> 8 << 8) + ((n15 & 0xFF) * n20 >> 8);
                        n8 += n4;
                        n7 += n3;
                    }
                    n9 -= 16;
                    n8 = n6;
                    n7 = n5;
                }
                if (n9 > 0) {
                    n15 = nArray3[n11];
                    n2 = nArray2[n9];
                    n4 = (int)((long)((e6.g + (int)((long)(e7.g - e6.g) * (long)n16 >> 16)) * n15 - n8) * (long)n2 >> 16);
                    n3 = (int)((long)((e6.i + (int)((long)(e7.i - e6.i) * (long)n16 >> 16)) * n15 - n7) * (long)n2 >> 16);
                    while (n9-- > 0) {
                        n15 = nArray4[byArray[(n7 >> 18 << 7) + (n8 >> 18) & 0x3FFF]];
                        nArray[n10++] = ((n15 >> 16 & 0xFF) * n20 >> 8 << 16) + ((n15 >> 8 & 0xFF) * n20 >> 8 << 8) + ((n15 & 0xFF) * n20 >> 8);
                        n8 += n4;
                        n7 += n3;
                    }
                }
                ++n17;
            }
            return;
        }
        n23 = n27;
        n22 = n24;
        n21 = n25;
        e7 = e4;
        e6 = e3;
        e5 = e2;
        byArray = f.af[f.A];
        nArray4 = f.R[f.A];
        nArray3 = f.t;
        nArray2 = f.o;
        nArray = f.s;
        n10 = f.j;
        n19 = nArray2[e7.e - e6.e];
        n18 = nArray2[e7.e - e5.e];
        n9 = e6.e;
        while (n9 < e7.e) {
            n15 = (n9 - e6.e) * n19;
            n14 = e6.d + (int)((long)(e7.d - e6.d) * (long)n15 >> 16);
            n13 = e6.g + (int)((long)(e7.g - e6.g) * (long)n15 >> 16);
            n12 = e6.i + (int)((long)(e7.i - e6.i) * (long)n15 >> 16);
            n8 = e6.m + (int)((long)(e7.m - e6.m) * (long)n15 >> 16);
            n15 = (n9 - e5.e) * n18;
            n11 = e5.m + (int)((long)(e7.m - e5.m) * (long)n15 >> 16);
            n17 = n9 * 240 + n14;
            n2 = e5.d + (int)((long)(e7.d - e5.d) * (long)n15 >> 16) - n14;
            n14 = nArray3[n8];
            n7 = n13 * n14;
            n6 = n12 * n14;
            while (n2 >= 16) {
                n14 = nArray3[n8 += n23];
                n5 = (n13 += n21) * n14;
                n4 = (n12 += n22) * n14;
                n3 = n5 - n7 >> 4;
                n20 = n4 - n6 >> 4;
                n16 = 16;
                while (n16-- > 0) {
                    n14 = nArray4[byArray[(n6 >> 18 << 7) + (n7 >> 18) & 0x3FFF]];
                    nArray[n17++] = ((n14 >> 16 & 0xFF) * n10 >> 8 << 16) + ((n14 >> 8 & 0xFF) * n10 >> 8 << 8) + ((n14 & 0xFF) * n10 >> 8);
                    n7 += n3;
                    n6 += n20;
                }
                n2 -= 16;
                n7 = n5;
                n6 = n4;
            }
            if (n2 > 0) {
                n14 = nArray3[n11];
                n16 = nArray2[n2];
                n3 = (int)((long)((e5.g + (int)((long)(e7.g - e5.g) * (long)n15 >> 16)) * n14 - n7) * (long)n16 >> 16);
                n20 = (int)((long)((e5.i + (int)((long)(e7.i - e5.i) * (long)n15 >> 16)) * n14 - n6) * (long)n16 >> 16);
                while (n2-- > 0) {
                    n14 = nArray4[byArray[(n6 >> 18 << 7) + (n7 >> 18) & 0x3FFF]];
                    nArray[n17++] = ((n14 >> 16 & 0xFF) * n10 >> 8 << 16) + ((n14 >> 8 & 0xFF) * n10 >> 8 << 8) + ((n14 & 0xFF) * n10 >> 8);
                    n7 += n3;
                    n6 += n20;
                }
            }
            ++n9;
        }
    }

    static final void b(e e2, e e3, e e4) {
        int n2;
        int n3;
        e e5;
        int[] nArray = f.o;
        e2.d = (short)(0x780000L + (long)e2.a * 0xF00000L / (long)e2.c >> 16);
        e2.e = (short)(0x7E0000L - (long)e2.b * 0xF00000L / (long)e2.c >> 16);
        e3.d = (short)(0x780000L + (long)e3.a * 0xF00000L / (long)e3.c >> 16);
        e3.e = (short)(0x7E0000L - (long)e3.b * 0xF00000L / (long)e3.c >> 16);
        e4.d = (short)(0x780000L + (long)e4.a * 0xF00000L / (long)e4.c >> 16);
        e4.e = (short)(0x7E0000L - (long)e4.b * 0xF00000L / (long)e4.c >> 16);
        if (e2.e > e3.e) {
            e5 = e2;
            e2 = e3;
            e3 = e5;
        }
        if (e2.e > e4.e) {
            e5 = e2;
            e2 = e4;
            e4 = e5;
        }
        if (e3.e > e4.e) {
            e5 = e3;
            e3 = e4;
            e4 = e5;
        }
        if ((n3 = e2.d + ((e4.d - e2.d) * (n2 = (e3.e - e2.e) * nArray[e4.e - e2.e]) >> 16) - e3.d) < 0) {
            l.a(e2, e3, e4, -(e2.f + ((e4.f - e2.f) * n2 >> 16) - e3.f) * nArray[-n3], -(e2.h + ((e4.h - e2.h) * n2 >> 16) - e3.h) * nArray[-n3]);
            return;
        }
        l.a(e2, e3, e4, (e2.f + ((e4.f - e2.f) * n2 >> 16) - e3.f) * nArray[n3], (e2.h + ((e4.h - e2.h) * n2 >> 16) - e3.h) * nArray[n3]);
    }

    static final void c(e e2, e e3, e e4) {
        int n2;
        int n3;
        e e5;
        ++a;
        int[] nArray = f.o;
        e2.d = (short)(0x780000L + (long)e2.a * 0xF00000L / (long)e2.c >> 16);
        e2.e = (short)(0x7E0000L - (long)e2.b * 0xF00000L / (long)e2.c >> 16);
        e3.d = (short)(0x780000L + (long)e3.a * 0xF00000L / (long)e3.c >> 16);
        e3.e = (short)(0x7E0000L - (long)e3.b * 0xF00000L / (long)e3.c >> 16);
        e4.d = (short)(0x780000L + (long)e4.a * 0xF00000L / (long)e4.c >> 16);
        e4.e = (short)(0x7E0000L - (long)e4.b * 0xF00000L / (long)e4.c >> 16);
        if (e2.e > e3.e) {
            e5 = e2;
            e2 = e3;
            e3 = e5;
        }
        if (e2.e > e4.e) {
            e5 = e2;
            e2 = e4;
            e4 = e5;
        }
        if (e3.e > e4.e) {
            e5 = e3;
            e3 = e4;
            e4 = e5;
        }
        if ((n3 = e2.d + ((e4.d - e2.d) * (n2 = (e3.e - e2.e) * nArray[e4.e - e2.e]) >> 16) - e3.d) < 0) {
            l.b(e2, e3, e4, -(e2.f + ((e4.f - e2.f) * n2 >> 16) - e3.f) * nArray[-n3], -(e2.h + ((e4.h - e2.h) * n2 >> 16) - e3.h) * nArray[-n3]);
            return;
        }
        l.b(e2, e3, e4, (e2.f + ((e4.f - e2.f) * n2 >> 16) - e3.f) * nArray[n3], (e2.h + ((e4.h - e2.h) * n2 >> 16) - e3.h) * nArray[n3]);
    }

    static final void a(int[] nArray, int[][] nArray2) {
        int n2 = nArray[11];
        int n3 = (int)((long)(f.ab[0] - nArray[0]) * (long)g.a[f.aa] - (long)(f.ab[1] - nArray[1]) * (long)g.d[f.aa] >> 16);
        int n4 = (int)((long)(f.ab[0] - nArray[0]) * (long)g.d[f.aa] + (long)(f.ab[1] - nArray[1]) * (long)g.a[f.aa] >> 16);
        int n5 = (int)((long)(f.ab[2] - nArray[2]) * (long)g.a[f.Z] - (long)n4 * (long)g.d[f.Z] >> 16);
        if (n5 <= 0) {
            return;
        }
        n4 = (int)((long)(f.ab[2] - nArray[2]) * (long)g.d[f.Z] + (long)n4 * (long)g.a[f.Z] >> 16);
        int[] nArray3 = f.s;
        int n6 = (int)(120L + (long)n3 * 240L / (long)n5);
        n4 = (short)(126L - (long)n4 * 240L / (long)n5);
        n3 = nArray[10] & 0xFF;
        int n7 = nArray[10] & 0xFF;
        n5 = n6 - (n7 >> 1);
        n4 -= n3 >> 1;
        n7 = n5 + n7;
        n3 = n4 + n3;
        if (n5 > nArray2[4][2] + 120 || n4 > nArray2[2][2] + 126 || n7 < 120 - nArray2[3][2] || n3 < 126 - nArray2[1][2]) {
            return;
        }
        if (n5 <= 120 - nArray2[3][2]) {
            n5 = 120 - nArray2[3][2];
        }
        if (n4 <= 126 - nArray2[1][2]) {
            n4 = 126 - nArray2[1][2];
        }
        if (n7 >= nArray2[4][2] + 120) {
            n7 = nArray2[4][2] + 120 - 2;
        }
        if (n3 >= nArray2[2][2] + 126) {
            n3 = nArray2[2][2] + 126 - 3;
        }
        n6 = n3 - n4;
        n3 = n7 - n5;
        int n8 = n4 * 240 + n5;
        while (n6-- > 0) {
            n4 = n3;
            n7 = n8 += 240;
            while (n4-- > 0) {
                nArray3[n7++] = n2;
            }
        }
    }

    static final void a(int n2, int n3, int n4, int n5, int[][] nArray) {
        int[] nArray2 = f.s;
        byte[] byArray = f.ag[n2];
        int[] nArray3 = f.S;
        int[] nArray4 = f.t;
        e e2 = new e();
        e e3 = new e();
        e2.j = n3;
        e2.k = n4;
        e2.l = n5;
        g.b(e2);
        if (e2.c <= 0) {
            return;
        }
        n3 = f.q[n2][2];
        n4 = f.q[n2][3];
        e3.a = e2.a + (f.q[n2][4] << 16);
        e3.b = e2.b + (f.q[n2][5] << 16);
        e3.c = e2.c;
        e2.d = (short)(120L + (long)e2.a * 240L / (long)e2.c);
        e2.e = (short)(126L - (long)e2.b * 240L / (long)e2.c);
        e3.d = (short)(120L + (long)e3.a * 240L / (long)e2.c);
        e3.e = (short)(126L - (long)e3.b * 240L / (long)e2.c);
        n5 = 0;
        n2 = 0;
        int n6 = Math.abs(e2.e - e3.e << 1);
        int n7 = Math.abs(e2.d - e3.d << 1);
        if (33600 <= n7 || 33600 <= n6) {
            return;
        }
        int n8 = n3 * nArray4[n7];
        n4 *= nArray4[n6];
        int n9 = e3.d - n7;
        int n10 = e2.e - (n6 >> 1);
        int n11 = n9 + n7;
        n6 = n10 + n6;
        if (n9 > nArray[4][2] + 120 || n10 > nArray[2][2] + 126 || n11 < 120 - nArray[3][2] || n6 < 126 - nArray[1][2]) {
            return;
        }
        if (n9 <= 120 - nArray[3][2]) {
            n5 = n8 * (120 - nArray[3][2] - n9);
            n9 = 120 - nArray[3][2];
        }
        if (n10 <= 126 - nArray[1][2]) {
            n2 = n4 * (126 - nArray[1][2] - n10);
            n10 = 126 - nArray[1][2];
        }
        if (n11 >= nArray[4][2] + 120) {
            n11 = nArray[4][2] + 120 - 2;
        }
        if (n6 >= nArray[2][2] + 126) {
            n6 = nArray[2][2] + 126 - 3;
        }
        n7 = n2;
        int n12 = n10 * 240 + n9;
        n10 = n6 - n10;
        n11 -= n9;
        while (n10-- > 0) {
            n9 = n11;
            n6 = n12 += 240;
            int n13 = n5 + ((n7 >> 18) * n3 << 18);
            while (n9-- > 0) {
                int n14 = nArray3[byArray[n13 >> 18]];
                ++n6;
                if (n14 != 0) {
                    n2 = nArray2[n6];
                    nArray2[n6] = ((n2 & 0xFF0000) + (n14 & 0xFF0000) >> 17 << 16) + ((n2 & 0xFF00) + (n14 & 0xFF00) >> 9 << 8) + ((n2 & 0xFF) + (n14 & 0xFF) >> 1);
                }
                n13 += n8;
            }
            n7 += n4;
        }
    }
}

