package GlomoReg;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import javax.microedition.midlet.MIDlet;

public class GlomoUtil {
   private static Random rand = new Random();
   private static String hexChars = "0123456789ABCDEF";
   private static String base36Chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

   public static final String[] split(String var0, String var1) {
      System.out.println("=== split: separator=" + var0 + " str=" + var1);
      int var2 = 1;
      int var3 = 0;
      int var4 = 0;
      var3 = 0;

      while ((var3 = var1.indexOf(var0, var3) + 1) > 0) {
         var2++;
      }

      String[] var5 = new String[var2];
      var2 = 0;

      for (int var8 = 0; (var8 = var1.indexOf(var0, var8) + 1) > 0; var4 = var8 - 1 + var0.length()) {
         var5[var2] = var1.substring(var4, var8 - 1);
         var2++;
      }

      var5[var2] = var1.substring(var4);
      return var5;
   }

   public static final String format(String var0, String[] var1) {
      return format(var0, var1, '%');
   }

   public static final String format(String var0, String[] var1, char var2) {
      StringBuffer var3 = new StringBuffer("");
      int var4 = 0;

      for (int var5 = 0; var5 < var0.length(); var5++) {
         char var6 = var0.charAt(var5);
         if (var6 == var2) {
            if (var5 + 1 < var0.length() && var0.charAt(var5 + 1) == var2) {
               var3.append(var6);
               var5++;
            } else {
               var3.append(var1[var4++]);
            }
         } else {
            var3.append(var6);
         }
      }

      return var3.toString();
   }

   public static final String[] format(String[] var0, String[][] var1) {
      String[] var2 = new String[var0.length];

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2[var3] = format(var0[var3], var1[var3]);
      }

      return var2;
   }

   public static final int getCheckSum(String var0) {
      return getCheckSum(var0, 0, 0);
   }

   public static final int getCheckSum(String var0, int var1) {
      return getCheckSum(var0, var1, 0);
   }

   public static final int getCheckSum(String var0, int var1, int var2) {
      int var3 = 0;
      if (var2 == 0) {
         for (int var4 = var1; var4 < var0.length(); var4++) {
            var3 = ((var3 << 1 | (var3 & 128) >> 7) & 0xFF ^ var0.charAt(var4) & 255) & 0xFF;
         }
      }

      return var3;
   }

   public static final String extractCheckSum(String var0, String var1) {
      int var2 = var1.indexOf(var0);
      return var2 >= 0 ? var1.substring(0, var2 - 1) : var1;
   }

   public static String[] readResourceAsArr(MIDlet var0, String var1) {
      return readResourceAsArr(var0, var1, true);
   }

   public static String[] readResourceAsArr(MIDlet var0, String var1, boolean var2) {
      return split("\n", readResource(var0, var1, var2));
   }

   public static String readResource(MIDlet var0, String var1) {
      return readResource(var0, var1, true);
   }

   public static String readResource(MIDlet var0, String var1, boolean var2) {
      try {
         InputStream var3 = var0.getClass().getResourceAsStream(var1);
         String var4 = "";
         char[] var5 = new char[var3.available() / 2 - 1];
         ByteArrayOutputStream var6 = new ByteArrayOutputStream();

         int var7;
         while ((var7 = var3.read()) != -1) {
            var6.write(var7);
         }

         ByteArrayInputStream var8 = new ByteArrayInputStream(var6.toByteArray());
         DataInputStream var9 = new DataInputStream(var8);
         var9.readChar();

         for (int var10 = 0; var10 < var5.length; var10++) {
            var5[var10] = var9.readChar();
         }

         var9.close();
         Object var15 = null;
         var8.close();
         Object var14 = null;
         var6.close();
         Object var13 = null;
         var4 = new String(var5);
         String var16 = decrypt(var4, 0);
         return var2 ? decrypt(var4, 0) : var4;
      } catch (Exception var11) {
         var11.printStackTrace();
         return null;
      }
   }

   public static final int rnd(int var0, int var1) {
      int var2 = Math.abs(rand.nextInt());
      return var2 % (var1 - var0) + var0;
   }

   public static final long generateRandomKey(int var0) {
      if (var0 != 0) {
         return 0L;
      }

      int var1 = Integer.parseInt(GlomoConfig.distInfo.smsKeyVersion());
      int var2 = var1 == 0 ? 6 : 6;
      byte var3 = 1;
      int var4 = 9;

      for (int var5 = 0; var5 < var2 - 1; var5++) {
         var3 *= 10;
         var4 = var4 * 10 + 9;
      }

      return rnd(var3, var4);
   }

   public static final String generateKeyOfType(int var0, String var1, long var2) {
      if (GlomoConfig.versionInt() > 1) {
         int var4 = Integer.parseInt(GlomoConfig.distInfo.smsKeyVersion());
         String var5 = GlomoConfig.distInfo.channelId();
         String var6 = var5.substring(0, 2);
         String var7 = var5.substring(2, 5);
         return var1
            + var6
            + encryptLight(toBase36((var2 != 0L ? var2 : generateRandomKey(0)) * 10000L + Long.parseLong(var7) * 10L + var0 % 10, var4 == 0 ? 7 : 7), 2)
            + GlomoConfig.sms_key_version().substring(0, 1);
      } else {
         return var1
            + GlomoConfig.distInfo.channelId()
            + encryptLight(toBase36((var2 != 0L ? var2 : generateRandomKey(0)) * 10000L + Long.parseLong(GlomoConfig.distInfo.id()) * 10L + var0 % 10, 7), 2)
            + GlomoConfig.sms_key_version().substring(0, 1);
      }
   }

   public static byte[] encryptLightByte(byte[] var0, int var1) {
      byte[] var2 = new byte[var0.length];
      if (var1 == 0) {
         for (int var3 = 0; var3 < var0.length; var3++) {
            var2[(var3 + 5) % var0.length] = (byte)(37 ^ var0[var3]);
         }

         for (int var4 = 0; var4 < var0.length; var4++) {
            var2[var4] ^= var2[(var4 + 2) % var0.length];
         }
      }

      return var2;
   }

   public static byte[] decryptLightByte(byte[] var0, int var1) {
      byte[] var2 = new byte[var0.length];
      if (var1 == 0) {
         for (int var3 = var0.length - 1; var3 >= 0; var3--) {
            var0[var3] ^= var0[(var3 + 2) % var0.length];
         }

         for (int var4 = 0; var4 < var0.length; var4++) {
            var2[var4] = (byte)(37 ^ var0[(var4 + 5) % var0.length]);
         }
      }

      return var2;
   }

   public static byte[] packDigits(String var0) {
      if (var0.length() % 2 == 1) {
         var0 = var0 + "0";
      }

      byte[] var1 = new byte[var0.length() / 2];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (byte)(Byte.parseByte(var0.substring(var2 * 2, var2 * 2 + 1)) + (byte)(Byte.parseByte(var0.substring(var2 * 2 + 1, var2 * 2 + 2)) << 4));
      }

      return var1;
   }

   public static String unpackDigits(byte[] var0) {
      StringBuffer var1 = new StringBuffer("");

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.append(String.valueOf(hexChars.charAt(var0[var2] & 15)));
         var1.append(String.valueOf(hexChars.charAt(var0[var2] >> 4 & 15)));
      }

      return var1.toString();
   }

   public static String encryptLight(String var0, int var1) {
      if (var0.length() == 0) {
         return var0;
      }

      if (var1 == 0) {
         return new String(encryptLightByte(var0.getBytes(), var1));
      }

      if (var1 == 1) {
         return unpackDigits(encryptLightByte(packDigits(var0), 0));
      }

      if (var1 == 2 && var0.length() > 2) {
         StringBuffer var2 = new StringBuffer(var0.substring(0, 2));

         for (int var3 = 0; var3 < var0.length() - 2; var3++) {
            var2.append(var0.charAt(2 + (var3 + base36Chars.indexOf(var0.charAt(1))) % (var0.length() - 2)));
         }

         return var2.toString();
      } else {
         return var0;
      }
   }

   public static String decryptLight(String var0, int var1) {
      if (var1 == 0) {
         return new String(decryptLightByte(var0.getBytes(), var1));
      }

      if (var1 == 1) {
         return unpackDigits(decryptLightByte(packDigits(var0), 0));
      }

      if (var1 == 2 && var0.length() > 2) {
         StringBuffer var2 = new StringBuffer(var0.substring(0, 2));
         int var3 = var0.length() - 2;

         for (int var4 = 0; var4 < var3; var4++) {
            var2.append(var0.charAt(2 + (var4 + var3 - base36Chars.indexOf(var0.charAt(1)) % var3) % var3));
         }

         return var2.toString();
      } else {
         return var0;
      }
   }

   public static String toBase36(long var0, int var2) {
      StringBuffer var3 = new StringBuffer("");

      while (var0 > 0L) {
         var3.append(base36Chars.charAt((int)(var0 % 36L)));
         var0 /= 36L;
      }

      while (var3.length() < var2) {
         var3.append("0");
      }

      return var3.toString();
   }

   public static long fromBase36(String var0) {
      long var1 = 0L;
      long var3 = 1L;

      for (int var5 = 0; var5 < var0.length(); var3 *= 36L) {
         var1 += var3 * base36Chars.indexOf(var0.charAt(var5));
         var5++;
      }

      return var1;
   }

   public static String decrypt(String var0, int var1) {
      char[] var2 = var0.toCharArray();
      char[] var3 = new char[var2.length];
      int var5 = var2.length + 1;
      int var6 = 1;
      int var7 = 1;
      byte var8 = 1;
      byte var15 = 0;

      while (var7 < var5) {
         var3[var7 - 1] = var2[var7 - 1];
         var7++;
      }

      for (var6 = 1; var6 < var5; var6 = var6 << 1 | 1) {
         var8 >>= 1;
      }

      var6 >>= 1;

      for (int var14 = var5 - var6; var14 > 0; var14 -= var2.length - var6 + (var2.length - var6 > 0 ? 0 : 1)) {
         byte var13 = 0;

         for (byte var12 = 4; var12 <= var6 + 1 << 1; var12 += 2) {
            var7 = 0;
            var15 = 0;
            int var10 = 0;
            var8 = 1;

            for (int var9 = var6 + 1 >> 1; var7 <= var13; var9 >>= 1) {
               int var4;
               int var16;
               var15 = (byte)(var7 >= var13 && (var12 >> 1) - 2 + (var13 << 1) - var15 - (var6 >> 1) <= 0
                  ? (
                        var3[var14 + (var12 >> 1) - 3] = (char)(
                           var3[var14 + (var12 >> 1) - 3]
                              + (
                                 var3[var14 - 1 - (var13 << 1) + var15 + (var6 >> 1)]
                                    - (var3[var14 - 1 - (var13 << 1) + var15 + (var6 >> 1)] = var3[var14 + (var12 >> 1) - 3])
                              )
                        )
                     )
                     + (
                        (var12 >> 1) + (var13 << 1) - (var6 >> 1) - var15 - 2 == 0
                           ? '\u0000'
                           : (
                              var3[var14 + (var12 >> 1) - 3] = (char)(
                                 ((var4 = var3[var14 + (var12 >> 1) - 3] + 142) % 10 + 10 + (var14 - 3) % 10) % 10 + var4 / 10 * 10 - 142
                              )
                           )
                     )
                     + (
                        var3[var14 - 1 - (var13 << 1) + var15 + (var6 >> 1)] = (char)(
                           ((var16 = var3[var14 - 1 - (var13 << 1) + var15 + (var6 >> 1)] + 142) % 10 + 10 + (var14 - 3) % 10) % 10 + var16 / 10 * 10 - 142
                        )
                     )
                  : (var10 += (((var12 >> 1) - 2 & var8) == 0 ? 1 : -1) * (var9 >> 1) + 2));
               var7++;
               var8 <<= 1;
            }

            var13 += var12 >> 1 == 2 << var13 ? 1 : 0;
         }
      }

      for (int var20 = 1; var20 < var5; var20++) {
         var2[var20 - 1] = var3[var20 - 1];
      }

      return new String(var2);
   }

   public static String dateToString(Date var0) {
      Calendar var1 = Calendar.getInstance();
      var1.setTime(var0);
      int var2 = var1.get(1);
      int var3 = var1.get(2) + 1;
      int var4 = var1.get(5);
      int var5 = var1.get(11);
      int var6 = var1.get(12);
      int var7 = var1.get(13);
      int var8 = var1.get(14);
      return var2
         + "-"
         + (var3 <= 10 ? "0" : "")
         + var3
         + "-"
         + (var4 <= 10 ? "0" : "")
         + var4
         + " "
         + (var5 <= 10 ? "0" : "")
         + var5
         + ":"
         + (var6 <= 10 ? "0" : "")
         + var6
         + ":"
         + (var7 <= 10 ? "0" : "")
         + var7
         + "."
         + var8;
   }

   public static final String JAD(MIDlet var0, String var1) {
      try {
         String var2 = var0.getAppProperty(var1) == null ? "" : var0.getAppProperty(var1);
         if (var2.charAt(var2.length() - 1) == ';') {
            var2 = var2.substring(0, var2.length() - 1);
         }

         return var2;
      } catch (Exception var3) {
         return "";
      }
   }
}
