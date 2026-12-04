import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class i {
   private static int a;
   private static int b;
   private static int c = -100;
   private static int d;
   private static int e;
   private static r f;
   private static boolean g = false;
   private int h;
   private char[] i;
   private static n j;
   private static n k;
   private static n l;
   private static r m;
   private boolean n;
   private int o;
   private int p;
   private Image q;
   private int r;
   private int s;
   private int t;
   private n u;
   private int v;
   private int w;
   private String x;
   private boolean y;
   private boolean z;
   private static String A = "";
   private int B;
   private int C;
   private int D;
   private static int E;
   private static boolean F = false;
   private static boolean G = false;
   private static boolean H = false;
   private static boolean I = false;
   private boolean J;
   private int K;
   private static String L;
   private int M;
   private int N;
   private String O;
   private boolean P;
   private int[] Q;
   private String[] R;
   private int S;
   private static String T = "rnms";
   private static long U = 7L;
   private static long V = 70L;
   private static long W = 20L;
   private boolean X = false;
   private static i Y;
   private static String[] Z;
   private static String[][] aa;
   private boolean ab;
   private static byte[] ac = new byte[256];
   private int ad;
   private int ae;
   private int af;
   private static int ag = 0;
   private static int ah = -1;
   private int ai;
   private int aj;
   private int ak;
   private int al;

   private i(r var1, n var2) {
      this.y = false;
      this.z = false;
      this.s = d / 2;
      this.r = a / 2;
      this.v = 6;
      this.w = 5;
      this.h = 2;
      this.n = false;
      this.ab = false;
      this.aj = 1;
      this.ai = 3;
      this.af = 4;
      this.ad = 1;
      this.J = false;
      this.p = 2;
      this.o = 100;
      this.al = 100;
      m = var1;
      f = var1;
      j = var2;
      l = var2;
      k = var2;
      d = m.getWidth();
      a = m.getHeight();
      e = d >> 1;
      b = a >> 1;
      b();
   }

   private static byte[] a(String var0) {
      int var3 = 0;
      byte[] var4 = new byte[2048];

      try {
         HttpConnection var6;
         InputStream var1 = (var6 = (HttpConnection)Connector.open(var0, 1, true)).openInputStream();

         int var2;
         while ((var2 = var1.read()) != -1) {
            var4[var3] = (byte)var2;
            if (++var3 >= var4.length) {
               byte[] var8 = var4;
               var4 = new byte[var4.length + 1024];
               System.arraycopy(var8, 0, var4, 0, var8.length);
            }
         }

         var1.close();
         var6.close();
         var2 = var3;
         byte[] var7 = new byte[var3];
         System.arraycopy(var4, 0, var7, 0, var2);
         return var7;
      } catch (Exception var5) {
         return null;
      }
   }

   private final String a(String var1, boolean var2, int var3) {
      String var4 = Z[0];
      String var5 = Z[1];
      if (var2) {
         var5 = Z[2];
      }

      String var13 = Z[3];
      String var6 = Z[4];
      String var7 = Z[5];
      String var8 = Z[6];
      var1 = var4 + f(var5 + 10 + var8 + var13 + var1 + var8 + var6 + var3 + var8 + var7 + aa[0][r.p - 1]);
      this.X = true;
      var2 = g;
      g = true;

      try {
         byte[] var11 = a(var1);
         this.X = false;
         g = var2;
         char[] var15 = new char[var11.length];

         for (int var16 = 0; var16 < var15.length; var16++) {
            short var18;
            if ((var18 = var11[var16]) < 0) {
               var18 += 256;
            }

            if (var18 >= 192) {
               var18 += 848;
            }

            var15[var16] = (char)var18;
         }

         var5 = new String(var15);
         boolean var12 = true;

         for (int var17 = 0; var17 < var15.length; var17++) {
            char var20;
            if (((var20 = var15[var17]) < '0' || var20 > '9') && (var20 < 'a' || var20 > 'f') && (var20 < 'A' || var20 > 'F')) {
               if (var20 > 'f' && var20 <= 'z' || var20 > 'F' && var20 <= 'Z' || var20 == ' ') {
                  var12 = false;
                  break;
               }
            } else {
               var12 = true;
            }
         }

         if (var12) {
            var5 = c(var5);
         }

         return var5;
      } catch (Exception var9) {
         this.X = false;
         g = var2;
         return null;
      }
   }

   private final String a(String var1, boolean var2) {
      int[] var3 = new int[10];
      int var4 = 0;

      for (int var5 = 0; var5 < var3.length; var5++) {
         try {
            var3[var5] = r.c(var5);
         } catch (Exception var6) {
         }

         var4 += var3[var5];
      }

      return this.a(var1, var2, var4);
   }

   private final void b(String var1) {
      if (var1 != null) {
         int var2 = var1.length();
         this.i = new char[var2];

         for (int var3 = 0; var3 < var1.length(); var3++) {
            this.i[var3] = var1.charAt(var3);
         }
      }
   }

   public static i a(r var0, n var1) {
      if (Y != null && m != null) {
         return Y;
      }

      i var2 = new i(var0, var1);
      if (Z == null || aa == null) {
         var2 = null;
      }

      Y = var2;
      return var2;
   }

   private static void b() {
      try {
         if (Z == null) {
            Z = o.d.a(o.d.d("rcd"), k, 10000, false);
         }

         if (aa == null) {
            aa = o.d.c("rcd1");
         }
      } catch (Exception var0) {
         Z = null;
         aa = null;
      }
   }

   private String c() {
      String var1 = '\r' + "|" + aa[6][4] + '\r';
      var1 = var1 + '\r';
      String var2 = "";

      try {
         if (aa.length > 7 && aa[7] != null && aa[7].length > 0 && aa[7][0] != null && (var2 = new String(aa[7][r.p])).length() > 2) {
            for (int var3 = 2; var3 < var2.length(); var3++) {
               if (var2.charAt(var3) >= '0' && var2.charAt(var3) <= '9') {
                  var2 = var2.substring(0, var3);
                  break;
               }
            }
         }
      } catch (Exception var13) {
      }

      var1 = var1 + "|" + var2 + '\r' + '\r';
      if (this.n) {
         return var1 + "|" + e() + '\r' + '\r' + L;
      }

      int var18 = e;

      try {
         var18 = (var18 = this.a(null, l, "", 0, 0) - this.af) - l.a("  ");
      } catch (Exception var11) {
      }

      int var16 = var18 - l.a("...");
      int[] var4;
      String[] var5 = new String[(var4 = new int[11]).length];

      for (int var6 = 0; var6 < var4.length; var6++) {
         try {
            var5[var6] = r.e(var6);
         } catch (Exception var10) {
         }

         if (var5[var6] != null) {
            int var7 = 0;
            if (l.a(var5[var6]) > var18) {
               for (int var8 = 0; var8 < var5[var6].length(); var8++) {
                  if ((var7 += l.a(var5[var6].charAt(var8))) >= var16) {
                     var5[var6] = var5[var6].substring(0, var8) + "...";
                     break;
                  }
               }
            }
         }

         try {
            if (var5[var6] == null || var5[var6].length() <= 0) {
               var5[var6] = r.e();
            }
         } catch (Exception var12) {
         }

         if (var5[var6] == null || var5[var6].length() <= 0) {
            var5[var6] = "---";
         }

         try {
            var4[var6] = r.c(var6);
         } catch (Exception var9) {
         }
      }

      for (int var22 = 0; var22 < var4.length; var22++) {
         int var17 = var22;
         if (var22 >= 0) {
            String var19 = var5[var17];
            int var21 = var4[var17];
            String var23 = "" + var21;
            if (var21 < 10000) {
               var23 = "0" + var23;
            }

            if (var21 < 1000) {
               var23 = "0" + var23;
            }

            if (var21 < 100) {
               var23 = "0" + var23;
            }

            if (var21 < 10) {
               var23 = "0" + var23;
            }

            String var20 = var19 + " *" + var23;
            var1 = var1 + var20 + '\r';
            var4[var17] = -1;
         }
      }

      return var1;
   }

   private static byte[] a(String var0, byte[] var1, boolean var2) {
      var2 = false;

      try {
         RecordStore var3;
         if ((var3 = RecordStore.openRecordStore(var0, true)).getNumRecords() == 1) {
            var3.getRecord(1, var1, 0);
            var2 = true;
         }

         var3.closeRecordStore();
      } catch (Exception var4) {
      }

      if (!var2) {
         a(var0, var1);
      }

      return var1;
   }

   private static void a(String var0, byte[] var1) {
      try {
         RecordStore var2;
         if ((var2 = RecordStore.openRecordStore(var0, true)).getNumRecords() == 1) {
            var2.closeRecordStore();
            if (RecordStore.listRecordStores() != null) {
               RecordStore.deleteRecordStore(var0);
            }

            var2 = RecordStore.openRecordStore(var0, true);
         }

         var2.addRecord(var1, 0, var1.length);
         var2.closeRecordStore();
      } catch (Exception var3) {
      }
   }

   private final void d() {
      g = false;
      this.R = null;
      this.P = false;
      E = 0;
      G = false;
      H = false;
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var4 > 0) {
         try {
            var5 = var0.getClipX();
            var6 = var0.getClipY();
            int var7 = var0.getClipWidth();
            int var8 = var0.getClipHeight();
            int var9 = var1;
            int var10 = var2;
            if (var1 < var5) {
               var3 -= var5 - var1;
               var9 = var5;
            }

            if (var2 < var6) {
               var4 -= var6 - var2;
               var10 = var6;
            }

            if (var9 + var3 > var5 + var7) {
               var3 = var5 + var7 - var9;
            }

            if (var10 + var4 > var6 + var8) {
               var4 = var6 + var8 - var10;
            }

            if (var3 > 0 && var4 > 0 && var1 >= -var3) {
               var0.setClip(var9, var10, var3, var4);
               var9 = 0;
               var10 = 0;
               if (var1 != var1 >> 1 << 1 ^ var2 != var2 >> 1 << 1) {
                  var9++;
                  var10++;
               }

               int var11 = var3;
               if (var3 > var4) {
                  var11 = var4;
               }

               var0.setColor(0);

               for (int var17 = var1 + var9; var17 < var1 + var3; var17 += 2) {
                  var0.drawLine(var17, var2, var17 + var11, var2 + var11);
               }

               for (int var13 = var2 + var10; var13 < var2 + var4; var13 += 2) {
                  var0.drawLine(var1, var13, var1 + var11, var13 + var11);
               }
            }

            var0.setClip(var5, var6, var7, var8);
         } catch (Exception var12) {
         }
      }
   }

   private static String c(String var0) {
      if (var0 != null && var0.length() > 0) {
         char[] var1 = new char[var0.length() >> 1];
         byte var2 = 0;
         byte var3 = 1;

         try {
            var2 = (byte)(Z[8].charAt(2) - '0');
            var3 = (byte)(Z[8].charAt(3) - '0');
         } catch (Exception var9) {
         }

         int var4 = 0;

         for (int var5 = 0; var5 < var1.length; var5++) {
            int var6 = var0.charAt(var4);
            char var7 = var0.charAt(++var4);
            var4++;
            int var8 = 0;
            if (var6 >= 48 && var6 <= 57) {
               var8 = var6 - 48;
            }

            if (var6 >= 97 && var6 <= 102) {
               var8 = var6 + 10 - 97;
            }

            if (var6 >= 65 && var6 <= 70) {
               var8 = var6 + 10 - 65;
            }

            var6 = 0;
            if (var7 >= '0' && var7 <= '9') {
               var6 = var7 - '0';
            }

            if (var7 >= 'a' && var7 <= 'f') {
               var6 = var7 + '\n' - 97;
            }

            if (var7 >= 'A' && var7 <= 'F') {
               var6 = var7 + '\n' - 65;
            }

            short var12;
            if ((var12 = (byte)((byte)((var8 << 4) + var6) ^ var2)) < 0) {
               var12 += 256;
            }

            var1[var5] = (char)var12;
            var2 += var3;
            if (var1[var5] >= 192) {
               var1[var5] = (char)(var1[var5] + 848);
            }
         }

         return new String(var1);
      } else {
         return "";
      }
   }

   private final char b(int var1) {
      if (var1 < this.i.length) {
         return this.i[var1];
      } else {
         return (char)(var1 == this.i.length ? ' ' : '<');
      }
   }

   private final int a(Graphics var1, String var2, int var3, boolean var4) {
      int var5;
      if ((var5 = this.u.a(var2)) < d / 3) {
         var5 = d / 3;
      }

      int var6 = d - var5 >> 1;
      int var7 = 1;
      int var8 = this.u.b() - this.u.c + 2;
      var8++;
      if (var4) {
         var1.setColor(0);
         var1.setClip(0, 0, d, a);
         var7 = var8 + 2 - (this.u.b() - this.u.c) >> 1;
         var1.fillRect(var6 - 5, var3, var5 + 10 - 1, var8 + 2);
         var1.setColor(0);
         var1.drawRect(var6 - 5 - 1, var3 - 1, var5 + 10 - 1 - 1 + 2, var8 + 2 - 1 + 2);
         var1.drawRect(var6 - 5 - 3, var3 - 3, var5 + 10 - 1 - 1 + 6, var8 + 2 - 1 + 6);
         var1.setColor(0, 190, 58);
         var1.drawRect(var6 - 5 - 2, var3 - 2, var5 + 10 - 1 - 1 + 4, var8 + 2 - 1 + 4);
      } else {
         r.a(var1, 0, 0, d, var3 + 1 + (this.u.b() - this.u.c) + 1 + var3, 0, 128);
      }

      var1.setColor(255, 255, 255);
      k.a(var1, var2, d - this.u.a(var2) >> 1, var3 + var7, 20);
      return var3 + var8 + 4;
   }

   private final void a(boolean var1, String var2) {
      this.s = d - 4 - (d >> 4);
      this.r = a - 4 - (a >> 4);
      this.u = k;
      this.z = false;
      this.y = true;
      if (this.z) {
         this.B = 48;
         this.t = 57;
         this.b(Z[9]);
         this.x = aa[6][0];
         this.B = 0;
         this.t = this.B + this.i.length - 1;
      } else {
         this.x = aa[6][1];
         this.B = 65;
         this.t = 90;
         this.b(Z[7]);
         this.B = 0;
         this.t = this.B + this.i.length - 1;
      }

      var1 = this.t - this.B + this.h + 1;
      int var6 = var1;
      int var3 = 0;
      int var4 = 0;

      while (var4 * var4 <= var6) {
         var3 = var4++;
      }

      this.v = var3;
      if (this.v <= 0) {
         this.v = 1;
      }

      int var7 = this.u.a('W') + 2;
      if (this.v * var7 > this.s) {
         this.v = this.s / var7;
      }

      if (this.v <= 0) {
         this.v = 1;
      }

      this.w = var1 / this.v;
      this.v = (this.s * this.v << 1) / (this.s + this.r);
      this.w = (this.r * this.w << 1) / (this.s + this.r);
      if (this.v <= 0) {
         this.v = 1;
      }

      if (this.w <= 0) {
         this.w = 1;
      }

      for (int var8 = 0; var8 < 3; var8++) {
         if (this.w > 1) {
            this.v++;
            this.w--;
         }
      }

      while (this.v * this.w > var1 & this.w > 1) {
         this.w--;
      }

      while (this.v * this.w < var1) {
         this.w++;
      }

      this.C = 0;
      this.D = 0;
      A = "";
      E = 0;
      this.h();
   }

   protected static final boolean a(int var0) {
      if (g()) {
         E = var0;
         G = false;
         U = 0L;
         I = true;
         F = true;
         return true;
      } else {
         return false;
      }
   }

   protected static final boolean a() {
      if (g() && F) {
         if (G) {
            E = 0;
         } else {
            H = true;
         }

         U = 0L;
         I = false;
         return true;
      } else {
         return false;
      }
   }

   private static String e() {
      int var0 = r.p - 1;
      var0 = 64 + var0 * 64;
      byte[] var2 = ac;
      String var1 = T;
      byte[] var7 = ac = a(T, var2, true);
      int var8 = 64;

      for (int var3 = 0; var3 < 64; var3++) {
         if (var7[var0 + var3] == 0) {
            var8 = var3;
            break;
         }
      }

      if (var8 <= 0) {
         return null;
      }

      char[] var9 = new char[var8];

      for (int var4 = 0; var4 < var8; var4++) {
         short var5;
         if ((var5 = var7[var0 + var4]) < 0) {
            var5 += 256;
         }

         if (var5 >= 192) {
            var5 += 848;
         }

         var9[var4] = (char)var5;
      }

      return new String(var9);
   }

   public static boolean a(Graphics var0) {
      if (g()) {
         try {
            if (Y.X) {
               var0.setClip(0, 0, d, a);
               var0.setColor(0);
               var0.fillRect(0, 0, d, a);
               if (Y.q != null) {
                  var0.drawImage(Y.q, e, b, 3);
               }

               var0.setClip(0, 0, d, a);
               int var29 = j.b();
               if (Y.q != null) {
                  int var31 = var29 + 4;
                  r.a(var0, 0, b - (var31 >> 1), d, var31, 0, 128);
               }

               j.a(var0, aa[6][5], e, b - (var29 >> 1), 17);
               return true;
            }

            if (Y.P) {
               Graphics var2 = var0;
               i var1 = Y;

               try {
                  if (var2 != null) {
                     if (var1.q == null || var1.q.getWidth() < d || var1.q.getHeight() < a) {
                        var2.setColor(0);
                        var2.fillRect(0, 0, d, a);
                     }

                     if (var1.q != null) {
                        var2.drawImage(var1.q, e, b, 3);
                     }
                  }
               } catch (Exception var21) {
               }

               var2.setClip(0, 0, d, a);
               n var3 = l;

               try {
                  int var4 = ag;
                  int var5 = a;
                  if (c > 0) {
                     var5 = c;
                  }

                  label248:
                  if (c != 0) {
                     if (var4 + var5 > a) {
                        var5 = a - var4;
                     }

                     int var6 = d - var1.ai - var1.aj - 1;
                     int var8 = var3.b() + 1;
                     int var9 = var3.b() - var3.c + 2 + 3;
                     int var10 = var5;
                     var1.J = true;
                     int var11 = var1.R.length - 1;
                     var9++;
                     var1.o = var5 - var9 * 2;
                     var1.al = var1.o;
                     int var13 = var5;
                     if (var2 != null) {
                        var2.setClip(0, 0, d, a);
                        int var14 = var13;
                        int var15 = var13 - var1.ak;
                        if (var1.q != null) {
                           if (j()) {
                              r.a(var2, 0, ag + (var5 - var15 >> 1), d, var15, 0, 128);
                           } else {
                              a(var2, 0, ag + (var5 - var15 >> 1), d, var15, 0, 128);
                           }
                        }

                        var1.ak -= var14 >> 3;
                        if (var1.ak > 0) {
                           break label248;
                        }

                        var1.ak = 0;
                        var1.al = var1.o;
                        var1.ak = 0;
                     }

                     int var69 = var13;
                     var2.setClip(0, var4 + var9, d, var5 - var9 * 2);
                     int var72 = var1.ae - var69;
                     var1.ad = 1;
                     if (var72 >= var8) {
                        int var16 = var72 / var8;
                        var72 -= var16 * var8;
                        var1.ad += var16;
                     }

                     var4 -= var72;
                     if (var69 > 0) {
                        var1.J = var1.ad >= var1.R.length;
                     }

                     int var17 = 0;

                     for (int var12 = var1.ad; var12 < var1.R.length; var12++) {
                        int var7 = var1.af;
                        if (var2 != null) {
                           int var76 = 0;

                           try {
                              var76 = var1.R[var12].charAt(0);
                           } catch (Exception var19) {
                           }

                           boolean var73 = true;
                           switch (var76) {
                              case 47:
                                 var7 = var6 - 1;
                                 var73 = false;
                                 break;
                              case 124:
                                 var7 = (var6 - k.a(var1.R[var12]) >> 1) + var1.af;
                                 var73 = false;
                           }

                           if (var1.Q != null && var17 < var1.Q.length) {
                              while (var17 < var1.Q.length && var12 > var1.Q[var17]) {
                                 var17++;
                              }

                              if (var17 < var1.Q.length && var12 == var1.Q[var17]) {
                                 var2.setColor(255, 255, 255);
                                 var76 = var1.af >> 1;
                                 var2.fillRect(var76, var4 - 1, d - var76 * 2, var3.b() - var3.c + 2);
                                 var17++;
                              }
                           }

                           if (var73) {
                              if (var1.S == 8) {
                                 var1.a(var2, var3, var1.R[var12], var7, var4);
                              } else {
                                 var3.a(var2, var1.R[var12], var7, var4, 20);
                              }
                           } else {
                              var3.a(var2, var1.R[var12], 1, var1.R[var12].length() - 1, var7, var4, 20);
                           }
                        }

                        if ((var4 += var8) >= ag + var10) {
                           var1.J = false;
                           break;
                        }
                     }

                     var2.setClip(0, 0, d, a);
                     int var64 = var1.ae;
                     var9 = ag + (var5 - var1.o >> 1);
                     var72 = var11 * var8;
                     boolean var78 = false;
                     if (var72 <= 0) {
                        var72 = 1;
                        var78 = true;
                     }

                     if ((var8 = var1.o * var13 / var72) > var1.o >> 3) {
                        var8 = var1.o >> 3;
                     }

                     if (var8 < var1.p) {
                        var8 = var1.p;
                     }

                     if (var8 > var1.o) {
                        var8 = var1.o;
                     }

                     if ((var10 = var72 - var13 + var69 * 2) <= 0) {
                        var10 = 1;
                        var78 = true;
                     }

                     var10 = (var4 = var1.al - var8) * var64 / var10;
                     if (var78) {
                        var8 = var1.o;
                        var10 = 0;
                     }

                     if (var10 < 0) {
                        var10 = 0;
                     }

                     if (var10 > var4) {
                        var10 = var4;
                     }

                     if (var1.S != 2) {
                        var2.setColor(255, 255, 255);
                        var2.fillRect(d - var1.ai - var1.aj, var9, var1.ai - 1, var1.o - 1);
                        var2.setColor(0);
                        var2.drawRect(d - var1.ai - var1.aj, var9, var1.ai - 1, var1.o - 1);
                        var2.setColor(0, 255, 0);
                        var2.fillRect(d - var1.ai - var1.aj, var9 + var10 + 1, var1.ai, var8 - 2);
                        var2.setColor(0);
                        var2.fillRect(d - var1.ai - var1.aj + 1, var9 + var10 + 1 + 1, var1.ai - 1 - 1, var8 - 2 - 2);
                     }
                  }
               } catch (Exception var20) {
               }
            }

            if (Y.y) {
               Graphics var30 = var0;
               i var28 = Y;
               boolean var23 = true;
               Graphics var32 = var30;
               i var24 = Y;
               var32.setClip(0, 0, d, a);
               var32.setColor(0);
               if (var24.q != null) {
                  var32.drawImage(var24.q, 0, 0, 20);
               } else {
                  var32.fillRect(0, 0, d, a);
               }

               boolean var10000 = false;
               int var33 = k.b();

               try {
                  String var38 = aa[6][3];
                  String var43 = aa[6][2];
                  k.a(var30, var43, 4, a - var33 - 3, 20);
                  k.a(var30, var38, d - var28.u.a(var38) - 3, a - var33 - 3, 20);
               } catch (Exception var18) {
               }

               var30.setClip(0, 0, d, a);
               int var34 = var28.s;
               int var39 = var28.r;
               int var44 = var28.B;
               int var45 = var28.u.a('Щ');
               int var47 = var28.u.b() - var28.u.c + 2;
               var45++;
               if (a < 176) {
                  var47++;
               }

               int var49 = var47 + var47 + var47 + 4 + 4;
               int var55 = (var34 - 8 - var45) / var28.v;
               int var60 = (var39 - var49 - var47 - 4 - var47) / var28.w;
               int var25 = var47;
               if (var45 < var55) {
                  var45 = var55;
               }

               if (var47 < var60) {
                  var47 = var60;
               }

               int var63 = d - var28.v * var45 >> 1;
               int var65;
               if ((var65 = var49 + (a - var49 - var47 - 4 - var28.w * var47 >> 1)) < var49) {
                  var65 = var49;
               }

               int var35 = var45 >> 1;
               var55 = 1;
               int var67 = var47 - var25 >> 1;
               if (1 < var67) {
                  var55 = var67;
               }

               int var70 = var28.v * var45;
               int var75 = var28.w * var47 + var55;
               int var79 = var63;
               var39 = var65;
               int var81;
               if ((var81 = var65 - 3 >> 1) < 1 + k.b() + 5) {
                  var81 = 1 + k.b() + 5;
               }

               if (var39 < var81 + 2) {
                  var39 = var81 + 2;
               }

               var28.a(var30, var28.x, 1, false);
               var49 = var28.a(var30, A, var81, true);
               var30.setClip(0, 0, d, a);
               var79 -= var35;
               var70 += var35 + var35;
               if ((var39 = var39 - (var55 >> 1)) < var49 + 5) {
                  var39 = var49 + 5;
               }

               var60 = var49 + (a - var49 - var25 - 2 - var75 >> 1);
               if (var39 < var60) {
                  var39 = var60;
               }

               var65 = var39 + (var55 >> 1);
               if (j()) {
                  r.a(var30, var79, var39, var70, var75, 0, 128);
               } else {
                  a(var30, var79, var39, var70, var75, 0, 128);
               }

               var30.setColor(0, 190, 58);
               var30.drawRect(var79, var39, var70 - 1, var75 - 1);
               var30.setClip(0, 0, d, a);

               for (int var42 = 0; var42 < var28.w; var42++) {
                  for (int var62 = 0; var62 < var28.v; var62++) {
                     if (var62 == var28.C & var42 == var28.D) {
                        var30.setColor(0, 209, 27);
                        int var26 = var63 + var62 * var45;
                        var49 = var65 + var42 * var47;
                        var55 = var45;
                        var67 = var47;
                        var30.setColor(31, 0, 0);
                        var30.drawRect(var26, var49, var55 - 1, var67 - 1);
                        var30.setColor(255, 234, 0);
                        var30.drawRect(var26 + 1, var49 + 1, var55 - 1 - 2, var67 - 1 - 2);
                     }

                     char var27;
                     if ((var27 = var28.b(var44)) == '<') {
                        var27 = 'C';
                     }

                     var49 = k.b() - k.c;
                     k.a(var30, var27, var63 + var62 * var45 + (var35 + k.a(var27) - k.a(var27) >> 1), var65 + var42 * var47 + (var47 - var49 >> 1) + var49);
                     if (++var44 > var28.t + 2) {
                        break;
                     }
                  }
               }
            }
         } catch (Exception var22) {
         }

         return true;
      } else {
         return false;
      }
   }

   private final int a(Graphics var1, n var2, String var3, int var4, int var5) {
      var4 = var4;
      var5 = var5 + var2.b() - var2.c;
      int var6 = var3.length();
      int var7 = 0;
      boolean[] var8 = new boolean[]{true};
      int[] var9 = new int[]{var2.a("28. "), d >> 1};
      char[] var10 = new char[]{' ', '*'};
      int var11 = 0;

      for (char var12 = '0'; var12 <= '9'; var12++) {
         if (var11 < var2.a(var12)) {
            var11 = var2.a(var12);
         }
      }

      if (var11 < var2.a('-')) {
         var11 = var2.a('-');
      }

      int var17 = d - this.af - this.ai - this.aj - 1 - var11 * 5 - 2;
      if (var1 == null) {
         return var17;
      }

      boolean var13 = false;

      for (int var14 = 0; var14 < var6 + 0; var14++) {
         if (var3.charAt(var14) == '*') {
            if (var4 < var17) {
               var4 = var17;
            }

            var14++;
            var13 = true;
         }

         if (var13) {
            var2.a(var1, var3.charAt(var14), var4 + (var11 - var2.a(var3.charAt(var14)) >> 1), var5);
            var4 += var11;
         } else {
            var4 += var2.a(var1, var3.charAt(var14), var4, var5);
         }

         if (var7 < var8.length && var3.charAt(var14) == var10[var7]) {
            if (var9[var7] > 0 && var4 < var9[var7]) {
               var4 = var9[var7];
            }

            while (var14 + 1 < var3.length() && var3.charAt(var14 + 1) == ' ') {
               var14++;
            }

            var7++;
         }
      }

      return var17;
   }

   private void f() {
      i var1 = this;
      boolean var2 = false;
      String var3 = null;

      try {
         if (var1.S == 8) {
            var3 = var1.c();
         } else if (var1.S == 9) {
            var3 = var1.O;
         }

         if (var3 == null) {
            var2 = true;
         } else if (var3.length() <= 0) {
            var2 = true;
         }
      } catch (Exception var10) {
         var2 = true;
      }

      if (!var2) {
         var1.R = o.d.a(var3, l, d - 2 * var1.af - var1.ai - var1.aj - 1, true);
         var1.ad = 1;
         var1.ae = 0;
         var1.P = true;
         E = 0;
         G = false;
         H = false;
         var1.Q = null;
         if (var1.S == 8 && var1.n) {
            try {
               String var12;
               if ((var12 = e()) != null && var12.length() > 0) {
                  var1.Q = new int[2];

                  for (int var13 = 0; var13 < var1.Q.length; var13++) {
                     var1.Q[var13] = -1;
                  }

                  int var14 = 0;

                  for (int var4 = 0; var4 < var1.R.length; var4++) {
                     String var5;
                     String var10001;
                     if ((var5 = var5 = var1.R[var4]) != null && var5.length() > 0) {
                        char var7;
                        if ((var7 = var5.charAt(0)) == '/' | var7 == '|') {
                           var10001 = var5.substring(1, var5.length());
                        } else {
                           boolean var6 = false;
                           int var8 = var5.length();

                           for (int var9 = var5.length() - 1; var9 >= 0; var9--) {
                              if (var5.charAt(var9) == '*') {
                                 var8 = var9;
                                 if (var9 > 0 && var5.charAt(var9 - 1) == ' ') {
                                    var8 = var9 - 1;
                                 }
                                 break;
                              }
                           }

                           int var19 = 0;

                           while (true) {
                              if (var19 >= var8) {
                                 var10001 = var5;
                                 break;
                              }

                              if (var5.charAt(var19) == ' ') {
                                 var6 = true;
                              } else if (var6) {
                                 var10001 = var5.substring(var19, var8);
                                 break;
                              }

                              var19++;
                           }
                        }
                     } else {
                        var10001 = var5;
                     }

                     String var17 = var10001;
                     var5 = var12;
                     boolean var10000;
                     if (var12 != null && var17 != null) {
                        if (var5.length() != var17.length()) {
                           var10000 = false;
                        } else {
                           label173: {
                              for (int var18 = 0; var18 < var5.length(); var18++) {
                                 if (var5.charAt(var18) != var17.charAt(var18)) {
                                    var10000 = false;
                                    break label173;
                                 }
                              }

                              var10000 = true;
                           }
                        }
                     } else {
                        var10000 = var5 == null && var17 == null;
                     }

                     if (var10000) {
                        var1.Q[var14] = var4;
                        if (++var14 >= var1.Q.length) {
                           break;
                        }
                     }
                  }
               }
            } catch (Exception var11) {
            }
         }

         var1.ak = b;
      }
   }

   private static boolean g() {
      return g && Y != null;
   }

   private final void h() {
      if (f != null) {
         try {
            long var1 = System.currentTimeMillis();
            boolean var3 = g;
            g = true;

            try {
               f.repaint();
               f.serviceRepaints();
            } catch (Exception var10) {
            }

            g = var3;
            long var6 = System.currentTimeMillis() - var1;
            long var8 = 64L;
            if (this.P) {
               var8 = 47L;
            }

            if (var6 < var8) {
               Thread.sleep(var8 - var6);
            }

            if (this.P) {
               var6 = System.currentTimeMillis() - var1;
               this.N = (int)(var6 * l.b() / 50L);
               this.M = (int)(var6 * l.b() / 350L);
               if (this.M <= 0) {
                  this.M = 1;
               }

               if (this.M > l.b()) {
                  this.M = l.b();
               }

               if (this.N <= 0) {
                  this.N = 1;
               }

               if (this.ak > 0) {
                  return;
               }

               int var12 = this.M;
               if (E != 0) {
                  var12 = 0;
                  switch (E) {
                     case -2:
                     case 56:
                        var12 = this.N;
                        break;
                     case -1:
                     case 50:
                        var12 = -this.N;
                  }
               }

               if (this.K != var12) {
                  int var2;
                  if ((var2 = Math.abs(this.K - var12)) > 1) {
                     var2 = 1;
                  }

                  if (this.K < var12) {
                     this.K += var2;
                  } else {
                     this.K -= var2;
                  }
               }

               if (this.K < 0) {
                  if (this.ae > 0) {
                     this.ae = this.ae + this.K;
                  }

                  if (this.ae < 0) {
                     this.ae = 0;
                  }

                  return;
               }

               if (!this.J) {
                  this.ae = this.ae + this.K;
                  return;
               }

               this.ae = 0;
            }

            return;
         } catch (Exception var11) {
         }
      }
   }

   private void i() {
      g = true;
      E = 0;
      H = false;
      F = false;
      long var1 = 0L;

      while (g) {
         try {
            if (E != 0) {
               long var3;
               if ((var3 = System.currentTimeMillis() - var1) >= U * 3L) {
                  U = 0L;
               } else {
                  U = (U * 3L - var3) / 3L;
               }

               if (!this.P) {
                  for (int var12 = 0; var12 < U; var12++) {
                     try {
                        Thread.sleep(3L);
                     } catch (Exception var10) {
                     }

                     if (E == 0 || I) {
                        break;
                     }
                  }
               }

               if (E != 0) {
                  i var13 = this;
                  i var4 = this;
                  G = true;
                  if (var4.P) {
                     var4 = var4;
                     switch (E) {
                        case -7:
                        case -2:
                        case -1:
                        case 50:
                        case 56:
                        default:
                           break;
                        case -6:
                        case -5:
                        case 53:
                           var4.d();
                           break;
                        case 35:
                           if (var4.S != 1) {
                           }
                     }
                  } else if (var4.y) {
                     var4 = var4;
                     int var5 = 0;
                     boolean var6 = false;
                     int var7 = 0;
                     boolean var8 = false;
                     switch (E) {
                        case -4:
                        case 54:
                           var4.C++;
                           var6 = true;
                           break;
                        case -3:
                        case 52:
                           var4.C--;
                           var5 = 1;
                           break;
                        case -2:
                        case 56:
                           var4.D++;
                           var8 = true;
                           break;
                        case -1:
                        case 50:
                           var4.D--;
                           var7 = 1;
                     }

                     if (var4.C < 0) {
                        var4.C = var4.v - 1;
                     }

                     if (var4.C >= var4.v) {
                        var4.C = 0;
                     }

                     if (var4.D < 0) {
                        var4.D = var4.w - 1;
                     }

                     if (var4.D >= var4.w) {
                        var4.D = 0;
                     }

                     int var9;
                     if ((var9 = var4.B + var4.C + var4.v * var4.D) > var4.t + var4.h) {
                        if (var6) {
                           var4.C = 0;
                        }

                        if (var8) {
                           var4.D = 0;
                        }

                        if (var7) {
                           var4.D = var4.w - 2;
                        }

                        if (var5) {
                           var4.C = var4.t - var4.B + var4.h - var4.v * (var4.w - 1);
                        }
                     }

                     if (E == 53 || E == -6 || E == -5) {
                        if (var9 > var4.t && var4.b(var9) != ' ') {
                           if (A != null && A.length() > 0) {
                              A = A.substring(0, A.length() - 1);
                           }
                        } else if (!var4.z & A.length() > 0 || var4.b(var9) != ' ') {
                           var5 = var4.s;
                           if (A != null && A.length() > 0 && (k.a(A + "  ") > var5 || A.length() >= 22)) {
                              A = A.substring(0, A.length() - 1);
                           }

                           A = A + var4.b(var9);
                        }
                     }

                     if (E == -7 || E == 35) {
                        while (A.length() > 0 && A.charAt(A.length() - 1) == ' ') {
                           A = A.substring(0, A.length() - 1);
                        }

                        if (A.length() > 0) {
                           i var16;
                           (var16 = var4).y = false;
                           E = 0;
                           if (var16.n) {
                              var4 = var16;
                              String var19 = A;
                              String var20 = var4.a(var19, true);
                              if ((var7 = var4.g(var20)) == 0) {
                                 d(var19);
                                 L = h(var20);
                                 var4.n = true;
                                 var4.S = 8;
                                 var4.f();
                                 var4.h();
                              } else {
                                 if (var7 == 1) {
                                    var4.O = '\r' + aa[4][0];
                                 } else {
                                    var4.O = '\r' + aa[5][0];
                                 }

                                 var4.S = 9;
                                 var4.f();
                                 var4.h();
                              }
                           } else {
                              var16.d();
                           }
                        }
                     }
                  }

                  switch (E) {
                     case -7:
                     case -6:
                     case -5:
                     case 35:
                     case 53:
                        E = 0;
                  }

                  if (H || !var13.P) {
                     E = 0;
                     H = false;
                     U = 0L;
                  }
               }

               U = W;
               if (I) {
                  I = false;
                  U = V;
               }

               var1 = System.currentTimeMillis();
            }

            if (g) {
               this.h();
            }

            Thread.sleep(3L);
         } catch (Exception var11) {
         }
      }

      r.a = null;
      this.R = null;
      this.q = null;
      g = false;
   }

   static void a(Image var0) {
      if (Y != null) {
         Y.q = null;
         i var4 = Y;
         b();
         if (Z != null) {
            var4.n = true;
            String var1 = "";

            try {
               var1 = e();
            } catch (Exception var3) {
            }

            if (var1 != null && var1.length() > 0) {
               var1 = var4.a(var1, false);
               int var2;
               if ((var2 = var4.g(var1)) == 0) {
                  L = h(var1);
                  var4.n = true;
                  var4.S = 8;
                  var4.f();
                  var4.h();
               } else {
                  if (var2 == 1) {
                     var4.O = '\r' + aa[4][0];
                  } else {
                     var4.O = '\r' + aa[5][0];
                  }

                  var4.S = 9;
                  var4.f();
                  var4.h();
                  if (var2 == 1) {
                     d("");
                  }
               }
            } else {
               var4.a(false, null);
            }
         }

         Y.i();
      }
   }

   static void b(Image var0) {
      if (Y != null) {
         Y.q = null;
         Y.n = false;
         Y.S = 8;
         Y.f();
         Y.i();
      }
   }

   private static void d(String var0) {
      int var1 = r.p - 1;
      var0 = var0;
      var1 = 64 + var1 * 64;
      byte[] var2 = ac;

      for (int var3 = 0; var3 < 64; var3++) {
         if (var3 < var0.length()) {
            char var4;
            if ((var4 = var0.charAt(var3)) >= 848) {
               var4 -= 848;
            }

            var2[var1 + var3] = (byte)var4;
         } else {
            var2[var1 + var3] = 0;
         }
      }

      ac = var2;
      a(T, ac);
   }

   static final void a(int var0, int var1) {
      ag = 0;
      c = 320;
   }

   private static String e(String var0) {
      try {
         char[] var1 = new char[var0.length()];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = var0.charAt(var2);
            if (var1[var2] >= 'a' && var1[var2] <= 'z') {
               var1[var2] = (char)(var1[var2] - 'a' + 65);
            }
         }

         return new String(var1);
      } catch (Exception var3) {
         return var0;
      }
   }

   private static String f(String var0) {
      if (var0 != null && var0.length() > 0) {
         char[] var1 = new char[var0.length() << 1];
         byte var2 = 0;
         byte var3 = 1;

         try {
            var2 = (byte)(Z[8].charAt(0) - '0');
            var3 = (byte)(Z[8].charAt(1) - '0');
         } catch (Exception var8) {
         }

         int var4 = 0;

         for (int var5 = 0; var5 < var0.length(); var5++) {
            char var6;
            if ((var6 = var0.charAt(var5)) >= 848) {
               var6 -= 848;
            }

            if (var6 > 255) {
               var6 = 255;
            }

            short var10;
            if ((var10 = (byte)((byte)var6 ^ var2)) < 0) {
               var10 += 256;
            }

            var2 += var3;
            int var7 = var10 >> 4;
            var6 = var10 - (var7 << 4);
            if (var7 < 10) {
               var1[var4] = (char)(var7 + 48);
            } else {
               var1[var4] = (char)(65 + (var7 - 10));
            }

            var4++;
            if (var6 < 10) {
               var1[var4] = (char)(var6 + 48);
            } else {
               var1[var4] = (char)(65 + (var6 - 10));
            }

            var4++;
         }

         return new String(var1);
      } else {
         return "";
      }
   }

   private static boolean j() {
      if (ah < 0) {
         ah = 0;

         try {
            Image var0;
            Graphics var1;
            (var1 = (var0 = Image.createImage(1, 1)).getGraphics()).setColor(16777215);
            var1.fillRect(0, 0, 1, 1);
            r.a(var1, 0, 0, 1, 1, 0, 127);
            int[] var4 = new int[1];
            var0.getRGB(var4, 0, 1, 0, 0, 1, 1);
            int var3;
            if ((var3 = var4[0] & 0xFF) > 96 && var3 < 160) {
               ah = 1;
            }
         } catch (Exception var2) {
         }
      }

      return ah > 0;
   }

   private final int g(String var1) {
      try {
         if (var1 != null && var1.length() > 0) {
            var1 = e(var1);
            String[] var2 = aa[1];

            for (int var3 = 0; var3 < var2.length; var3++) {
               String var4 = var2[var3];
               boolean var5 = true;

               for (int var6 = 0; var6 < var4.length(); var6++) {
                  if (var6 >= var1.length() || var1.charAt(var6) != var4.charAt(var6)) {
                     var5 = false;
                     break;
                  }
               }

               if (var5) {
                  if (var3 == 0) {
                     return 0;
                  }

                  if (var3 == 1) {
                     try {
                        int var16 = var4.length();

                        for (int var11 = var4.length(); var11 < var1.length(); var11++) {
                           if (var1.charAt(var11) >= 'A' && var1.charAt(var11) <= 'Z') {
                              var16 = var11;
                              break;
                           }
                        }

                        var2 = aa[2];

                        for (int var13 = 0; var13 < var2.length; var13++) {
                           var4 = var2[var13];
                           var5 = true;

                           for (int var7 = 0; var7 < var4.length(); var7++) {
                              if (var7 + var16 >= var1.length() || var1.charAt(var7 + var16) != var4.charAt(var7)) {
                                 var5 = false;
                                 break;
                              }
                           }

                           if (var5) {
                              return var13 + 1;
                           }
                        }

                        return 10;
                     } catch (Exception var8) {
                        return 20;
                     }
                  }
               }
            }

            return 0;
         } else {
            return -1;
         }
      } catch (Exception var9) {
         return -1;
      }
   }

   private static String h(String var0) {
      try {
         char[] var1 = new char[var0.length()];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = var0.charAt(var2);
            if (var1[var2] == '/') {
               var1[var2] = '\r';
            }
         }

         return new String(var1);
      } catch (Exception var3) {
         return "";
      }
   }
}
