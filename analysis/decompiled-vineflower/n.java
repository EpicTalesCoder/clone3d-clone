import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class n {
   int a;
   private int d;
   private boolean e;
   private short[][] f;
   private Image g;
   int b;
   int c;
   private byte[] h;
   private int i;
   private String j;
   private String k = "";
   private boolean l;
   private boolean m;

   public n() {
      this.j = "";
      this.i = 127;
      this.h = new byte[]{
         0,
         4,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         8,
         0,
         0,
         0,
         10,
         0,
         0,
         0,
         0,
         0,
         12,
         0,
         0,
         2,
         0,
         0,
         0,
         16,
         0,
         3,
         17,
         0,
         1,
         0,
         -4,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         -8,
         0,
         0,
         0,
         -10,
         0,
         0,
         0,
         0,
         0,
         -12,
         0,
         0,
         -2,
         0,
         0,
         0,
         -16,
         0,
         -3,
         -17,
         -1,
         0,
         0,
         0,
         5,
         -5,
         19,
         -19,
         20,
         -20,
         0,
         0,
         0,
         0,
         6,
         -6,
         7,
         -7,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         21,
         -21,
         9,
         -9,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         22,
         -22,
         23,
         -23,
         0,
         0,
         11,
         -11,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         13,
         -13,
         24,
         -24,
         0,
         0,
         0,
         0,
         14,
         -14,
         0,
         0,
         15,
         -15,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         27,
         -27,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         25,
         -25,
         26,
         -26,
         18,
         -18,
         0,
         0,
         0
      };
      this.l = true;
      this.m = true;
      this.e = true;
      this.b = 1;
      this.c = 1;
   }

   public final int a(char var1) {
      return var1 != 10 && var1 != 13 ? this.b + this.f[this.a((int)var1)][2] : 0;
   }

   private final void c() {
      byte[] var4;
      int var5 = (var4 = o.d.b("cf" + this.j, -1)).length / 6;
      if (this.i < var5) {
         this.i = var5;
      }

      this.f = new short[this.i + 2][6];
      int var3 = 0;

      for (int var2 = 0; var2 < this.i; var2++) {
         for (int var1 = 0; var1 < 6; var1++) {
            this.f[var2][var1] = var4[var3];
            var3++;
         }

         if (this.f[var2][0] < 0) {
            this.f[var2][0] = (short)(this.f[var2][0] + 256);
         }

         if (this.f[var2][1] < 0) {
            this.f[var2][1] = (short)(this.f[var2][1] + 256);
         }

         if (var3 >= var4.length) {
            break;
         }
      }

      if (this.f[0][2] == 0) {
         this.f[0][2] = this.f[16][2];
      }

      if (this.f[0][2] == 0) {
         this.f[0][2] = this.f[33][2];
      }

      this.f[0][3] = 0;
      if (var5 < 146) {
         this.l = false;
         this.m = false;
         this.e = false;
      } else {
         this.l = true;
         this.m = true;
         this.e = true;
      }

      this.d = this.f[this.a(1062)][3];
      int var9 = 0;
      long var7 = 0L;

      for (int var14 = 65; var14 <= 90; var14++) {
         var7 += this.f[this.a(var14)][3];
         if (var9 < this.f[this.a(var14)][3]) {
            var9 = this.f[this.a(var14)][3];
         }
      }

      this.d = (int)(var7 / 26L);
      this.d = var9;
      var9 = 100;
      int var15 = -100;

      for (int var18 = 0; var18 < this.f.length; var18++) {
         int var20 = -this.f[var18][5];
         var5 = -(this.f[var18][3] + this.f[var18][5]);
         if (var15 < var20) {
            var15 = var20;
         }

         if (var9 > var5) {
            var9 = var5;
         }
      }

      int var21 = var15 - var9;
      if (this.d > var21) {
         this.d = var21;
      }

      if ((var9 = (var21 - this.d >> 1) - var15) != 0) {
         for (int var16 = 0; var16 < this.f.length; var16++) {
            this.f[var16][5] = (short)(this.f[var16][5] - var9);
         }
      }

      var9 = 100;
      var15 = -100;

      for (int var19 = 65; var19 <= 90; var19++) {
         int var22 = this.a(var19);
         var5 = -this.f[var22][5];
         int var23 = -(this.f[var22][3] + this.f[var22][5]);
         if (var15 < var5) {
            var15 = var5;
         }

         if (var9 > var23) {
            var9 = var23;
         }
      }

      int var24 = var15 - var9;
      if ((var9 = (this.d - var24 >> 1) - var15) != 0) {
         for (int var25 = 0; var25 < this.f.length; var25++) {
            this.f[var25][5] = (short)(this.f[var25][5] - var9);
         }
      }

      this.a = this.d;
   }

   private final void d() {
      try {
         this.g = o.a("/fnt" + this.k + ".png");
      } catch (Exception var1) {
      }
   }

   public final int a(Graphics var1, char var2, int var3, int var4, int var5) {
      var4 += this.d;
      new StringBuffer().append("").append(var2).toString();
      var5 = var1.getClipX();
      int var6 = var1.getClipY();
      int var7 = var1.getClipWidth();
      int var8 = var1.getClipHeight();
      int var9 = this.a((int)var2);
      int var10 = this.f[var9][3];
      var3 += this.f[var9][4];
      var4 -= this.f[var9][5] + var10;
      var10 = this.f[var9][2];
      int var11 = this.f[var9][3];
      int var12 = var3;
      int var13 = var4;
      if (var3 < var5) {
         var10 -= var5 - var3;
         var12 = var5;
      }

      if (var4 < var6) {
         var11 -= var6 - var4;
         var13 = var6;
      }

      if (var12 + var10 > var5 + var7) {
         var10 = var5 + var7 - var12;
      }

      if (var13 + var11 > var6 + var8) {
         var11 = var6 + var8 - var13;
      }

      if (var10 > 0 && var11 > 0 && var3 >= -var10) {
         var1.setClip(var12, var13, var10, var11);
         var1.drawImage(this.g, var3 - this.f[var9][0], var4 - this.f[var9][1], 20);
      }

      var1.setClip(var5, var6, var7, var8);
      return this.a(var2);
   }

   public final int a(Graphics var1, char var2, int var3, int var4) {
      int var5 = var1.getClipX();
      int var6 = var1.getClipY();
      int var7 = var1.getClipWidth();
      int var8 = var1.getClipHeight();
      int var9 = this.a((int)var2);
      short[] var16;
      int var10 = (var16 = this.f[var9])[3];
      var3 += var16[4];
      var4 -= var16[5] + var10;
      var10 = var16[2];
      int var11 = var16[3];
      int var12 = var3;
      int var13 = var4;
      if (var3 < var5) {
         var10 -= var5 - var3;
         var12 = var5;
      }

      if (var4 < var6) {
         var11 -= var6 - var4;
         var13 = var6;
      }

      if (var12 + var10 > var5 + var7) {
         var10 = var5 + var7 - var12;
      }

      if (var13 + var11 > var6 + var8) {
         var11 = var6 + var8 - var13;
      }

      if (var10 > 0 && var11 > 0) {
         var1.setClip(var12, var13, var10, var11);
         var1.drawImage(this.g, var3 - var16[0], var4 - var16[1], 20);
      }

      var1.setClip(var5, var6, var7, var8);
      return this.a(var2);
   }

   public final void a(Graphics var1, String var2, int var3, int var4, int var5) {
      this.a(var1, var2, 0, var2.length(), var3, var4, var5);
   }

   public final void a(Graphics var1, String var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var5;
      var6 += this.d;
      if (var7 != 0 && var7 != 20) {
         int var11 = var4;
         int var10 = var3;
         int var9 = var7;
         String var27 = var2;
         n var22 = this;
         int[] var12 = new int[2];
         int var13 = var22.d + var22.c;
         var11 = var11;
         var10 = var10;
         String var28 = var27;
         n var23 = var22;
         int var14 = 0;

         for (int var15 = 0; var15 < var11; var15++) {
            var14 += var23.a(var28.charAt(var15 + var10));
         }

         var7 = var14;
         if ((var9 & 32) > 0) {
            var12[1] -= var13;
         }

         if ((var9 & 2) > 0) {
            var12[1] -= var13 >> 1;
         }

         if ((var9 & 8) > 0) {
            var12[0] -= var7;
         }

         if ((var9 & 1) > 0) {
            var12[0] -= var7 >> 1;
         }

         int[] var25 = var12;
         var8 = var5 + var25[0];
         var6 += var25[1];
      }

      var7 = var1.getClipX();
      var5 = var1.getClipY();
      int var29 = var1.getClipWidth();
      int var31 = var1.getClipHeight();

      for (int var33 = var3; var33 < var3 + var4; var33++) {
         char var34 = var2.charAt(var33);
         int var35 = this.a((int)var34);
         short[] var36;
         int var37 = (var36 = this.f[var35])[3];
         int var39 = var8 + var36[4];
         var37 = var6 - (var36[5] + var37);
         int var16 = var36[2];
         int var17 = var36[3];
         int var18 = var39;
         int var19 = var37;
         if (var18 < var7) {
            var16 -= var7 - var18;
            var18 = var7;
         }

         if (var19 < var5) {
            var17 -= var5 - var19;
            var19 = var5;
         }

         if (var18 + var16 > var7 + var29) {
            var16 = var7 + var29 - var18;
         }

         if (var19 + var17 > var5 + var31) {
            var17 = var5 + var31 - var19;
         }

         if (var16 > 0 && var17 > 0) {
            var1.setClip(var18, var19, var16, var17);
            var1.drawImage(this.g, var39 - var36[0], var37 - var36[1], 20);
         }

         if (var34 != '\n' && var34 != '\r') {
            var8 += var16 + this.b;
         }
      }

      var1.setClip(var7, var5, var29, var31);
   }

   public static n a(String var0, String var1) {
      n var2;
      (var2 = new n()).k = var0;
      var2.j = var1;
      var2.f = null;
      var2.c();
      var2.g = null;
      var2.d();
      return var2;
   }

   public static n a() {
      n var0;
      (var0 = new n()).f = null;
      var0.c();
      var0.g = null;
      var0.d();
      return var0;
   }

   public final int b() {
      return this.c + this.d;
   }

   private int a(int var1) {
      int var2 = var1;
      if (var1 == 946) {
         var2 = 223;
      }

      if (var2 >= 192 && var2 - 192 < this.h.length) {
         byte var3;
         if ((var3 = this.h[var2 - 192]) < 0) {
            var3 = -var3;
            short var7 = 100;
            if (this.e) {
               var7 = 201;
            }

            return var7 + var3;
         } else {
            short var6 = 100;
            if (this.e) {
               var6 = 165;
            }

            return var6 + var3;
         }
      } else {
         if (var2 > 848) {
            var2 = var1 - 848;
         }

         if (var2 >= 97 && var2 <= 122) {
            if (this.l) {
               var2 += 35;
            } else {
               var2 -= 32;
            }
         } else if (var2 >= 192 && var2 <= 223) {
            var2 -= 96;
         } else if (var2 >= 224 && var2 <= 255) {
            if (this.m) {
               var2 -= 61;
            } else {
               var2 -= 128;
            }
         } else if (var2 >= 154 && var2 <= 191) {
            var2 -= 26;
         }

         var2 -= 32;
         if (var2 < 0 || var2 >= this.i) {
            var2 = 0;
         }

         return var2;
      }
   }

   public final int a(String var1) {
      int var2 = 0;
      int var3 = var1.length();

      for (int var4 = 0; var4 < var3; var4++) {
         var2 += this.a(var1.charAt(var4));
      }

      return var2;
   }
}
