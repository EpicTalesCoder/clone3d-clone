public final class y {
   private static byte[][] a = new byte[][]{
      {
            26,
            27,
            28,
            29,
            30,
            31,
            32,
            33,
            34,
            35,
            36,
            37,
            38,
            39,
            40,
            41,
            42,
            0,
            1,
            2,
            3,
            4,
            5,
            6,
            7,
            8,
            9,
            10,
            11,
            12,
            13,
            14,
            15,
            16,
            17,
            18,
            19,
            20,
            22,
            23,
            24,
            25,
            20,
            25
      },
      {
            26,
            27,
            28,
            29,
            30,
            31,
            32,
            33,
            34,
            35,
            36,
            37,
            38,
            39,
            40,
            41,
            42,
            0,
            1,
            2,
            3,
            4,
            5,
            6,
            7,
            8,
            9,
            10,
            11,
            12,
            13,
            14,
            15,
            16,
            17,
            18,
            19,
            20,
            22,
            23,
            24,
            25,
            20,
            25
      },
      {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 34},
      {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
      {0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 3}
   };
   private static byte[][] b = new byte[][]{
      {1, 0, 8, 1, 6, 10, 1, 17, 6, 18, 1, 25, 6, 26, 5, 33, 4, 38, 1, 42, 1, 43},
      {1, 0, 8, 1, 6, 10, 1, 17, 6, 18, 1, 25, 6, 26, 5, 33, 4, 38, 1, 42, 1, 43},
      {1, 0, 8, 1, 1, 10, 8, 11, 1, 20, 8, 21, 5, 30, 1, 35},
      {1, 0, 8, 1, 1, 10, 1, 11},
      {1, 0, 11, 0, 1, 11}
   };

   private static void b(p var0) {
      if (var0.L < 7) {
         var0.L = 0;
         if (var0.P) {
            if (var0.O == 1) {
               var0.L = 3;
            }

            if (var0.O > 1) {
               var0.L = 5;
            }
         }

         if (var0.b[0] != 0 || var0.b[1] != 0 || var0.b[2] != 0) {
            if (var0.F >= 2 && var0.O == 0) {
               var0.L = 1;
            } else {
               var0.L = (byte)(1 + var0.F);
               if (var0.P) {
                  if (var0.O == 1) {
                     var0.L = 4;
                     var0.F = 1;
                  }

                  if (var0.O > 1) {
                     var0.L = 6;
                     var0.F = 1;
                  }
               }
            }
         }
      }

      var0.j++;
      if (var0.j >= b[var0.M][var0.L << 1]) {
         var0.j = 0;
         if (var0.k) {
            if (var0.L == 7) {
               var0.L = 9;
            } else {
               var0.L = 10;
            }

            var0.i = false;
         }
      }

      var0.h = a[var0.M][b[var0.M][(var0.L << 1) + 1] + var0.j];
   }

   static final void a(p var0) {
      if (var0.i) {
         label97: {
            switch (var0.M) {
               case 0:
                  b(var0);
                  return;
               case 1:
                  b(var0);
                  return;
               case 2:
                  if ((var0 = var0).L < 6) {
                     var0.L = 0;
                     if (var0.P) {
                        if (var0.O == 1) {
                           var0.L = 2;
                        }

                        if (var0.O > 1) {
                           var0.L = 4;
                        }
                     }

                     if (var0.b[0] != 0 || var0.b[1] != 0 || var0.b[2] != 0) {
                        if (var0.F >= 2 && var0.O == 0) {
                           var0.L = 1;
                        } else {
                           var0.L = (byte)(1 + var0.F);
                           if (var0.O == 1) {
                              var0.L = 3;
                              var0.F = 1;
                           }

                           if (var0.O > 1) {
                              var0.L = 5;
                              var0.F = 1;
                           }
                        }
                     }
                  }

                  var0.j++;
                  if (var0.j >= b[var0.M][var0.L << 1]) {
                     var0.j = 0;
                     if (var0.k) {
                        var0.L = 7;
                        var0.i = false;
                     }
                  }

                  var0.h = a[var0.M][b[var0.M][(var0.L << 1) + 1] + var0.j];
                  return;
               case 3:
                  if (!(var0 = var0).k) {
                     if (var0.L < 2) {
                        var0.L = 0;
                     }

                     if (var0.b[0] != 0 || var0.b[1] != 0 || var0.b[2] != 0) {
                        var0.L = 1;
                     }
                  }

                  var0.j++;
                  if (var0.j < b[var0.M][var0.L << 1]) {
                     break label97;
                  }

                  var0.j = 0;
                  if (var0.L > 1) {
                     var0.L = 0;
                  }

                  if (!var0.k) {
                     break label97;
                  }

                  var0.L = 7;
                  var0.i = false;
                  break;
               case 4:
                  p var1;
                  (var1 = var0).j++;
                  if (var1.j >= b[var1.M][var1.L << 1]) {
                     var1.j = 0;
                     if (var1.k) {
                        var1.L = 2;
                        var1.i = false;
                     }
                  }

                  var1.h = a[var1.M][b[var1.M][(var1.L << 1) + 1] + var1.j];
            }

            return;
         }

         var0.h = a[var0.M][b[var0.M][(var0.L << 1) + 1] + var0.j];
      }
   }
}
