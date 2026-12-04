import java.util.Random;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class r extends m implements Runnable {
   static k b;
   static byte c = 0;
   private static int N = 160;
   private int O;
   static boolean d = true;
   static boolean e = false;
   static int f = 120;
   private static int[] P = new int[]{1953300480};
   private static int[] Q = new int[]{778922340};
   private static int[] R = new int[]{1644167168};
   private static int[] S = new int[]{1852571648};
   private static int[] T = new int[]{1869742080};
   private static int[] U = new int[]{1869766502};
   private static int[] V = new int[]{1819934720};
   private static int[] W = new int[]{795700480};
   static boolean g = false;
   private static Image[] X;
   static boolean h = true;
   private static byte Y = -1;
   private boolean Z;
   static boolean i = true;
   static byte j = 0;
   static byte k = 0;
   static boolean l = false;
   static boolean m;
   static boolean n;
   static n o;
   static int p = 1;
   static boolean q = true;
   private static Image aa;
   static boolean r = true;
   static boolean s = false;
   private boolean ab;
   private boolean ac;
   int t;
   private boolean ad;
   static boolean u = false;
   private static byte ae = 6;
   static int v = 11;
   private static Image af;
   static int w = 400;
   private static String[] ag = null;
   private static boolean ah = true;
   static byte x = 4;
   private static boolean ai = false;
   private static int aj;
   private static short ak;
   static byte y;
   private static Image al;
   static String z = "clone";
   static int A = 0;
   static boolean B;
   static short C;
   static short[] D;
   static byte E = 0;
   static int F = 0;
   static String[] G;
   static boolean H = true;
   private static boolean am = false;
   static int I = 5;
   static boolean J = false;
   private Thread an;
   static int K;
   static boolean L = true;
   static byte M = 0;

   static {
      int[] var10000 = new int[]{1296647276, 1702112586, 1634872659, 1769628928};
      var10000 = new int[]{1836069120};
      var10000 = new int[]{1836069376};
      var10000 = new int[]{1836069632};
   }

   public r() {
      new Random();
      this.O = 35;
      this.ac = false;
      this.ab = false;
      this.t = 0;
      this.Z = false;
      this.ad = true;
      this.an = new Thread(this);
   }

   private void i() {
      if (!f.u()) {
         u.b();
         if (++f.M >= f.ah) {
            if (f.ah > 1) {
               f.M = 1;
            } else {
               f.M = 0;
            }
         }

         f.s();
         f.n();
         u.d();
         p[] var2 = f.i;

         for (int var3 = 0; var3 < f.ah; var3++) {
            p var1 = var2[var3];
            if (!u.a) {
               q.a(var1);
            } else if (var1.A > 0) {
               var1.A--;
            }

            if (var3 != 0 && !var1.k && var1.N) {
               g.a(var1, 0);
               g.a(var2[var3], f.M);
            }

            g.b(var1);
            if (!var1.k) {
               g.b(var3);
            }

            if (var1.N) {
               f.c(var1);
            }

            f.e(var1);
         }

         if (f.p) {
            boolean var10000;
            label441: {
               aj++;
               if (e) {
                  if (k.c && !k.h) {
                     if (k.a) {
                        byte var10 = b.d[10];
                        p var19 = f.i[f.ah - 1];
                        if (var10 != 0) {
                           if (var10 == -1 || var10 == 1) {
                              var19.b[0] = var19.E[0] * var10;
                              var19.b[1] = var19.E[1] * var10;
                           } else if (var10 == 2) {
                              var19.b[0] = var19.E[1];
                              var19.b[1] = -var19.E[0];
                           } else {
                              var19.b[0] = -var19.E[1];
                              var19.b[1] = var19.E[0];
                           }
                        }
                     } else {
                        byte var18 = 7;

                        for (int var5 = 0; var5 < f.ah; var5++) {
                           p var9 = f.i[var5];
                           byte var4;
                           if ((var4 = b.d[var18 + 10]) != 0) {
                              if (var4 == -1 || var4 == 1) {
                                 var9.b[0] = var9.E[0] * var4;
                                 var9.b[1] = var9.E[1] * var4;
                              } else if (var4 == 2) {
                                 var9.b[0] = var9.E[1];
                                 var9.b[1] = -var9.E[0];
                              } else {
                                 var9.b[0] = -var9.E[1];
                                 var9.b[1] = var9.E[0];
                              }
                           }

                           var18 += 19;
                        }
                     }
                  }

                  if (k.c && k.h) {
                     aj = 0;
                     if (k.a) {
                        p[] var31 = f.i;
                        p var26 = f.i[f.ah - 1];
                        if (I == 0) {
                           var26.w = (b.d[0] << 8 | b.d[1] & 255) << 16;
                           var26.x = (b.d[2] << 8 | b.d[3] & 255) << 16;
                           var26.y = (b.d[4] << 8 | b.d[5] & 255) << 16;
                           if (!var26.k) {
                              var26.D = (short)(b.d[6] << 8 | b.d[7] & 0xFF);
                              var26.E[0] = -g.d[var26.D];
                              var26.E[1] = -g.a[var26.D];
                              var26.B = b.d[8];
                              var26.L = b.d[9];
                           }

                           byte var15;
                           if ((var15 = b.d[10]) != 0) {
                              if (var15 == -1 || var15 == 1) {
                                 var26.b[0] = var26.E[0] * var15;
                                 var26.b[1] = var26.E[1] * var15;
                              } else if (var15 == 2) {
                                 var26.b[0] = var26.E[1];
                                 var26.b[1] = -var26.E[0];
                              } else {
                                 var26.b[0] = -var26.E[1];
                                 var26.b[1] = var26.E[0];
                              }

                              var26.G = b.d[13];
                              var26.g[0] = var26.G * var26.b[0];
                              var26.g[1] = var26.G * var26.b[1];
                           }

                           var26.F = b.d[11];
                           var26.O = b.d[12];
                           if (var26.O != 0) {
                              var26.P = true;
                           } else {
                              var26.P = false;
                           }

                           if (b.d[14] == 1) {
                              f.b(var31[f.ah - 1]);
                           }

                           f.D[0] = b.d[15];
                           f.D[1] = b.d[16];
                           f.D[2] = b.d[17];
                           f.D[3] = b.d[18];
                           f.a(f.D);
                           int var21 = 19;

                           for (int var27 = 0; var27 < f.ah; var27++) {
                              p var33;
                              if (!(var33 = var31[var27]).k && var33.n != f.F) {
                                 if ((var15 = b.d[var21]) <= 0) {
                                    var33.s = 0;
                                    if (var15 == -125) {
                                       var33.s = -31;
                                       f.a(var33, true);
                                    } else {
                                       var33.L = (byte)(-var15);
                                    }
                                 } else if (var15 < var33.s) {
                                    var33.s = (byte)var15;
                                 }

                                 if (var33.s <= 0) {
                                    var33.k = true;
                                    var33.j = 0;
                                    f.a(var33);
                                 }

                                 var21++;
                              } else {
                                 var21++;
                              }
                           }
                        }

                        b.e[0] = 0;
                        b.e[0] = (byte)(b.e[0] | (f.v ? 1 : 0));
                        b.e[1] = f.G;
                        b.e[3] = f.C[0];
                        b.e[4] = f.C[1];
                        b.e[5] = f.C[2];
                        b.e[6] = f.C[3];
                        byte var22 = 7;

                        for (int var28 = 0; var28 < f.ah; var28++) {
                           p var34 = var31[var28];
                           if (var28 == 0) {
                              var34 = var31[f.ah - 1];
                           }

                           if (var28 == f.ah - 1) {
                              var34 = var31[0];
                           }

                           int var17 = var34.w >> 16;
                           int var35 = var34.x >> 16;
                           int var36 = var34.y >> 16;
                           b.e[var22] = (byte)(var17 >> 8 & 0xFF);
                           b.e[var22 + 1] = (byte)var17;
                           b.e[var22 + 2] = (byte)(var35 >> 8 & 0xFF);
                           b.e[var22 + 3] = (byte)var35;
                           b.e[var22 + 4] = (byte)(var36 >> 8 & 0xFF);
                           b.e[var22 + 5] = (byte)var36;
                           if (var28 == f.ah - 1) {
                              b.e[var22 + 6] = (byte)(f.aa >> 8 & 0xFF);
                              b.e[var22 + 7] = (byte)f.aa;
                           } else {
                              b.e[var22 + 6] = (byte)(var34.D >> 8 & 0xFF);
                              b.e[var22 + 7] = (byte)var34.D;
                           }

                           b.e[var22 + 8] = (byte)var34.B;
                           b.e[var22 + 9] = var34.L;
                           if (var34.b[0] == 0 && var34.b[1] == 0 && var34.b[2] == 0) {
                              b.e[var22 + 10] = 0;
                           } else {
                              b.e[var22 + 10] = 1;
                              if (var34.b[0] != var34.E[0]) {
                                 if (var34.b[0] == -var34.E[0]) {
                                    b.e[var22 + 10] = -1;
                                 } else if (var34.b[0] == var34.E[1]) {
                                    b.e[var22 + 10] = 2;
                                 } else {
                                    b.e[var22 + 10] = 3;
                                 }
                              } else {
                                 b.e[var22 + 10] = 1;
                              }

                              b.e[var22 + 17] = var34.G;
                           }

                           b.e[var22 + 11] = var34.F;
                           b.e[var22 + 12] = var34.O;
                           if (var28 == f.ah - 1) {
                              b.e[var22 + 12] = (byte)f.aj;
                              if (f.aj != 0) {
                                 b.e[var22 + 12] = (byte)(b.e[var22 + 12] | 128);
                              }
                           } else if (var34.P) {
                              b.e[var22 + 12] = (byte)(b.e[var22 + 12] | 128);
                           }

                           if (var34.k) {
                              if (b.e[var22 + 13] == 0) {
                                 b.e[var22 + 13] = var34.L;
                                 if (b.e[var22 + 13] == 9) {
                                    b.e[var22 + 13] = 8;
                                 }

                                 if (b.e[var22 + 13] == 10) {
                                    b.e[var22 + 13] = 7;
                                 }

                                 if (!var34.N) {
                                    b.e[var22 + 13] = -1;
                                 }
                              }
                           } else {
                              b.e[var22 + 13] = 0;
                           }

                           if (var34.n != f.F) {
                              b.e[var22 + 14] = var34.s < -101 ? -101 : (byte)var34.s;
                           } else {
                              b.e[var22 + 14] = 101;
                           }

                           b.e[var22 + 15] = var34.a;
                           b.e[var22 + 16] = var34.d;
                           var22 += 19;
                        }
                     } else {
                        p var20;
                        int var11 = (var20 = f.i[0]).w >> 16;
                        int var24 = var20.x >> 16;
                        int var29 = var20.y >> 16;
                        b.e[0] = (byte)(var11 >> 8 & 0xFF);
                        b.e[1] = (byte)var11;
                        b.e[2] = (byte)(var24 >> 8 & 0xFF);
                        b.e[3] = (byte)var24;
                        b.e[4] = (byte)(var29 >> 8 & 0xFF);
                        b.e[5] = (byte)var29;
                        b.e[6] = (byte)(f.aa >> 8 & 0xFF);
                        b.e[7] = (byte)f.aa;
                        b.e[8] = (byte)f.X;
                        b.e[9] = var20.L;
                        if (var20.b[0] == 0 && var20.b[1] == 0 && var20.b[2] == 0) {
                           b.e[10] = 0;
                        } else {
                           b.e[10] = 1;
                           if (var20.b[0] != var20.E[0]) {
                              if (var20.b[0] == -var20.E[0]) {
                                 b.e[10] = -1;
                              } else if (var20.b[0] == var20.E[1]) {
                                 b.e[10] = 2;
                              } else {
                                 b.e[10] = 3;
                              }
                           } else {
                              b.e[10] = 1;
                           }
                        }

                        b.e[11] = var20.F;
                        b.e[12] = (byte)f.aj;
                        b.e[13] = var20.G;
                        p[] var25 = f.i;
                        b.e[14] = 0;
                        b.e[14] = (byte)(b.e[14] | (f.v ? 1 : 0));
                        b.e[15] = f.C[0];
                        b.e[16] = f.C[1];
                        b.e[17] = f.C[2];
                        b.e[18] = f.C[3];
                        int var6 = 19;

                        for (int var7 = 0; var7 < f.ah; var7++) {
                           var20 = var25[var7];
                           if (var7 == 0) {
                              var20 = var25[f.ah - 1];
                           }

                           if (var7 == f.ah - 1) {
                              var20 = var25[0];
                           }

                           var11 = var20.s;
                           if (var20.s < 0) {
                              var11 = -var20.L;
                              if (!var20.N) {
                                 var11 = -125;
                              }
                           }

                           b.e[var6] = (byte)var11;
                           var6++;
                        }

                        if (I == 0) {
                           if (b.d[0] == 1) {
                              f.b(var25[f.ah - 1]);
                           }

                           f.D[0] = b.d[3];
                           f.D[1] = b.d[4];
                           f.D[2] = b.d[5];
                           f.D[3] = b.d[6];
                           f.a(f.D);
                           byte var32 = 7;

                           for (int var30 = 0; var30 < f.ah; var30++) {
                              p var8 = var25[var30];
                              if (b.d[var32 + 14] < var8.s && !var25[var30].k) {
                                 var8.s = b.d[var32 + 14];
                              }

                              if (var30 != 0 && (var30 != f.ah - 1 || !var25[var30].k)) {
                                 if (var8.k && b.d[var32 + 14] == 101) {
                                    f.f(var8);
                                    b.e[var32 + var8.n] = (byte)var8.s;
                                 }

                                 var8.w = (b.d[var32] << 8 | b.d[var32 + 1] & 255) << 16;
                                 var8.x = (b.d[var32 + 2] << 8 | b.d[var32 + 3] & 255) << 16;
                                 var8.y = (b.d[var32 + 4] << 8 | b.d[var32 + 5] & 255) << 16;
                                 var8.D = (short)(b.d[var32 + 6] << 8 | b.d[var32 + 7] & 0xFF);
                                 var8.E[0] = -g.d[var8.D];
                                 var8.E[1] = -g.a[var8.D];
                                 var8.B = b.d[var32 + 8];
                                 if (!var8.k) {
                                    var8.L = b.d[var32 + 9];
                                 }

                                 byte var13;
                                 if ((var13 = b.d[var32 + 10]) == 0) {
                                    var8.b[0] = 0;
                                    var8.b[1] = 0;
                                 } else {
                                    if (var13 == -1 || var13 == 1) {
                                       var8.b[0] = var8.E[0] * var13;
                                       var8.b[1] = var8.E[1] * var13;
                                    } else if (var13 == 2) {
                                       var8.b[0] = var20.E[1];
                                       var8.b[1] = -var20.E[0];
                                    } else {
                                       var8.b[0] = -var20.E[1];
                                       var8.b[1] = var20.E[0];
                                    }

                                    var8.G = b.d[var32 + 17];
                                    var8.g[0] = var8.G * var8.b[0];
                                    var8.g[1] = var8.G * var8.b[1];
                                 }

                                 var8.F = b.d[var32 + 11];
                                 var8.O = (byte)(b.d[var32 + 12] & 127);
                                 if (b.d[var32 + 12] < 0) {
                                    var8.P = true;
                                 } else {
                                    var8.P = false;
                                 }
                              }

                              if (b.d[var32 + 13] != 0 && !var8.k) {
                                 var8.k = true;
                                 var8.L = 7;
                                 if (var8.M == 2) {
                                    var8.L = 6;
                                 }

                                 var8.s = -1;
                                 if (b.d[var32 + 13] >= 0) {
                                    var8.L = b.d[var32 + 13];
                                 } else {
                                    var8.s = -31;
                                    f.a(var8, true);
                                 }

                                 var8.j = 0;
                                 f.a(var8);
                              }

                              var8.a = b.d[var32 + 15];
                              var8.d = b.d[var32 + 16];
                              var32 += 19;
                           }

                           if (b.d[1] != 0 && f.n != b.d[1]) {
                              f.n = b.d[1];
                              f.h();
                              if (f.i[0].B != f.i[f.ah - 1].B) {
                                 c var14 = f.g[f.i[f.ah - 1].B];
                                 f.i[0].w = var14.d + var14.g >> 1;
                                 f.i[0].x = var14.e + var14.h >> 1;
                                 f.i[0].y = var14.f + var14.i >> 1;
                                 f.i[0].B = f.i[f.ah - 1].B;
                              }
                           }
                        }
                     }

                     if (j()) {
                        var10000 = true;
                        break label441;
                     }

                     k.h = false;
                     if (I > 0) {
                        I--;
                     }
                  }
               } else if (k.c && k.h) {
                  b.e[0] = 1;
                  if (b.d[0] == 1) {
                     e = true;
                  }

                  k.h = false;
               }

               var10000 = false;
            }

            if (var10000) {
               return;
            }
         }

         f.m();

         for (int var23 = 0; var23 < f.ah; var23++) {
            y.a(var2[var23]);
         }

         if (!f.p || k.a) {
            f.v();
            if (f.w <= 0) {
               if (f.a < f.m.length && f.k()) {
                  f.w = 100;
               }
            } else {
               f.w--;
            }
         }

         q.a();
         g.c();
         f.a();
         f.B();
         f.E();
         f.y();
         f.D();
         f.z();
         if (f.b != 0) {
            f.F();
         }

         f.l();
         f.x();
         f.w();
         f.b();
      }
   }

   final void a() {
      long var1 = System.currentTimeMillis();
      if (s) {
         b.c();
      } else if (!f.p) {
         if (!d) {
            this.i();
            f.c();
            f.a(f.T, f.X);
            f.a(f.u);
         }
      } else if (k.c) {
         if (J) {
            this.i();
            f.c();
            f.a(f.T, f.X);
            f.a(f.u);
         } else if (b.d[1] == 1) {
            J = true;
         } else {
            k.h = false;
         }
      } else if (J) {
         v.a((byte)-1);
         f.p = false;
      }

      this.repaint();
      this.serviceRepaints();
      long var5 = System.currentTimeMillis() - var1;
      K = (int)(K + var5);
      if (var5 < 77L) {
         K = (int)(K + (77L - var5));

         try {
            Thread.sleep(77L - var5);
            return;
         } catch (Exception var7) {
         }
      }
   }

   static final void b() {
      try {
         i.a(0, 320);
      } catch (Exception var0) {
      }

      i.b(null);
   }

   static final void c() {
      try {
         i.a(0, 320);
      } catch (Exception var0) {
      }

      i.a((Image)null);
   }

   static void a(int var0) {
      if (!f.p) {
         C = (short)(C + (var0 * (q.a + 1) >> 2));
      }

      if (C > 30000) {
         C = 30000;
      }
   }

   static final void a(Graphics var0, boolean var1) {
      var0.setColor(0);
      var0.fillRect(0, 0, 240, 34);
      var0.fillRect(0, 284, 240, 36);
      if (var1 && ++F > 8) {
         F = 8;
      }
   }

   private static void a(Graphics var0) {
      p var1 = f.i[0];
      int var2 = 6 + var1.z;
      int var3;
      if (k != 0) {
         var3 = 16711680;
      } else {
         var3 = 0;
      }

      var0.setColor(var3);
      var0.fillRect(0, 284, 240, 36);
      var0.fillRect(0, 0, 240, 34);
      var0.setColor(65280);
      var0.fillRect(0, 284, 240, 1);
      var0.fillRect(0, 34, 240, 1);
      var0.setColor(16777215);
      var0.fillRect(f - 5 - var2, N - var2, 5, 1);
      var0.fillRect(f - var2, N - 5 - var2, 1, 5);
      var0.fillRect(f + var2, N - var2, 5, 1);
      var0.fillRect(f + var2, N - 5 - var2, 1, 5);
      var0.fillRect(f - 5 - var2, N + var2, 5, 1);
      var0.fillRect(f - var2, N + var2, 1, 5);
      var0.fillRect(f + var2, N + var2, 5, 1);
      var0.fillRect(f + var2, N + var2, 1, 5);
      if (f.z != -1) {
         String var6 = G[57] + " " + f.z;
         o.a(var0, var6, 240 - o.a(var6) >> 1, 34 - o.b() >> 1, 20);
      } else {
         var1 = f.i[var1.m];
         var0.setColor(1024 - var1.s >> 2 << 16 | var1.s - 1 >> 2 << 8);
         var2 = var1.s >> 6;
         if ((var1.s & 1023) != 0) {
            var2++;
         }

         for (int var4 = 0; var4 < var2; var4++) {
            var0.fillRect(f + (var4 << 3), 295, 7, 17);
            var0.fillRect(f - (var4 << 3), 295, 7, 17);
         }

         var2 = 128 * var1.s >> 10;
         var0.setColor(var3);
         var0.fillRect(f + var2, 295, 128 - var2, 17);
         var0.fillRect(f - 128 + 7, 295, 128 - var2, 17);
         if (var1.s < 120) {
            k--;
         }

         if (k < 0) {
            k = 2;
         }
      }
   }

   final void b(int var1) {
      v.t = (byte)var1;
      this.repaint();
      this.serviceRepaints();
   }

   final void d() {
      Display.getDisplay(NET_Lizard.a).setCurrent(this);
      this.an.start();
   }

   public final void hideNotify() {
      super.hideNotify();
      if (!v.h && !d) {
         v.h = true;
         d = true;
      }
   }

   static final String e() {
      return "0";
   }

   static final int c(int var0) {
      return D[var0];
   }

   protected final void keyPressed(int var1) {
      if (!d.a(var1 = var1)) {
         if (!i.a(var1)) {
            this.Z = false;
            if (var1 == -1) {
               var1 = 50;
               this.Z = true;
            }

            if (var1 == -2) {
               var1 = 56;
               this.Z = true;
            }

            if (var1 == -3) {
               var1 = 52;
               this.Z = true;
            }

            if (var1 == -4) {
               var1 = 54;
               this.Z = true;
            }

            if (var1 == -6) {
               this.Z = true;
            }

            if (var1 == -6 || var1 == -5) {
               var1 = 53;
            }

            if (var1 == -7) {
               var1 = this.O;
               this.Z = true;
            }

            if (var1 == 50) {
               ak = (short)(ak | 1);
            }

            if (var1 == 56) {
               ak = (short)(ak | 2);
            }

            if (var1 == 52) {
               ak = (short)(ak | 4);
            }

            if (var1 == 54) {
               ak = (short)(ak | 8);
            }

            if (var1 == 49) {
               ak = (short)(ak | 16);
            }

            if (var1 == 51) {
               ak = (short)(ak | 32);
            }

            if (var1 == 53) {
               ak = (short)(ak | 64);
            }

            if (var1 == 55) {
               ak = (short)(ak | 128);
            }

            if (var1 == 57) {
               ak = (short)(ak | 256);
            }

            if (var1 != 42 && var1 != this.O && var1 != 48) {
               this.ac = true;
               this.ab = false;
            } else {
               this.ab = true;
               this.ac = false;
            }

            this.ad = false;
            this.t = var1;
         }
      }
   }

   protected final void keyReleased(int var1) {
      var1 = var1;
      if (!d.b()) {
         if (this.ad) {
            this.t = 0;
         } else {
            u = true;
         }

         if (!i.a()) {
            switch (var1) {
               case -6:
               case -5:
               case 53:
                  ak = (short)(ak & 447);
                  return;
               case -4:
               case 54:
                  ak = (short)(ak & 503);
                  return;
               case -3:
               case 52:
                  ak = (short)(ak & 507);
                  return;
               case -2:
               case 56:
                  ak = (short)(ak & 509);
                  return;
               case -1:
               case 50:
                  ak = (short)(ak & 510);
                  return;
               case 49:
                  ak = (short)(ak & 495);
                  return;
               case 51:
                  ak = (short)(ak & 479);
                  return;
               case 55:
                  ak = (short)(ak & 338);
                  return;
               case 57:
                  ak = (short)(ak & 0xFF);
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
               case 20:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 26:
               case 27:
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 45:
               case 46:
               case 47:
               case 48:
            }
         }
      }
   }

   static void d(int var0) {
      if (H) {
         var0 = var0;
         if (H && B) {
            try {
               if (x.b == null) {
                  x.a(NET_Lizard.b);
               }

               if (B) {
                  x.a = 0;
               } else {
                  x.a = -1;
               }

               String var1 = o.a(W);
               if (ae < 0) {
                  ae = 0;

                  while (o.d.b(var1 + ae + o.a(Q)) > 0) {
                     ae++;
                  }
               }

               if (ae > 0) {
                  int var2 = (var0 - 1) % 6;
                  if (var0 == 16) {
                     var2 = 5;
                  }

                  while (var2 >= ae) {
                     var2 -= ae;
                  }

                  try {
                     x.b(0);
                  } catch (Exception var3) {
                  }

                  x.a(var1 + var2 + o.a(Q), 0);
               }
            } catch (Exception var4) {
            }

            Y = -1;
         }

         if (B) {
            g(0);
         }
      }
   }

   public static final void f() {
      a(v, true);
   }

   static final String e(int var0) {
      return ag == null ? "" : ag[var0];
   }

   public final void paint(Graphics var1) {
      try {
         if (d.a(var1)) {
            return;
         }

         if (i.a(var1)) {
            return;
         }

         if (Y > 0) {
            if (Y != 1) {
               Graphics var15 = var1;
               String var19 = o.d.d("se");
               String[] var10 = o.d.a(var19, o, 240, true);
               int var21 = o.b();
               int var23 = 320 - var10.length * var21 >> 1;
               var15.setColor(0);
               var15.fillRect(0, 0, 240, 320);

               for (int var24 = 0; var24 < var10.length; var24++) {
                  o.a(var15, var10[var24], 240 - o.a(var10[var24]) >> 1, var23 + var21 * var24, 20);
               }

               return;
            }

            Graphics var14 = var1;
            var1.setColor(0);
            var14.fillRect(0, 0, 240, 320);
            String[] var18 = o.d.a(G[29], o, 240, true);
            int var9 = o.b();
            int var20 = f + (N - var18.length * var9 >> 1);

            for (int var22 = 0; var22 < var18.length; var22++) {
               o.a(var14, var18[var22], 240 - o.a(var18[var22]) >> 1, var20 + var22 * var9, 20);
            }

            o.a(var14, G[13], 240 - o.a(G[13]) >> 1, 320 - o.b() >> 1, 20);
            return;
         }

         if (ah) {
            Graphics var13 = var1;
            if (v.t >= 100) {
               int var17 = 0;
               if (v.t > 105) {
                  var17 = v.t - 105;
               }

               if (al != null) {
                  var13.drawImage(al, 0, 0, 20);
                  if (v.t == 100) {
                     o.a(var13, G[49], 240 - o.a(G[49]) >> 1, 320 - o.b() >> 1, 20);
                  }

                  var13.setClip(0, 0, 240, 320);
                  if (v.t == 100) {
                     v.t = 101;
                  } else if (v.t == 101) {
                     v.t = 100;
                  }

                  if (v.t >= 102) {
                     var13.drawImage(af, 240 - af.getWidth() >> 1, 320 - (af.getHeight() + 5) + var17 * (af.getHeight() - 5) / 20, 20);
                  }

                  if (++F >= 4) {
                     F = 0;
                  }

                  if (X != null) {
                     var13.drawImage(X[F], 240 - X[F].getWidth(), 320 - X[F].getHeight(), 20);
                  }

                  if (v.t < 102) {
                     var13.drawImage(af, 240 - af.getWidth() >> 1, 320 - (af.getHeight() + 5) + var17 * (af.getHeight() - 5) / 20, 20);
                  }
               }

               return;
            }

            if (al != null) {
               var13.setColor(0);
               var13.fillRect(0, 0, 240, 320);
               var13.drawImage(al, 240 - al.getWidth() >> 1, 320 - al.getHeight() >> 1, 20);
               al = null;
               return;
            }

            var13.setColor(48698);
            var13.fillRect(30, 302, 180, 1);
            var13.setColor(65280);
            var13.fillRect(30, 300, 180 * v.t / 100, 5);
            return;
         }

         if (v.h) {
            if (s) {
               b.a(var1);
               return;
            }

            a(var1, false);
            Graphics var12 = var1;
            if (!v.l || v.t == 10) {
               var12.setColor(0);
               var12.fillRect(0, 34, 240, 252);
            }

            v.a(var1);
            return;
         }

         var1.drawRGB(f.s, 0, 240, 0, 34, 240, 250, false);
         if (F != 0) {
            Graphics var2 = var1;
            int var3 = 17 * F >> 3;
            var2.setColor(0);
            var2.fillRect(0, 34, 240, var3);
            var2.fillRect(0, 284 - var3, 240, var3);
         }

         if (u.a) {
            a(var1, true);
            v.c(var1);
         } else {
            if (f.i[0].m == -1 && f.z == -1) {
               Graphics var11 = var1;
               p var16 = f.i[0];
               if (F > 0) {
                  F--;
               }

               var11.setColor(0);
               var11.fillRect(0, 284, 240, 36);
               var11.fillRect(0, 0, 240, 34);
               if (var16.s > 0) {
                  o.a(var11, "" + var16.s, 35, 320 - (34 + o.a >> 1), 20);
               }

               if (f.aj != 0) {
                  String var8 = f.l[f.aj] + "/" + f.k[f.aj];
                  o.a(var11, var8, 240 - o.a(var8) - 2 - 27, 286 + (34 - o.b() >> 1), 20);
               }

               if (f.v) {
                  Graphics var4 = var11;
                  short var5 = f.al;
                  int var6 = f.am + 34;
                  if (f.aj != 0 && f.aj != 6 && v.s != null && v.c != null) {
                     v.a(var4, f.aj, var5, var6);
                  }
               }

               var11.setClip(0, 0, 240, 320);
               var11.setColor(16777215);
               var11.setColor(0);
               var11.fillRect(0, 0, 240, 34);
               v.b(var11, 1, 290, 27, 27);
               v.a(var11, 212, 290, 27, 27);
               if (ai) {
                  v.b(var11);
               }

               if (!f.p || !k.a || J) {
                  if (f.n != 0 && (!f.p || k.a)) {
                     o.a(var11, G[26], 240 - o.a(G[26]) >> 1, 286 - o.a, 20);
                  }

                  if (f.p) {
                     var11.drawImage(aa, 240 - aa.getWidth(), 0, 20);
                  }

                  var11.setColor(16777215);
                  var11.fillRect(f, N + var16.z, 1, 1);
                  var11.fillRect(f, N - var16.z, 1, 1);
                  var11.fillRect(f + var16.z, N, 1, 1);
                  var11.fillRect(f - var16.z, N, 1, 1);
                  return;
               }

               o.a(var11, G[62], 240 - o.a(G[62]) >> 1, 320 - o.a >> 1, 20);
            } else {
               a(var1);
            }

            return;
         }
      } catch (Exception var7) {
      }
   }

   private static boolean j() {
      if (k.a) {
         if (M == 1) {
            b.e[0] = 2;
            M = 0;
         }

         if (M == 2) {
            M = 0;
            b.e[0] = 3;
            k.h = false;

            do {
               try {
                  Thread.sleep(20L);
               } catch (Exception var1) {
               }
            } while (!k.h && !k.c);

            f.t();
            return true;
         }

         if (b.d[14] == 3) {
            f.t();
            return true;
         }

         if (b.d[14] == 2) {
            for (int var0 = 0; var0 < b.e.length; var0++) {
               b.e[var0] = 0;
            }

            for (int var4 = 0; var4 < b.d.length; var4++) {
               b.d[var4] = 0;
            }

            v.l = true;
            v.t = 0;
            v.h = true;
            f.c(y);
            v.l = false;
            d = false;
            return true;
         }
      } else {
         if (b.d[0] == 3) {
            f.t();
            return true;
         }

         if (M == 2) {
            M = 0;
            b.e[14] = 3;
            k.h = false;

            do {
               try {
                  Thread.sleep(20L);
               } catch (Exception var2) {
               }
            } while (!k.h && !k.c);

            f.t();
            return true;
         }

         if (b.d[0] == 2) {
            b.e[14] = 2;
            k.h = false;

            do {
               try {
                  Thread.sleep(20L);
               } catch (Exception var3) {
               }
            } while (!k.h && !k.c);

            v.l = true;
            v.t = 0;
            v.h = true;
            f.c(y);
            v.l = false;
            d = false;
            return true;
         }
      }

      return false;
   }

   public final void run() {
      r var1 = this;

      try {
         Thread.sleep(100L);
      } catch (Exception var18) {
      }

      r var4 = var1;
      String var5 = o.d.d(o.a(P));
      (o = n.a()).b = -1;
      G = o.d.a(var5, o, 0, false);
      v.i = var4;
      v.u = (v.a = o).b();

      try {
         Class.forName("javax.microedition.io.Connector");
         Class.forName("javax.bluetooth.DiscoveryAgent");
         b = new k(385);
      } catch (Throwable var17) {
         b = null;
      }

      var4 = var1;

      try {
         al = o.a(o.a(V));
      } catch (Exception var16) {
         i = false;
      }

      var4.repaint();
      var4.serviceRepaints();
      int var25 = 11;

      while (--var25 > 0) {
         var4.repaint();
         var4.serviceRepaints();
         v.t = (byte)(v.t + 10);

         try {
            Thread.sleep(200L);
         } catch (Exception var15) {
         }
      }

      al = null;

      try {
         Thread.sleep(100L);
      } catch (Exception var14) {
      }

      v.f();
      ag = new String[11];
      D = new short[11];

      for (int var2 = 0; var2 < 10; var2++) {
         ag[var2] = G[var2 + 31];
         D[var2] = (byte)(var2 + 10);
      }

      ag[10] = G[60];
      D[10] = 20;
      f.a(false, true);
      b.b();
      var4 = var1;

      try {
         al = o.a(o.a(T));
      } catch (Exception var13) {
      }

      X = new Image[4];

      try {
         for (int var26 = 0; var26 < 4; var26++) {
            X[var26] = o.a(o.a(U) + var26);
         }
      } catch (Exception var19) {
         X = null;
      }

      try {
         af = o.a(o.a(U));
      } catch (Exception var12) {
         af = null;
      }

      v.t = 125;
      if (al != null) {
         var4.t = 0;

         while (true) {
            var4.repaint();
            var4.serviceRepaints();
            if (var4.t == 53) {
               break;
            }

            try {
               Thread.sleep(200L);
            } catch (Exception var11) {
            }

            if (v.t > 102) {
               v.t--;
            } else if (v.t == 102) {
               v.t = 101;
            }
         }
      }

      af = null;
      X = null;
      al = null;
      aa = o.a(o.a(R));

      try {
         af = o.a(o.a(S));
      } catch (Exception var10) {
         i = false;
      }

      d = true;
      v.h = true;
      ah = false;
      i.a(this, o);
      d.a(this, o);
      l = d.b(l);
      if (d.a()) {
         NET_Lizard.a();
      } else {
         this.t = 0;

         while (i) {
            if (l && d.a((v.n != 2 && v.n != 6 && v.n != 7) & q | v.l)) {
               v.m = -1;
               if (y != 0) {
                  v.a((byte)-1);
               }

               q = true;
            }

            if (d.e()) {
               this.repaint();
               this.serviceRepaints();

               try {
                  Thread.sleep(7L);
               } catch (Exception var9) {
               }
            } else {
               try {
                  Thread.sleep(7L);
               } catch (Exception var8) {
               }

               if (ak != 0 && !ai && !v.h && !u.a && f.i != null && !f.i[0].k) {
                  if ((ak & 1) != 0) {
                     if (f.z == -1) {
                        f.r();
                     } else {
                        f.h(E);
                     }
                  }

                  if ((ak & 2) != 0) {
                     if (f.z == -1) {
                        f.o();
                     } else {
                        f.e(E);
                     }
                  }

                  if ((ak & 4) != 0) {
                     f.f((byte)(E + 2));
                  }

                  if ((ak & 8) != 0) {
                     f.g((byte)(E + 2));
                  }

                  if ((ak & 16) != 0) {
                     if (j == 0) {
                        f.H();
                     } else {
                        f.p();
                     }
                  }

                  if ((ak & 32) != 0) {
                     if (j == 0) {
                        f.G();
                     } else {
                        f.q();
                     }
                  }

                  if ((ak & 64) != 0) {
                     if (f.z == -1) {
                        f.C();
                     } else {
                        f.A();
                     }
                  }

                  if ((ak & 128) != 0) {
                     if (j == 1) {
                        f.H();
                     } else {
                        f.p();
                     }
                  }

                  if ((ak & 256) != 0) {
                     if (j == 1) {
                        f.G();
                     } else {
                        f.q();
                     }
                  }
               }

               if (this.t != 0) {
                  if (this.ab || this.ac) {
                     var1 = this;
                     r var21 = this;
                     this.ad = true;
                     boolean var3 = false;
                     boolean var24 = false;
                     boolean var27 = false;
                     boolean var6 = false;
                     boolean var7 = false;
                     if (v.n == 15) {
                        v.f = false;
                        if (var21.t == 35 && !var21.Z) {
                           v.e = v.e + "#";
                        } else if (!var21.Z) {
                           v.e = v.e + (var21.t - 48);
                           u = true;
                        }

                        if (v.e.length() >= 8) {
                           v.e = "";
                        }
                     }

                     switch (var21.t) {
                        case 49:
                        case 51:
                        case 55:
                        case 57:
                        default:
                           break;
                        case 50:
                           var27 = true;
                           break;
                        case 52:
                           var3 = true;
                           break;
                        case 53:
                           var7 = true;
                           v.f = true;
                           break;
                        case 54:
                           var24 = true;
                           break;
                        case 56:
                           var6 = true;
                     }

                     label395: {
                        if (var21.t == 35) {
                           if (s) {
                              s = false;
                              break label395;
                           }

                           if (v.n != 15) {
                              v.d();
                           } else if (var21.Z) {
                              v.d();
                           }
                        }

                        if (var21.t == 42 && !v.h && f.z == -1) {
                           ai = !ai;
                        }

                        if (var21.t == 48 && !v.h && f.z == -1) {
                           if (f.n != 0) {
                              f.h();
                           } else {
                              if (f.i[0].m == -1) {
                                 f.d(0);
                              } else {
                                 f.a(0);
                              }

                              f.j();
                              f.d();
                           }
                        }

                        if (!v.h) {
                           if (ai) {
                              if (var7) {
                                 ai = false;
                                 f.f();
                              }

                              if (var6 && ++v.o >= 3) {
                                 v.o = 0;
                              }

                              if (var27 && --v.o < 0) {
                                 v.o = 2;
                              }

                              u = true;
                           }
                        } else if (s) {
                           if (var7) {
                              b.a();
                           }

                           if (var3) {
                              b.a(true);
                           }

                           if (var24) {
                              b.a(false);
                           }
                        } else {
                           if (var27) {
                              v.j();
                           }

                           if (var6) {
                              v.g();
                           }

                           if (var3) {
                              v.h();
                              u = true;
                           }

                           if (var24) {
                              v.i();
                              u = true;
                           }

                           if (var7) {
                              v.c();
                              u = true;
                           }
                        }
                     }

                     if (u) {
                        var1.t = 0;
                        u = false;
                     }

                     this.ab = false;
                  }
               } else {
                  c = 0;
                  if (l && d.d()) {
                     continue;
                  }
               }

               v.a();
               this.a();
               f.v = false;
            }
         }

         x.b();
         f.b(false, true);
         NET_Lizard.a();
      }
   }

   public final void showNotify() {
      super.showNotify();

      try {
         this.a();
      } catch (Exception var1) {
      }
   }

   private static void a(int var0, boolean var1) {
      if (y > 0 || var0 >= v) {
         if (var1 || var0 < v) {
            if (H) {
               if (x.b == null) {
                  Y = 1;
                  NET_Lizard.b.repaint();
                  NET_Lizard.b.serviceRepaints();
                  x.a(NET_Lizard.b);

                  try {
                     Thread.sleep(3000L);
                  } catch (Exception var2) {
                  }
               }

               if (B) {
                  x.a = 0;
               } else {
                  x.a = -1;
               }

               if (var1) {
                  var0 = v;
               }

               x.a(var0);
               Y = -1;
            }
         }
      }
   }

   private static void g(int var0) {
      if (!B || var0 == 0 || var0 >= v) {
         a(var0, false);
      }
   }

   public static void g() {
      x.c();
   }

   static final void f(int var0) {
      if (var0 != 0) {
         g(var0);
      }
   }

   static final void h() {
      if (L) {
         try {
            x.d();
            return;
         } catch (Exception var0) {
         }
      }
   }
}
