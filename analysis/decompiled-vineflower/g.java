import java.util.Random;

public final class g {
   static final int[] a = new int[]{
      65536,
      65526,
      65496,
      65446,
      65376,
      65287,
      65177,
      65048,
      64898,
      64729,
      64540,
      64332,
      64104,
      63856,
      63589,
      63303,
      62997,
      62672,
      62328,
      61966,
      61584,
      61183,
      60764,
      60326,
      59870,
      59396,
      58903,
      58393,
      57865,
      57319,
      56756,
      56175,
      55578,
      54963,
      54332,
      53684,
      53020,
      52339,
      51643,
      50931,
      50203,
      49461,
      48703,
      47930,
      47143,
      46341,
      45525,
      44695,
      43852,
      42995,
      42126,
      41243,
      40348,
      39441,
      38521,
      37590,
      36647,
      35693,
      34729,
      33754,
      32768,
      31772,
      30767,
      29753,
      28729,
      27697,
      26656,
      25607,
      24550,
      23486,
      22415,
      21336,
      20252,
      19161,
      18064,
      16962,
      15855,
      14742,
      13626,
      12505,
      11380,
      10252,
      9121,
      7987,
      6850,
      5712,
      4572,
      3430,
      2287,
      1144,
      0,
      -1144,
      -2287,
      -3430,
      -4572,
      -5712,
      -6850,
      -7987,
      -9121,
      -10252,
      -11380,
      -12505,
      -13626,
      -14742,
      -15855,
      -16962,
      -18064,
      -19161,
      -20252,
      -21336,
      -22415,
      -23486,
      -24550,
      -25607,
      -26656,
      -27697,
      -28729,
      -29753,
      -30767,
      -31772,
      -32768,
      -33754,
      -34729,
      -35693,
      -36647,
      -37590,
      -38521,
      -39441,
      -40348,
      -41243,
      -42126,
      -42995,
      -43852,
      -44695,
      -45525,
      -46341,
      -47143,
      -47930,
      -48703,
      -49461,
      -50203,
      -50931,
      -51643,
      -52339,
      -53020,
      -53684,
      -54332,
      -54963,
      -55578,
      -56175,
      -56756,
      -57319,
      -57865,
      -58393,
      -58903,
      -59396,
      -59870,
      -60326,
      -60764,
      -61183,
      -61584,
      -61966,
      -62328,
      -62672,
      -62997,
      -63303,
      -63589,
      -63856,
      -64104,
      -64332,
      -64540,
      -64729,
      -64898,
      -65048,
      -65177,
      -65287,
      -65376,
      -65446,
      -65496,
      -65526,
      -65536,
      -65526,
      -65496,
      -65446,
      -65376,
      -65287,
      -65177,
      -65048,
      -64898,
      -64729,
      -64540,
      -64332,
      -64104,
      -63856,
      -63589,
      -63303,
      -62997,
      -62672,
      -62328,
      -61966,
      -61584,
      -61183,
      -60764,
      -60326,
      -59870,
      -59396,
      -58903,
      -58393,
      -57865,
      -57319,
      -56756,
      -56175,
      -55578,
      -54963,
      -54332,
      -53684,
      -53020,
      -52339,
      -51643,
      -50931,
      -50203,
      -49461,
      -48703,
      -47930,
      -47143,
      -46341,
      -45525,
      -44695,
      -43852,
      -42995,
      -42126,
      -41243,
      -40348,
      -39441,
      -38521,
      -37590,
      -36647,
      -35693,
      -34729,
      -33754,
      -32768,
      -31772,
      -30767,
      -29753,
      -28729,
      -27697,
      -26656,
      -25607,
      -24550,
      -23486,
      -22415,
      -21336,
      -20252,
      -19161,
      -18064,
      -16962,
      -15855,
      -14742,
      -13626,
      -12505,
      -11380,
      -10252,
      -9121,
      -7987,
      -6850,
      -5712,
      -4572,
      -3430,
      -2287,
      -1144,
      0,
      1144,
      2287,
      3430,
      4572,
      5712,
      6850,
      7987,
      9121,
      10252,
      11380,
      12505,
      13626,
      14742,
      15855,
      16962,
      18064,
      19161,
      20252,
      21336,
      22415,
      23486,
      24550,
      25607,
      26656,
      27697,
      28729,
      29753,
      30767,
      31772,
      32768,
      33754,
      34729,
      35693,
      36647,
      37590,
      38521,
      39441,
      40348,
      41243,
      42126,
      42995,
      43852,
      44695,
      45525,
      46341,
      47143,
      47930,
      48703,
      49461,
      50203,
      50931,
      51643,
      52339,
      53020,
      53684,
      54332,
      54963,
      55578,
      56175,
      56756,
      57319,
      57865,
      58393,
      58903,
      59396,
      59870,
      60326,
      60764,
      61183,
      61584,
      61966,
      62328,
      62672,
      62997,
      63303,
      63589,
      63856,
      64104,
      64332,
      64540,
      64729,
      64898,
      65048,
      65177,
      65287,
      65376,
      65446,
      65496,
      65526
   };
   private static int[][] f = new int[][]{{20, 40, 200, 70}, {20, 40, 200, 70}, {20, 40, 200, 70}, {40, 120, 200, 70}, {20, 60, 200, 70}};
   static final int[] b = new int[]{15625, 16900, 15625, 48400, 40000};
   public static Random c = new Random();
   static final int[] d = new int[]{
      0,
      1144,
      2287,
      3430,
      4572,
      5712,
      6850,
      7987,
      9121,
      10252,
      11380,
      12505,
      13626,
      14742,
      15855,
      16962,
      18064,
      19161,
      20252,
      21336,
      22415,
      23486,
      24550,
      25607,
      26656,
      27697,
      28729,
      29753,
      30767,
      31772,
      32768,
      33754,
      34729,
      35693,
      36647,
      37590,
      38521,
      39441,
      40348,
      41243,
      42126,
      42995,
      43852,
      44695,
      45525,
      46341,
      47143,
      47930,
      48703,
      49461,
      50203,
      50931,
      51643,
      52339,
      53020,
      53684,
      54332,
      54963,
      55578,
      56175,
      56756,
      57319,
      57865,
      58393,
      58903,
      59396,
      59870,
      60326,
      60764,
      61183,
      61584,
      61966,
      62328,
      62672,
      62997,
      63303,
      63589,
      63856,
      64104,
      64332,
      64540,
      64729,
      64898,
      65048,
      65177,
      65287,
      65376,
      65446,
      65496,
      65526,
      65536,
      65526,
      65496,
      65446,
      65376,
      65287,
      65177,
      65048,
      64898,
      64729,
      64540,
      64332,
      64104,
      63856,
      63589,
      63303,
      62997,
      62672,
      62328,
      61966,
      61584,
      61183,
      60764,
      60326,
      59870,
      59396,
      58903,
      58393,
      57865,
      57319,
      56756,
      56175,
      55578,
      54963,
      54332,
      53684,
      53020,
      52339,
      51643,
      50931,
      50203,
      49461,
      48703,
      47930,
      47143,
      46341,
      45525,
      44695,
      43852,
      42995,
      42126,
      41243,
      40348,
      39441,
      38521,
      37590,
      36647,
      35693,
      34729,
      33754,
      32768,
      31772,
      30767,
      29753,
      28729,
      27697,
      26656,
      25607,
      24550,
      23486,
      22415,
      21336,
      20252,
      19161,
      18064,
      16962,
      15855,
      14742,
      13626,
      12505,
      11380,
      10252,
      9121,
      7987,
      6850,
      5712,
      4572,
      3430,
      2287,
      1144,
      0,
      -1144,
      -2287,
      -3430,
      -4572,
      -5712,
      -6850,
      -7987,
      -9121,
      -10252,
      -11380,
      -12505,
      -13626,
      -14742,
      -15855,
      -16962,
      -18064,
      -19161,
      -20252,
      -21336,
      -22415,
      -23486,
      -24550,
      -25607,
      -26656,
      -27697,
      -28729,
      -29753,
      -30767,
      -31772,
      -32768,
      -33754,
      -34729,
      -35693,
      -36647,
      -37590,
      -38521,
      -39441,
      -40348,
      -41243,
      -42126,
      -42995,
      -43852,
      -44695,
      -45525,
      -46341,
      -47143,
      -47930,
      -48703,
      -49461,
      -50203,
      -50931,
      -51643,
      -52339,
      -53020,
      -53684,
      -54332,
      -54963,
      -55578,
      -56175,
      -56756,
      -57319,
      -57865,
      -58393,
      -58903,
      -59396,
      -59870,
      -60326,
      -60764,
      -61183,
      -61584,
      -61966,
      -62328,
      -62672,
      -62997,
      -63303,
      -63589,
      -63856,
      -64104,
      -64332,
      -64540,
      -64729,
      -64898,
      -65048,
      -65177,
      -65287,
      -65376,
      -65446,
      -65496,
      -65526,
      -65536,
      -65526,
      -65496,
      -65446,
      -65376,
      -65287,
      -65177,
      -65048,
      -64898,
      -64729,
      -64540,
      -64332,
      -64104,
      -63856,
      -63589,
      -63303,
      -62997,
      -62672,
      -62328,
      -61966,
      -61584,
      -61183,
      -60764,
      -60326,
      -59870,
      -59396,
      -58903,
      -58393,
      -57865,
      -57319,
      -56756,
      -56175,
      -55578,
      -54963,
      -54332,
      -53684,
      -53020,
      -52339,
      -51643,
      -50931,
      -50203,
      -49461,
      -48703,
      -47930,
      -47143,
      -46341,
      -45525,
      -44695,
      -43852,
      -42995,
      -42126,
      -41243,
      -40348,
      -39441,
      -38521,
      -37590,
      -36647,
      -35693,
      -34729,
      -33754,
      -32768,
      -31772,
      -30767,
      -29753,
      -28729,
      -27697,
      -26656,
      -25607,
      -24550,
      -23486,
      -22415,
      -21336,
      -20252,
      -19161,
      -18064,
      -16962,
      -15855,
      -14742,
      -13626,
      -12505,
      -11380,
      -10252,
      -9121,
      -7987,
      -6850,
      -5712,
      -4572,
      -3430,
      -2287,
      -1144
   };
   private static int[] g = new int[]{125, 125, 125, 200, 200};
   static final int[] e = new int[]{8192000, 8192000, 8192000, 14417920, 13107200};

   public static final void a(p var0, int var1) {
      if (!u.a) {
         p var9 = f.i[var1];
         int var2 = var0.w - var9.w >> 16;
         int var3 = var0.x - var9.x >> 16;
         int var8 = var0.y - var9.y >> 16;
         int var4 = var2 * var2 + var3 * var3 + var8 * var8;
         if (b[var9.M] > var4) {
            int var5 = 1073741824;
            int var6 = 0;

            while (var5 != 0) {
               int var7 = var6 | var5;
               var6 >>= 1;
               if (var4 >= var7) {
                  var4 -= var7;
                  var6 |= var5;
               }

               var5 >>= 2;
            }

            var9.w = var9.w - var2 * f.o[var6] * ((e[var9.M] >> 16) - var6);
            var9.x = var9.x - var3 * f.o[var6] * ((e[var9.M] >> 16) - var6);
            var9.y = var9.y - var8 * f.o[var6] * ((e[var9.M] >> 16) - var6);
         }
      }
   }

   public static final int a(int var0, e var1, e var2) {
      int var5 = -1;
      int[] var6 = f.t;
      int[] var7 = f.g[var0].j;
      short[] var8 = f.g[var0].a;
      int[] var13 = f.c;

      for (int var14 = var7.length - 2; var14 >= 0; var14 -= 2) {
         int var3 = var7[var14];
         int var4 = var7[var14 + 1];
         var0 = (int)(
            (long)((var1.j >> 16) - var8[var4]) * var13[var3]
                  + (long)((var1.k >> 16) - var8[var4 + 1]) * var13[var3 + 1]
                  + (long)((var1.l >> 16) - var8[var4 + 2]) * var13[var3 + 2]
               >> 16
         );
         long var9;
         long var11;
         if ((
               var4 = (
                     var3 = (int)(
                        (long)((var2.j >> 16) - var8[var4]) * var13[var3]
                              + (long)((var2.k >> 16) - var8[var4 + 1]) * var13[var3 + 1]
                              + (long)((var2.l >> 16) - var8[var4 + 2]) * var13[var3 + 2]
                           >> 16
                     )
                  )
                  - var0
            )
            > 0) {
            var9 = var3 * var6[var4];
            var11 = -var0 * var6[var4];
         } else if (-var4 < 33600) {
            var9 = -var3 * var6[-var4];
            var11 = var0 * var6[-var4];
         } else {
            var9 = -var3;
            var11 = var0;
         }

         if (var3 <= 0) {
            var2.j = (int)(var1.j * var9 + var2.j * var11 >> 18);
            var2.k = (int)(var1.k * var9 + var2.k * var11 >> 18);
            var2.l = (int)(var1.l * var9 + var2.l * var11 >> 18);
            var5 = var14;
         }
      }

      return var5;
   }

   public static final boolean a(e var0, int var1, e var2, e var3) {
      if (((var2.j - var0.j) * (var2.j - var0.j) << 3) + ((var2.k - var0.k) * (var2.k - var0.k) << 3) + (var2.l - var0.l) * (var2.l - var0.l) <= var1) {
         var3.j = var2.j;
         var3.k = var2.k;
         var3.l = var2.l;
         return true;
      } else if (((var3.j - var0.j) * (var3.j - var0.j) << 3) + ((var3.k - var0.k) * (var3.k - var0.k) << 3) + (var3.l - var0.l) * (var3.l - var0.l) <= var1) {
         return true;
      } else {
         var3.g = (var0.j * var2.a + var0.k * var2.b + var0.l * var2.c >> 16) - (var2.j * var2.a + var2.k * var2.b + var2.l * var2.c >> 16);
         var3.a = var2.j + (var3.g * var2.a >> 16);
         var3.b = var2.k + (var3.g * var2.b >> 16);
         var3.c = var2.l + (var3.g * var2.c >> 16);
         if (((var3.a - var0.j) * (var3.a - var0.j) << 3) + ((var3.b - var0.k) * (var3.b - var0.k) << 3) + (var3.c - var0.l) * (var3.c - var0.l) <= var1
            && var3.g >= 0
            && var3.g <= var0.m) {
            var3.j = var3.a;
            var3.k = var3.b;
            var3.l = var3.c;
            return true;
         } else {
            return false;
         }
      }
   }

   public static final void a(int[] var0, int var1) {
      int[] var2 = f.c;
      int[] var4 = f.g[var1].j;
      short[] var5 = f.g[var1].a;
      int var6 = e[0];

      for (int var11 = var4.length - 2; var11 >= 0; var11 -= 2) {
         var1 = var4[var11];
         int var3 = var4[var11 + 1];
         long var7;
         if ((
               var7 = (long)var2[var1] * ((var0[0] >> 16) - var5[var3])
                  + (long)var2[var1 + 1] * ((var0[1] >> 16) - var5[var3 + 1])
                  + (long)var2[var1 + 2] * ((var0[2] >> 16) - var5[var3 + 2])
            )
            < var6) {
            long var9 = var6 - var7;
            var0[0] = (int)(var0[0] + (var2[var1] * var9 >> 16));
            var0[1] = (int)(var0[1] + (var2[var1 + 1] * var9 >> 16));
            var0[2] = (int)(var0[2] + (var2[var1 + 2] * var9 >> 16));
         }
      }
   }

   public static final int a(int var0) {
      return Math.abs(c.nextInt() % var0);
   }

   public static final int a(int var0, e var1, e var2, int var3) {
      j[] var4 = f.f;
      byte[] var5 = f.g[var0].m;
      var0 = f.g[var0].n;
      int[] var9 = f.t;
      int var10 = 0;
      int var11 = 0;
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      int var19 = 0;
      int var20 = 0;
      int var21 = 0;

      for (int var22 = var0 - 1; var22 >= 0; var22--) {
         if (var5[var22] != var3) {
            e[] var6;
            j var24;
            e var7 = (var6 = (var24 = var4[var5[var22]]).b)[0];
            e var8 = var6[1];
            e var25 = var6[2];
            switch (var24.a) {
               case 1:
                  var10 = var1.j - var7.j;
                  var11 = var2.j - var7.j;
                  var13 = Math.max(var7.k, Math.max(var8.k, var25.k));
                  var20 = Math.min(var7.k, Math.min(var8.k, var25.k));
                  var14 = Math.max(var7.l, Math.max(var8.l, var25.l));
                  var21 = Math.min(var7.l, Math.min(var8.l, var25.l));
                  break;
               case 2:
                  var10 = var1.k - var7.k;
                  var11 = var2.k - var7.k;
                  var12 = Math.max(var7.j, Math.max(var8.j, var25.j));
                  var19 = Math.min(var7.j, Math.min(var8.j, var25.j));
                  var14 = Math.max(var7.l, Math.max(var8.l, var25.l));
                  var21 = Math.min(var7.l, Math.min(var8.l, var25.l));
                  break;
               case 3:
                  var10 = var1.l - var7.l;
                  var11 = var2.l - var7.l;
                  var12 = Math.max(var7.j, Math.max(var8.j, var25.j));
                  var19 = Math.min(var7.j, Math.min(var8.j, var25.j));
                  var13 = Math.max(var7.k, Math.max(var8.k, var25.k));
                  var20 = Math.min(var7.k, Math.min(var8.k, var25.k));
            }

            if (var11 >= 0 && var10 <= 0 || var10 >= 0 && var11 <= 0) {
               var10 >>= 16;
               long var15;
               long var17;
               if ((var11 >>= 16) - var10 > 0) {
                  var15 = var11 * var9[var11 - var10];
                  var17 = -var10 * var9[var11 - var10];
               } else if (var10 - var11 >= 33600) {
                  var15 = -var11;
                  var17 = var10;
               } else {
                  var15 = -var11 * var9[var10 - var11];
                  var17 = var10 * var9[var10 - var11];
               }

               int var26 = (int)(var1.j * var15 + var2.j * var17 >> 18);
               int var27 = (int)(var1.k * var15 + var2.k * var17 >> 18);
               int var28 = (int)(var1.l * var15 + var2.l * var17 >> 18);
               switch (var24.a) {
                  case 1:
                     if (var21 <= var28 && var20 <= var27 && var14 >= var28 && var13 >= var27) {
                        var1.j = var26;
                        var1.k = var27;
                        var1.l = var28;
                        return var5[var22];
                     }
                     break;
                  case 2:
                     if (var21 <= var28 && var19 <= var26 && var14 >= var28 && var12 >= var26) {
                        var1.j = var26;
                        var1.k = var27;
                        var1.l = var28;
                        return var5[var22];
                     }
                     break;
                  case 3:
                     if (var19 <= var26 && var20 <= var27 && var12 >= var26 && var13 >= var27) {
                        var1.j = var26;
                        var1.k = var27;
                        var1.l = var28;
                        return var5[var22];
                     }
               }
            }
         }
      }

      return -1;
   }

   public static final boolean a(p var0) {
      int[] var1 = f.ai;
      c var2;
      if ((var2 = f.g[var0.B]).d < var0.w || var2.g > var0.w || var2.e < var0.x || var2.h > var0.x || var2.f < var0.y || var2.i > var0.y) {
         for (int var4 = f.Y - 1; var4 >= 0; var4--) {
            c var3;
            if ((var3 = f.g[var4]).d > var0.w && var3.g < var0.w && var3.e > var0.x && var3.h < var0.x && var3.f > var0.y && var3.i < var0.y) {
               var0.B = (short)var4;
               break;
            }
         }
      }

      if (var1[0] == 0 && var1[1] == 0 && var1[2] == 0) {
         return false;
      }

      var1[0] = var0.w + var1[0] * g[var0.M];
      var1[1] = var0.x + var1[1] * g[var0.M];
      var1[2] = var0.y + var1[2] * g[var0.M];
      if (var2.d < var1[0] || var2.g > var1[0] || var2.e < var1[1] || var2.h > var1[1] || var2.f < var1[2] || var2.i > var1[2]) {
         for (int var22 = f.Y - 1; var22 >= 0; var22--) {
            c var20;
            if ((var20 = f.g[var22]).d > var1[0] && var20.g < var1[0] && var20.e > var1[1] && var20.h < var1[1] && var20.f > var1[2] && var20.i < var1[2]) {
               int var17 = var22;
               var0 = var0;
               int[] var19 = f.c;
               int[] var23 = f.g[var17].j;
               short[] var5 = f.g[var17].a;
               int var6 = e[var0.M];

               for (int var7 = var23.length - 2; var7 >= 0; var7 -= 2) {
                  int var18 = var23[var7];
                  int var21 = var23[var7 + 1];
                  long var12;
                  if ((
                        var12 = (long)var19[var18] * ((var0.w >> 16) - var5[var21])
                           + (long)var19[var18 + 1] * ((var0.x >> 16) - var5[var21 + 1])
                           + (long)var19[var18 + 2] * ((var0.y >> 16) - var5[var21 + 2])
                     )
                     < var6) {
                     long var14 = var6 - var12;
                     var0.w = (int)(var0.w + (var19[var18] * var14 >> 16));
                     var0.x = (int)(var0.x + (var19[var18 + 1] * var14 >> 16));
                     var0.y = (int)(var0.y + (var19[var18 + 2] * var14 >> 16));
                  }
               }

               return false;
            }
         }

         if (var1[0] > var2.d) {
            var0.w = var0.w + (var2.d - var1[0]);
         }

         if (var1[0] < var2.g) {
            var0.w = var0.w + (var2.g - var1[0]);
         }

         if (var1[1] > var2.e) {
            var0.x = var0.x + (var2.e - var1[1]);
         }

         if (var1[1] < var2.h) {
            var0.x = var0.x + (var2.h - var1[1]);
         }

         if (var1[2] > var2.f) {
            var0.y = var0.y + (var2.f - var1[2]);
         }

         if (var1[2] < var2.i) {
            var0.y = var0.y + (var2.i - var1[2]);
         }
      }

      return true;
   }

   public static final void a() {
      c var0;
      if ((var0 = f.g[f.X]).d < f.ab[0] || var0.g > f.ab[0] || var0.e < f.ab[1] || var0.h > f.ab[1] || var0.f < f.ab[2] || var0.i > f.ab[2]) {
         for (int var1 = f.Y - 1; var1 >= 0; var1--) {
            if ((var0 = f.g[var1]).d > f.ab[0] && var0.g < f.ab[0] && var0.e > f.ab[1] && var0.h < f.ab[1] && var0.f > f.ab[2] && var0.i < f.ab[2]) {
               f.X = (short)var1;
               return;
            }
         }
      }
   }

   public static final byte a(h var0) {
      c var1;
      if ((var1 = f.g[var0.q]).d >= var0.l && var1.g <= var0.l && var1.e >= var0.m && var1.h <= var0.m && var1.f >= var0.n && var1.i <= var0.n) {
         return 0;
      }

      for (int var2 = f.Y - 1; var2 >= 0; var2--) {
         if ((var1 = f.g[var2]).d > var0.l && var1.g < var0.l && var1.e > var0.m && var1.h < var0.m && var1.f >= var0.n && var1.i <= var0.n) {
            var0.q = (short)var2;
            return 1;
         }
      }

      return 2;
   }

   public static final boolean a(int[] var0) {
      c var1;
      if ((var1 = f.g[var0[7]]).d >= var0[0] && var1.g <= var0[0] && var1.e >= var0[1] && var1.h <= var0[1] && var1.f >= var0[2] && var1.i <= var0[2]) {
         return true;
      }

      for (int var2 = f.Y - 1; var2 >= 0; var2--) {
         if ((var1 = f.g[var2]).d > var0[0] && var1.g < var0[0] && var1.e > var0[1] && var1.h < var0[1] && var1.f >= var0[2] && var1.i <= var0[2]) {
            var0[7] = (short)var2;
            return true;
         }
      }

      return false;
   }

   static final int a(int var0, int var1) {
      if (var1 != 0) {
         var0 += (var1 >> 1) - a(var1);
      }

      if (var0 > 359) {
         var0 -= 360;
      }

      if (var0 < 0) {
         var0 += 360;
      }

      return var0;
   }

   static final void b(p var0) {
      int[] var1 = var0.b;
      int[] var2 = var0.g;
      int[] var3 = f.ai;
      int[] var5 = f.o;
      int[] var6 = f[var0.M];
      int var7 = var0.F;
      if (!var0.c) {
         var2[0] += var1[0] * 40;
         var2[1] += var1[1] * 40;
         var2[2] += var1[2] * 40;
      } else {
         var2[2] -= 1048576;
         var7 = 2;
      }

      int var8 = var2[0] >> 16;
      int var70 = var2[1] >> 16;
      int var4 = var2[2] >> 16;
      var4 = var8 * var8 + var70 * var70 + var4 * var4;
      int var9 = 1073741824;
      int var71 = 0;

      while (var9 != 0) {
         var8 = var71 | var9;
         var71 >>= 1;
         if (var4 >= var8) {
            var4 -= var8;
            var71 |= var9;
         }

         var9 >>= 2;
      }

      var3[0] = (int)((long)var2[0] * var5[var71] >> 16);
      var3[1] = (int)((long)var2[1] * var5[var71] >> 16);
      var3[2] = (int)((long)var2[2] * var5[var71] >> 16);
      if (var6[var7] < var71) {
         var71 = var6[var7];
         var2[0] = var3[0] * var71;
         var2[1] = var3[1] * var71;
         var2[2] = var3[2] * var71;
      } else if (!var0.c && var71 > 0) {
         byte var94 = 16;
         if (var0.M != 0) {
            var94 = 20;
         }

         var2[0] += -var3[0] * var94;
         var2[1] += -var3[1] * var94;
         var2[2] += -var3[2] * var94;
      }

      if (var71 < 15) {
         var2[0] = 0;
         var2[1] = 0;
         var2[2] = 0;
      }

      var0.G = (byte)var71;
      var0.w = var0.w + var2[0];
      var0.x = var0.x + var2[1];
      var0.y = var0.y + var2[2];
      int var74 = var71;
      p var72 = var0;
      var3 = var0.g;
      int[] var82 = f.ai;
      boolean var85 = false;
      var6 = f.g[var72.B].j;
      short[] var89 = f.g[var72.B].a;
      int[] var92 = f.c;
      int var13 = e[var72.M];

      for (int var14 = var6.length - 2; var14 >= 0; var14 -= 2) {
         var9 = var6[var14];
         int var10 = var92[var9];
         int var11 = var92[var9 + 1];
         int var12 = var92[var9 + 2];
         var9 = var6[var14 + 1];
         long var17;
         if ((
               var17 = (long)var10 * ((var72.w >> 16) - var89[var9])
                  + (long)var11 * ((var72.x >> 16) - var89[var9 + 1])
                  + (long)var12 * ((var72.y >> 16) - var89[var9 + 2])
            )
            < var13) {
            if (var12 > 0) {
               var85 = true;
            }

            long var19 = var13 - var17;
            var72.w = (int)(var72.w + (var10 * var19 >> 16));
            var72.x = (int)(var72.x + (var11 * var19 >> 16));
            var72.y = (int)(var72.y + (var12 * var19 >> 16));
            var17 = (long)var10 * var82[0] + (long)var11 * var82[1] + (long)var12 * var82[2] >> 16;
            var82[0] = (int)(var82[0] - (var10 * var17 >> 16));
            var82[1] = (int)(var82[1] - (var11 * var17 >> 16));
            var82[2] = (int)(var82[2] - (var12 * var17 >> 16));
            var3[0] = var82[0] * var74;
            var3[1] = var82[1] * var74;
            var3[2] = var82[2] * var74;
         }
      }

      if (f.I != null) {
         p var75 = var72;

         for (byte var87 = 0; var87 < f.I.length; var87 += 3) {
            h var83;
            long var104;
            if (f.I[var87 + 2] != 0
               && (var83 = f.e[f.I[var87]]).l - var83.e < var75.w
               && var83.l + var83.e > var75.w
               && var83.m - var83.e < var75.x
               && var83.m + var83.e > var75.x
               && Math.abs(var104 = var75.y - var83.n) <= 26214400L
               && var104 < e[var72.M]) {
               var72.y = (int)(var72.y + (e[var72.M] - var104));
               var3[2] = 0;
               var85 = true;
            }
         }
      }

      p var73 = var72;
      h[] var76 = f.e;
      boolean var10000;
      if (var73.g[0] == 0 && var73.g[1] == 0 && var73.g[2] == 0) {
         var10000 = false;
      } else {
         var4 = var73.w - var73.g[0];
         int var88 = var73.x - var73.g[1];
         var7 = var73.y - var73.g[2];
         boolean var93 = false;
         short var97 = f.N;
         int var98 = e[var73.M];

         for (int var99 = 0; var99 < var97; var99++) {
            h var78;
            if ((var78 = var76[var99]).k && var78.t) {
               int var10006 = var78.e + var78.l + var98;
               int var10007 = var78.f + var78.m + var98;
               int var10008 = var78.g + var78.n + var98;
               int var10009 = var78.h + var78.l - var98;
               int var10010 = var78.i + var78.m - var98;
               int var10011 = var78.j + var78.n - var98;
               p var23 = var73;
               int var22 = var10011;
               int var21 = var10010;
               int var20 = var10009;
               int var106 = var10008;
               int var18 = var10007;
               int var105 = var10006;
               int var16 = var73.y;
               int var15 = var73.x;
               int var102 = var73.w;
               var13 = var7;
               int var100 = var88;
               int var79 = var4;
               int[] var65 = f.t;
               byte var69 = 0;
               int var24 = var105 - var79 >> 16;
               int var25;
               if ((var25 = var105 - var102 >> 16) >= 0 && var24 <= 0) {
                  long var61;
                  long var63;
                  if (var25 - var24 > 0) {
                     var61 = var25 * var65[var25 - var24];
                     var63 = -var24 * var65[var25 - var24];
                  } else {
                     var61 = -var25 * var65[var24 - var25];
                     var63 = var24 * var65[var24 - var25];
                  }

                  int var66 = (int)(var79 * var61 + var102 * var63 >> 18);
                  int var67 = (int)(var100 * var61 + var15 * var63 >> 18);
                  int var68 = (int)(var13 * var61 + var16 * var63 >> 18);
                  if (var21 <= var67 && var22 <= var68 && var18 >= var67 && var106 >= var68) {
                     var102 = var66 + 65536;
                     var69 = 1;
                  }
               }

               var24 = var18 - var100 >> 16;
               if ((var25 = var18 - var15 >> 16) >= 0 && var24 <= 0) {
                  long var117;
                  long var122;
                  if (var25 - var24 > 0) {
                     var117 = var25 * var65[var25 - var24];
                     var122 = -var24 * var65[var25 - var24];
                  } else {
                     var117 = -var25 * var65[var24 - var25];
                     var122 = var24 * var65[var24 - var25];
                  }

                  int var127 = (int)(var79 * var117 + var102 * var122 >> 18);
                  int var132 = (int)(var100 * var117 + var15 * var122 >> 18);
                  int var137 = (int)(var13 * var117 + var16 * var122 >> 18);
                  if (var20 <= var127 && var22 <= var137 && var105 >= var127 && var106 >= var137) {
                     var15 = var132 + 65536;
                     var69 = 2;
                  }
               }

               var24 = var79 - var20 >> 16;
               if ((var25 = var102 - var20 >> 16) >= 0 && var24 <= 0) {
                  long var118;
                  long var123;
                  if (var25 - var24 > 0) {
                     var118 = var25 * var65[var25 - var24];
                     var123 = -var24 * var65[var25 - var24];
                  } else {
                     var118 = -var25 * var65[var24 - var25];
                     var123 = var24 * var65[var24 - var25];
                  }

                  int var128 = (int)(var79 * var118 + var102 * var123 >> 18);
                  int var133 = (int)(var100 * var118 + var15 * var123 >> 18);
                  int var138 = (int)(var13 * var118 + var16 * var123 >> 18);
                  if (var21 <= var133 && var22 <= var138 && var18 >= var133 && var106 >= var138) {
                     var102 = var128 - 65536;
                     var69 = -1;
                  }
               }

               var24 = var100 - var21 >> 16;
               if ((var25 = var15 - var21 >> 16) >= 0 && var24 <= 0) {
                  long var119;
                  long var124;
                  if (var25 - var24 > 0) {
                     var119 = var25 * var65[var25 - var24];
                     var124 = -var24 * var65[var25 - var24];
                  } else {
                     var119 = -var25 * var65[var24 - var25];
                     var124 = var24 * var65[var24 - var25];
                  }

                  int var129 = (int)(var79 * var119 + var102 * var124 >> 18);
                  int var134 = (int)(var100 * var119 + var15 * var124 >> 18);
                  int var139 = (int)(var13 * var119 + var16 * var124 >> 18);
                  if (var20 <= var129 && var22 <= var139 && var105 >= var129 && var106 >= var139) {
                     var15 = var134 - 65536;
                     var69 = -2;
                  }
               }

               var24 = var13 - var22 >> 16;
               if ((var25 = var16 - var22 >> 16) >= 0 && var24 <= 0) {
                  long var120;
                  long var125;
                  if (var25 - var24 > 0) {
                     var120 = var25 * var65[var25 - var24];
                     var125 = -var24 * var65[var25 - var24];
                  } else {
                     var120 = -var25 * var65[var24 - var25];
                     var125 = var24 * var65[var24 - var25];
                  }

                  int var130 = (int)(var79 * var120 + var102 * var125 >> 18);
                  int var135 = (int)(var100 * var120 + var15 * var125 >> 18);
                  int var140 = (int)(var13 * var120 + var16 * var125 >> 18);
                  if (var20 <= var130 && var21 <= var135 && var105 >= var130 && var18 >= var135) {
                     var16 = var140 - 65536;
                     var69 = 3;
                  }
               }

               var24 = var106 - var13 >> 16;
               if ((var25 = var106 - var16 >> 16) >= 0 && var24 <= 0) {
                  long var121;
                  long var126;
                  if (var25 - var24 > 0) {
                     var121 = var25 * var65[var25 - var24];
                     var126 = -var24 * var65[var25 - var24];
                  } else {
                     var121 = -var25 * var65[var24 - var25];
                     var126 = var24 * var65[var24 - var25];
                  }

                  int var131 = (int)(var79 * var121 + var102 * var126 >> 18);
                  int var136 = (int)(var100 * var121 + var15 * var126 >> 18);
                  int var141 = (int)(var13 * var121 + var16 * var126 >> 18);
                  if (var20 <= var131 && var21 <= var136 && var105 >= var131 && var18 >= var136) {
                     var16 = var141 + 65536;
                     var69 = -3;
                  }
               }

               var23.w = var102;
               var23.x = var15;
               var23.y = var16;
               byte var80 = var69;
               if (var69 != 0) {
                  var93 = true;
                  if (var80 < 0) {
                     var80 = (byte)Math.abs(var80);
                  }

                  var73.g[var80 - 1] = 0;
               }
            }
         }

         var10000 = var93;
      }

      if (var10000) {
         var85 = true;
      }

      if (var85) {
         var0.c = false;
      } else {
         var0.c = true;
      }

      a(var0);
   }

   static final void b(int var0) {
      p var1 = f.i[var0];
      if (var0 != 0) {
         if (!var1.P || var1.O != 4) {
            return;
         }
      } else if (f.aj != 4) {
         return;
      }

      boolean var2 = true;
      e var3 = f.x[8];
      e var4 = f.x[9];
      var3.j = var1.w;
      var3.k = var1.x;
      var3.l = var1.y + 4587520;
      short var5 = var1.B;
      int var6 = -1;

      while (var2) {
         if (var0 == 0) {
            var4.j = var3.j + ((int)((long)(-d[f.aa]) * -d[f.Z] >> 16) << 9);
            var4.k = var3.k + ((int)((long)(-a[f.aa]) * -d[f.Z] >> 16) << 9);
            var4.l = var3.l + (-a[f.Z] << 9);
         } else {
            var4.j = var3.j + ((int)((long)(-d[var1.D]) * -d[var1.C] >> 16) << 9);
            var4.k = var3.k + ((int)((long)(-a[var1.D]) * -d[var1.C] >> 16) << 9);
            var4.l = var3.l + (-a[var1.C] << 9);
         }

         while (var2) {
            if ((var6 = a(var5, var3, var4, var6)) == -1) {
               if (a(var5, var3, var4) != -1) {
                  f.a(var4.j, var4.k, var4.l, (byte)2, (short)var5);
                  var1.H = var4.j;
                  var1.I = var4.k;
                  var1.J = var4.l;
                  var2 = false;
               }
               break;
            }

            if (f.f[var6].c == var5) {
               var5 = f.f[var6].d;
            } else {
               var5 = f.f[var6].c;
            }
         }

         if (var2) {
            var3.j = var4.j;
            var3.k = var4.k;
            var3.l = var4.l;
            if (var0 == 0) {
               var4.j = var3.j + ((int)((long)(-d[f.aa]) * -d[f.Z] >> 16) << 9);
               var4.k = var3.k + ((int)((long)(-a[f.aa]) * -d[f.Z] >> 16) << 9);
               var4.l = var3.l + (-a[f.Z] << 9);
            } else {
               var4.j = var3.j + ((int)((long)(-d[var1.D]) * -d[var1.C] >> 16) << 9);
               var4.k = var3.k + ((int)((long)(-a[var1.D]) * -d[var1.C] >> 16) << 9);
               var4.l = var3.l + (-a[var1.C] << 9);
            }
         }
      }
   }

   public static final void a(e var0) {
      var0.d = (short)(7864320L + (long)var0.a * f.P / var0.c >> 16);
      var0.e = (short)(8257536L - (long)var0.b * f.P / var0.c >> 16);
   }

   static final void a(int[] var0, int[] var1, int var2, int var3) {
      while (var2 < var3) {
         int var7 = var3;
         int var6 = var2;
         int[] var5 = var1;
         int[] var4 = var0;
         int var8 = var6;

         for (int var11 = var6; var11 <= var7; var11++) {
            if (var4[var11] <= var4[var7]) {
               int var9 = var4[var8];
               var4[var8] = var4[var11];
               var4[var11] = var9;
               var9 = var5[var8];
               var5[var8] = var5[var11];
               var5[var11] = var9;
               var8++;
            }
         }

         int var10 = var8 - 1;
         a(var0, var1, var2, var10 - 1);
         var2 = var10 + 1;
         var1 = var1;
         var0 = var0;
      }
   }

   static final void b() {
      a(f.ai, f.Z, f.aa);
      p var0 = f.i[0];
      e var1 = f.x[8];
      e var2 = f.x[9];
      var1.j = f.ab[0];
      var1.k = f.ab[1];
      var1.l = f.ab[2];
      var2.j = var1.j + f.ai[0] * 7000;
      var2.k = var1.k + f.ai[1] * 7000;
      var2.l = var1.l + f.ai[2] * 7000;
      short var4 = var0.B;
      int var3 = -1;

      while (var4 != 999) {
         if ((var3 = a(var4, var1, var2, var3)) == -1) {
            if (a(var4, var1, var2) != -1) {
               return;
            }
            break;
         }

         if (f.f[var3].c == var4) {
            var4 = f.f[var3].d;
         } else {
            var4 = f.f[var3].c;
         }
      }
   }

   static final void a(h var0, int var1) {
      short[] var2 = var0.a;
      short[] var3 = var0.b;
      int var4 = f.ab[0];
      int var5 = f.ab[1];
      int var6 = f.ab[2];
      int var7 = f.aa;
      int var8 = f.Z;
      int var11 = a[var0.p];
      int var12 = d[var0.p];
      int var13 = a[var0.o];
      int var14 = d[var0.o];
      int var10 = f.d[var0.s].k;
      int var15;
      int var16 = (var15 = (f.d[var0.s].k - 1) * 3) + var1 * 3;
      int[] var17 = f.K;

      while (--var10 >= 0) {
         var17[var16] = (int)((long)var2[var15] * var11 - (long)var2[var15 + 1] * var12);
         int var9 = (int)((long)var2[var15] * var12 + (long)var2[var15 + 1] * var11 >> 16);
         var17[var16 + 2] = (int)((long)var2[var15 + 2] * var13 - (long)var9 * var14);
         var9 = (int)((long)var2[var15 + 2] * var14 + (long)var9 * var13);
         var1 = var5 - (var9 + var0.m) >> 16;
         var9 = var4 - (var17[var16] + var0.l) >> 16;
         var17[var16] = (int)((long)var9 * a[var7] - (long)var1 * d[var7]);
         var9 = (int)((long)var9 * d[var7] + (long)var1 * a[var7] >> 16);
         var1 = var6 - (var17[var16 + 2] + var0.n) >> 16;
         var17[var16 + 2] = (int)((long)var1 * a[var8] - (long)var9 * d[var8]);
         var17[var16 + 1] = (int)((long)var1 * d[var8] + (long)var9 * a[var8]);
         var15 -= 3;
         var16 -= 3;
      }

      var10 = var3.length >> 4;

      while (--var10 >= 0) {
         var15 = var10 << 4;
         short var20 = var3[var15 + 10];
         short var24 = var3[var15 + 11];
         var3[var15 + 13] = (short)((long)var20 * var11 - (long)var24 * var12 >> 16);
         var24 = (short)((long)var20 * var12 + (long)var24 * var11 >> 16);
         var3[var15 + 15] = (short)((long)var3[var15 + 12] * var13 - (long)var24 * var14 >> 16);
         var3[var15 + 14] = (short)((long)var3[var15 + 12] * var14 + (long)var24 * var13 >> 16);
      }
   }

   static void b(h var0) {
      short[] var1 = var0.a;
      short[] var2 = var0.b;
      int var3 = f.ab[0];
      int var4 = f.ab[1];
      int var5 = f.ab[2];
      int var6 = f.aa;
      int var7 = f.Z;
      int var11 = a[var0.p];
      int var12 = d[var0.p];
      int var13 = a[var0.o];
      int var14 = d[var0.o];
      int var10 = f.d[var0.s].k;
      int var15 = (f.d[var0.s].k - 1) * 3;
      int[] var16 = f.K;

      while (--var10 >= 0) {
         var16[var15 + 2] = (int)((long)var1[var15 + 1] * var13 - (long)var1[var15 + 2] * var14);
         int var9 = (int)((long)var1[var15 + 1] * var14 + (long)var1[var15 + 2] * var13 >> 16);
         var16[var15] = (int)((long)var1[var15] * var11 - (long)var9 * var12);
         var9 = (int)((long)var1[var15] * var12 + (long)var9 * var11);
         int var8 = var4 - (var9 + var0.m) >> 16;
         var9 = var3 - (var16[var15] + var0.l) >> 16;
         var16[var15] = (int)((long)var9 * a[var6] - (long)var8 * d[var6]);
         var9 = (int)((long)var9 * d[var6] + (long)var8 * a[var6] >> 16);
         var8 = var5 - (var16[var15 + 2] + var0.n) >> 16;
         var16[var15 + 2] = (int)((long)var8 * a[var7] - (long)var9 * d[var7]);
         var16[var15 + 1] = (int)((long)var8 * d[var7] + (long)var9 * a[var7]);
         var15 -= 3;
      }

      var10 = var2.length >> 4;

      while (--var10 >= 0) {
         var15 = var10 << 4;
         short var18 = var2[var15 + 11];
         short var22 = var2[var15 + 12];
         var2[var15 + 15] = (short)((long)var18 * var13 - (long)var22 * var14 >> 16);
         var22 = (short)((long)var18 * var14 + (long)var22 * var13 >> 16);
         var2[var15 + 13] = (short)((long)var2[var15 + 10] * var11 - (long)var22 * var12 >> 16);
         var2[var15 + 14] = (short)((long)var2[var15 + 10] * var12 + (long)var22 * var11 >> 16);
      }
   }

   static final void c(p var0) {
      short[] var1 = var0.e[var0.h];
      byte[] var2 = var0.v[var0.h];
      short[] var3 = var0.f;
      int var4 = f.ab[0];
      int var5 = f.ab[1];
      int var6 = f.ab[2];
      int var7 = f.aa;
      int var8 = f.Z;
      int var13 = var0.y - e[var0.M];
      int var14 = -var0.E[0];
      int var15 = -var0.E[1];
      int var11;
      if (var0.M != 0) {
         var11 = f.h[var0.M].d;
      } else {
         var11 = f.h[1].d;
      }

      int var16 = (var11 - 1) * 3;
      int[] var17 = f.K;

      while (--var11 >= 0) {
         var17[var16] = (int)((long)var1[var16] * var14 - (long)var1[var16 + 1] * var15);
         int var12 = (int)((long)var1[var16] * var15 + (long)var1[var16 + 1] * var14);
         var17[var16 + 2] = var1[var16 + 2] << 16;
         int var9 = var5 - (var12 + var0.x) >> 16;
         int var10 = var4 - (var17[var16] + var0.w) >> 16;
         var17[var16] = (int)((long)var10 * a[var7] - (long)var9 * d[var7]);
         var12 = (int)((long)var10 * d[var7] + (long)var9 * a[var7] >> 16);
         var9 = var6 - (var17[var16 + 2] + var13) >> 16;
         var17[var16 + 2] = (int)((long)var9 * a[var8] - (long)var12 * d[var8]);
         var17[var16 + 1] = (int)((long)var9 * d[var8] + (long)var12 * a[var8]);
         var16 -= 3;
      }

      if (var0.M != 0) {
         var11 = f.h[var0.M].e;
      } else {
         var11 = f.h[1].e;
      }

      for (int var19 = var11 * 3 - 1; --var11 >= 0; var19 -= 3) {
         var16 = var11 << 4;
         byte var23 = var2[var19 - 2];
         byte var20 = var2[var19 - 1];
         var3[var16 + 13] = (short)((long)var23 * var14 - (long)var20 * var15 >> 16);
         var3[var16 + 14] = (short)((long)var23 * var15 + (long)var20 * var14 >> 16);
         var3[var16 + 15] = var2[var19];
      }
   }

   static final void a(int[] var0, int[] var1, int[] var2) {
      int[][] var3 = f.ac;

      for (int var4 = 49; var4 >= 0; var4--) {
         if (var3[var4][6] == 0) {
            int[] var5 = var3[var4];
            var4 = var2[2] & 0xFF;
            var5[8] = var2[2];
            var5[3] = var1[0] << var4;
            var5[4] = var1[1] << var4;
            var5[5] = var1[2] << var4;
            var5[0] = var0[0];
            var5[1] = var0[1];
            var5[2] = var0[2];
            var5[6] = var2[3];
            var5[7] = var2[1];
            var5[9] = var2[0];
            var5[10] = var2[4];
            var5[11] = var2[5];
            f.ad++;
            return;
         }
      }

      for (int var8 = 49; var8 >= 0; var8--) {
         if (var3[var8][9] <= -2000 && var3[var8][6] != 0) {
            int[] var6 = var3[var8];
            var8 = var2[2] & 0xFF;
            var6[8] = var2[2];
            var6[3] = var1[0] << var8;
            var6[4] = var1[1] << var8;
            var6[5] = var1[2] << var8;
            var6[0] = var0[0];
            var6[1] = var0[1];
            var6[2] = var0[2];
            var6[6] = var2[3];
            var6[7] = var2[1];
            var6[9] = var2[0];
            var6[10] = var2[4];
            var6[11] = var2[5];
            return;
         }
      }
   }

   static final void b(int[] var0, int[] var1, int[] var2) {
      int[][] var3 = f.ac;

      for (int var4 = 49; var4 >= 0; var4--) {
         if (var3[var4][6] == 0) {
            int[] var5;
            (var5 = var3[var4])[3] = var1[0];
            var5[4] = var1[1];
            var5[5] = var1[2];
            var5[8] = var2[2];
            var5[0] = var0[0];
            var5[1] = var0[1];
            var5[2] = var0[2];
            var5[6] = var2[3];
            var5[7] = var2[1];
            var5[9] = var2[0];
            var5[10] = var2[4];
            var5[11] = var2[5];
            var5[12] = var2[6];
            f.ad++;
            return;
         }
      }

      for (int var7 = 0; var7 < 50; var7++) {
         if (var3[var7][9] <= -2000 && var3[var7][6] != 0) {
            int[] var6;
            (var6 = var3[var7])[3] = var1[0];
            var6[4] = var1[1];
            var6[5] = var1[2];
            var6[8] = var2[2];
            var6[0] = var0[0];
            var6[1] = var0[1];
            var6[2] = var0[2];
            var6[6] = var2[3];
            var6[7] = var2[1];
            var6[9] = var2[0];
            var6[10] = var2[4];
            var6[11] = var2[5];
            var6[12] = var2[6];
            return;
         }
      }
   }

   static final void a(short[] var0, int[] var1) {
      int[] var2 = f.B;
      int[] var3 = f.y;
      int var4 = var0.length >> 4;

      for (int var6 = 0; var6 < var4; var2[var6] = var6++) {
         int var5 = var6 << 4;
         var3[var6] = var1[var0[var5] + 5] + var1[var0[var5 + 1] + 5] + var1[var0[var5 + 2] + 5];
      }

      a(var3, var2, 0, var4 - 1);
   }

   static final void a(short[] var0, int[] var1, int var2) {
      int[] var3 = f.B;
      int[] var4 = f.y;

      for (int var6 = 0; var6 < var2; var3[var6] = var6++) {
         int var5 = var6 << 4;
         var4[var6] = var1[var0[var5] + 5] + var1[var0[var5 + 1] + 5] + var1[var0[var5 + 2] + 5];
      }

      a(var4, var3, 0, var2 - 1);
   }

   public static final void c() {
      p[] var0 = f.i;

      for (int var2 = 0; var2 < f.ah; var2++) {
         p var1;
         (var1 = var0[var2]).b[0] = 0;
         var1.b[1] = 0;
         var1.b[2] = 0;
      }
   }

   static final int a(e var0, e var1, e var2, h var3) {
      int[] var5 = f.t;
      byte var10 = -1;
      w var4;
      int var11 = (var4 = f.d[var3.s]).e + var3.l;
      int var12 = var4.f + var3.m;
      int var13 = var4.g + var3.n;
      int var14 = var4.h + var3.l;
      int var15 = var4.i + var3.m;
      int var16 = var4.j + var3.n;
      long var22 = Math.abs(var0.j - var1.j) + Math.abs(var0.k - var1.k) + Math.abs(var0.l - var1.l);
      int var24 = var11 - var1.j >> 16;
      int var36;
      if ((var36 = var11 - var2.j >> 16) >= 0 && var24 <= 0 || var24 >= 0 && var36 <= 0) {
         long var6;
         long var8;
         if (var36 - var24 > 0) {
            var6 = var36 * var5[var36 - var24];
            var8 = -var24 * var5[var36 - var24];
         } else {
            var6 = -var36 * var5[var24 - var36];
            var8 = var24 * var5[var24 - var36];
         }

         int var25 = (int)(var1.j * var6 + var2.j * var8 >> 18);
         int var37 = (int)(var1.k * var6 + var2.k * var8 >> 18);
         int var48 = (int)(var1.l * var6 + var2.l * var8 >> 18);
         if (var15 <= var37 && var16 <= var48 && var12 >= var37 && var13 >= var48) {
            var2.j = var25 + 65536;
            var2.k = var37;
            var2.l = var48;
            var10 = 1;
         }
      }

      int var26 = var12 - var1.k >> 16;
      int var38;
      if ((var38 = var12 - var2.k >> 16) >= 0 && var26 <= 0 || var26 >= 0 && var38 <= 0) {
         long var49;
         long var59;
         if (var38 - var26 > 0) {
            var49 = var38 * var5[var38 - var26];
            var59 = -var26 * var5[var38 - var26];
         } else {
            var49 = -var38 * var5[var26 - var38];
            var59 = var26 * var5[var26 - var38];
         }

         int var27 = (int)(var1.j * var49 + var2.j * var59 >> 18);
         int var39 = (int)(var1.k * var49 + var2.k * var59 >> 18);
         int var50 = (int)(var1.l * var49 + var2.l * var59 >> 18);
         if (var14 <= var27 && var16 <= var50 && var11 >= var27 && var13 >= var50) {
            var2.j = var27;
            var2.k = var39 + 65536;
            var2.l = var50;
            var10 = 2;
         }
      }

      int var28 = var13 - var1.l >> 16;
      int var40;
      if ((var40 = var13 - var2.l >> 16) >= 0 && var28 <= 0 || var28 >= 0 && var40 <= 0) {
         long var51;
         long var60;
         if (var40 - var28 > 0) {
            var51 = var40 * var5[var40 - var28];
            var60 = -var28 * var5[var40 - var28];
         } else {
            var51 = -var40 * var5[var28 - var40];
            var60 = var28 * var5[var28 - var40];
         }

         int var29 = (int)(var1.j * var51 + var2.j * var60 >> 18);
         int var41 = (int)(var1.k * var51 + var2.k * var60 >> 18);
         int var52 = (int)(var1.l * var51 + var2.l * var60 >> 18);
         if (var14 <= var29 && var15 <= var41 && var11 >= var29 && var12 >= var41) {
            var2.j = var29;
            var2.k = var41;
            var2.l = var52 + 65536;
            var10 = 3;
         }
      }

      int var30 = var1.j - var14 >> 16;
      int var42;
      if ((var42 = var2.j - var14 >> 16) >= 0 && var30 <= 0 || var30 >= 0 && var42 <= 0) {
         long var53;
         long var61;
         if (var42 - var30 > 0) {
            var53 = var42 * var5[var42 - var30];
            var61 = -var30 * var5[var42 - var30];
         } else {
            var53 = -var42 * var5[var30 - var42];
            var61 = var30 * var5[var30 - var42];
         }

         int var31 = (int)(var1.j * var53 + var2.j * var61 >> 18);
         int var43 = (int)(var1.k * var53 + var2.k * var61 >> 18);
         int var54 = (int)(var1.l * var53 + var2.l * var61 >> 18);
         if (var15 <= var43 && var16 <= var54 && var12 >= var43 && var13 >= var54) {
            var2.j = var31;
            var2.k = var43;
            var2.l = var54;
            var10 = 1;
         }
      }

      int var32 = var1.k - var15 >> 16;
      int var44;
      if ((var44 = var2.k - var15 >> 16) >= 0 && var32 <= 0 || var32 >= 0 && var44 <= 0) {
         long var55;
         long var62;
         if (var44 - var32 > 0) {
            var55 = var44 * var5[var44 - var32];
            var62 = -var32 * var5[var44 - var32];
         } else {
            var55 = -var44 * var5[var32 - var44];
            var62 = var32 * var5[var32 - var44];
         }

         int var33 = (int)(var1.j * var55 + var2.j * var62 >> 18);
         int var45 = (int)(var1.k * var55 + var2.k * var62 >> 18);
         int var56 = (int)(var1.l * var55 + var2.l * var62 >> 18);
         if (var14 <= var33 && var16 <= var56 && var11 >= var33 && var13 >= var56) {
            var2.j = var33;
            var2.k = var45;
            var2.l = var56;
            var10 = 2;
         }
      }

      int var34 = var1.l - var16 >> 16;
      int var46;
      if ((var46 = var2.l - var16 >> 16) >= 0 && var34 <= 0 || var34 >= 0 && var46 <= 0) {
         long var57;
         long var63;
         if (var46 - var34 > 0) {
            var57 = var46 * var5[var46 - var34];
            var63 = -var34 * var5[var46 - var34];
         } else {
            var57 = -var46 * var5[var34 - var46];
            var63 = var34 * var5[var34 - var46];
         }

         int var35 = (int)(var1.j * var57 + var2.j * var63 >> 18);
         int var47 = (int)(var1.k * var57 + var2.k * var63 >> 18);
         int var58 = (int)(var1.l * var57 + var2.l * var63 >> 18);
         if (var14 <= var35 && var15 <= var47 && var11 >= var35 && var12 >= var47) {
            var2.j = var35;
            var2.k = var47;
            var2.l = var58;
            var10 = 3;
         }
      }

      if (Math.abs(var2.j - var1.j) + Math.abs(var2.k - var1.k) + Math.abs(var2.l - var1.l) < var22) {
         var0.j = var2.j;
         var0.k = var2.k;
         var0.l = var2.l;
         Math.abs(var0.j - var1.j);
         Math.abs(var0.k - var1.k);
         Math.abs(var0.l - var1.l);
      }

      return var10;
   }

   public static final int b(int var0, int var1) {
      if (var0 < 0) {
         var0 += 256;
      }

      if (var1 < 0) {
         var1 += 256;
      }

      return var0 + (var1 << 8);
   }

   public static final void a(int[] var0, int var1, int var2) {
      int[] var3 = d;
      int[] var4 = a;
      var0[0] = (int)((long)(-var3[var2]) * -var3[var1] >> 16);
      var0[1] = (int)((long)(-var4[var2]) * -var3[var1] >> 16);
      var0[2] = -var4[var1];
   }

   public static final void a(short[] var0, int var1) {
      int[] var2 = f.ab;
      int[] var3 = f.K;
      int var4 = var2[0] >> 16;
      int var5 = var2[1] >> 16;
      int var13 = var2[2] >> 16;
      int var6 = a[f.aa];
      int var7 = d[f.aa];
      int var8 = a[f.Z];
      int var9 = d[f.Z];

      while (--var1 >= 0) {
         int var10 = var1 * 3;
         int var11 = var5 - var0[var10 + 1];
         int var12 = var4 - var0[var10];
         var3[var10] = (int)((long)var12 * var6 - (long)var11 * var7);
         var3[var10 + 1] = (int)((long)var12 * var7 + (long)var11 * var6);
         var11 = var13 - var0[var10 + 2];
         var12 = var3[var10 + 1] >> 16;
         var3[var10 + 2] = (int)((long)var11 * var8 - (long)var12 * var9);
         var3[var10 + 1] = (int)((long)var11 * var9 + (long)var12 * var8);
      }
   }

   public static final void b(e var0) {
      int[] var1 = f.ab;
      var0.a = (int)((long)(var1[0] - var0.j) * a[f.aa] - (long)(var1[1] - var0.k) * d[f.aa] >> 16);
      var0.b = (int)((long)(var1[0] - var0.j) * d[f.aa] + (long)(var1[1] - var0.k) * a[f.aa] >> 16);
      var0.c = (int)((long)(var1[2] - var0.l) * a[f.Z] - (long)var0.b * d[f.Z] >> 16);
      var0.b = (int)((long)(var1[2] - var0.l) * d[f.Z] + (long)var0.b * a[f.Z] >> 16);
   }
}
