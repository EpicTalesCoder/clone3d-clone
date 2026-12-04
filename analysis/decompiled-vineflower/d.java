import GlomoReg.GlomoCountry;
import GlomoReg.GlomoRegistrator;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.rms.RecordStore;

public final class d {
   private static int[] a = new int[]{1684368640};
   private static int[] b = new int[]{1684890368};
   private static int[] c = new int[]{71, 97, 109, 101, 45};
   private static int d;
   private static int e;
   private static String[][] f;
   private static int g = 0;
   private static byte[] h = new byte[64];
   private static boolean i = true;
   private static boolean j;
   private static int k;
   private static int l;
   private static boolean m;
   private static boolean n;
   private static long o;
   private static long p;
   private static int[] q = new int[]{1684368689};
   private static int[] r = new int[]{1684368690};
   private static String[][] s;
   private static String[][] t;
   private static boolean u = true;
   private static int v = d - 10 - d.B;
   private int w;
   private char[] x;
   private static int y = 2;
   private static long z;
   private static int A = e - 4;
   private static int B = 3;
   private static boolean C = true;
   private static n D;
   private static n E;
   private static String[] F = new String[d.au.length];
   private static r G;
   private static int[] H = new int[]{1835623282, 1868915817, 1953066862, 779119713, 1952870258, 1828716544};
   private static int[] I = new int[]{1885892462, 1697540461, 1701380096};
   private static int[] J = new int[]{1668246830, 1852795753, 1630423373, 1162412032};
   private static int[] K = new int[]{1668246830, 1936682617, 1701996899, 1936945006, 778661221, 1761607680};
   private static int[] L = new int[]{1229800777};
   private static int[] M = new int[]{1668246830, 1836020847, 1919904865, 776555845, 1224736768};
   private static int[] N = new int[]{1668246830, 1935764851, 1970169646, 1768777065};
   private static int[] O = new int[]{1668246830, 1936287085, 1701737262, 1768777065};
   private static int P = d;
   private static int[] Q;
   private static int[] R = new int[(Q = new int[32]).length];
   private int S;
   private int T;
   private int U;
   private n V;
   private int W;
   private int X;
   private String Y;
   private boolean Z;
   private boolean aa;
   private static String ab = "";
   private int ac;
   private int ad;
   private int ae;
   private static int af = 0;
   private static boolean ag;
   private static boolean ah;
   private static int ai;
   private static int aj = 894;
   private static boolean ak;
   private static boolean al;
   private int[] am = new int[]{1668050798, 1696609092};
   private static String[] an;
   private static int[] ao = new int[]{1296647276, 1702112595, 761491300, 1694498816};
   private static int ap = 0;
   private static int aq;
   private static int[] ar = new int[]{1296647276, 1702112590, 1634559232};
   private static int[] as = new int[]{1852990573};
   private static int[] at = new int[]{1869753968, 1852243968};
   private static int[][] au = new int[][]{
      {83, 104, 111, 114, 116, 45, 78, 117, 109, 98, 101, 114}, {67, 111, 100, 101}, {80, 97, 121, 109, 101, 110, 116, 45, 84, 101, 120, 116}
   };
   private static Player av;
   private static GlomoRegistrator aw;
   private static d ax;
   private static boolean ay = false;
   private int az;
   private int aA;
   private static int aB = 0;
   private static int[][] aC = new int[][]{
      {110, 111, 116, 83, 77, 83},
      {106, 97, 118, 97, 120, 46, 119, 105, 114, 101, 108, 101, 115, 115, 46, 109, 101, 115, 115, 97, 103, 105, 110, 103, 46, 77, 101, 115, 115, 97, 103, 101}
   };
   private static String[][] aD;
   private static int aE = 32;
   private static long aF;
   private static long aG;
   private static int[] aH = new int[]{1296647276, 1702112598, 1701733487, 1912602624};
   private static int[] aI = new int[]{1313166368, 1281981025, 1919156224};
   private static int aJ = 0;
   private static byte aK = 2;
   private static byte aL = -58;

   static {
      int[] var10000 = new int[]{1296389185, 759778886, 793592142, 1229342035, 1412320582};
      var10000 = new int[]{1399874915, 1768319331, 1635019119, 1845493760};
      var10000 = new int[]{1296647248, 758263344};
      var10000 = new int[]{1819934720};
      var10000 = new int[]{1296647276, 1702112586, 1634872661, 1380712448};
   }

   private d(r var1, n var2) {
      this.Z = false;
      this.aa = false;
      this.T = e / 2;
      this.S = d / 2;
      this.W = 6;
      this.X = 5;
      this.aA = 6;
      this.az = 6;
      this.w = 2;
      G = var1;
      D = var2;
      if (var2 == null) {
         D = n.a();
      }

      if (D == null) {
         D = n.a("0", "0");
      }

      if (D == null) {
         D = n.a("1", "1");
      }

      e = G.getWidth();
      P = d = G.getHeight();
      A = e - 4;
      v = d - 10 - B;
   }

   private static String f() {
      String var0 = null;

      try {
         var0 = NET_Lizard.a.getAppProperty(a(ao));
      } catch (Exception var1) {
      }

      return var0;
   }

   private final void a(String var1) {
      if (var1 != null) {
         int var2 = var1.length();
         this.x = new char[var2];

         for (int var3 = 0; var3 < var1.length(); var3++) {
            this.x[var3] = var1.charAt(var3);
         }
      }
   }

   public static d a(r var0, n var1) {
      if (ax != null && G != null) {
         return ax;
      }

      d var2;
      ax = var2 = new d(var0, var1);
      return var2;
   }

   private static byte[] a(String var0, byte[] var1) {
      boolean var2 = false;

      try {
         RecordStore var4;
         if ((var4 = RecordStore.openRecordStore(var0, true)).getNumRecords() == 1) {
            var4.getRecord(1, var1, 0);
            var2 = true;
         }

         var4.closeRecordStore();
      } catch (Exception var3) {
      }

      if (!var2) {
         for (int var5 = 0; var5 < var1.length; var5++) {
            var1[var5] = 0;
         }
      }

      return var1;
   }

   private static final String b(String var0) {
      if (var0 != null) {
         while (var0.length() > 0 && var0.charAt(0) == ' ') {
            var0 = var0.substring(1, var0.length());
         }

         while (var0.length() > 0 && var0.charAt(var0.length() - 1) == ' ') {
            var0 = var0.substring(0, var0.length() - 1);
         }
      }

      return var0;
   }

   private static void c(String var0) {
      try {
         an = o.d.a(var0, E, A, true);
      } catch (Exception var1) {
         an = null;
      }
   }

   static final boolean a(boolean var0) {
      var0 = (boolean)1;
      if (var0) {
         z = 0L;
         k = 0;
         an = null;
         return false;
      }

      j = !j;
      long var3 = System.currentTimeMillis();
      if (an == null && n) {
         z = var3 - o;
         n = false;
      }

      if (an != null) {
         if (ai != 0) {
            long var5 = System.currentTimeMillis();
            if ((ag || ah) && var5 - aF >= 88L && (ag || var5 - aG >= 500L)) {
               var0 = k();
               ag = false;
               return var0;
            }
         }

         return false;
      } else {
         long var8 = var3;
         if (z == 0L || z > var8) {
            z = var8;
            k = 0;
         }

         if (j || var3 - p > 80L) {
            k++;
            p = var3;
         }

         if (var3 < z + aE) {
            int var13 = k;
            int var9 = k;
            var0 = 0;
            int var1 = 0;

            while (var9 > 0) {
               var9 >>= 1;
               var0++;
            }

            boolean var14;
            if (var0 > 20) {
               var14 = false;
            } else {
               while (var0 > 0) {
                  var0 >>= 1;
                  var1++;
               }

               var14 = var1 <= 4;
            }

            if (var14) {
               return false;
            }
         }

         if (z > 2L) {
            af++;
         }

         if (z > 2L) {
            c(18);
         } else {
            c(3);
         }

         z = 0L;
         h();
         C = true;
         g();
         return false;
      }
   }

   static boolean a() {
      return !i;
   }

   private static final void g() {
      if (E == null) {
         E = D;
      }

      if (E == null) {
         E = n.a();
      }

      ay = false;
      h();
      String var0 = b(c);
      an = null;
      m = d < 127;
      A = e - 8;
      v = d - 5 - 2 * B - (E.b() + y);
      if (!m) {
         v = v - 2 * (E.b() + y);
      }

      String[] var1 = new String[3];
      boolean var2 = false;

      for (int var3 = 0; var3 < 3; var3++) {
         if (u) {
            var1[var3] = NET_Lizard.a.getAppProperty(var0 + (var3 + 1));
         }

         if (var1[var3] != null) {
            var2 = true;
         }
      }

      for (int var9 = 0; var9 < F.length; var9++) {
         try {
            F[var9] = null;
            if (u) {
               F[var9] = NET_Lizard.a.getAppProperty(b(au[var9]));
            }
         } catch (Exception var7) {
            F[var9] = null;
         }
      }

      boolean var10 = F[0] == null || F[1] == null;
      String var15 = null;
      if (var10) {
         for (int var11 = 0; var11 < F.length; var11++) {
            try {
               F[var11] = t[4][var11 + 1];
            } catch (Exception var6) {
               F[var11] = null;
            }
         }

         try {
            var15 = t[4][F.length + 1];
         } catch (Exception var5) {
         }

         if (C && F[0] != null && F[1] != null) {
            aq = 0;
            ay = true;

            for (int var12 = 0; var12 < F.length; var12++) {
               F[var12] = null;
            }

            var15 = null;
         }
      }

      var0 = t[0][0] + '\r' + t[0][1];
      if (!C) {
         var0 = t[0][1];
      }

      if (F[0] != null && F[0].length() > 0 && F[1] != null && F[1].length() > 0) {
         var0 = var0 + t[0][2] + F[0] + t[0][3] + F[1] + '\r';
      } else if (ay) {
         var0 = var0 + t[2][3] + '\r' + '\r' + t[2][4] + '\r' + '\r';

         for (int var4 = 0; var4 < t.length; var4++) {
            try {
               if (t[var4 + 4] != null && t[var4 + 4].length >= 3 && t[var4 + 4][0] != null && t[var4 + 4][0].charAt(0) == '*') {
                  var0 = var0 + t[var4 + 4][0] + '\r' + '\r';
               }
            } catch (Exception var8) {
               break;
            }
         }
      } else {
         var0 = var0 + t[3][0] + '\r' + t[3][1];
      }

      if (F[2] != null && F[2].length() > 0) {
         var0 = var0 + '\r' + F[2] + '\r';
      }

      if (var15 != null) {
         var0 = var0 + '\r' + var15 + '\r';
      }

      if (var2) {
         var0 = var0 + '\r' + t[1][0] + t[1][1] + t[1][2] + NET_Lizard.a.getAppProperty(b(au[0])) + t[1][3] + '\r' + '\r';

         for (int var16 = 0; var16 < 3; var16++) {
            if (var1[var16] != null) {
               var0 = var0 + var1[var16] + '\r';
            }
         }
      }

      c(var0);
   }

   private static boolean h() {
      boolean var0;
      if ((var0 = p() > 0) && u && NET_Lizard.a.getAppProperty(b(aC[0])) != null) {
         var0 = false;
      }

      return var0;
   }

   private final char b(int var1) {
      if (var1 < this.x.length) {
         return this.x[var1];
      } else {
         return (char)(var1 == this.x.length ? ' ' : '<');
      }
   }

   private final void i() {
      this.Z = false;
      ai = 0;
      if (aw.checkSerial(ab)) {
         c(12);
      } else {
         c(21);
      }
   }

   private final int a(Graphics var1, String var2, int var3, boolean var4) {
      int var5;
      if ((var5 = this.V.a(var2)) < e / 3) {
         var5 = e / 3;
      }

      int var6 = e - var5 >> 1;
      int var7 = 1;
      int var8 = this.V.b() - this.V.c + 2;
      if (var4) {
         var1.setClip(0, 0, e, d);
         var8++;
         if (e >= 240) {
            var8++;
         }

         var7 = var8 + 2 - (this.V.b() - this.V.c) >> 1;
         var1.setColor(0, 0, 0);
         var1.drawRect(var6 - 5 - 1, var3 - 1, var5 + 10 - 1 - 1 + 2, var8 + 2 - 1 + 2);
         var1.setColor(0, 190, 58);
         var1.drawRect(var6 - 5 - 2, var3 - 2, var5 + 10 - 1 - 1 + 4, var8 + 2 - 1 + 4);
      } else {
         var8++;
         if (e >= 240) {
            var8++;
         }
      }

      var1.setColor(255, 255, 255);
      D.a(var1, var2, e - this.V.a(var2) >> 1, var3 + var7, 20);
      return var3 + var8 + 4 + 1;
   }

   private final void a(boolean var1, String var2) {
      this.aA = aw.getActivationKeySize();
      this.az = aw.getActivationKeySize();
      this.T = e - 4 - (e >> 4);
      this.S = d - 4 - (d >> 4);
      if (D == null) {
         D = E;
      }

      this.V = D;
      this.aa = true;
      this.Z = true;
      if (this.aa) {
         this.ac = 48;
         this.U = 57;
         this.a(s[33][0]);
         this.Y = s[32][0];
         this.ac = 0;
         this.U = this.ac + this.x.length - 1;
      } else {
         this.Y = s[32][0];
         this.ac = 65;
         this.U = 90;
         this.a(s[33][0]);
         this.ac = 0;
         this.U = this.ac + this.x.length - 1;
      }

      var1 = this.U - this.ac + this.w + 1;
      int var6 = var1;
      int var3 = 0;
      int var4 = 0;

      while (var4 * var4 <= var6) {
         var3 = var4++;
      }

      this.W = var3;
      if (this.W <= 0) {
         this.W = 1;
      }

      int var7 = this.V.a('W') + 2;
      if (this.W * var7 > this.T) {
         this.W = this.T / var7;
      }

      if (this.W <= 0) {
         this.W = 1;
      }

      this.X = var1 / this.W;
      this.W = (this.T * this.W << 1) / (this.T + this.S);
      this.X = (this.S * this.X << 1) / (this.T + this.S);
      if (this.W <= 0) {
         this.W = 1;
      }

      if (this.X <= 0) {
         this.X = 1;
      }

      for (int var8 = 0; var8 < 3; var8++) {
         if (this.X > 1) {
            this.W++;
            this.X--;
         }
      }

      while (this.W * this.X > var1 & this.X > 1) {
         this.X--;
      }

      while (this.W * this.X < var1) {
         this.X++;
      }

      this.ad = 0;
      this.ae = 0;
      ab = "";
      ai = 0;
   }

   private static String a(int[] var0) {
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

   private static String b(int[] var0) {
      char[] var1 = new char[var0.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (char)var0[var2];
      }

      return new String(var1);
   }

   protected static final boolean a(int var0) {
      if (!e()) {
         return false;
      }

      ai = var0;
      ak = false;
      if (var0 != 42 && var0 != -6 && var0 != -7 && var0 != -5 && var0 != 48) {
         ah = true;
         ag = false;
      } else {
         ag = true;
         ah = false;
      }

      ag = true;
      aG = System.currentTimeMillis();
      return true;
   }

   protected static final boolean b() {
      if (e()) {
         if (ak) {
            ai = 0;
         } else {
            al = true;
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean j() {
      if (an == null) {
         return false;
      }

      if (ax.Z) {
         d var0 = ax;
         int var1 = 0;
         boolean var2 = false;
         boolean var3 = false;
         boolean var4 = false;
         switch (ai) {
            case -4:
            case 54:
               var0.ad++;
               var2 = true;
               break;
            case -3:
            case 52:
               var0.ad--;
               var1 = 1;
               break;
            case -2:
            case 56:
               var0.ae++;
               var4 = true;
               break;
            case -1:
            case 50:
               var0.ae--;
               var3 = true;
         }

         if (var0.ad < 0) {
            var0.ad = var0.W - 1;
         }

         if (var0.ad >= var0.W) {
            var0.ad = 0;
         }

         if (var0.ae < 0) {
            var0.ae = var0.X - 1;
         }

         if (var0.ae >= var0.X) {
            var0.ae = 0;
         }

         int var5;
         if ((var5 = var0.ac + var0.ad + var0.W * var0.ae) > var0.U + var0.w) {
            if (var2) {
               var0.ad = 0;
            }

            if (var4) {
               var0.ae = 0;
            }

            if (var3) {
               var0.ae = var0.X - 2;
            }

            if (var1) {
               var0.ad = var0.U - var0.ac + var0.w - var0.W * (var0.X - 1);
            }
         }

         if (ai == 53 || ai == -6 || ai == -5) {
            if (var5 > var0.U && var0.b(var5) != ' ') {
               if (ab != null && ab.length() > 0) {
                  ab = ab.substring(0, ab.length() - 1);
               }
            } else if (!var0.aa & ab.length() > 0 || var0.b(var5) != ' ') {
               var1 = var0.T;
               if (ab != null && ab.length() > 0 && (D.a(ab + "  ") > var1 || ab.length() >= var0.az)) {
                  ab = ab.substring(0, ab.length() - 1);
               }

               ab = ab + var0.b(var5);
            }
         }

         if (ai == -7 || ai == 35) {
            while (ab.length() > 0 && ab.charAt(ab.length() - 1) == ' ') {
               ab = ab.substring(0, ab.length() - 1);
            }

            if (ab.length() > 0 && ab.length() >= var0.aA) {
               var0.i();
            }
         }

         return false;
      } else {
         switch (ai) {
            case -7:
            case 35:
               an = null;
               ai = 0;
               al = false;
               return true;
            case -6:
            case -5:
            case 53:
               switch (ap) {
                  case 0:
                     if (aw.setCountry(l)) {
                        c(3);
                     }
                     break;
                  case 3:
                     if (l == 0) {
                        c(15);
                     }

                     if (l == 1) {
                        ax.a(true, null);
                     }

                     if (l == 2) {
                        c(0);
                     }
                     break;
                  case 12:
                     r.l = false;
                  case 24:
                     an = null;
                     ai = 0;
                     al = false;
                     return true;
                  case 15:
                     if (aw.requestSerial()) {
                        c(6);
                     } else {
                        c(9);
                     }
                     break;
                  default:
                     c(3);
               }

               ai = 0;
               al = false;
               break;
            case -2:
            case 56:
               try {
                  if (l < aD[1].length - 1) {
                     l++;
                  }
               } catch (Exception var6) {
               }
               break;
            case -1:
            case 50:
               if (l > 0) {
                  l--;
               }
         }

         return false;
      }
   }

   private static boolean k() {
      aF = System.currentTimeMillis();
      ak = true;
      boolean var0 = j();
      if (al) {
         ai = 0;
         al = false;
      }

      return var0;
   }

   private static final void c(int var0) {
      aJ = 0;
      P = d;
      if (E == null) {
         E = D;
      }

      if (E == null) {
         E = n.a();
      }

      int var1 = aw.getCountryInfo().id_int();
      Vector var2 = aw.getCountriesList();
      if (var0 == 3 && var1 < 0) {
         var0 = 0;
      }

      int var3 = var2.size();

      for (int var4 = 0; var4 < var3; var4++) {
         ((GlomoCountry.GlomoCountryShort)var2.elementAt(var4)).id();
      }

      R[ap] = aB;
      Q[ap] = l;
      ap = var0;
      aB = R[var0];
      l = Q[var0];
      aD = null;
      aD = new String[3][];
      String var7 = "";
      if (s[var0] != null) {
         for (int var5 = 0; var5 < s[var0].length; var5++) {
            var7 = var7 + s[var0][var5];
            if (var0 == 15) {
               if (var5 == 0) {
                  var7 = var7 + " " + aw.getCountryInfo().srvNumReg();
               }

               if (var5 == 1) {
                  var7 = var7 + " " + aw.getActivationKey();
               }

               if (var5 == 2) {
                  var7 = var7 + '\r' + aw.getCountryInfo().priceReg();
               }
            }

            if (var5 < s[var0].length - 1) {
               var7 = var7 + '\r';
            }
         }
      }

      if (var0 == 3) {
         for (int var8 = 0; var8 < var3; var8++) {
            if (((GlomoCountry.GlomoCountryShort)var2.elementAt(var8)).id() == var1) {
               aD[0] = new String[]{var7 = ((GlomoCountry.GlomoCountryShort)var2.elementAt(var8)).name()};
            }
         }
      }

      aD[0] = o.d.a(var7, E, e - E.a(" "), true);
      aD[1] = s[var0 + 1];
      if (var0 == 0) {
         aD[1] = new String[var3];

         for (int var9 = 0; var9 < var3; var9++) {
            aD[1][var9] = ((GlomoCountry.GlomoCountryShort)var2.elementAt(var9)).name();
         }
      }
   }

   private boolean l() {
      if (E == null) {
         E = D;
      }

      if (E == null) {
         E = n.a();
      }

      ay = false;
      g = 0;

      try {
         f = o.d.c(a(r));
      } catch (Exception var5) {
      }

      if (f == null) {
         return false;
      }

      byte var1 = 0;
      String[] var6 = f[var1 << 1];
      String var2 = "";
      if (var6 != null) {
         for (int var3 = 0; var3 < var6.length; var3++) {
            if (var6[var3] != null) {
               var2 = var2 + var6[var3];
            }

            var2 = var2 + '\r';
         }
      }

      c(var2);

      while (true) {
         if (an != null && ai != 0) {
            long var7 = System.currentTimeMillis();
            if ((ag || ah) && var7 - aF >= 88L && (ag || var7 - aG >= 500L)) {
               k();
               ag = false;
            }
         }

         if (!e()) {
            an = null;
            return false;
         }

         G.repaint();
         G.serviceRepaints();

         try {
            Thread.sleep(7L);
         } catch (Exception var4) {
         }
      }
   }

   private static String m() {
      String var0 = "";
      String var1 = null;

      try {
         if ((var1 = System.getProperty(a(I))) != null) {
            var0 = var0 + var1;
         }
      } catch (Exception var9) {
      }

      if (var1 == null) {
         try {
            if ((var1 = System.getProperty(a(J))) != null) {
               var0 = var0 + var1;
            }
         } catch (Exception var8) {
         }
      }

      if (var1 == null) {
         try {
            if ((var1 = System.getProperty(a(K))) != null) {
               var0 = var0 + var1;
            }
         } catch (Exception var7) {
         }
      }

      if (var1 == null) {
         try {
            if ((var1 = System.getProperty(a(L))) != null) {
               var0 = var0 + var1;
            }
         } catch (Exception var6) {
         }
      }

      if (var1 == null) {
         try {
            if ((var1 = System.getProperty(a(M))) != null) {
               var0 = var0 + var1;
            }
         } catch (Exception var5) {
         }
      }

      if (var1 == null) {
         try {
            if ((var1 = System.getProperty(a(N))) != null) {
               var0 = var0 + var1;
            }
         } catch (Exception var4) {
         }
      }

      if (var1 == null) {
         try {
            if ((var1 = System.getProperty(a(O))) != null) {
               var0 = var0 + var1;
            }
         } catch (Exception var3) {
         }
      }

      try {
         var0 = var0 + System.getProperty(a(H));
      } catch (Exception var2) {
      }

      if (var0 == null || var0.length() <= 0) {
         var0 = "phoneNull";
      }

      return var0;
   }

   private static int n() {
      return d - (0 + P);
   }

   private static final boolean a(String var0, String var1) {
      if (var0 != null && var1 != null || var0 == null && var1 == null) {
         if (var0 == null && var1 == null) {
            return true;
         }

         if (var0 == null || var1 == null) {
            return false;
         }

         if (var0.length() != var1.length()) {
            return false;
         }

         for (int var2 = 0; var2 < var0.length(); var2++) {
            if (var0.charAt(var2) != var1.charAt(var2)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   static void c() {
      an = null;
      z = 1L;
   }

   static boolean d() {
      return z == 1L;
   }

   private static boolean c(boolean var0) {
      try {
         byte[] var1;
         if ((var1 = o.d.b(a(b), -1))[0] != 0 && var1[0] != 32) {
            u = false;
         } else {
            u = true;
         }

         if (var1[1] != 0 && var1[1] != 32) {
            var0 = true;
         }
      } catch (Exception var2) {
      }

      return var0;
   }

   private final boolean d(boolean var1) {
      String var2 = null;

      try {
         var2 = NET_Lizard.a.getAppProperty(a(ar));
      } catch (Exception var3) {
      }

      var2 = b(var2);
      if (!var1) {
         try {
            if (var2 == null || var2.length() <= 0 || !a(var2, a(this.am))) {
               var1 = true;
            }
         } catch (Exception var4) {
            var1 = true;
         }
      }

      return var1;
   }

   private static boolean e(boolean var0) {
      String var1 = null;

      try {
         var1 = NET_Lizard.a.getAppProperty(a(aH));
      } catch (Exception var2) {
      }

      var1 = b(var1);
      if (!var0) {
         try {
            if (var1 == null || var1.length() <= 0 || !a(var1, a(aI))) {
               var0 = true;
            }
         } catch (Exception var3) {
            var0 = true;
         }
      }

      return var0;
   }

   static final boolean b(boolean var0) {
      if (o()) {
         i = false;
         return true;
      }

      try {
         if ((t = o.d.c(a(a))) == null || t[0] == null || t[0].length <= 0) {
            i = false;
            var0 = 1;
         }
      } catch (Exception var14) {
         i = false;
         var0 = 1;
      }

      try {
         if ((s = o.d.c("dem3")) == null || s[0] == null || s[0].length <= 0) {
            i = false;
            var0 = 1;
         }
      } catch (Exception var13) {
         i = false;
         return true;
      }

      if (NET_Lizard.a.getAppProperty(a(aH)) == null && NET_Lizard.a.getAppProperty(a(ar)) == null || !e((boolean)var0) && !ax.d((boolean)var0)) {
         if (!var0) {
            var0 = !aw.isActivated();
         }

         c(0);
         if (!(var0 = c((boolean)var0))) {
            d var1 = ax;
            int var2 = 0;

            boolean var10000;
            label175:
            while (true) {
               if (var2 >= 2) {
                  var10000 = false;
                  break;
               }

               var0 = (boolean)0;
               switch (var1.a(f(), m(), false)) {
                  case 0:
                  case 3:
                     if (var2 > 0 || f() == null) {
                        var10000 = false;
                        break label175;
                     }

                     var1.l();
                  case 2:
                  default:
                     var2++;
                     break;
                  case 1:
                     var10000 = true;
                     break label175;
               }
            }

            var0 = !var10000;
         }

         if (var0) {
            short var20 = aL;
            if (aL < 0) {
               var20 += 256;
            }

            var0 = aK;
            if (aK < 0) {
               var0 += 256;
            }

            var0 |= (aE = (var0 << 16) + (var20 << 8)) > 0;
         } else {
            aE <<= 1;
         }

         if (var0) {
            boolean var18 = true;
            z = 0L;
            an = null;
            var0 = var0;
         }

         if (var0) {
            String var19 = new String();

            try {
               if (av != null && av.getState() == 400) {
                  av.stop();
               }

               if (av != null) {
                  av.close();
               }

               if (av != null) {
                  av = null;
               }
            } catch (Exception var12) {
            }

            InputStream var21 = null;

            try {
               var21 = G.getClass().getResourceAsStream(var19);
            } catch (Exception var11) {
            }

            if (av == null) {
               try {
                  av = Manager.createPlayer(var21, "audio/X-wav");
               } catch (Exception var10) {
               }
            }

            if (av == null) {
               try {
                  av = Manager.createPlayer(var21, "audio/amr");
               } catch (Exception var9) {
               }
            }

            if (av == null) {
               try {
                  av = Manager.createPlayer(var21, "audio/midi");
               } catch (Exception var8) {
               }
            }

            if (av != null) {
               try {
                  av.realize();
                  av.prefetch();
               } catch (Exception var7) {
               }
            }

            try {
               av.setLoopCount(e + d);
            } catch (Exception var6) {
            }

            try {
               ((VolumeControl)av.getControl("VolumeControl")).setLevel(o.e);
            } catch (Exception var5) {
            }

            try {
               av.start();
            } catch (Exception var4) {
            }

            try {
               if (var21 != null) {
                  var21.close();
               }
            } catch (Exception var3) {
            }
         }

         return var0;
      } else {
         i = false;
         return true;
      }
   }

   private final int a(String var1, String var2, boolean var3) {
      h = a(a(as), h);
      byte[] var4 = null;

      try {
         var4 = o.d.b(a(at), -1);
      } catch (Exception var15) {
      }

      if (var4 != null && var4.length <= 0) {
         var4 = null;
      }

      byte[] var5 = h;
      boolean var6 = true;
      boolean var7 = true;
      int var8 = 0;
      byte var9 = (byte)(e + d);
      int var10 = 0;
      int var11 = 0;

      for (int var12 = 0; var12 < var5.length; var12++) {
         if (var5[var12] != 0) {
            var6 = false;
         }

         if (var5[var12] != 3) {
            var7 = false;
         }

         if (var1 != null && 0 < var1.length()) {
            if (var10 >= var1.length()) {
               var10 = 0;
            }

            var5[var12] ^= (byte)var1.charAt(var10);
         }

         if (var2 != null && 0 < var2.length()) {
            if (var11 >= var2.length()) {
               var11 = 0;
            }

            var5[var12] ^= (byte)var2.charAt(var11);
         }

         var5[var12] ^= var9;
         var9++;
         if (var4 != null) {
            var5[var12] ^= var4[var8];
            var8++;

            while (var8 >= var4.length) {
               var8 -= var4.length;
            }
         }

         var10++;
         var11++;
      }

      if (!var6) {
         short var16 = 0;

         for (int var18 = 0; var18 < var5.length; var18++) {
            if ((var3 = var5[var18]) < 0) {
               var3 += 256;
            }

            var16 += var3;
         }

         return var7 ? 3 : var16 + 1;
      } else if (var3) {
         String var10000 = a(as);
         byte[] var19 = h;
         var1 = var10000;

         try {
            RecordStore var21;
            if ((var21 = RecordStore.openRecordStore(var1, true)).getNumRecords() == 1) {
               var21.closeRecordStore();
               if (RecordStore.listRecordStores() != null) {
                  RecordStore.deleteRecordStore(var1);
               }

               var21 = RecordStore.openRecordStore(var1, true);
            }

            var21.addRecord(var19, 0, var19.length);
            var21.closeRecordStore();
         } catch (Exception var13) {
         }

         return 2;
      } else {
         try {
            if (a(o.d.a(o.d.d(a(q)), D, 0, false)[0], a(this.am))) {
               return 1;
            }
         } catch (Exception var14) {
         }

         return 0;
      }
   }

   private static boolean o() {
      try {
         GlomoRegistrator.CheckMidletsSecutiry(NET_Lizard.a, new String[]{"Battleships BT", "/icons/ico.png", "NET_Lizard"});
         aw = new GlomoRegistrator(NET_Lizard.a);
         return false;
      } catch (Throwable var0) {
         return true;
      }
   }

   private static int p() {
      try {
         Class.forName(b(aC[1]));
         return 1;
      } catch (Exception var0) {
         return 0;
      }
   }

   static boolean e() {
      return an != null;
   }

   static final boolean a(Graphics var0) {
      if (an == null) {
         return false;
      }

      var0.setColor(0);
      var0.setClip(0, 0, e, P);
      var0.fillRect(0, 0, e, P);
      if (ax.Z) {
         Graphics var27 = var0;
         d var23 = ax;
         int var30 = D.b();

         try {
            String var38 = "";
            String var46 = "";

            try {
               var38 = s[34][5];
            } catch (Exception var18) {
            }

            try {
               var46 = s[34][0];
            } catch (Exception var17) {
            }

            D.a(var27, var46, 4, d - var30 - 3, 20);
            D.a(var27, var38, e - var23.V.a(var38) - 3, d - var30 - 3, 20);
         } catch (Exception var19) {
         }

         var27.setClip(0, 0, e, d);
         var30 = var23.T;
         int var39 = var23.S;
         int var47 = var23.ac;
         int var49 = var23.V.a('Щ');
         int var51 = var23.V.b() - var23.V.c + 2;
         var49++;
         if (d < 176) {
            var51++;
         }

         int var7 = var51 + var51 + var51 + 4 + 4;
         var30 = (var30 - 8 - var49) / var23.W;
         var39 = (var39 - var7 - var51 - 4 - var51) / var23.X;
         int var8 = var51;
         if (var49 < var30) {
            var49 = var30;
         }

         if (var51 < var39) {
            var51 = var39;
         }

         var30 = e - var23.W * var49 >> 1;
         if ((var39 = var7 + (d - var7 - var51 - 4 - var23.X * var51 >> 1)) < var7) {
            var39 = var7;
         }

         var7 = var49 >> 1;
         int var9 = 1;
         int var10 = var51 - var8 >> 1;
         if (1 < var10) {
            var9 = var10;
         }

         var10 = var23.W * var49;
         int var11 = var23.X * var51 + var9;
         int var12 = var30;
         var39 = var39 - 3 >> 1;
         int var13 = 1;
         if (var39 < var13 + D.b() + 5) {
            var39 = var13 + D.b() + 5;
         }

         var23.a(var27, var23.Y, var13, false);
         var39 = var23.a(var27, ab, var39, true);
         var27.setClip(0, 0, e, d);
         if (var8 < n()) {
            var8 = n();
         }

         var13 = d - var8 - var39 - 4 - var9;
         int var14 = var23.X;
         int var15;
         var15 = (var15 = D.b() - D.c) + (var15 >> 1);
         int var16;
         if ((var16 = var13 / var23.X) < var51 && var13 < var11 && var16 >= var15) {
            var51 = var16;
            var11 = var14 * var51 + var9;
         }

         if (var16 < var15 && var13 < var11) {
            var11 = (var14 = var13 / var15) * var15 + var9;
            var16 = var13 / var14;
         }

         if (var16 > var51 + 1 && var14 * (var51 + 1) + var9 < var13) {
            var51++;
            if (var16 > var51 + 1 && var14 * (var51 + 1) + var9 < var13) {
               var51++;
            }

            if (var16 > var51 + 1 && var14 * (var51 + 1) + var9 < var13) {
               var51++;
            }

            var11 = var14 * var51 + var9;
         }

         var12 -= var7;
         var10 += var7 + var7;
         var39 = (var13 = var15 = var39 + (d - var39 - var8 - 2 - var11 >> 1)) + (var9 >> 1);
         var27.setColor(0, 190, 58);
         var27.drawRect(var12, var13, var10 - 1, var11 - 1);
         var27.setClip(0, 0, e, d);
         var16 = 0;
         var7 = 0;

         while (++var7 < 5 && var23.ae > var16 + var14 - 1) {
            var16++;
         }

         var39 -= var16 * var51;
         var9 = var51 - (D.b() - D.c) >> 1;

         for (int var54 = 0; var54 < var23.X; var54++) {
            for (int var55 = 0; var55 < var23.W; var55++) {
               if (var54 >= var16 && var54 - var16 < var14) {
                  var10 = var30 + var55 * var49;
                  var11 = var39 + var54 * var51;
                  var12 = var49;
                  var13 = var51;
                  if (var55 == var23.ad & var54 == var23.ae) {
                     var27.setColor(0, 190, 58);
                     var27.drawRect(var10, var11, var12 - 1, var13 - 1);
                     var27.setColor(0, 190, 58);
                     var27.drawRect(var10 + 1, var11 + 1, var12 - 1 - 2, var13 - 1 - 2);
                  }

                  char var60;
                  if ((var60 = var23.b(var47)) == '<') {
                     var60 = 'C';
                  }

                  D.a(var27, var60, var30 + var55 * var49 + (var49 - (D.a(var60) - D.b) >> 1), var39 + var54 * var51 + var9, 20);
               }

               if (++var47 > var23.U + 2) {
                  break;
               }
            }
         }

         return true;
      } else {
         try {
            String var1 = "";
            String var2 = "";

            try {
               var1 = s[34][1];
            } catch (Exception var21) {
            }

            try {
               var2 = s[34][0];
            } catch (Exception var20) {
            }

            int var3 = D.b() - D.c;
            D.a(var0, var2, 4, d - var3 - 3, 20);
            D.a(var0, var1, e - D.a(var1) - 3, d - var3 - 3, 20);
         } catch (Exception var22) {
         }

         int var24 = 2;
         if (aD == null) {
            return true;
         }

         int var28 = E.b();
         if (aD[0] != null) {
            for (int var34 = 0; var34 < aD[0].length; var34++) {
               E.a(var0, aD[0][var34], e >> 1, var24, 17);
               var24 += var28;
            }
         }

         int var35 = var28;
         var24 += var35;
         if (aD[1] != null && aD[1].length > 0) {
            int var4 = aD[1].length;
            var28 = E.b() - E.c + 4;
            if (d >= 320) {
               var28 += 2;
            }

            int var5 = var4 * var28;
            var35 = P - var35 - var24;
            if (var5 >= var35) {
               var5 = (var4 = var35 / var28) * var28;
            }

            var24 += var35 - var5 >> 1;
            if (aB > aD[1].length - var4) {
               aB = aD[1].length - var4;
            }

            if (aB < 0) {
               aB = 0;
            }

            if (aB > l) {
               aB = l;
            }

            if (l - aB > var4 - 1) {
               aB = l - (var4 - 1);
            }

            var35 = E.b() - E.c;
            var5 = aB;

            for (int var6 = 0; var5 < aD[1].length && var6 < var4; var5++) {
               if (var5 == l) {
                  var0.setColor(0, 190, 58);
                  var0.fillRect(0, var24 - 2, e, var35 + 3 + 1);
                  var0.setColor(0, 0, 0);
                  var0.fillRect(0, var24 - 1, e, var35 + 1 + 1);
               }

               E.a(var0, aD[1][var5], e >> 1, var24, 17);
               var24 += var28;
               var6++;
            }

            return true;
         } else {
            return true;
         }
      }
   }
}
