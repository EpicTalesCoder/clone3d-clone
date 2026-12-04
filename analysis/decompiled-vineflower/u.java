public final class u {
   private static boolean b = false;
   static boolean a = false;
   private static short c;
   private static short d = 0;
   private static short e;
   private static byte f = -1;
   private static short[][] g;
   private static short h = 0;

   private static final void a(boolean var0, boolean var1) {
      p[] var3 = f.i;

      for (int var2 = 1; var2 < f.i.length; var2++) {
         if (!var3[var2].k) {
            var3[var2].N = var1;
         }
      }
   }

   private static final void a(int var0, boolean var1, boolean var2) {
      f.i[var0].N = var2;
   }

   private static boolean a(byte var0, short[] var1) {
      c var15;
      switch (var0) {
         case 97:
            f.ab[0] = var1[1] << 16;
            f.ab[1] = var1[2] << 16;
            f.ab[2] = var1[3] << 16;
            f.Z = var1[4];
            f.aa = var1[5];
            g.a();
            break;
         case 98:
            p var18;
            (var18 = f.i[var1[1]]).w = var1[2] << 16;
            var18.x = var1[3] << 16;
            var18.y = var1[4] << 16;
            f.ai[0] = 0;
            f.ai[1] = 0;
            f.ai[2] = 0;
            var18.g[0] = 0;
            var18.g[1] = 0;
            var18.g[2] = 0;
            g.a(var18);
            break;
         case 99:
            var0 = f.e.length;

            for (int var26 = 0; var26 < var0; var26++) {
               if (f.e[var26].s == var1[1]) {
                  if (var1[2] == 0) {
                     f.e[var26].l = f.e[var26].l + (var1[3] << 16);
                  }

                  if (var1[2] == 1) {
                     f.e[var26].m = f.e[var26].m + (var1[3] << 16);
                  }

                  if (var1[2] == 2) {
                     f.e[var26].n = f.e[var26].n + (var1[3] << 16);
                  }
               }
            }
            break;
         case 100:
            if (r.y != 16) {
               f.u();
               return false;
            }

            f.i();
            break;
         case 101:
            p var16;
            (var16 = f.i[var1[1]]).k = false;
            var16.N = true;
            var16.s = f.H[var16.M];
            var16.L = 0;
            var16.i = true;
            break;
         case 102:
            if (r.y == 16) {
               if ((f.aa = f.aa + var1[1]) < 0) {
                  f.aa += 360;
               }

               if (f.aa > 359) {
                  f.aa -= 360;
               }

               f.ab[0] = f.e[var1[3]].l;
               f.ab[1] = f.e[var1[3]].m;
               f.ab[2] = f.e[var1[3]].n;
               f.ab[0] = f.ab[0] + g.d[f.aa] * var1[2];
               f.ab[1] = f.ab[1] + g.a[f.aa] * var1[2];
            } else {
               f.a(f.T, f.X);
               f.a(f.u);
            }
            break;
         case 103:
            f.a(var1[1] << 16, var1[2] << 16, var1[3] << 16, (byte)var1[4], (byte)var1[5]);
            break;
         case 104:
            for (int var25 = (var15 = f.g[var1[1]]).o; var25 < var15.c; var25++) {
               if (f.e[var25].s == var1[2]) {
                  f.e[var25].t = false;
               }
            }
            break;
         case 105:
            var0 = f.e.length;

            for (int var24 = 0; var24 < var0; var24++) {
               if (f.e[var24].s == var1[1]) {
                  f.e[var24].t = false;
               }
            }
            break;
         case 106:
            b = true;
            d = var1[1];
            c = (short)(var1[2] + h);
            break;
         case 107:
            p var13 = f.i[0];
            if (var1[1] == 0) {
               if ((f.Z = f.Z + var1[2]) >= 360) {
                  f.Z -= 360;
               }

               if (f.Z < 0) {
                  f.Z += 360;
               }
            } else {
               if ((f.aa = f.aa + var1[2]) >= 360) {
                  f.aa -= 360;
               }

               if (f.aa < 0) {
                  f.aa += 360;
               }

               var13.E[0] = -g.d[f.aa];
               var13.E[1] = -g.a[f.aa];
            }
            break;
         case 108:
            switch (var1[1]) {
               case 0:
                  f.ab[0] = f.ab[0] + (int)((long)(-g.d[f.aa]) * -g.d[f.Z] >> 16) * var1[2];
                  f.ab[1] = f.ab[1] + (int)((long)(-g.a[f.aa]) * -g.d[f.Z] >> 16) * var1[2];
                  f.ab[2] = f.ab[2] + -g.a[f.Z] * var1[2];
                  return true;
               case 1:
                  f.ab[0] = f.ab[0] - g.a[f.aa] * var1[2];
                  f.ab[1] = f.ab[1] - g.d[f.aa] * var1[2];
                  return true;
               case 2:
                  f.ab[2] = f.ab[2] + (var1[2] << 16);
                  return true;
               case 3:
                  f.ab[0] = f.ab[0] + (var1[2] << 16);
                  return true;
               case 4:
                  f.ab[1] = f.ab[1] + (var1[2] << 16);
                  return true;
               case 5:
                  f.ab[2] = f.ab[2] + (var1[2] << 16);
                  return true;
               default:
                  return true;
            }
         case 109:
            for (int var12 = 0; var12 < f.ah; var12++) {
               if (f.i[var12].B == var1[1] && f.i[var12].M == var1[2]) {
                  f.i[var12].w = f.i[var12].w + (var1[3] << 16);
               }
            }
            break;
         case 110:
            if ((l.b = (short)(l.b + var1[1])) > 256) {
               l.b = 256;
            }

            if (l.b < 0) {
               l.b = 0;
            }
            break;
         case 111:
            q.a(f.i[var1[1]], var1[2] << 16, var1[3] << 16, 45, 0);
            if (f.i[var1[1]].M == 4) {
               f.i[var1[1]].c = false;
            }
            break;
         case 112:
            v.p = true;
            break;
         case 113:
            if (var1[1] == 0) {
               f.ak = var1[2];
            } else {
               f.ak = (short)(f.ak + var1[2]);
            }

            if (f.ak < 0) {
               f.ak = 0;
            }

            if (f.ak > 255) {
               f.ak = 255;
            }
            break;
         case 114:
            f = (byte)var1[1];
            e = var1[2];
            a = false;
            break;
         case 115:
            f.e();
            break;
         case 116:
            if (var1[1] > 0) {
               a(false, true);
            } else {
               a(true, false);
            }
            break;
         case 117:
            if (var1[2] > 0) {
               a(var1[1], false, true);
            } else {
               a(var1[1], true, false);
            }
            break;
         case 118:
            for (int var11 = f.g[var1[1]].o; var11 < f.g[var1[1]].c; var11++) {
               f.e[var11].t = !f.e[var11].t;
            }
            break;
         case 119:
            f.Q[var1[1]] = (byte)var1[3];

            for (int var10 = f.g[var1[1]].o; var10 < f.g[var1[1]].c; var10++) {
               if (f.e[var10].s == 3) {
                  f.e[var10].n = f.e[var10].n + (var1[2] << 16);
               } else {
                  f.e[var10].n = f.e[var10].n - (var1[2] << 16);
               }
            }
            break;
         case 120:
            if (var1[1] == -40) {
               int var2 = Math.abs(var1[2]);
               byte var3 = 1;

               for (int var5 = 1; var5 < f.ah; var5++) {
                  p var6;
                  if (!(var6 = f.i[var5]).k && var6.K == var2) {
                     boolean var4 = false;
                     if (var1[3] == 0 && var6.w > var1[4] << 16) {
                        var4 = true;
                     }

                     if (var1[3] == 1 && var6.x > var1[4] << 16) {
                        var4 = true;
                     }

                     if (var1[3] == 2 && var6.y > var1[4] << 16) {
                        var4 = true;
                     }

                     if (var4) {
                        var3 = (byte)(-var3);
                        var6.D = (short)(var6.D + var3 * 9);
                        if (var6.D > 359) {
                           var6.D = (short)(var6.D - 360);
                        }

                        if (var6.D < 0) {
                           var6.D = (short)(var6.D + 360);
                        }

                        var6.E[0] = -g.d[var6.D];
                        var6.E[1] = -g.a[var6.D];
                     }
                  }
               }
            } else if (var1[1] == -30) {
               int var19 = Math.abs(var1[2]);

               for (int var32 = 1; var32 < f.ah; var32++) {
                  p var7;
                  if (!(var7 = f.i[var32]).k && var7.K == var19) {
                     boolean var27 = false;
                     if (var1[3] == 0 && var7.w > var1[4] << 16) {
                        var27 = true;
                     }

                     if (var1[3] == 1 && var7.w < var1[4] << 16) {
                        var27 = true;
                     }

                     if (var1[3] == 2 && var7.x > var1[4] << 16) {
                        var27 = true;
                     }

                     if (var1[3] == 3 && var7.x < var1[4] << 16) {
                        var27 = true;
                     }

                     if (var27) {
                        var7.b[0] = -g.d[var7.D];
                        var7.b[1] = -g.a[var7.D];
                     }
                  }
               }
            } else if (var1[1] == -20) {
               if (var1[2] < 0) {
                  int var20 = Math.abs(var1[2]);

                  for (int var28 = 1; var28 < f.ah; var28++) {
                     p var8;
                     if (!(var8 = f.i[var28]).k && var8.K == var20) {
                        if (var1[4] == 0) {
                           var8.b[0] = -g.d[var8.D] * var1[3];
                           var8.b[1] = -g.a[var8.D] * var1[3];
                        } else {
                           var8.b[0] = -g.a[var8.D] * var1[4];
                           var8.b[1] = g.d[var8.D] * var1[4];
                        }
                     }
                  }
               } else {
                  f.d(f.i[var1[2]]);
               }
            } else if (var1[1] == -10) {
               if (var1[2] < 0) {
                  int var21 = Math.abs(var1[2]);

                  for (int var29 = 1; var29 < f.ah; var29++) {
                     p var9;
                     if (!(var9 = f.i[var29]).k && var9.K == var21 && (var1[4] >= 0 || var9.B == Math.abs(var1[4]))) {
                        var9.P = true;
                        if (var9.A == 0) {
                           f.d(var9);
                           var9.A = f.r[var9.O];
                        }
                     }
                  }
               } else {
                  f.d(f.i[var1[2]]);
               }
            } else if (var1[1] < 0) {
               if (var1[2] < 0) {
                  int var22 = Math.abs(var1[2]);

                  for (int var30 = 1; var30 < f.ah; var30++) {
                     if (f.i[var30].K == var22) {
                        f.a(f.i[var30], (byte)var1[3], (byte)var1[4]);
                     }
                  }
               } else {
                  f.a(f.i[var1[2]], (byte)var1[3], (byte)var1[4]);
               }
            } else if (var1[2] < 0) {
               int var23 = Math.abs(var1[2]);

               for (int var31 = 1; var31 < f.ah; var31++) {
                  if (f.i[var31].K == var23 && f.i[var31].B == var1[1]) {
                     f.a(f.i[var31], (byte)var1[3], (byte)var1[4]);
                  }
               }
            } else {
               f.a(f.i[var1[2]], (byte)var1[3], (byte)var1[4]);
            }
            break;
         case 121:
            f.a(f.T, f.X);
            f.a(f.u);
            NET_Lizard.b.repaint();
            NET_Lizard.b.serviceRepaints();
            break;
         case 122:
            if (var1[1] < 0) {
               v.h = true;
               v.n = 17;
               r.d = true;
               v.q = 0;
            }

            h++;
            a = false;
            return false;
      }

      return true;
   }

   static final void a() {
      g = null;
   }

   static final void a(int var0) {
      String var1 = new String();
      var1 = var1 + 's';
      var1 = var1 + var0;
      byte[] var11 = o.d.b(var1, -1);
      short var14 = 0;

      for (int var2 = 0; var2 < var11.length; var2++) {
         if (var11[var2] == 13) {
            var14++;
         }
      }

      g = new short[var14][];
      int var15 = 0;
      byte var7 = 1;

      for (int var9 = 0; var9 < var14; var9++) {
         int var5 = 1;

         for (int var3 = var15; var3 < var11.length && var11[var3] != 13; var3++) {
            if (var11[var3] == 44) {
               var5++;
            }
         }

         g[var9] = new short[var5 + 1];
         g[var9][0] = var11[var15];
         var15 += 2;
         byte var6 = 0;
         int var17 = 0;
         var5 = 1;

         while (true) {
            if (var11[var15] == 44 || var11[var15] == 13) {
               byte var8 = 1;
               int var4 = Math.abs(var6 - var17);
               var17 = 0;

               while (--var4 > 0) {
                  var8 *= 10;
               }

               var4 = var15 - var6;

               for (int var10 = 0; var10 < var6; var10++) {
                  if (var11[var4 + var10] == 45) {
                     var10++;
                     var7 = -1;
                  }

                  if (var11[var4 + var10] >= 48 && var11[var4 + var10] <= 57) {
                     var17 += (var11[var4 + var10] - 48) * var8;
                     var8 /= 10;
                  } else {
                     var4++;
                     var10--;
                  }
               }

               g[var9][var5] = (short)(var17 * var7);
               var7 = 1;
               var5++;
               var6 = -1;
               var17 = -1;
               if (var11[var15] == 13) {
                  var15 += 2;
                  break;
               }
            }

            if (var11[var15] < 48 || var11[var15] > 57) {
               var17++;
            }

            if (var17 == -1) {
               var17 = 0;
            }

            var6++;
            var15++;
         }
      }
   }

   public static final void b() {
      if (f >= 0) {
         h[] var0 = f.e;
         p[] var1 = f.i;
         switch (f) {
            case 0:
               if (f.X == e) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 1:
               if (var1[e].k) {
                  a = true;
                  f = -1;
                  int var2 = 0;

                  while (true) {
                     if (var2 >= var0.length) {
                        return;
                     }

                     if (var0[var2].s >= 120) {
                        var0[var2].l = var1[e].w;
                        var0[var2].m = var1[e].x;
                        var0[var2].n = var1[e].y;
                        var0[var2].q = var1[e].B;
                        break;
                     }

                     var2++;
                  }
               }
               break;
            case 2:
               if (--e <= 0) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 3:
               if (!var0[e].t) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 4:
               if (f.i[0].x < e << 16) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 5:
               if (f.i[0].x > e << 16) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 6:
               if (f.i[0].y > e << 16) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 7:
               if (e == 0) {
                  a = true;
                  f = -1;
                  return;
               }
               break;
            case 8:
               if (f.i[0].w > e << 16) {
                  a = true;
                  f = -1;
               }
         }
      }
   }

   static void c() {
      f = -1;
      a = true;
      h = 0;
      d = 0;
      c = 0;
      b = false;
   }

   public static final void d() {
      if (v.n != 10 && v.n != 17) {
         if (a && g != null) {
            int var0 = g.length;
            if (d < 0) {
               d = 0;
               h = (short)(h + g[h][2] + 1);
               b = false;
            }

            if (!b) {
               while (h < var0) {
                  if (!a((byte)g[h][0], g[h])) {
                     f.i[0].B = f.i[0].B;
                     return;
                  }

                  if (b) {
                     break;
                  }

                  if (f >= 0) {
                     h++;
                     break;
                  }

                  h++;
               }
            } else {
               for (int var1 = h + 1; var1 <= c; var1++) {
                  a((byte)g[var1][0], g[var1]);
               }

               d--;
            }

            if (h >= var0 - 1) {
               a = false;
            }

            g.a();
         }
      }
   }

   public static final void e() {
      while (a) {
         d();

         for (int var0 = 0; var0 < f.ah; var0++) {
            if (f.i[var0].M != 5) {
               g.b(f.i[var0]);
            }
         }

         for (int var1 = 0; var1 < f.ah; var1++) {
            y.a(f.i[var1]);
         }

         g.c();
         f.a();
         f.B();
         f.E();
         f.y();
         f.D();
         f.z();
         f.F();
         f.l();
         f.w();
         f.b();
      }
   }
}
