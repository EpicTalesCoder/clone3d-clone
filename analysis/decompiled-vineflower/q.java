public final class q {
   private static byte b = 0;
   static byte a = 0;
   private static boolean c = true;

   public static final void a(p var0) {
      if (c && !var0.k) {
         switch (var0.M) {
            case 1:
               switch (var0.K) {
                  case 1:
                  case 2:
                  case 3:
                  case 4:
                     if (!f.p) {
                        if ((r.y == 6 || r.y == 7) && var0.m == -1) {
                           p var1 = var0;
                           p[] var2 = f.i;

                           for (int var3 = 1; var3 < f.ah; var3++) {
                              if (var2[var3].M == 3
                                 && var2[var3].m == -1
                                 && Math.abs(var2[var3].w - var1.w >> 16) + Math.abs(var2[var3].x - var1.x >> 16) + Math.abs(var2[var3].y - var1.y >> 16) < 400
                                 )
                               {
                                 var1.m = (byte)var3;
                                 var2[var3].m = var1.n;
                                 var1.N = false;
                                 break;
                              }
                           }
                        }

                        if (var0.m == -1) {
                           c(var0);
                        }

                        return;
                     } else {
                        if (r.I == 0) {
                           c(var0);
                        }

                        return;
                     }
                  default:
                     return;
               }
            case 2:
               c(var0);
               return;
            case 3:
               if (var0.m > 0) {
                  c(var0);
               }
         }
      }
   }

   public static final boolean a(p var0, int var1, int var2, int var3, int var4) {
      var1 = var0.w - var1 >> 16;
      var2 = var0.x - var2 >> 16;
      int var5 = var1 * var1 + var2 * var2;
      int var6 = 1073741824;
      int var7 = 0;

      while (var6 != 0) {
         int var8 = var7 | var6;
         var7 >>= 1;
         if (var5 >= var8) {
            var5 -= var8;
            var7 |= var6;
         }

         var6 >>= 2;
      }

      if (var7 == 0) {
         var7 = 1;
      }

      var1 = (-var1 << 16) / var7;
      var2 = (-var2 << 16) / var7;
      var0.E[0] = var1;
      var0.E[1] = var2;
      if (var7 > var3) {
         var0.b[0] = var1;
         var0.b[1] = var2;
         return true;
      } else if (var7 < var4) {
         var0.b[0] = -var1;
         var0.b[1] = -var2;
         return true;
      } else {
         return false;
      }
   }

   public static final void a() {
      c[] var1 = f.g;
      byte[] var2 = f.V;
      short[] var3 = f.W;
      h var4 = null;
      h var5 = null;
      h[] var8 = f.e;
      int var9 = f.V.length;
      e var14 = f.x[0];
      e var15 = f.x[1];
      p var16 = f.i[0];
      if (f.p && k.a) {
         var16 = f.i[f.ah - 1];
      }

      var14.j = var16.w;
      var14.k = var16.x;
      var14.l = var16.y;

      for (byte var17 = 0; var17 < var9; var17 += 5) {
         if (var2[var17 + 4] != 0) {
            c var0 = var1[var2[var17 + 1]];
            byte var13 = f.f[var0.m[0]].c == var2[var17 + 1] ? (byte)f.f[var0.m[0]].d : (byte)f.f[var0.m[0]].c;
            h var6 = var8[var2[var17]];
            var15.j = var6.l;
            var15.k = var6.m;
            var15.l = var6.n - 6553600;
            int var7 = 0;
            if (!var16.k && a(var15, var14, var13, var16.B)) {
               var7 = 1;
            } else if (f.p) {
               if (k.a) {
                  var16 = f.i[0];
               } else {
                  var16 = f.i[f.ah - 1];
               }

               var14.j = var16.w;
               var14.k = var16.x;
               var14.l = var16.y;
               if (!var16.k && a(var15, var14, var13, var16.B)) {
                  var7 = 1;
               }
            }

            switch (var2[var17 + 3]) {
               case 0:
                  if (var7 || f.z == var2[var17]) {
                     var2[var17 + 3] = 1;
                  }

                  if (var2[var17 + 2] > 0) {
                     var2[var17 + 2]--;
                  }
                  break;
               case 1:
                  if (var2[var17 + 2] < 32) {
                     var2[var17 + 2]++;
                  }

                  if (var2[var17 + 2] == 32) {
                     var2[var17 + 3] = 127;
                  }
                  break;
               default:
                  if (var7) {
                     var2[var17 + 3] = 127;
                     var15.j = var16.w;
                     var15.k = var16.x;
                     var15.l = var16.y;
                     var16.w = var6.l;
                     var16.x = var6.m;
                     var16.y = var6.n - 6553600;
                     var16.D = (short)(359 - var6.p);
                     var16.C = var3[var17 >> 4];
                     int var10 = var16.E[0];
                     var7 = var16.E[1];
                     short var11 = var16.C;
                     short var12 = var16.D;
                     if (a(var16, var15.j, var15.k, 10) && b(var16, var15.j, var15.k, var15.l, 10)) {
                        f.a(var6, var16.C, var16.D, var13);
                        if (b == 0) {
                           f.a(var6.l + -g.d[var16.D] * 155, var6.m + -g.a[var16.D] * 155, var6.n - 1310720, (byte)3, var13);
                        }
                     }

                     var16.E[0] = var10;
                     var16.E[1] = var7;
                     var6.p = 359 - var16.D;
                     var3[var17 >> 4] = var16.C;
                     var16.C = (short)var11;
                     var16.D = (short)var12;
                     var16.w = var15.j;
                     var16.x = var15.k;
                     var16.y = var15.l;
                  }

                  var2[var17 + 3]--;
                  if (var2[var17 + 3] == 1) {
                     var2[var17 + 3] = 0;
                  }
            }

            var7 = var0.e + var0.h >> 1;

            for (int var20 = var0.o; var20 < var0.c; var20++) {
               if (var8[var20].s == 32) {
                  var4 = var8[var20];
               }

               if (var8[var20].s == 33) {
                  var5 = var8[var20];
               }
            }

            if (var2[var17 + 2] < 17) {
               var4.m = var7 + (var2[var17 + 2] * 150 >> 4 << 16);
               var5.m = var7 - (var2[var17 + 2] * 150 >> 4 << 16);
            } else {
               var6.n = var0.i + 2883584 - ((var2[var17 + 2] - 16) * 100 >> 4 << 16);
               if (var6.n < var0.i) {
                  var6.q = var13;
               } else {
                  var6.q = var2[var17 + 1];
               }
            }
         }
      }

      if (++b > 1) {
         b = 0;
      }
   }

   private static int b(p var0) {
      p[] var1 = f.i;
      if (var0.K > 2) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (!var1[var2].k && var1[var2].K < 3 && a(var0, var1[var2])) {
               var0.l = (byte)var2;
               break;
            }
         }
      } else {
         for (int var3 = 1; var3 < var1.length; var3++) {
            if (!var1[var3].k && var1[var3].K > 2 && a(var0, var1[var3])) {
               var0.l = (byte)var3;
               break;
            }
         }
      }

      return 0;
   }

   static final boolean a(p var0, e var1, int var2) {
      if (var0.B == var2) {
         return true;
      }

      int var3 = -1;
      e var4 = f.x[0];
      e var5 = f.x[1];
      var4.j = var0.w;
      var4.k = var0.x;
      var4.l = var0.y;
      var5.j = var1.j;
      var5.k = var1.k;
      var5.l = var1.l;
      short var6 = var0.B;

      while ((var3 = g.a(var6, var4, var5, var3)) != -1) {
         if (f.f[var3].c == var6) {
            var6 = f.f[var3].d;
         } else {
            var6 = f.f[var3].c;
         }

         if (var2 == var6) {
            return true;
         }

         if (f.Q[var6] == 1) {
            return false;
         }
      }

      return false;
   }

   static final boolean a(p var0, p var1) {
      if (var0.B == var1.B) {
         return true;
      }

      int var2 = -1;
      e var3 = f.x[0];
      e var4 = f.x[1];
      var3.j = var0.w;
      var3.k = var0.x;
      var3.l = var0.y;
      if (var1.n == 0) {
         var4.j = f.ab[0];
         var4.k = f.ab[1];
         var4.l = f.ab[2];
      } else {
         var4.j = var1.w;
         var4.k = var1.x;
         var4.l = var1.y;
      }

      short var5 = var0.B;

      while ((var2 = g.a(var5, var3, var4, var2)) != -1) {
         if (f.f[var2].c == var5) {
            var5 = f.f[var2].d;
         } else {
            var5 = f.f[var2].c;
         }

         if (var1.B == var5) {
            return true;
         }

         if (f.Q[var5] == 1) {
            return false;
         }
      }

      return false;
   }

   private static boolean a(e var0, e var1, int var2, int var3) {
      if (var2 == var3) {
         return true;
      }

      int var4 = -1;
      var2 = var2;

      while ((var4 = g.a(var2, var0, var1, var4)) != -1) {
         if (f.f[var4].c == var2) {
            var2 = f.f[var4].d;
         } else {
            var2 = f.f[var4].c;
         }

         if (var3 == var2) {
            return true;
         }

         if (f.Q[var2] == 1) {
            return false;
         }
      }

      return false;
   }

   private static void c(p var0) {
      p var1 = null;
      short var2 = 0;
      if (var0.l < 0) {
         b(var0);
      } else if (f.i[var0.l].k) {
         var0.l = -1;
         b(var0);
      }

      if (var0.l >= 0) {
         var1 = f.i[var0.l];
         var2 = a(var0, var1);
         if (var0.a < 2) {
            var2 &= !b(var0, var1);
         }
      }

      if (var0.a != 0) {
         var0.P = true;
      } else {
         var0.P = false;
      }

      switch (var0.a) {
         case 0:
         case 1:
            if (var2) {
               var0.a = 2;
               var0.d = 35;
            } else {
               if (var0.p == 0 && var0.q == 0) {
                  d(var0);
               }

               if (a(var0, var0.p, var0.q, 320, 200)) {
                  a(var0, var0.p, var0.q, 10);
                  var0.b[0] = var0.E[0];
                  var0.b[1] = var0.E[1];
               }
            }
            break;
         case 2:
            if (var2) {
               var0.p = var1.w;
               var0.q = var1.x;
               var0.r = var1.y;
               if (a(var0, var1.w, var1.x, 10) && b(var0, var1.w, var1.x, var1.y, 10) && var0.A == 0) {
                  f.d(var0);
                  var0.A = f.r[var0.O];
                  var0.u++;
               }
            } else if (var2 && a(var0, var0.p, var0.q, 10) && b(var0, var0.p, var0.q, var0.r, 10) && var0.A == 0) {
               f.d(var0);
               var0.A = f.r[var0.O];
               var0.A = 10;
            }
            break;
         case 3:
            if (!var2) {
               if (a(var0, var0.p, var0.q, 200, 30)) {
                  a(var0, var0.p, var0.q, 10);
                  var0.b[0] = var0.E[0];
                  var0.b[1] = var0.E[1];
               }
            } else if (a(var0, var0.p, var0.q, 200, 30)) {
               if (a(var0, var1.w, var1.x, 10) && b(var0, var1.w, var1.x, var1.y, 10) && var0.A == 0) {
                  f.d(var0);
                  var0.A = f.r[var0.O];
                  var0.u++;
               }

               var0.b[0] = var0.E[0];
               var0.b[1] = var0.E[1];
            }
            break;
         case 4:
            if (var2 && a(var0, var0.p, var0.q, 200, 30)) {
               a(var0, var0.p, var0.q, 10);
               var0.b[0] = var0.E[1];
               var0.b[1] = -var0.E[0];
            }
            break;
         case 5:
            if (var2 && a(var0, var0.p, var0.q, 200, 30)) {
               a(var0, var0.p, var0.q, 10);
               var0.b[0] = -var0.E[1];
               var0.b[1] = var0.E[0];
            }
            break;
         case 6:
            if (var1 != null && a(var0, var1.w, var1.x, 200, 30)) {
               if (var2 && a(var0, var1.w, var1.x, 10) && b(var0, var1.w, var1.x, var1.y, 10) && var0.A == 0) {
                  f.d(var0);
                  var0.A = f.r[var0.O];
                  var0.u++;
               }

               var0.b[0] = -var0.E[0];
               var0.b[1] = -var0.E[1];
            }
            break;
         case 7:
            a(var0, var0.p, var0.q, 10);
            var0.b[0] = var0.E[0];
            var0.b[1] = var0.E[1];
      }

      if (var0.d == 0) {
         switch (var0.a) {
            case 0:
               var0.d = 50;
               if (!a(var0, var0.p, var0.q, 320, 200)) {
                  d(var0);
               }
               break;
            case 1:
               var0.d = 30;
               if (!a(var0, var0.p, var0.q, 320, 200)) {
                  d(var0);
               }
               break;
            case 2:
               if (var0.s < 40) {
                  if (Math.abs(g.c.nextInt() & 1) != 1) {
                     var0.a = 6;
                     var0.d = 20;
                  } else {
                     var2 = var0.B;
                     if (var1 != null) {
                        p var3 = var1;
                        p var15 = var0;
                        short var13 = var0.B;
                        short var4 = var0.B;
                        byte[] var5 = f.g[var13].m;
                        int var6 = f.g[var13].n;
                        j[] var7 = f.f;
                        int var9 = var15.w;
                        int var10 = var15.x;
                        int var11 = var15.y;

                        for (int var12 = 0; var12 < var6; var12++) {
                           if (var7[var5[var12]].c != var13) {
                              c var8 = f.g[var7[var5[var12]].c];
                              var15.w = var8.d + var8.g >> 1;
                              var15.x = var8.e + var8.h >> 1;
                              var15.y = var8.f + var8.i >> 1;
                              if (!a(var15, var3)) {
                                 var4 = var7[var5[var12]].c;
                                 break;
                              }
                           } else {
                              c var16 = f.g[var7[var5[var12]].d];
                              var15.w = var16.d + var16.g >> 1;
                              var15.x = var16.e + var16.h >> 1;
                              var15.y = var16.f + var16.i >> 1;
                              if (!a(var15, var3)) {
                                 var4 = var7[var5[var12]].d;
                                 break;
                              }
                           }
                        }

                        var15.w = var9;
                        var15.x = var10;
                        var15.y = var11;
                        var2 = var4;
                     }

                     if (var2 != var0.B) {
                        var0.o = var0.B;
                        var0.p = f.g[var2].d + f.g[var2].g >> 1;
                        var0.q = f.g[var2].e + f.g[var2].h >> 1;
                        var0.r = f.g[var2].f + f.g[var2].i >> 1;
                        var0.a = 7;
                        var0.d = 30;
                     }
                  }
               } else if (var2) {
                  var0.d = 30;
                  if (var0.u > 4) {
                     if (Math.abs(var1.w - var0.w) + Math.abs(var1.x - var0.x) > 98304000) {
                        var0.d = 50;
                     }

                     var0.a = 3;
                  }

                  if (var0.u > 2) {
                     var0.d = 8;
                     var0.a = (byte)(4 + Math.abs(g.c.nextInt() & 1));
                  }
               } else {
                  var0.d = 35;
                  if (Math.abs(g.c.nextInt() & 1) == 1) {
                     var0.a = 3;
                  }

                  if (var0.u > 12) {
                     var0.a = 3;
                  }
               }

               var0.u = 0;
               break;
            case 3:
               var0.a = 0;
               if (var2) {
                  var0.a = 2;
               } else if (!a(var0, var0.p, var0.q, 200, 30)) {
                  var0.a = 1;
               }
               break;
            case 4:
               var0.a = 0;
               if (var2) {
                  var0.a = 2;
               }
               break;
            case 5:
               var0.a = 0;
               if (var2) {
                  var0.a = 2;
               }
               break;
            case 6:
               var0.a = 2;
               var0.d = 10;
               break;
            case 7:
               var0.p = f.g[var0.o].d + f.g[var0.o].g >> 1;
               var0.q = f.g[var0.o].e + f.g[var0.o].h >> 1;
               var0.r = f.g[var0.o].f + f.g[var0.o].i >> 1;
               var0.a = 3;
               var0.d = 30;
         }
      }

      var0.E[0] = -g.d[var0.D];
      var0.E[1] = -g.a[var0.D];
      if (var0.d > 0) {
         var0.d--;
      }

      if (var0.A > 0) {
         var0.A--;
      }
   }

   private static void d(p var0) {
      short var1 = var0.B;
      byte[] var2 = f.g[var1].m;
      int var3 = f.g[var1].n;
      j[] var4 = f.f;
      int var5 = Math.abs(g.c.nextInt() % var3);
      if (var4[var2[var5]].c == var1) {
         if (var4[var2[var5]].d != var0.o) {
            c var6 = f.g[var4[var2[var5]].d];
            var0.o = var0.B;
            var0.p = var6.d + var6.g >> 1;
            var0.q = var6.e + var6.h >> 1;
            var0.r = var6.f + var6.i >> 1;
            return;
         }
      } else if (var4[var2[var5]].c != var0.o) {
         c var11 = f.g[var4[var2[var5]].c];
         var0.o = var0.B;
         var0.p = var11.d + var11.g >> 1;
         var0.q = var11.e + var11.h >> 1;
         var0.r = var11.f + var11.i >> 1;
         return;
      }

      var1 = 0;

      for (int var12 = 0; var12 < var3; var12++) {
         if (var4[var2[var12]].c != var0.B) {
            var1 = var4[var2[var12]].c;
            if (var4[var2[var12]].c != var0.o) {
               c var8 = f.g[var4[var2[var12]].c];
               var0.o = var0.B;
               var0.p = var8.d + var8.g >> 1;
               var0.q = var8.e + var8.h >> 1;
               return;
            }
         } else {
            var1 = var4[var2[var12]].d;
            if (var4[var2[var12]].d != var0.o) {
               c var9 = f.g[var4[var2[var12]].d];
               var0.o = var0.B;
               var0.p = var9.d + var9.g >> 1;
               var0.q = var9.e + var9.h >> 1;
               return;
            }
         }
      }

      c var10 = f.g[var1];
      var0.o = var0.B;
      var0.p = var10.d + var10.g >> 1;
      var0.q = var10.e + var10.h >> 1;
   }

   public static final boolean b(p var0, p var1) {
      int var2;
      int var3;
      if (var0.n == 0) {
         var2 = f.ab[0] - var1.w >> 16;
         var3 = f.ab[1] - var1.x >> 16;
      } else {
         var2 = var0.w - var1.w >> 16;
         var3 = var0.x - var1.x >> 16;
      }

      return (long)var2 * var0.E[0] + (long)var3 * var0.E[1] > 0L;
   }

   static final boolean b(p var0, int var1, int var2, int var3, int var4) {
      var3 = var0.y - var3 >> 16;
      var1 = (var0.w - var1 >> 16) * g.d[var0.D] + g.a[var0.D] * (var0.x - var2 >> 16) >> 16;
      var2 = g.d[var0.C];
      int var5 = g.a[var0.C];
      boolean var6 = false;
      if ((long)(-var2) * var3 - (long)var1 * var5 >> 16 > 0L) {
         var0.C = (short)(var0.C + var4);
         if (var0.C > 359) {
            var0.C = (short)(var0.C - 360);
         }

         var2 = g.d[var0.C];

         for (int var12 = g.a[var0.C]; (long)(-var2) * var3 - (long)var1 * var12 >> 16 <= 0L; var6 = true) {
            var0.C--;
            if (var0.C < 0) {
               var0.C = (short)(var0.C + 360);
            }

            var2 = g.d[var0.C];
            var12 = g.a[var0.C];
         }
      } else {
         var0.C = (short)(var0.C - var4);
         if (var0.C < 0) {
            var0.C = (short)(var0.C + 360);
         }

         var2 = g.d[var0.C];

         for (int var13 = g.a[var0.C]; (long)(-var2) * var3 - (long)var1 * var13 >> 16 > 0L; var6 = true) {
            var0.C++;
            if (var0.C > 359) {
               var0.C = (short)(var0.C - 360);
            }

            var2 = g.d[var0.C];
            var13 = g.a[var0.C];
         }
      }

      return var6;
   }

   static final boolean a(p var0, int var1, int var2, int var3) {
      var1 = var0.w - var1 >> 16;
      var2 = var0.x - var2 >> 16;
      boolean var6 = false;
      var0.E[0] = -g.d[var0.D];
      var0.E[1] = -g.a[var0.D];
      if ((long)var2 * var0.E[0] - (long)var1 * var0.E[1] >> 16 < 0L) {
         var0.D = (short)(var0.D - 10);
         if (var0.D < 0) {
            var0.D = (short)(var0.D + 360);
         }

         var0.E[0] = -g.d[var0.D];

         for (var0.E[1] = -g.a[var0.D]; (long)var2 * var0.E[0] - (long)var1 * var0.E[1] >> 16 >= 0L; var6 = true) {
            var0.D++;
            if (var0.D > 359) {
               var0.D = (short)(var0.D - 360);
            }

            var0.E[0] = -g.d[var0.D];
            var0.E[1] = -g.a[var0.D];
         }
      } else {
         var0.D = (short)(var0.D + 10);
         if (var0.D > 359) {
            var0.D = (short)(var0.D - 360);
         }

         var0.E[0] = -g.d[var0.D];

         for (var0.E[1] = -g.a[var0.D]; (long)var2 * var0.E[0] - (long)var1 * var0.E[1] >> 16 < 0L; var6 = true) {
            var0.D--;
            if (var0.D < 0) {
               var0.D = (short)(var0.D + 360);
            }

            var0.E[0] = -g.d[var0.D];
            var0.E[1] = -g.a[var0.D];
         }
      }

      return var6;
   }
}
