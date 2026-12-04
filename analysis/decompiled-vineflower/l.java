public final class l {
   static int a = 0;
   static short b = 0;

   private static final int a(int var0) {
      int var1;
      return (var1 = var0 >> 16 << 16) < var0 ? (var1 >> 16) + 1 : var1 >> 16;
   }

   private static void a(e var0, e var1, e var2, int var3, int var4) {
      byte[] var5 = f.af[f.A];
      int[] var6 = f.R[f.A];
      int[] var7 = f.s;
      int[] var8 = f.o;
      int var9 = var0.e * 240;
      int var12 = var0.d << 16;
      int var13 = var1.d << 16;
      int var14 = var0.d << 16;
      int var15 = var0.f << 16;
      int var16 = var1.f << 16;
      int var17 = var0.f << 16;
      int var18 = var0.h << 16;
      int var19 = var1.h << 16;
      int var20 = var0.h << 16;
      int var21 = (var2.d - var0.d) * var8[var2.e - var0.e];
      int var22 = (var1.d - var0.d) * var8[var1.e - var0.e];
      int var23 = (var2.d - var1.d) * var8[var2.e - var1.e];
      int var24 = (var2.f - var0.f) * var8[var2.e - var0.e];
      int var25 = (var1.f - var0.f) * var8[var1.e - var0.e];
      int var26 = (var2.f - var1.f) * var8[var2.e - var1.e];
      int var27 = (var2.h - var0.h) * var8[var2.e - var0.e];
      int var28 = (var1.h - var0.h) * var8[var1.e - var0.e];
      int var29 = (var2.h - var1.h) * var8[var2.e - var1.e];
      int var11;
      if (var21 < var22) {
         for (var11 = var0.e; var11 <= var1.e; var11++) {
            var17 = var15;
            var20 = var18;
            int var10 = var9 + (var12 >> 16);

            for (int var36 = a(var14 - var12); --var36 >= 0; var10++) {
               int var32;
               if ((var32 = var6[var5[((var20 += var4) >> 16 << 7) + ((var17 += var3) >> 16) & 16383]]) != 0) {
                  var7[var10] = var32;
               }
            }

            var12 += var21;
            var14 += var22;
            var15 += var24;
            var18 += var27;
            var9 += 240;
         }
      } else {
         for (var11 = var0.e; var11 <= var1.e; var11++) {
            int var30 = var17;
            int var31 = var20;
            int var40 = var9 + (var14 >> 16);

            for (int var37 = a(var12 - var14); --var37 >= 0; var40++) {
               int var33;
               if ((var33 = var6[var5[((var31 += var4) >> 16 << 7) + ((var30 += var3) >> 16) & 16383]]) != 0) {
                  var7[var40] = var33;
               }
            }

            var12 += var21;
            var14 += var22;
            var17 += var25;
            var20 += var28;
            var9 += 240;
         }
      }

      if (var21 + var12 < var23 + var13) {
         while (var11 < var2.e) {
            var17 = var15;
            var20 = var18;
            int var42 = var9 + (var12 >> 16);

            for (int var39 = a(var13 - var12); --var39 >= 0; var42++) {
               int var35;
               if ((var35 = var6[var5[((var20 += var4) >> 16 << 7) + ((var17 += var3) >> 16) & 16383]]) != 0) {
                  var7[var42] = var35;
               }
            }

            var12 += var21;
            var13 += var23;
            var15 += var24;
            var18 += var27;
            var9 += 240;
            var11++;
         }
      } else {
         while (var11 < var2.e) {
            int var47 = var16;
            int var48 = var19;
            int var41 = var9 + (var13 >> 16);

            for (int var38 = a(var12 - var13); --var38 >= 0; var41++) {
               int var34;
               if ((var34 = var6[var5[((var48 += var4) >> 16 << 7) + ((var47 += var3) >> 16) & 16383]]) != 0) {
                  var7[var41] = var34;
               }
            }

            var12 += var21;
            var13 += var23;
            var16 += var26;
            var19 += var29;
            var9 += 240;
            var11++;
         }
      }
   }

   private static void b(e var0, e var1, e var2, int var3, int var4) {
      byte[] var5 = f.af[f.A];
      int[] var6 = f.R[f.A];
      int[] var7 = f.s;
      int[] var8 = f.o;
      int var9 = var0.e * 240;
      int var11 = var0.d << 16;
      int var12 = var1.d << 16;
      int var13 = var0.d << 16;
      int var14 = var0.f << 16;
      int var15 = var1.f << 16;
      int var16 = var0.f << 16;
      int var17 = var0.h << 16;
      int var18 = var1.h << 16;
      int var19 = var0.h << 16;
      int var20 = (var2.d - var0.d) * var8[var2.e - var0.e];
      int var21 = (var1.d - var0.d) * var8[var1.e - var0.e];
      int var22 = (var2.d - var1.d) * var8[var2.e - var1.e];
      int var23 = (var2.f - var0.f) * var8[var2.e - var0.e];
      int var24 = (var1.f - var0.f) * var8[var1.e - var0.e];
      int var25 = (var2.f - var1.f) * var8[var2.e - var1.e];
      int var26 = (var2.h - var0.h) * var8[var2.e - var0.e];
      int var27 = (var1.h - var0.h) * var8[var1.e - var0.e];
      int var28 = (var2.h - var1.h) * var8[var2.e - var1.e];
      int var10;
      if (var20 < var21) {
         for (var10 = var0.e; var10 <= var1.e; var10++) {
            var16 = var14;
            var19 = var17;
            int var35 = var9 + (var11 >> 16);
            int var31 = a(var13 - var11);

            while (--var31 >= 0) {
               var7[var35++] = var6[var5[((var19 += var4) >> 16 << 8) + ((var16 += var3) >> 16) & 65535]];
            }

            var11 += var20;
            var13 += var21;
            var14 += var23;
            var17 += var26;
            var9 += 240;
         }
      } else {
         for (var10 = var0.e; var10 <= var1.e; var10++) {
            int var29 = var16;
            int var30 = var19;
            int var36 = var9 + (var13 >> 16);
            int var32 = a(var11 - var13);

            while (--var32 >= 0) {
               var7[var36++] = var6[var5[((var30 += var4) >> 16 << 8) + ((var29 += var3) >> 16) & 65535]];
            }

            var11 += var20;
            var13 += var21;
            var16 += var24;
            var19 += var27;
            var9 += 240;
         }
      }

      if (var20 + var11 < var22 + var12) {
         while (var10 < var2.e) {
            var16 = var14;
            var19 = var17;
            int var38 = var9 + (var11 >> 16);
            int var34 = a(var12 - var11);

            while (--var34 >= 0) {
               var7[var38++] = var6[var5[((var19 += var4) >> 16 << 8) + ((var16 += var3) >> 16) & 65535]];
            }

            var11 += var20;
            var12 += var22;
            var14 += var23;
            var17 += var26;
            var9 += 240;
            var10++;
         }
      } else {
         while (var10 < var2.e) {
            int var43 = var15;
            int var44 = var18;
            int var37 = var9 + (var12 >> 16);
            int var33 = a(var11 - var12);

            while (--var33 >= 0) {
               var7[var37++] = var6[var5[((var44 += var4) >> 16 << 8) + ((var43 += var3) >> 16) & 65535]];
            }

            var11 += var20;
            var12 += var22;
            var15 += var25;
            var18 += var28;
            var9 += 240;
            var10++;
         }
      }
   }

   public static final void a(e var0, e var1, e var2) {
      int[] var3 = f.o;
      int[] var4 = f.t;
      var0.d = (short)(7864320L + var0.a * 15728640L / var0.c >> 16);
      var0.e = (short)(8257536L - var0.b * 15728640L / var0.c >> 16);
      var1.d = (short)(7864320L + var1.a * 15728640L / var1.c >> 16);
      var1.e = (short)(8257536L - var1.b * 15728640L / var1.c >> 16);
      var2.d = (short)(7864320L + var2.a * 15728640L / var2.c >> 16);
      var2.e = (short)(8257536L - var2.b * 15728640L / var2.c >> 16);
      if (var0.e > var1.e) {
         e var5 = var0;
         var0 = var1;
         var1 = var5;
      }

      if (var0.e > var2.e) {
         e var38 = var0;
         var0 = var2;
         var2 = var38;
      }

      if (var1.e > var2.e) {
         e var39 = var1;
         var1 = var2;
         var2 = var39;
      }

      int var40;
      if ((var40 = var0.c >> 16) < 0) {
         var0.m = -var4[-var40];
      } else {
         var0.m = var4[var40];
      }

      var0.g = var0.f * var0.m;
      var0.i = var0.h * var0.m;
      if ((var40 = var1.c >> 16) < 0) {
         var1.m = -var4[-var40];
      } else {
         var1.m = var4[var40];
      }

      var1.g = var1.f * var1.m;
      var1.i = var1.h * var1.m;
      if ((var40 = var2.c >> 16) < 0) {
         var2.m = -var4[-var40];
      } else {
         var2.m = var4[var40];
      }

      var2.g = var2.f * var2.m;
      var2.i = var2.h * var2.m;
      int var6 = (var1.e - var0.e) * var3[var2.e - var0.e];
      int var7;
      int var37;
      if ((var40 = var0.d + (int)((long)(var2.d - var0.d) * var6 >> 16) - var1.d) < 0) {
         var40 = var3[-var40];
         var37 = -((int)((long)(var0.g + (int)((long)(var2.g - var0.g) * var6 >> 16) - var1.g) * var40 >> 12));
         var7 = -((int)((long)(var0.i + (int)((long)(var2.i - var0.i) * var6 >> 16) - var1.i) * var40 >> 12));
         var6 = -((int)((long)(var0.m + (int)((long)(var2.m - var0.m) * var6 >> 16) - var1.m) * var40 >> 12));
      } else {
         var40 = var3[var40];
         var37 = (int)((long)(var0.g + (int)((long)(var2.g - var0.g) * var6 >> 16) - var1.g) * var40 >> 12);
         var7 = (int)((long)(var0.i + (int)((long)(var2.i - var0.i) * var6 >> 16) - var1.i) * var40 >> 12);
         var6 = (int)((long)(var0.m + (int)((long)(var2.m - var0.m) * var6 >> 16) - var1.m) * var40 >> 12);
      }

      if ((var2.d - var0.d) * var4[var2.e - var0.e] < (var1.d - var0.d) * var4[var1.e - var0.e]) {
         int var12 = var6;
         int var11 = var7;
         int var10 = var37;
         e var9 = var2;
         e var8 = var1;
         e var46 = var0;
         byte[] var13 = f.af[f.A];
         int[] var14 = f.R[f.A];
         int[] var15 = f.t;
         int[] var16 = f.o;
         int[] var17 = f.s;
         int var34 = f.j;
         int var35 = var16[var9.e - var46.e];
         int var36 = var16[var8.e - var46.e];

         for (int var19 = var46.e; var19 < var8.e; var19++) {
            int var22 = (var19 - var46.e) * var35;
            int var23 = var46.d + (int)((long)(var9.d - var46.d) * var22 >> 16);
            int var24 = var46.g + (int)((long)(var9.g - var46.g) * var22 >> 16);
            int var25 = var46.i + (int)((long)(var9.i - var46.i) * var22 >> 16);
            int var26 = var46.m + (int)((long)(var9.m - var46.m) * var22 >> 16);
            var22 = (var19 - var46.e) * var36;
            int var27 = var46.m + (int)((long)(var8.m - var46.m) * var22 >> 16);
            int var18 = var19 * 240 + var23;
            int var20 = var46.d + (int)((long)(var8.d - var46.d) * var22 >> 16) - var23;
            var23 = var15[var26];
            int var28 = var24 * var23;
            int var29 = var25 * var23;

            while (var20 >= 16) {
               var24 += var10;
               var25 += var11;
               var26 += var12;
               var23 = var15[var26];
               int var30 = var24 * var23;
               int var31 = var25 * var23;
               int var32 = var30 - var28 >> 4;
               int var33 = var31 - var29 >> 4;

               for (int var21 = 16; var21-- > 0; var29 += var33) {
                  var23 = var14[var13[(var29 >> 18 << 7) + (var28 >> 18) & 16383]];
                  var17[var18++] = ((var23 >> 16 & 0xFF) * var34 >> 8 << 16) + ((var23 >> 8 & 0xFF) * var34 >> 8 << 8) + ((var23 & 0xFF) * var34 >> 8);
                  var28 += var32;
               }

               var20 -= 16;
               var28 = var30;
               var29 = var31;
            }

            if (var20 > 0) {
               var23 = var15[var27];
               int var90 = var16[var20];
               int var151 = (int)((long)((var46.g + (int)((long)(var8.g - var46.g) * var22 >> 16)) * var23 - var28) * var90 >> 16);

               for (int var157 = (int)((long)((var46.i + (int)((long)(var8.i - var46.i) * var22 >> 16)) * var23 - var29) * var90 >> 16);
                  var20-- > 0;
                  var29 += var157
               ) {
                  var23 = var14[var13[(var29 >> 18 << 7) + (var28 >> 18) & 16383]];
                  var17[var18++] = ((var23 >> 16 & 0xFF) * var34 >> 8 << 16) + ((var23 >> 8 & 0xFF) * var34 >> 8 << 8) + ((var23 & 0xFF) * var34 >> 8);
                  var28 += var151;
               }
            }
         }
      } else {
         int var63 = var6;
         int var60 = var7;
         int var57 = var37;
         e var54 = var2;
         e var51 = var1;
         e var47 = var0;
         byte[] var66 = f.af[f.A];
         int[] var69 = f.R[f.A];
         int[] var72 = f.t;
         int[] var75 = f.o;
         int[] var78 = f.s;
         int var164 = f.j;
         int var168 = var75[var51.e - var47.e];
         int var171 = var75[var54.e - var47.e];

         for (int var84 = var47.e; var84 < var51.e; var84++) {
            int var97 = (var84 - var47.e) * var168;
            int var108 = var47.d + (int)((long)(var51.d - var47.d) * var97 >> 16);
            int var122 = var47.g + (int)((long)(var51.g - var47.g) * var97 >> 16);
            int var130 = var47.i + (int)((long)(var51.i - var47.i) * var97 >> 16);
            int var136 = var47.m + (int)((long)(var51.m - var47.m) * var97 >> 16);
            var97 = (var84 - var47.e) * var171;
            int var133 = var47.m + (int)((long)(var54.m - var47.m) * var97 >> 16);
            int var81 = var84 * 240 + var108;
            int var87 = var47.d + (int)((long)(var54.d - var47.d) * var97 >> 16) - var108;
            var108 = var72[var136];
            int var139 = var122 * var108;
            int var142 = var130 * var108;

            while (var87 >= 16) {
               var122 += var57;
               var130 += var60;
               var136 += var63;
               var108 = var72[var136];
               int var145 = var122 * var108;
               int var148 = var130 * var108;
               int var152 = var145 - var139 >> 4;
               int var158 = var148 - var142 >> 4;

               for (int var91 = 16; var91-- > 0; var142 += var158) {
                  var108 = var69[var66[(var142 >> 18 << 7) + (var139 >> 18) & 16383]];
                  var78[var81++] = ((var108 >> 16 & 0xFF) * var164 >> 8 << 16) + ((var108 >> 8 & 0xFF) * var164 >> 8 << 8) + ((var108 & 0xFF) * var164 >> 8);
                  var139 += var152;
               }

               var87 -= 16;
               var139 = var145;
               var142 = var148;
            }

            if (var87 > 0) {
               var108 = var72[var133];
               int var92 = var75[var87];
               int var153 = (int)((long)((var47.g + (int)((long)(var54.g - var47.g) * var97 >> 16)) * var108 - var139) * var92 >> 16);

               for (int var159 = (int)((long)((var47.i + (int)((long)(var54.i - var47.i) * var97 >> 16)) * var108 - var142) * var92 >> 16);
                  var87-- > 0;
                  var142 += var159
               ) {
                  var108 = var69[var66[(var142 >> 18 << 7) + (var139 >> 18) & 16383]];
                  var78[var81++] = ((var108 >> 16 & 0xFF) * var164 >> 8 << 16) + ((var108 >> 8 & 0xFF) * var164 >> 8 << 8) + ((var108 & 0xFF) * var164 >> 8);
                  var139 += var153;
               }
            }
         }
      }

      if ((var2.d - var0.d) * var4[var2.e - var0.e] > (var2.d - var1.d) * var4[var2.e - var1.e]) {
         int var65 = var6;
         int var62 = var7;
         int var59 = var37;
         e var56 = var2;
         e var53 = var1;
         e var49 = var0;
         byte[] var68 = f.af[f.A];
         int[] var71 = f.R[f.A];
         int[] var74 = f.t;
         int[] var77 = f.o;
         int[] var80 = f.s;
         int var167 = f.j;
         int var170 = var77[var56.e - var49.e];
         int var173 = var77[var56.e - var53.e];

         for (int var86 = var53.e; var86 < var56.e; var86++) {
            int var101 = (var86 - var49.e) * var170;
            int var116 = var49.d + (int)((long)(var56.d - var49.d) * var101 >> 16);
            int var129 = var49.g + (int)((long)(var56.g - var49.g) * var101 >> 16);
            int var132 = var49.i + (int)((long)(var56.i - var49.i) * var101 >> 16);
            int var135 = var49.m + (int)((long)(var56.m - var49.m) * var101 >> 16);
            var101 = (var86 - var53.e) * var173;
            int var138 = var53.m + (int)((long)(var56.m - var53.m) * var101 >> 16);
            int var83 = var86 * 240 + var116;
            int var89 = var53.d + (int)((long)(var56.d - var53.d) * var101 >> 16) - var116;
            var116 = var74[var135];
            int var141 = var129 * var116;
            int var144 = var132 * var116;

            while (var89 >= 16) {
               var129 += var59;
               var132 += var62;
               var135 += var65;
               var116 = var74[var135];
               int var147 = var129 * var116;
               int var150 = var132 * var116;
               int var155 = var147 - var141 >> 4;
               int var162 = var150 - var144 >> 4;

               for (int var94 = 16; var94-- > 0; var144 += var162) {
                  var116 = var71[var68[(var144 >> 18 << 7) + (var141 >> 18) & 16383]];
                  var80[var83++] = ((var116 >> 16 & 0xFF) * var167 >> 8 << 16) + ((var116 >> 8 & 0xFF) * var167 >> 8 << 8) + ((var116 & 0xFF) * var167 >> 8);
                  var141 += var155;
               }

               var89 -= 16;
               var141 = var147;
               var144 = var150;
            }

            if (var89 > 0) {
               var116 = var74[var138];
               int var95 = var77[var89];
               int var156 = (int)((long)((var53.g + (int)((long)(var56.g - var53.g) * var101 >> 16)) * var116 - var141) * var95 >> 16);

               for (int var163 = (int)((long)((var53.i + (int)((long)(var56.i - var53.i) * var101 >> 16)) * var116 - var144) * var95 >> 16);
                  var89-- > 0;
                  var144 += var163
               ) {
                  var116 = var71[var68[(var144 >> 18 << 7) + (var141 >> 18) & 16383]];
                  var80[var83++] = ((var116 >> 16 & 0xFF) * var167 >> 8 << 16) + ((var116 >> 8 & 0xFF) * var167 >> 8 << 8) + ((var116 & 0xFF) * var167 >> 8);
                  var141 += var156;
               }
            }
         }
      } else {
         int var64 = var6;
         int var61 = var7;
         int var58 = var37;
         e var55 = var2;
         e var52 = var1;
         e var48 = var0;
         byte[] var67 = f.af[f.A];
         int[] var70 = f.R[f.A];
         int[] var73 = f.t;
         int[] var76 = f.o;
         int[] var79 = f.s;
         int var82 = f.j;
         int var169 = var76[var55.e - var52.e];
         int var172 = var76[var55.e - var48.e];

         for (int var88 = var52.e; var88 < var55.e; var88++) {
            int var114 = (var88 - var52.e) * var169;
            int var123 = var52.d + (int)((long)(var55.d - var52.d) * var114 >> 16);
            int var131 = var52.g + (int)((long)(var55.g - var52.g) * var114 >> 16);
            int var134 = var52.i + (int)((long)(var55.i - var52.i) * var114 >> 16);
            int var140 = var52.m + (int)((long)(var55.m - var52.m) * var114 >> 16);
            var114 = (var88 - var48.e) * var172;
            int var137 = var48.m + (int)((long)(var55.m - var48.m) * var114 >> 16);
            int var85 = var88 * 240 + var123;
            int var93 = var48.d + (int)((long)(var55.d - var48.d) * var114 >> 16) - var123;
            var123 = var73[var140];
            int var143 = var131 * var123;
            int var146 = var134 * var123;

            while (var93 >= 16) {
               var131 += var58;
               var134 += var61;
               var140 += var64;
               var123 = var73[var140];
               int var149 = var131 * var123;
               int var154 = var134 * var123;
               int var160 = var149 - var143 >> 4;
               int var165 = var154 - var146 >> 4;

               for (int var99 = 16; var99-- > 0; var146 += var165) {
                  var123 = var70[var67[(var146 >> 18 << 7) + (var143 >> 18) & 16383]];
                  var79[var85++] = ((var123 >> 16 & 0xFF) * var82 >> 8 << 16) + ((var123 >> 8 & 0xFF) * var82 >> 8 << 8) + ((var123 & 0xFF) * var82 >> 8);
                  var143 += var160;
               }

               var93 -= 16;
               var143 = var149;
               var146 = var154;
            }

            if (var93 > 0) {
               var123 = var73[var137];
               int var100 = var76[var93];
               int var161 = (int)((long)((var48.g + (int)((long)(var55.g - var48.g) * var114 >> 16)) * var123 - var143) * var100 >> 16);

               for (int var166 = (int)((long)((var48.i + (int)((long)(var55.i - var48.i) * var114 >> 16)) * var123 - var146) * var100 >> 16);
                  var93-- > 0;
                  var146 += var166
               ) {
                  var123 = var70[var67[(var146 >> 18 << 7) + (var143 >> 18) & 16383]];
                  var79[var85++] = ((var123 >> 16 & 0xFF) * var82 >> 8 << 16) + ((var123 >> 8 & 0xFF) * var82 >> 8 << 8) + ((var123 & 0xFF) * var82 >> 8);
                  var143 += var161;
               }
            }
         }
      }
   }

   static final void b(e var0, e var1, e var2) {
      int[] var3 = f.o;
      var0.d = (short)(7864320L + var0.a * 15728640L / var0.c >> 16);
      var0.e = (short)(8257536L - var0.b * 15728640L / var0.c >> 16);
      var1.d = (short)(7864320L + var1.a * 15728640L / var1.c >> 16);
      var1.e = (short)(8257536L - var1.b * 15728640L / var1.c >> 16);
      var2.d = (short)(7864320L + var2.a * 15728640L / var2.c >> 16);
      var2.e = (short)(8257536L - var2.b * 15728640L / var2.c >> 16);
      if (var0.e > var1.e) {
         e var4 = var0;
         var0 = var1;
         var1 = var4;
      }

      if (var0.e > var2.e) {
         e var6 = var0;
         var0 = var2;
         var2 = var6;
      }

      if (var1.e > var2.e) {
         e var7 = var1;
         var1 = var2;
         var2 = var7;
      }

      int var8 = (var1.e - var0.e) * var3[var2.e - var0.e];
      int var5;
      if ((var5 = var0.d + ((var2.d - var0.d) * var8 >> 16) - var1.d) < 0) {
         a(
            var0,
            var1,
            var2,
            -(var0.f + ((var2.f - var0.f) * var8 >> 16) - var1.f) * var3[-var5],
            -(var0.h + ((var2.h - var0.h) * var8 >> 16) - var1.h) * var3[-var5]
         );
      } else {
         a(
            var0,
            var1,
            var2,
            (var0.f + ((var2.f - var0.f) * var8 >> 16) - var1.f) * var3[var5],
            (var0.h + ((var2.h - var0.h) * var8 >> 16) - var1.h) * var3[var5]
         );
      }
   }

   static final void c(e var0, e var1, e var2) {
      a++;
      int[] var3 = f.o;
      var0.d = (short)(7864320L + var0.a * 15728640L / var0.c >> 16);
      var0.e = (short)(8257536L - var0.b * 15728640L / var0.c >> 16);
      var1.d = (short)(7864320L + var1.a * 15728640L / var1.c >> 16);
      var1.e = (short)(8257536L - var1.b * 15728640L / var1.c >> 16);
      var2.d = (short)(7864320L + var2.a * 15728640L / var2.c >> 16);
      var2.e = (short)(8257536L - var2.b * 15728640L / var2.c >> 16);
      if (var0.e > var1.e) {
         e var4 = var0;
         var0 = var1;
         var1 = var4;
      }

      if (var0.e > var2.e) {
         e var6 = var0;
         var0 = var2;
         var2 = var6;
      }

      if (var1.e > var2.e) {
         e var7 = var1;
         var1 = var2;
         var2 = var7;
      }

      int var8 = (var1.e - var0.e) * var3[var2.e - var0.e];
      int var5;
      if ((var5 = var0.d + ((var2.d - var0.d) * var8 >> 16) - var1.d) < 0) {
         b(
            var0,
            var1,
            var2,
            -(var0.f + ((var2.f - var0.f) * var8 >> 16) - var1.f) * var3[-var5],
            -(var0.h + ((var2.h - var0.h) * var8 >> 16) - var1.h) * var3[-var5]
         );
      } else {
         b(
            var0,
            var1,
            var2,
            (var0.f + ((var2.f - var0.f) * var8 >> 16) - var1.f) * var3[var5],
            (var0.h + ((var2.h - var0.h) * var8 >> 16) - var1.h) * var3[var5]
         );
      }
   }

   static final void a(int[] var0, int[][] var1) {
      int var2 = var0[11];
      int var3 = (int)((long)(f.ab[0] - var0[0]) * g.a[f.aa] - (long)(f.ab[1] - var0[1]) * g.d[f.aa] >> 16);
      int var4 = (int)((long)(f.ab[0] - var0[0]) * g.d[f.aa] + (long)(f.ab[1] - var0[1]) * g.a[f.aa] >> 16);
      int var5;
      if ((var5 = (int)((long)(f.ab[2] - var0[2]) * g.a[f.Z] - (long)var4 * g.d[f.Z] >> 16)) > 0) {
         var4 = (int)((long)(f.ab[2] - var0[2]) * g.d[f.Z] + (long)var4 * g.a[f.Z] >> 16);
         int[] var6 = f.s;
         int var7 = (short)(120L + var3 * 240L / var5);
         int var16 = (short)(126L - var4 * 240L / var5);
         var3 = var0[10] & 0xFF;
         int var8 = var0[10] & 0xFF;
         var5 = var7 - (var8 >> 1);
         var16 -= var3 >> 1;
         int var9 = var5 + var8;
         var3 = var16 + var3;
         if (var5 <= var1[4][2] + 120 && var16 <= var1[2][2] + 126 && var9 >= 120 - var1[3][2] && var3 >= 126 - var1[1][2]) {
            if (var5 <= 120 - var1[3][2]) {
               var5 = 120 - var1[3][2];
            }

            if (var16 <= 126 - var1[1][2]) {
               var16 = 126 - var1[1][2];
            }

            if (var9 >= var1[4][2] + 120) {
               var9 = var1[4][2] + 120 - 2;
            }

            if (var3 >= var1[2][2] + 126) {
               var3 = var1[2][2] + 126 - 3;
            }

            var7 = var3 - var16;
            var3 = var9 - var5;
            int var11 = var16 * 240 + var5;

            while (var7-- > 0) {
               var11 += 240;
               var16 = var3;
               int var10 = var11;

               while (var16-- > 0) {
                  var6[var10++] = var2;
               }
            }
         }
      }
   }

   static final void a(int var0, int var1, int var2, int var3, int[][] var4) {
      int[] var5 = f.s;
      byte[] var6 = f.ag[var0];
      int[] var7 = f.S;
      int[] var8 = f.t;
      e var9 = new e();
      e var10 = new e();
      var9.j = var1;
      var9.k = var2;
      var9.l = var3;
      g.b(var9);
      if (var9.c > 0) {
         short var18 = f.q[var0][2];
         int var19 = f.q[var0][3];
         var10.a = var9.a + (f.q[var0][4] << 16);
         var10.b = var9.b + (f.q[var0][5] << 16);
         var10.c = var9.c;
         var9.d = (short)(120L + var9.a * 240L / var9.c);
         var9.e = (short)(126L - var9.b * 240L / var9.c);
         var10.d = (short)(120L + var10.a * 240L / var9.c);
         var10.e = (short)(126L - var10.b * 240L / var9.c);
         var3 = 0;
         var0 = 0;
         int var11 = Math.abs(var9.e - var10.e << 1);
         int var12 = Math.abs(var9.d - var10.d << 1);
         if (33600 > var12 && 33600 > var11) {
            int var13 = var18 * var8[var12];
            var19 *= var8[var11];
            int var23 = var10.d - var12;
            int var25 = var9.e - (var11 >> 1);
            int var27 = var23 + var12;
            var11 = var25 + var11;
            if (var23 <= var4[4][2] + 120 && var25 <= var4[2][2] + 126 && var27 >= 120 - var4[3][2] && var11 >= 126 - var4[1][2]) {
               if (var23 <= 120 - var4[3][2]) {
                  var3 = var13 * (120 - var4[3][2] - var23);
                  var23 = 120 - var4[3][2];
               }

               if (var25 <= 126 - var4[1][2]) {
                  var0 = var19 * (126 - var4[1][2] - var25);
                  var25 = 126 - var4[1][2];
               }

               if (var27 >= var4[4][2] + 120) {
                  var27 = var4[4][2] + 120 - 2;
               }

               if (var11 >= var4[2][2] + 126) {
                  var11 = var4[2][2] + 126 - 3;
               }

               var12 = var0;
               int var14 = var25 * 240 + var23;
               int var26 = var11 - var25;
               int var28 = var27 - var23;

               while (var26-- > 0) {
                  var14 += 240;
                  int var24 = var28;
                  var11 = var14;

                  for (int var22 = var3 + ((var12 >> 18) * var18 << 18); var24-- > 0; var22 += var13) {
                     int var15 = var7[var6[var22 >> 18]];
                     var11++;
                     if (var15 != 0) {
                        var0 = var5[var11];
                        var5[var11] = ((var0 & 0xFF0000) + (var15 & 0xFF0000) >> 17 << 16)
                           + ((var0 & 0xFF00) + (var15 & 0xFF00) >> 9 << 8)
                           + ((var0 & 0xFF) + (var15 & 0xFF) >> 1);
                     }
                  }

                  var12 += var19;
               }
            }
         }
      }
   }
}
