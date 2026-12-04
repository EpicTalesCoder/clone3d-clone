import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class o {
   static byte[] a = new byte[o.g];
   private static int[] f = new int[]{1668246830, 1852795753, 1630432617, 1680766313, 776369516, 1816355182, 1986097920};
   private static int g = r.w;
   private static int[] h = new int[]{779120231};
   static boolean b = true;
   static boolean c = false;
   private static String i = r.z;
   public static o d;
   static int e = 100;

   static final Image a(String var0) {
      byte[] var7 = d.b(var0, -1);

      try {
         return Image.createImage(var7, 0, var7.length);
      } catch (Exception var6) {
         try {
            return Image.createImage(a(var7, e), 0, var7.length);
         } catch (Exception var5) {
            a(var7, e);
            int var2 = var7[2] - 3;
            byte[] var1 = var7;
            int var3 = var7.length;
            byte var4 = (byte)var2;

            for (int var8 = 0; var8 < var3; var8++) {
               var1[var8] ^= var4;
               var4++;
            }

            return Image.createImage(var1, 3, var7.length - 3);
         }
      }
   }

   private static byte[] a(String var0, byte[] var1) {
      boolean var2 = false;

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
         r.m = true;
         var1 = var1;
         b(var0, var1);
      }

      return var1;
   }

   private static final void b(String var0, byte[] var1) {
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

   private static byte[] a(byte[] var0, int var1) {
      int var2 = var0.length;

      for (int var3 = 0; var3 < var2; var3++) {
         var0[var3] = (byte)(var0[var3] ^ var1);
         if (++var1 > 255) {
            var1 = 0;
         }
      }

      return var0;
   }

   private static String e(String var0) {
      try {
         if (var0.length() > 0) {
            if (var0.charAt(0) != '/') {
               var0 = new String('/' + var0);
            }
         } else {
            var0 = new String('/' + var0);
         }

         boolean var1 = true;

         for (int var2 = 0; var2 < var0.length(); var2++) {
            if (var0.charAt(var2) == '.') {
               var1 = false;
            }
         }

         if (var1) {
            var0 = var0 + a(h);
         }
      } catch (Exception var3) {
      }

      return var0;
   }

   static final void a() {
      if (b) {
         a = a(i, a);
      }

      b = false;
      byte[] var0 = a;
      a = a;
   }

   static final void b() {
      byte[] var0 = a;
      a = a;
      if (c) {
         b(i, a);
      }

      c = false;
   }

   protected final int b(String var1) {
      var1 = e(var1);
      int var2 = 0;
      int var3 = -1;

      try {
         InputStream var6;
         if ((var6 = this.getClass().getResourceAsStream(var1)) == null) {
            return -1;
         }

         while (var2 != -1) {
            var2 = var6.read();
            var3++;
         }

         var6.close();
      } catch (Exception var4) {
         var3 = -1;
      }

      return var3;
   }

   public static final String a(int[] var0) {
      String var1 = new String();

      for (int var5 = 0; var5 < var0.length; var5++) {
         long var3;
         if ((var3 = var0[var5]) < 0L) {
            var3 += 4294967296L;
         }

         var1 = var1 + (char)((var3 & 4278190080L) >> 24);
         byte var2;
         if ((var2 = (byte)((var3 & 16711680L) >> 16)) == 0) {
            break;
         }

         var1 = var1 + (char)var2;
         if ((var2 = (byte)((var3 & 65280L) >> 8)) == 0) {
            break;
         }

         var1 = var1 + (char)var2;
         if ((var2 = (byte)(var3 & 255L)) == 0) {
            break;
         }

         var1 = var1 + (char)var2;
      }

      return var1;
   }

   public final String[][] c(String var1) {
      return this.a(var1, 61);
   }

   public final String[][] a(String var1, int var2) {
      String var12 = var1;
      String[] var11;
      String[][] var13 = new String[(var11 = a(this.a(var12, ' '), null, 0, false, false)).length][];

      for (int var3 = 0; var3 < var13.length; var3++) {
         if (var11[var3] != null) {
            String var4;
            int var5;
            if ((var5 = (var4 = var11[var3]).length()) > 256) {
               var5 = 256;
            }

            String[] var6 = new String[var5];
            int var7 = 0;
            int var8 = 0;

            for (int var9 = 0; var9 <= var4.length(); var9++) {
               char var10 = '=';
               if (var9 < var4.length()) {
                  var10 = var4.charAt(var9);
               }

               if (var10 == '=' && var7 < var5) {
                  var6[var7] = var4.substring(var8, var9);
                  var8 = var9 + 1;
                  var7++;
               }
            }

            var13[var3] = new String[var7];
            System.arraycopy(var6, 0, var13[var3], 0, var7);
         }
      }

      return var13;
   }

   protected final byte[] b(String var1, int var2) {
      if (var2 < 0) {
         var2 = this.b(var1);
      }

      var1 = e(var1);
      if (var2 <= 0) {
         return null;
      }

      try {
         Class.forName(a(f));
         return this.c(var1, var2);
      } catch (Exception var4) {
         byte[] var7 = new byte[var2];

         try {
            InputStream var6;
            (var6 = this.getClass().getResourceAsStream(var1)).read(var7);
            var6.close();
         } catch (Exception var3) {
         }

         return var7;
      }
   }

   private final byte[] c(String var1, int var2) {
      byte[] var8 = new byte[var2];

      try {
         InputStream var6;
         if ((var6 = this.getClass().getResourceAsStream(var1)) == null) {
            return var8;
         }

         DataInputStream var7 = new DataInputStream(var6);
         int var4 = 0;

         int var3;
         do {
            var3 = var7.read(var8, var4, var8.length - var4);
            var4 += var3;
         } while (var3 != -1 && var4 < var8.length);

         var7.close();
      } catch (Exception var5) {
      }

      return var8;
   }

   private String a(String var1, char var2) {
      var2 = this.b(var1);
      String var3 = new String();
      byte[] var11;
      if ((var11 = this.b(var1, var2)) != null && var11.length > 0) {
         if (var11.length > 1 && var11[0] == 59 && var11[1] == 67) {
            var11 = a(var11, e);
         } else if (var11.length > 1 && var11[0] == -101 && var11[1] == -101) {
            var11 = a(var11, e);
         }

         byte var4 = 0;
         if (var11.length > 0 && var11[0] == 95) {
            var4 = 2;
         }

         if (var11.length >= 2 && var11[0] == -1 && var11[1] == -2) {
            return a(var11);
         }

         int var5 = var4;
         int var7;
         int var6 = (var7 = var11.length - var4) + var4;

         for (int var8 = var4; var8 < var6; var8++) {
            if (var11[var8] == 0) {
               var7 = var8 - var4;
               var2 = var8;
               break;
            }
         }

         char[] var16 = new char[var7];

         for (int var9 = 0; var9 < var7; var9++) {
            short var13;
            if ((var13 = var11[var9 + var4]) < 0) {
               var13 += 256;
            }

            var16[var9] = (char)var13;
         }

         for (; var5 < var2; var5++) {
            short var14;
            if ((var14 = var11[var5]) < 0) {
               var14 += 256;
            }

            if (var14 == 0) {
               break;
            }

            if (var14 == 32) {
               var16[var5 - var4] = ' ';
            }

            if (var14 < 10) {
               var16[var5 - var4] = ' ';
            }

            if (var14 >= 192 && var14 <= 255) {
               var14 += 848;
               var16[var5 - var4] = (char)var14;
            }
         }

         try {
            var3 = new String(var16);
         } catch (Exception var10) {
         }

         return var3;
      } else {
         return null;
      }
   }

   public final String d(String var1) {
      return this.a(var1, ' ');
   }

   private static String[] a(String var0, n var1, int var2, boolean var3, boolean var4) {
      int var5;
      String[] var6 = new String[var5 = var0.length()];
      int var8 = 0;
      int var9 = 0;
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      int var15 = 1;
      int var16 = 0;

      for (int var17 = 0; var17 < var5 + 1; var17++) {
         char var10;
         if (var17 >= var5) {
            var10 = '\n';
         } else {
            var10 = var0.charAt(var17);
         }

         char var11 = var10;
         int var7;
         if (var3) {
            var7 = var1.a(var10);
         } else {
            var7 = 5;
         }

         if (var10 != '\n' && var10 != '\r') {
            var9 += var7;
            var8 += var7;
         }

         switch (var11) {
            case '\n':
            case '\r':
               var15 = var17;
               var9 = var2 + 1;
               var8 = 0;
               if (var17 < var5) {
                  if (++var17 < var5) {
                     char var20 = var10;
                     if (((var10 = var0.charAt(var17)) == '\n' || var10 == '\r') && var10 != var20) {
                        var17++;
                     }
                  }

                  var16 = var17--;
               } else {
                  var16 = var5;
               }

               var10 = '\n';
               break;
            case ' ':
               var15 = var17 + 1;
               var8 = 0;
         }

         if ((var9 <= var2 || !var3) && var10 != '\n') {
            var12++;
         } else {
            if (var15 == var14 && var12 > 0) {
               var15 = var14 + var12;
               var8 = 0;
               if (var17 < var5 && var17 + 1 > var15) {
                  var8 = var1.a(var0.substring(var15, var17 + 1));
               }
            }

            if (var15 > var14) {
               var6[var13] = var0.substring(var14, var15);
            } else {
               var6[var13] = "";
            }

            var14 = var15;
            if (var15 < var16) {
               var14 = var16;
            }

            var15 = var14;
            var9 = var8;
            var12 = var17 - var15 + 1;
            if (var4 && var6[var13] != null && var6[var13].length() > 0) {
               while (var6[var13].length() > 0 && var6[var13].charAt(var6[var13].length() - 1) == ' ') {
                  var6[var13] = var6[var13].substring(0, var6[var13].length() - 1);
               }
            }

            var13++;
         }
      }

      int var18 = var13;
      String[] var19 = new String[var13];
      System.arraycopy(var6, 0, var19, 0, var18);
      return var19;
   }

   final String[] a(String var1, n var2, int var3, boolean var4) {
      return a(var1, var2, var3, var4, true);
   }

   private static String a(byte[] var0) {
      short var1 = 0;
      if (var0.length >= 2 && var0[0] == -1 && var0[1] == -2) {
         var1 = 2;
      }

      int var2 = 0;

      for (byte var3 = (byte)var1; var3 < var0.length && (var0[var3] != 0 || var3 + 1 < var0.length && var0[var3 + 1] != 0); var3 += 2) {
         var2++;
      }

      char[] var9 = new char[var2];
      int var5 = var1;

      for (int var6 = 0; var6 < var2; var6++) {
         if ((var1 = var0[var5]) < 0) {
            var1 += 256;
         }

         short var4;
         if ((var4 = var0[++var5]) < 0) {
            var4 += 256;
         }

         var5++;
         var9[var6] = (char)((var4 << 8) + var1);
      }

      String var7;
      if ((var7 = new String(var9)).length() >= 2 && var7.charAt(0) == '_' && var7.charAt(1) == '&') {
         var7 = var7.substring(2, var7.length());
      }

      return var7;
   }

   public static final void c() {
      d = null;
   }

   public static final void d() {
      d = new o();
   }
}
