import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class v {
   static n a;
   static short b;
   private static String w;
   private static byte[] x;
   static byte[][] c;
   static short d;
   static String e;
   static boolean f;
   private static boolean y;
   private static boolean z = false;
   static boolean g = false;
   private static boolean A = false;
   private static byte[] B;
   static boolean h;
   static r i;
   static byte j;
   private static short C;
   private static short D;
   private static short E = 0;
   private static short F = 0;
   static byte k;
   static boolean l = false;
   private static int G = 0;
   private static int H;
   private static short I;
   private static short J;
   private static int K;
   static byte m = -1;
   static byte n = 0;
   static byte o;
   private static byte L = 0;
   private static String[] M;
   private static String N = "";
   static boolean p;
   static int q = 0;
   static short r;
   private static short O;
   private static short P;
   static Image s;
   private static short Q;
   static byte t;
   static int u;
   static byte v;
   private static byte[] R;
   private static byte S = 0;

   public v() {
   }

   private static void a(int var0, int var1, int var2) {
      w = w + (char)var0;
      w = w + (char)var1;
      w = w + (char)var2;
      K++;
   }

   static final void a() {
      if (m != n) {
         m = n;
         byte var0 = n;
         short var1 = b;
         if (L < 0) {
            b = var1;
            q = 0;
         } else {
            b = 0;
            q = 0;
         }

         M = null;
         B = null;
         K = 0;
         w = "";
         A = false;
         switch (var0) {
            case 0:
               G = 15;
               a(0, 0, -1);
               a(1, 0, -2);
               break;
            case 1:
               G = 5;
               a(2, 1, 0);
               if (r.l) {
                  a(4, 35, 0);
               }

               if (r.A > 0) {
                  a(3, 9, 120);
               }

               if (r.A > 0 || z) {
                  a(6, 7, 0);
               }

               if (r.b != null) {
                  a(50, 21, 0);
               }

               a(68, 32, 0);
               a(7, 2, 0);
               a(8, 4, 0);
               a(9, 5, 0);
               a(10, 14, 0);
               break;
            case 2:
               G = -1;
               a(3, 6, 0);
               if (!f.p) {
                  a(24, 17, 0);
               } else if (k.a) {
                  a(24, 17, 0);
               }

               a(16, 0, 1);
               a(17, 0, 2);
               a(41, 0, 4);
               a(61, 0, 6);
               a(67, 0, 8);
               a(58, 0, 9);
               a(25, 12, 0);
               a(10, 13, 0);
               break;
            case 3:
               G = 7;
               a(16, 0, 1);
               a(44, 0, 3);
               a(17, 0, 2);
               a(41, 0, 4);
               a(61, 0, 6);
               a(67, 0, 8);
               a(58, 0, 9);
               a(42, 15, 0);
               a(23, 0, 0);
               E = var1;
               break;
            case 4:
               if (z) {
                  for (int var9 = 0; var9 < 12; var9++) {
                     a(var9 < 10 ? var9 + 31 : (var9 != 11 ? var9 + 31 + 19 : 10), 9, var9 + 100);
                  }
               } else {
                  int var8 = r.A;
                  if (r.A > 12) {
                     var8 = 12;
                  }

                  for (int var10 = 0; var10 < var8; var10++) {
                     a(var10 < 10 ? var10 + 31 : (var10 != 11 ? var10 + 31 + 19 : 10), 9, var10 + 100);
                  }
               }

               a(23, 0, 0);
               E = var1;
               break;
            case 5:
               G = 22;
               a(20, 9, 11);
               a(21, 9, 12);
               a(23, 0, 0);
               E = var1;
               break;
            case 6:
               G = 47;
               a(0, 3, 0);
               a(1, 10, 0);
               break;
            case 7:
               G = 47;
               a(0, 3, 0);
               a(1, 11, 0);
               break;
            case 8:
               G = 47;
               a(0, 0, 0);
               a(1, 11, 0);
               E = var1;
               break;
            case 9:
               G = 43;
               a(0, 2, 0);
               a(1, 16, 0);
               break;
            case 10:
               return;
            case 11:
            case 12:
            case 13:
            case 18:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
               break;
            case 14:
               G = 8;
               K = (M = a("he")).length;
               A = true;
               E = var1;
               break;
            case 15:
               G = 9;
               K = (M = a("ab")).length;
               A = true;
               E = var1;
               break;
            case 16:
               G = 48;
               a(23, 2, 0);
               break;
            case 17:
               a(58, 101, 0);
               a(59, 102, 0);
               a(60, 103, 0);
               break;
            case 19:
               G = 28;
               E = var1;
               break;
            case 20:
               a(51, 22, 0);
               a(52, 23, 0);
               a(23, 0, 0);
               E = var1;
               break;
            case 25:
               G = f.ae;
               a(53, 24, 0);
               a(54, 30, 0);
               a(55, 29, 0);
               break;
            case 26:
               G = 53;

               for (int var7 = 0; var7 < f.N; var7++) {
                  if (f.e[var7].s == 31) {
                     a(57, 25, var7 + 20);
                  }
               }

               a(23, 27, 0);
               break;
            case 27:
               byte var6;
               G = var6 = R[var1];
               a(58, 28, 0);
               a(59, 0, var6);
               a(23, 24, 0);
               break;
            case 28:
               G = 54;
               String[][] var2 = o.d.c("tg");
               int var3;
               if ((var3 = r.y - 1 + 11) > 18) {
                  var3 = 18;
               }

               String[] var4;
               M = new String[(var4 = o.d.a(var2[var3][0], a, 219, true)).length];

               for (int var5 = 0; var5 < M.length; var5++) {
                  M[var5] = new String(var4[var5]);
               }

               K = M.length;
               A = true;
               break;
            case 29:
               a(10, 31, 0);
               break;
            case 30:
               a(68, 33, 0);
               a(69, 34, 0);
               a(23, 0, 0);
               E = var1;
         }

         k();
         if (var0 == 1) {
            b = E;
            if (K < b) {
               b = (byte)(K - 1);
            }

            if (H <= b) {
               q = b - H + 1;
            }
         }
      }
   }

   private static void k() {
      f();
      if (!A) {
         int var0 = K * 3;
         int var1 = 0;
         String[] var2 = r.G;
         M = new String[K];
         B = new byte[K];
         R = new byte[K];

         for (byte var3 = 0; var3 < var0; var3 += 3) {
            M[var1] = var2[w.charAt(var3)];
            B[var1] = (byte)w.charAt(var3 + 1);
            R[var1] = (byte)w.charAt(var3 + 2);
            var1++;
         }
      }
   }

   static void b() {
      try {
         for (i.t = 0; i.t == 0; i.a()) {
            try {
               Thread.sleep(77L);
            } catch (Exception var0) {
            }
         }
      } catch (Exception var1) {
      }
   }

   static void a(Graphics var0) {
      if (l) {
         var0 = var0;
         if (t == 101) {
            var0.setColor(0);
            var0.fillRect(0, 286, 240, 34);
         } else {
            var0.setColor(48698);
            var0.fillRect(0, 34, 240, 1);
            var0.fillRect(0, 286, 240, 1);
            if (t == 15) {
               String[][] var10 = o.d.c("hh");
               String[] var11 = o.d.a(var10[r.y - 1][0], r.o, 240, true);

               for (int var17 = 0; var17 < var11.length; var17++) {
                  a.a(var0, var11[var17], 240 - a.a(var11[var17]) >> 1, 34 + var17 * a.a + 3, 20);
               }
            }

            var0.setColor(48698);
            var0.fillRect(30, 302, 180, 2);
            if (t <= 100) {
               var0.setColor(65280);
               var0.fillRect(30, 300, 180 * t / 100, 6);
               if (t == 100) {
                  t = 102;
               }
            } else if (t == 102) {
               t = 100;
            }

            if (r.y != 0) {
               String var19 = r.G[r.y <= 10 ? 30 + r.y : 49 + r.y];
               if (r.y == 12) {
                  var19 = r.G[10];
               }

               int var18 = 320 - a.b() >> 1;
               var0.setColor(0);
               var0.fillRect(0, var18 - 2, 240, a.b() + 4);
               var0.setColor(48698);
               var0.fillRect(0, var18 - 2, 240, 1);
               var0.fillRect(0, var18 + a.b() + 2, 240, 1);
               a.a(var0, var19, 240 - a.a(var19) >> 1, var18, 20);
            }
         }
      } else if (n == 10) {
         c(var0);
      } else if (n == 22) {
         Graphics var7;
         a(var7 = var0, true);
         byte var9;
         if (k.i) {
            var9 = 63;
         } else if (k.b == null) {
            var9 = 64;
         } else {
            var9 = 65;
         }

         var7.setColor(48698);
         var7.fillRect(0, 34, 240, 1);
         var7.fillRect(0, 286, 240, 1);
         if (var9 == 65) {
            a.a(var7, r.b.j, 240 - a.a(r.b.j) >> 1, 320 - a.a >> 1, 20);
            a.a(var7, r.G[65], 0, 320 - (34 + a.a >> 1), 20);
         } else {
            a.a(var7, r.G[var9], 240 - a.a(r.G[var9]) >> 1, 320 - a.a >> 1, 20);
            if (var9 == 64) {
               a.a(var7, r.G[66], 0, 320 - (34 + a.a >> 1), 20);
            }
         }

         a.a(var7, r.G[23], 240 - a.a(r.G[23]), 320 - (34 + a.a >> 1), 20);
      } else if (A) {
         d(var0);
      } else {
         var0 = var0;
         n var1 = a;
         a(var0, true);

         for (int var4 = q; var4 < H + q; var4++) {
            String var3 = M[var4];
            if (R[var4] != 0) {
               switch (R[var4]) {
                  case 1:
                     var3 = var3 + " " + (x.c != 0 && r.H ? x.c + "%" : r.G[12]);
                     break;
                  case 2:
                     var3 = var3 + " " + (r.L ? r.G[11] : r.G[12]);
                     break;
                  case 3:
                     var3 = var3 + " " + (!r.B ? r.G[45] : r.G[46]);
                     break;
                  case 4:
                     var3 = var3 + " " + r.E;
                     break;
                  case 5:
                     var3 = var3 + " " + (r.g ? r.G[11] : r.G[12]);
                     break;
                  case 6:
                     var3 = var3 + " " + (r.r ? r.G[11] : r.G[12]);
                  case 7:
                  default:
                     break;
                  case 8:
                     var3 = var3 + " " + (r.h ? r.G[11] : r.G[12]);
                     break;
                  case 9:
                     var3 = var3 + " " + (r.j == 0 ? "A" : "B");
               }

               if (n == 26) {
                  var3 = var3 + " " + (R[var4] - 20);
               }

               if (n == 27 && R[var4] != 0) {
                  int var2 = f.V.length / 5;

                  for (int var5 = 0; var5 < var2; var5++) {
                     if (f.V[var5 * 5] == R[var4] - 20) {
                        var3 = var3 + " " + (f.V[var5 * 5 + 4] == 1 ? r.G[11] : r.G[12]);
                     }
                  }
               }
            }

            int var12 = 0;
            if (var4 == b) {
               var12 = 10;
               a(var0, Q + (b - q) * C);
               if (x[var4] < 8) {
                  x[var4]++;
               }
            } else if (x[var4] > 0) {
               x[var4]--;
            }

            var0.setColor(48698);
            var0.fillRect(0, Q + (var4 - q) * C + P, var12 + 180, D);
            var0.setColor(0);
            var0.fillRect(var12 + 10, Q + (var4 - q) * C + P + 1, 170, D - 2);
            int var20 = Q + (var4 - q) * C + P + D;
            var12 += 180;
            var0.setColor(48698);
            var0.drawLine(var12, var20 - 1, var12 + (D >> 1), var20 - (D >> 1) - 1);
            var0.drawRect(var12, Q + (var4 - q) * C + P, D >> 1, D >> 1);
            var0.fillRect(0, 34, 240, 1);
            var0.fillRect(0, 286, 240, 1);
            var0.setColor(0);
            var0.fillRect(var12, Q + (var4 - q) * C + P + 1, D >> 1, (D >> 1) - 2);
            b(var0, var12, var20 - (D >> 1) - 1, (D >> 1) + 1);
            var12 = (240 - var1.a(var3) >> 1) - 20;
            var12 = 20 + (var12 * x[var4] >> 3);
            var1.a(var0, var3, var12, Q + (var4 - q) * C + O, 20);
         }

         byte var16 = 23;
         if (n == 1) {
            var16 = 10;
         }

         if (n == 2) {
            var16 = 3;
         }

         if (n != 29) {
            var1.a(var0, r.G[var16], 240 - a.a(r.G[var16]) - 1, 320 - (34 + a.a >> 1), 20);
         }

         int var21 = r.f - 5;
         if (q > 0) {
            var0.fillTriangle(var21, Q, var21 + 10, Q, var21 + 5, Q - 10);
         }

         if (H + q < K) {
            var0.fillTriangle(var21, 320 - Q, var21 + 10, 320 - Q, var21 + 5, 320 - Q + 10);
         }
      }
   }

   private static void a(Graphics var0, int var1) {
      var0.setColor(26112);

      for (int var2 = 0; var2 < C; var2++) {
         if ((var2 & 1) == 0) {
            var0.drawLine(0, var1, 240, var1);
         }

         var1++;
      }
   }

   static void a(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.setColor(48698);
      var0.fillRect(212, 290, 27, 27);
      var0.setColor(27937);
      var0.drawRect(212, 290, 27, 27);
      var0.setColor(0);
      var0.fillRect(212, 290, 1, 1);
      var0.fillRect(239, 290, 1, 1);
      var0.fillRect(212, 317, 1, 1);
      var0.fillRect(239, 317, 1, 1);
      var0.fillRect(216, 294, 19, 19);
      var0.setColor(48698);
      var0.fillRect(222, 294, 1, 19);
      var0.fillRect(228, 294, 1, 19);
      var0.fillRect(216, 298, 19, 1);
   }

   private static void d(Graphics var0) {
      var0.setColor(0);

      for (byte var1 = 0; var1 < 252; var1 += 2) {
         var0.fillRect(0, var1 + 34, 240, 1);
      }

      for (int var5 = q; var5 < H + q; var5++) {
         if (M[var5].length() > 0 && M[var5].charAt(0) == '|') {
            a.a(var0, M[var5], 1, M[var5].length() - 1, 240 - a.a(M[var5]) >> 1, Q + (var5 - q) * C + O, 20);
         } else {
            a.a(var0, M[var5], 10, Q + (var5 - q) * C + O, 20);
         }
      }

      int var6 = H * C;
      int var2 = q;
      int var3 = K - H;
      int var4 = H * var6 / K;
      var6 = Q + var2 * (var6 - var4) / var3;
      var0.setColor(30464);
      var0.fillRect(233, Q, 5, 320 - (Q << 1));
      var0.setColor(65280);
      var0.fillRect(233, var6, 5, var4);
      var0.setColor(48698);
      var0.fillRect(0, O, 190, D);
      var0.setColor(0);
      var0.fillRect(20, 1 + O, 170, D - 2);
      var6 = D + O;
      var0.setColor(48698);
      var0.drawLine(190, var6 - 1, 190 + (D >> 1), var6 - (D >> 1) - 1);
      var0.drawRect(190, O, D >> 1, D >> 1);
      var0.setColor(0);
      var0.fillRect(190, 1 + O, D >> 1, (D >> 1) - 2);
      b(var0, 190, var6 - (D >> 1) - 1, (D >> 1) + 1);
      var0.setColor(48698);
      var0.fillRect(0, 34, 240, 1);
      var0.fillRect(0, 286, 240, 1);
      a.a(var0, r.G[23], 240 - a.a(r.G[23]) - 1, 320 - (34 + a.a >> 1), 20);
      a(var0, false);
   }

   static void b(Graphics var0) {
      int var1 = (C >> 1) + (C >> 2);
      var0.setColor(0);
      var0.fillRect(0, 34, S, var1 * 3);
      var0.setColor(65280);
      var0.drawRect(0, 34 + var1 * o, S, var1);
      var0.setColor(21760);
      var0.fillRect(2, 36 + var1 * o, S - 3, var1 - 3);
      int var2 = var1 - u >> 1;
      var2 += 34;
      a.a(var0, r.G[14], S - a.a(r.G[14]) >> 1, var2, 20);
      var2 += var1;
      a.a(var0, r.G[27], S - a.a(r.G[27]) >> 1, var2, 20);
      var2 += var1;
      a.a(var0, r.G[28], S - a.a(r.G[28]) >> 1, var2, 20);
   }

   public static final void a(Graphics var0, int var1, int var2, int var3) {
      var2 += c[var1][4];
      var3 += c[var1][5];
      var0.setClip(var2, var3, c[var1][2], c[var1][3]);
      var0.drawImage(s, var2 - (c[var1][0] & 255), var3 - (c[var1][1] & 255), 20);
      var0.setClip(0, 0, 240, 320);
   }

   static final void c(Graphics var0) {
      if (p) {
         String[] var1 = f.L[j];
         int var2 = k;
         int var3 = 51 / a.a;
         if (var2 > var3 - 1) {
            var2 = var3 - 1;
         }

         for (int var4 = 0; var4 < var2; var4++) {
            a.a(var0, var1[var4 + r], 0, 269 + a.a * var4, 20);
         }

         if (k >= var1.length) {
            if (v != 0) {
               v--;
            } else {
               if (f.L.length > j) {
                  j++;
                  k = 0;
                  d = 0;
                  v = 5;
                  r = 0;
               }
            }
         } else {
            d++;
            if (var1[k].length() <= d) {
               if (v == 0) {
                  v = 5;
                  if (f.L.length == j) {
                     v = 15;
                  }

                  d = 0;
                  if (var2 < var3 - 1) {
                     for (int var5 = 0; var5 < var2 + 1; var5++) {
                        a.a(var0, var1[var5], 0, 269 + a.a * var5, 20);
                     }
                  }

                  if (++k >= var3) {
                     r++;
                  }

                  return;
               }

               v--;
               a.a(var0, var1[k], 0, d, 0, 269 + a.a * var2, 20);
            } else {
               a.a(var0, var1[k], 0, d, 0, 269 + a.a * var2, 20);
            }
         }
      }
   }

   private static void a(Graphics var0, boolean var1) {
      if (var1) {
         var0.setColor(0);
         var0.fillRect(0, 0, 240, 34);
      }

      if (G >= 0) {
         String var2;
         if (n == 27) {
            var2 = r.G[57] + " " + (G - 20);
         } else if (n == 25) {
            var2 = r.G[56] + " " + G;
         } else {
            var2 = r.G[G];
         }

         a.a(var0, var2, 240 - a.a(var2) >> 1, var1 ? 34 - a.b() >> 1 : O + (D - a.a >> 1), 20);
      }
   }

   static void b(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.setColor(48698);
      var0.fillRect(1, 290, 27, 27);
      var0.setColor(27937);
      var0.drawRect(1, 290, 27, 27);
      var0.setColor(0);
      var0.fillRect(1, 290, 1, 1);
      var0.fillRect(28, 290, 1, 1);
      var0.fillRect(1, 317, 1, 1);
      var0.fillRect(28, 317, 1, 1);
      var0.fillRect(12, 295, 6, 18);
      var0.fillRect(6, 301, 18, 6);
   }

   private static void b(Graphics var0, int var1, int var2, int var3) {
      var3--;

      while (var3 >= 0) {
         var0.fillRect(var1, var2, var3, 1);
         var2++;
         var3--;
      }
   }

   private static void l() {
      r.b.j = null;
      k.b = null;
      k.a = false;
      k.i = true;
      r.b.f = true;
      r.b.b();
   }

   static void c() {
      L = 1;
      if (n == 22) {
         if (!k.i) {
            if (k.b == null) {
               l();
               return;
            }

            k.a = false;
            k.i = true;
            r.b.f = false;
            r.b.g = 0;
            r.b.b();
            boolean var6 = false;

            do {
               try {
                  Thread.sleep(7L);
               } catch (Exception var2) {
               }

               if (r.b.g == 1) {
                  var6 = true;
                  break;
               }
            } while (r.b.g != -1);

            if (var6) {
               f.p = true;
               l = true;
               t = 0;
               f.b(r.y);
               l = false;
               n = 2;
               r.d = false;
               h = false;
            }
         }
      } else if (n == 19) {
         if (f.i.length != 1) {
            n = 2;
            r.d = false;
            h = false;
            f.c(r.y);
         } else {
            n = 1;
         }
      } else if (n == 18) {
         if (b == 29) {
            if (N.length() != 0 && N != "") {
               N = N.substring(0, N.length() - 1);
            }
         } else if (N.length() <= 9) {
            char var5 = (char)(97 + b);
            if (b == 26) {
               var5 = ' ';
            }

            if (b == 27) {
               var5 = '(';
            }

            if (b == 28) {
               var5 = ')';
            }

            N = N + var5;
         }
      } else if (A) {
         if (f && n == 15 && e != null && e != "") {
            if (e.charAt(0) == '#' && e.charAt(1) == '2' && e.charAt(2) == '2' && e.charAt(3) == '2' && e.charAt(4) == '5') {
               z = !z;
            }

            if (e.charAt(0) == '#' && e.charAt(1) == '7' && e.charAt(2) == '7' && e.charAt(3) == '7' && e.charAt(4) == '5') {
               y = !y;
            }

            if (e.charAt(0) == '#' && e.charAt(1) == '8' && e.charAt(2) == '8' && e.charAt(3) == '8' && e.charAt(4) == '5') {
               g = !g;
            }
         }

         d();
      } else if (n == 10) {
         m();
      } else {
         if (R[b] != 0 && B[b] != 10) {
            switch (R[b]) {
               case -3:
                  r.i = false;
                  break;
               case -2:
                  r.H = true;
                  r.f();
                  x.c = 60;
                  break;
               case -1:
                  r.H = false;
                  x.c = 0;
               case 0:
               default:
                  break;
               case 1:
                  i();
                  return;
               case 2:
                  if (r.L = !r.L) {
                     r.h();
                  }

                  return;
               case 3:
                  r.B = !r.B;
                  return;
               case 4:
                  if (++r.E > r.x) {
                     r.E = 0;
                  }

                  return;
               case 5:
                  r.g = !r.g;
                  return;
               case 6:
                  r.r = !r.r;
                  return;
               case 7:
                  if (f.V[b * 5 + 4] == 1) {
                     f.V[b * 5 + 4] = 0;
                     return;
                  }

                  f.V[b * 5 + 4] = 1;
                  return;
               case 8:
                  r.h = !r.h;
                  return;
               case 9:
                  if (++r.j >= 2) {
                     r.j = 0;
                  }

                  return;
            }

            if (n == 27 && R[b] != 0) {
               int var0 = f.V.length / 5;

               for (int var1 = 0; var1 < var0; var1++) {
                  if (f.V[var1 * 5] == R[b] - 20) {
                     if (f.V[var1 * 5 + 4] == 1) {
                        f.V[var1 * 5 + 4] = 0;
                        return;
                     }

                     f.V[var1 * 5 + 4] = 1;
                     return;
                  }
               }
            }
         }

         byte var3;
         switch (var3 = B[b]) {
            case 0:
               n = 1;
               return;
            case 1:
               n = 5;
               return;
            case 2:
               n = 3;
               return;
            case 3:
               n = 2;
               return;
            case 4:
               n = 14;
               return;
            case 5:
               n = 15;
               e = "";
               return;
            case 6:
               m();
               return;
            case 7:
               n = 4;
               return;
            case 8:
            case 26:
            default:
               break;
            case 9:
               int var7 = 1;
               f.aj = 0;
               if (R[b] == 120) {
                  f.a(false, false);
                  var7 = r.y;
               }

               if (R[b] >= 100 && R[b] != 120) {
                  r.y = (byte)(var7 = b + 1);
                  f.a(true, false);
               }

               if (R[b] <= 12 && R[b] >= 10) {
                  q.a = (byte)(R[b] - 11);
                  f.I();
               }

               r.y = (byte)var7;
               l = true;
               t = 0;
               f.b(var7);
               b();
               l = false;
               n = 2;
               r.d = false;
               h = false;
               return;
            case 10:
               a((byte)-1);
               return;
            case 11:
               r.i = false;
               return;
            case 12:
               n = 6;
               return;
            case 13:
               n = 7;
               return;
            case 14:
               n = 8;
               return;
            case 15:
               n = 9;
               return;
            case 16:
               n = 16;

               for (int var4 = 0; var4 < o.a.length; var4++) {
                  o.a[var4] = 0;
               }

               o.c = true;
               o.b();
               return;
            case 17:
               if (!f.p) {
                  l = true;
                  t = 0;
                  f.c(r.y);
                  l = false;
                  r.d = false;
                  h = false;
                  return;
               }

               if (k.a) {
                  r.M = 1;
                  return;
               }
               break;
            case 18:
               f.I();
               q.a = 1;
               l = true;
               t = 0;
               f.b(1);
               l = false;
               n = 2;
               r.d = false;
               h = false;
               return;
            case 19:
               n = 19;
               return;
            case 20:
               h = false;
               r.y = -1;
               return;
            case 21:
               n = 20;
               return;
            case 22:
               k.a = true;
               r.b.b();
               f.p = true;
               l = true;
               t = 0;
               f.b(1);
               l = false;
               n = 2;
               r.d = false;
               h = false;
               return;
            case 23:
               n = 22;
               l();
               return;
            case 24:
               n = 26;
               return;
            case 25:
               n = 27;
               return;
            case 27:
               n = 25;
               return;
            case 28:
               h = false;
               r.d = false;
               f.z = (byte)(G - 20);
               f.e[f.z].t = false;
               return;
            case 29:
               r.s = true;
               b.c = 0;
               b.b = 3;
               b.b();
               b.a = 0;
               return;
            case 30:
               n = 28;
               return;
            case 31:
               a((byte)15);
               return;
            case 32:
               n = 30;
               return;
            case 33:
               r.b();
               return;
            case 34:
               r.c();
               return;
            case 35:
               r.q = false;
               d.c();
         }
      }
   }

   private static void m() {
      if (n == 2 || n == 25) {
         r.d = !r.d;
         h = !h;
      }

      if (n == 27 && !r.d) {
         r.d = !r.d;
         h = !h;
         f.e[f.z].t = true;
         f.z = -1;
      }
   }

   static void d() {
      if (n != 29) {
         if (u.a) {
            u.e();
         } else {
            m();
            switch (n) {
               case 0:
               case 3:
               case 4:
               case 5:
               case 8:
               case 14:
               case 15:
               case 20:
               case 30:
                  n = 1;
                  return;
               case 1:
                  n = 8;
                  return;
               case 6:
               case 7:
               case 25:
                  n = 2;
                  return;
               case 22:
                  n = 20;
               case 2:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 16:
               case 17:
               case 18:
               case 19:
               case 21:
               case 23:
               case 24:
               case 29:
               default:
                  return;
               case 26:
               case 28:
                  n = 25;
                  return;
               case 27:
                  n = 26;
            }
         }
      }
   }

   public static final void e() {
      if (c == null && s == null) {
         try {
            byte[] var0;
            int var1;
            c = new byte[var1 = (var0 = o.d.b("ccc", -1)).length / 6][6];

            for (int var2 = 0; var2 < var1; var2++) {
               int var4 = var2 * 6;

               for (int var3 = 0; var3 < 6; var3++) {
                  c[var2][var3] = var0[var4 + var3];
               }
            }

            s = o.a("ccu");
         } catch (Exception var5) {
            s = null;
            c = null;
         }
      }
   }

   static final void f() {
      if (x == null) {
         x = new byte[20];
      }

      n var0 = a;
      if (!A) {
         S = (byte)a.a(r.G[5]);
         S = (byte)Math.max(a.a(r.G[14]), S);
         S = (byte)Math.max(a.a(r.G[27]), S);
         S = (byte)((S = (byte)Math.max(a.a(r.G[28]), S)) + 5);
         I = 160;
         J = 208;
         C = (short)(var0.b() + 20);
         D = (short)(var0.b() + 10);
         O = (short)(C - var0.b() >> 1);
         P = (short)(C - D >> 1);
         if ((H = J / C) > K) {
            H = K;
         }

         Q = (short)(I - (H * C >> 1));
      } else {
         I = 160;
         J = 230;
         O = (short)((C = (short)(var0.b() + 4)) - var0.b() >> 1);
         if ((H = J / C) > K) {
            H = K;
         }

         Q = (short)(I - (H * C >> 1));
      }
   }

   private static boolean n() {
      if (r.c <= 0) {
         r.c = 13;
      } else if (r.c != 10) {
         r.c--;
         return false;
      }

      return true;
   }

   static final void g() {
      if (n()) {
         if (n == 18) {
            if ((b = (short)(b + 6)) > 29) {
               b = (short)(b - 6);
            }
         } else if (n == 10) {
            q++;
         } else if (!A) {
            if (++b >= K) {
               b = 0;
               q = 0;
            }

            if (b >= H + q) {
               q++;
            }
         } else {
            if (H < K && H + q < K) {
               q++;
            }
         }
      }
   }

   static final void h() {
      if (n == 18) {
         if (--b < 0) {
            b = 0;
         }
      } else if (R != null && R.length != 0) {
         if (R[b] == 1) {
            if (x.c != 0) {
               if ((x.c -= 10) == 0) {
                  r.H = false;
                  r.g();
               }

               x.a();
            } else {
               r.H = true;
               r.f();
               x.c = 100;
               x.a();
            }
         }

         if (R[b] == 2) {
            r.L = !r.L;
         }

         if (R[b] == 3) {
            r.B = !r.B;
         }

         if (R[b] == 4 && --r.E < 0) {
            r.E = r.x;
         }
      }
   }

   static final void i() {
      if (n == 18) {
         if (++b > 29) {
            b = 29;
         }
      } else if (R != null && R.length != 0) {
         if (R[b] == 1) {
            if (x.c != 100) {
               if ((x.c += 10) == 10) {
                  r.H = true;
                  r.f();
               }

               x.a();
            } else {
               r.H = false;
               x.c = 0;
               x.a();
               r.g();
            }
         }

         if (R[b] == 2) {
            r.L = !r.L;
         }

         if (R[b] == 3) {
            r.B = !r.B;
         }

         if (R[b] == 4 && ++r.E > r.x) {
            r.E = 0;
         }
      }
   }

   static final void j() {
      if (n()) {
         if (n == 18) {
            if ((b = (short)(b - 6)) < 0) {
               b = (short)(b + 6);
            }
         } else if (n == 10) {
            if (q > 0) {
               q--;
            }
         } else if (!A) {
            if (--b < 0) {
               b = (short)(K - 1);
               q = K - H;
            }

            if (b < q) {
               q--;
            }
         } else {
            if (q > 0) {
               q--;
            }
         }
      }
   }

   static void a(byte var0) {
      h = true;
      r.d = true;
      if (f.p) {
         r.b.a();
         f.p = false;
      }

      l = true;
      t = 0;
      f.g();
      n = 1;
      l = false;
      if (var0 >= 0) {
         n = var0;
      }

      r.g();
      r.f();
   }

   private static final String[] a(String var0) {
      var0 = o.d.d(var0);
      return o.d.a(var0, a, 219, true);
   }
}
