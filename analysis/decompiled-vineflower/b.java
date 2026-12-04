import javax.microedition.lcdui.Graphics;

public final class b {
   private static int d = 320;
   private static int e = 0;
   private static int f = 240;
   private static short g;
   private static int h = f >> 1;
   private static short i = 0;
   private static short j;
   private static int k = 34;
   private static int l = 0;
   private static int m = 3;
   private static byte[][] n = new byte[][]{
      {
            1,
            1,
            0,
            1,
            1,
            1,
            1,
            1,
            0,
            1,
            1,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            0,
            0,
            1,
            1,
            1,
            1,
            1,
            1,
            1,
            0,
            0,
            0,
            1,
            0,
            1,
            1,
            1,
            1,
            1,
            0,
            1,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            0,
            1,
            0,
            0,
            1
      },
      {
            1,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            1,
            1,
            0,
            1,
            1,
            1,
            1,
            1,
            0,
            1,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            1,
            1,
            1,
            1,
            1,
            1,
            1,
            0,
            1,
            0,
            1,
            1,
            1,
            1,
            1,
            0,
            1,
            1,
            0,
            1,
            0,
            0,
            0,
            1,
            0,
            1
      },
      {
            0,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            0,
            0,
            0,
            1,
            1,
            1,
            1,
            1,
            0,
            0,
            0,
            1,
            1,
            1,
            1,
            1,
            1,
            1,
            0,
            1,
            1,
            0,
            1,
            1,
            1,
            0,
            1,
            1,
            1,
            1,
            0,
            1,
            1,
            1,
            0,
            1,
            1
      },
      {
            0,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            1,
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
            1,
            1,
            0,
            0,
            0,
            0,
            0,
            1,
            1,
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
            1,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            1,
            0,
            0,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            0
      },
      {1, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1},
      {1, 1}
   };
   static byte a = 0;
   static byte b = 0;
   private static byte o = 0;
   private static short p;
   private static short q;
   private static int r = 4;
   private static int s = 5;
   private static byte t = 0;
   private static byte u = 0;
   private static short[] v;
   private static byte w;
   private static int x = 10;
   static byte c = 0;
   private static byte y = 0;
   private static byte[] z;
   private static short[] A;
   private static byte[] B = new byte[]{11, 9, 9, 9, 5, 1};
   private static int C = 3;

   static void a(Graphics var0) {
      Graphics var1 = var0;
      var0.setColor(0);
      var1.fillRect(0, k, f, d - (k << 1));
      r.a(var1, false);
      var1 = var0;
      r.o.a(var1, r.G[10], 240 - r.o.a(r.G[10]) - 1, 320 - (34 + r.o.a >> 1), 20);
      int var2 = n[2].length / B[2] * m >> 3;
      int var3 = B[2] * C >> 1;
      r.o.a(var1, "level: " + (a + 1), 1, 34 - r.o.a >> 1, 20);

      for (int var4 = 0; var4 < b; var4++) {
         a(var1, 2, var3 + 1 + var4 * (B[2] + 1) * C, d - (var2 + 34 >> 1));
      }

      var1.setColor(48698);
      var1.fillRect(0, 34, 240, 1);
      var1.fillRect(0, 286, 240, 1);
      if (c == 0) {
         if (a == 0) {
            String var11 = "start game";
            r.o.a(var0, var11, f - r.o.a(var11) >> 1, d - r.o.b() >> 1, 20);
         } else {
            String var10 = "level " + (a + 1);
            r.o.a(var0, var10, f - r.o.a(var10) >> 1, d - r.o.b() >> 1, 20);
         }
      } else if (c == 2) {
         String var9 = "game over";
         r.o.a(var0, var9, f - r.o.a(var9) >> 1, d - r.o.b() >> 1, 20);
      } else if (c == 3) {
         String var8 = "you won!!!";
         r.o.a(var0, var8, f - r.o.a(var8) >> 1, d - r.o.b() >> 1, 20);
      } else {
         for (int var6 = 0; var6 < 20; var6++) {
            if (z[var6] > 0) {
               a(var0, y, A[var6 << 1], A[(var6 << 1) + 1]);
            } else if (z[var6] != 0) {
               a(var0, -z[var6] + 2, A[var6 << 1], A[(var6 << 1) + 1]);
               z[var6]++;
            }
         }

         for (int var7 = 0; var7 < 10; var7++) {
            if ((v[var7 * 3 + 2] & 256) != 0) {
               a(var0, 5, v[var7 * 3], v[var7 * 3 + 1]);
            }
         }

         if (o > 0) {
            a(var0, 2, h, d - k - (n[2].length / B[2] * m >> 1));
         } else {
            if (o != 0) {
               if (o >= -30 && o <= -28) {
                  a(var0, -o + 2 - 27, h, d - k - (n[2].length / B[2] * m >> 1));
               }

               o++;
            }
         }
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3) {
      byte[] var4 = n[var1];
      byte var5 = B[var1];
      int var6 = var4.length / var5;
      int var7 = var5 * C >> 1;
      int var8 = var6 * m >> 1;
      var3 -= var1;

      for (int var13 = 0; var13 < var6; var13++) {
         for (int var9 = 0; var9 < var5; var9++) {
            if (var4[var13 * var5 + var9] != 0) {
               int var10001 = var2 + C * var9 - var7;
               int var12 = var3 + m * var13 - var8;
               int var11 = var10001;
               Graphics var10 = var0;
               var0.setColor(48698);
               var10.fillRect(var11, var12, C, m);
               var10.setColor(21274);
               var10.drawRect(var11, var12, C, m);
            }
         }
      }
   }

   static void a() {
      if (c == 1) {
         if (o > 0) {
            if (t == 0) {
               a(h, d - (k << 1) - (n[2].length / B[2] * m >> 1), (byte)(-d >> 5), (byte)0);
               t = 10;
            }
         }
      } else {
         if (c != 2 && c != 3) {
            c = 1;
         } else {
            c = 0;
            b = 3;
            b();
            a = 0;
         }

         r.u = true;
      }
   }

   static void b() {
      c = 0;
      t = 0;
      u = 0;
      o = 1;
      b = 3;
      if (A == null) {
         a = 0;
      }

      q = 0;
      p = 0;
      w = -1;
      if (A == null) {
         A = new short[40];
      }

      if (z == null) {
         z = new byte[20];
      }

      int var0 = 0;
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      e = B[2] * C;
      if (v == null) {
         v = new short[30];
      } else {
         for (int var5 = 0; var5 < v.length; var5++) {
            v[var5] = 0;
         }
      }

      for (int var6 = 3; var6 > 0; var6--) {
         var0 = B[0] * C;
         var1 = n[0].length / B[0] * m;
         var2 = var0 >> 2;
         var3 = var1;
         var4 = (var2 + var0) * s;
         if ((var3 + var1) * r - 5 <= d - (k << 1) >> 1) {
            break;
         }

         C--;
         m--;
      }

      i = (short)(f - var4 >> 1);
      j = (short)(f - var4 >> 1);
      g = (short)(var2 + var0);
      var0 = 0;

      for (int var8 = 0; var8 < 20; var8++) {
         z[var8] = 1;
         A[var8 << 1] = (short)(0 + j + var8 % s * g + (g >> 1));
         A[(var8 << 1) + 1] = (short)(k + var0 * (var3 + var1) + (var3 + var1 >> 1));
         if ((var8 + 1) % s == 0) {
            var0++;
         }
      }
   }

   static void c() {
      if (c > 0) {
         if (p >= r) {
            p = 0;
            if (Math.abs(q / r) >= 7) {
               w = (byte)(-w);
            }
         }

         int var0 = p * s;
         int var1 = 0;
         int var4 = 0;
         if (u == 0) {
            for (int var5 = 19; var5 >= 0; var5--) {
               if (z[var5] == 0) {
                  var4++;
               }

               if (z[var5] > 0 && h < A[var5 << 1] + (B[0] * C >> 1) && h > A[var5 << 1] - (B[0] * C >> 1)) {
                  int var2 = var5 + s;
                  boolean var3 = false;

                  while (var2 < 19) {
                     if (z[var2] == 1) {
                        var3 = true;
                        break;
                     }

                     var2 += s;
                  }

                  if (!var3 && o == 1) {
                     a(h, A[(var5 << 1) + 1] + (n[0].length / B[0] * m >> 1), (byte)(d >> 5), (byte)1);
                     u = (byte)(20 - a);
                     break;
                  }
               }
            }
         }

         if (var4 == s * r) {
            b();
            c = 0;
            if (++a >= 21) {
               c = 3;
            }
         }

         for (int var10 = var0; var10 < var0 + 5; var10++) {
            A[var10 << 1] = (short)(j + g * var1 + (g >> 1) + (q / r * i >> 3));
            var1++;
         }

         p++;
         q = (short)(q + w);
         int var8 = n[0].length / B[0];

         for (int var9 = 0; var9 < 10; var9++) {
            var1 = var9 * 3;
            if ((v[var1 + 2] & 256) != 0) {
               v[var1 + 1] = (short)(v[var1 + 1] + (byte)v[var1 + 2]);
               if (v[var1 + 1] >= m + 2 + k && v[var1 + 1] <= d - k - m - 1) {
                  for (int var6 = 0; var6 < 20; var6++) {
                     if (z[var6] > 0
                        && v[var1] > A[var6 << 1] - (B[0] * C >> 1)
                        && v[var1] < A[var6 << 1] + (B[0] * C >> 1)
                        && v[var1 + 1] >= A[(var6 << 1) + 1] - (var8 * m >> 1)
                        && v[var1 + 1] <= A[(var6 << 1) + 1] + (var8 * m >> 1)
                        && (byte)v[var1 + 2] < 0) {
                        z[var6] = -3;
                        v[var1 + 2] = 0;
                        break;
                     }
                  }

                  if ((byte)v[var1 + 2] > 0
                     && o > 0
                     && v[var1 + 1] < d - k - m - 1
                     && v[var1 + 1] > d - k - m - 1 - n[2].length / B[2] * m
                     && v[var1] > h - (B[2] * C >> 1)
                     && v[var1] < h + (B[2] * C >> 1)) {
                     o = -30;
                     b--;
                     v[var1 + 2] = 0;
                  }
               } else {
                  v[var1 + 2] = 0;
               }
            }
         }

         if (++y >= 2) {
            y = 0;
         }

         if (t > 0) {
            t--;
         }

         if (u > 0) {
            u--;
         }

         if (o == 0) {
            if (b != 0) {
               o = 1;
               return;
            }

            c = 2;
         }
      }
   }

   static void a(boolean var0) {
      if (o > 0) {
         if (var0) {
            h = h - x;
            if (e > h) {
               h = e;
            }
         } else {
            h = h + x;
            if (f - e < h) {
               h = f - e;
            }
         }
      }
   }

   private static void a(int var0, int var1, byte var2, byte var3) {
      for (int var4 = var3; var4 < 10; var4++) {
         var3 = var4 * 3;
         if ((v[var3 + 2] & 256) == 0) {
            v[var3] = (short)var0;
            v[var3 + 1] = (short)var1;
            v[var3 + 2] = (short)(256 | (short)(var2 & 0xFF));
            return;
         }
      }
   }
}
