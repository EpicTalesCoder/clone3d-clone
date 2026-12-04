public final class j {
   byte a;
   e[] b;
   short c;
   short d;
   boolean e = false;

   public j() {
      this.b = new e[4];
      this.e = false;
   }

   public static final int a(e[] var0, e[] var1, int[][] var2) {
      int[] var3 = f.t;
      int var4 = -2097152;
      byte var5 = 3;
      byte var14 = 0;
      int[] var18 = f.U;

      for (int var23 = 0; var23 < 5; var23++) {
         int[] var6;
         int var11 = (var6 = var2[var23])[0];
         int var12 = var6[1];
         int var13 = var6[2];
         var14 = 0;
         int var9 = var5 * 9;

         for (int var25 = 0; var25 < var5; var25++) {
            e var15 = var1[var25];
            e var16 = var1[var18[var9++]];
            e var17 = var0[var14];
            int var7 = (int)((long)var15.a * var11 + (long)var15.b * var12 + (long)(var15.c + var4) * var13 >> 22);
            int var8 = (int)((long)var16.a * var11 + (long)var16.b * var12 + (long)(var16.c + var4) * var13 >> 22);
            if (var7 >= 0) {
               var17.a = var15.a;
               var17.b = var15.b;
               var17.c = var15.c;
               var17.f = var15.f;
               var17.h = var15.h;
               var17 = var0[++var14];
            }

            long var19;
            long var21;
            if (var8 - var7 > 0) {
               int var10 = var3[var8 - var7];
               var19 = var8 * var10;
               var21 = -var7 * var10;
            } else {
               int var26 = var3[var7 - var8];
               var19 = -var8 * var26;
               var21 = var7 * var26;
            }

            if (var7 > 0 && var8 < 0 || var8 > 0 && var7 < 0) {
               var17.a = (int)(var15.a * var19 + var16.a * var21 >> 18);
               var17.b = (int)(var15.b * var19 + var16.b * var21 >> 18);
               var17.c = (int)(var15.c * var19 + var16.c * var21 >> 18);
               var17.f = (short)(var15.f * var19 + var16.f * var21 >> 18);
               var17.h = (short)(var15.h * var19 + var16.h * var21 >> 18);
               var14++;
            }
         }

         if (var14 == 0) {
            return 0;
         }

         if (var23 == 0) {
            var4 = 0;
         }

         e[] var24 = var0;
         var0 = var1;
         var1 = var24;
         var5 = var14;
      }

      return var14;
   }
}
