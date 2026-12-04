import java.io.InputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class x implements Runnable {
   static int a = -1;
   private static boolean d = false;
   private static r e;
   private static boolean f = true;
   private static boolean g = false;
   private static boolean h = false;
   private static boolean i = false;
   private static Object[] j;
   private static boolean k = true;
   private static boolean l = false;
   static x b;
   private static int m;
   private static int n = -1;
   private static int o = -1;
   private static long p = 0L;
   static int c = 100;

   private x(r var1) {
      e = var1;
   }

   public static void a(String var0, int var1) {
      j[var1] = null;
      InputStream var2 = null;

      try {
         var0 = var0.substring(0, var0.length() - 4) + ".mp3";
      } catch (Exception var14) {
      }

      try {
         try {
            var2 = e.getClass().getResourceAsStream(var0);
         } catch (Exception var12) {
         }

         try {
            if (var2 == null && !var0.endsWith(".mp3")) {
               var0 = var0.substring(0, var0.length() - 4) + ".mp3";
               var2 = e.getClass().getResourceAsStream(var0);
            }
         } catch (Exception var11) {
         }

         try {
            if (var2 == null && !var0.endsWith(".wav")) {
               var0 = var0.substring(0, var0.length() - 4) + ".wav";
               var2 = e.getClass().getResourceAsStream(var0);
            }
         } catch (Exception var10) {
         }

         try {
            if (var2 == null && !var0.endsWith(".amr")) {
               var0 = var0.substring(0, var0.length() - 4) + ".amr";
               var2 = e.getClass().getResourceAsStream(var0);
            }
         } catch (Exception var9) {
         }
      } catch (OutOfMemoryError var13) {
      }

      boolean var3 = true;
      int var4 = 0;

      do {
         var4++;

         try {
            try {
               if (var2 == null && !var0.endsWith(".mid")) {
                  var3 = false;
                  var0 = var0.substring(0, var0.length() - 4) + ".mid";
                  var2 = e.getClass().getResourceAsStream(var0);
               }
            } catch (Exception var7) {
            }

            try {
               String var5 = "audio/midi";
               if (var0.endsWith(".amr")) {
                  var5 = "audio/amr";
               }

               if (var0.endsWith(".wav")) {
                  var5 = "audio/X-wav";
               }

               if (var0.endsWith(".mp3")) {
                  var5 = "audio/mpeg";
               }

               j[var1] = Manager.createPlayer(var2, var5);
               ((Player)j[var1]).realize();
               ((Player)j[var1]).prefetch();
               var3 = false;
            } catch (Exception var6) {
            }
         } catch (OutOfMemoryError var8) {
         }
      } while (var3 && var4 <= 3);
   }

   private static void c(int var0) {
      if (j == null) {
         j = new Player[r.v + 1];
      }

      if (j[var0] == null || ((Player)j[var0]).getState() == 0) {
         String var1 = "/" + var0 + ".mp3";
         if (var0 == r.v) {
            var1 = "/mm.mid";
         }

         a(var1, var0);
      }
   }

   private static void e() {
      if (j == null) {
         f();
      }
   }

   private static void f() {
      if (j == null) {
         j = new Player[r.v + 1];
      }

      for (int var0 = 0; var0 < j.length; var0++) {
         if (j[var0] == null) {
            c(var0);
         }
      }
   }

   public final void run() {
      if (j == null) {
         f();
      }

      int var1 = -1;

      while (f) {
         if (n >= 0 && var1 >= 0 && var1 != n && !g()) {
            a(n, false);
            var1 = n;
            o = n;
         }

         try {
            Thread.sleep(3L);
         } catch (Exception var3) {
         }

         if (m >= 0) {
            d(m);
            var1 = m;
            m = -1;
         }

         try {
            Thread.sleep(17L);
         } catch (Exception var2) {
         }
      }
   }

   public static final void a() {
      if (g()) {
         try {
            ((VolumeControl)((Player)j[o]).getControl("VolumeControl")).setLevel(c);
            return;
         } catch (Exception var0) {
         }
      }
   }

   public static final void a(int var0) {
      if (j == null) {
         e();
      }

      d(var0);
   }

   private static void d(int var0) {
      if (j == null) {
         e();
      }

      a(var0, true);
   }

   public static final void b(int var0) {
      try {
         if (((Player)j[var0]).getState() == 400) {
            ((Player)j[var0]).stop();
         }

         ((Player)j[var0]).close();
      } catch (Exception var1) {
      }

      j[var0] = null;
   }

   public static void b() {
      m = -1;
      n = -1;
      if (j != null) {
         try {
            for (int var0 = 0; var0 < j.length; var0++) {
               b(var0);
            }
         } catch (Exception var1) {
         }
      }

      j = null;
   }

   private static void a(int var0, boolean var1) {
      if (!k || !g() || var0 >= o || o == r.v || o == 3 || o == 4) {
         if (o >= 0) {
            e(o);
         }

         int var2 = var0;

         try {
            if (j[var2] == null) {
               c(var2);
            }

            if (j[var2] != null) {
               if (((Player)j[var2]).getState() == 0) {
                  c(var2);
               }

               if (((Player)j[var2]).getState() == 100) {
                  ((Player)j[var2]).realize();
               }

               if (((Player)j[var2]).getState() == 200) {
                  ((Player)j[var2]).prefetch();
               }
            }
         } catch (Exception var7) {
         }

         try {
            ((Player)j[var0]).setMediaTime(-1L);
         } catch (Exception var6) {
         }

         if (var1) {
            try {
               byte var8 = 1;
               if (var0 == r.v) {
                  var8 = 3;
               }

               if (var0 == a) {
                  var8 = 100;
               }

               ((Player)j[var0]).setLoopCount(var8);
            } catch (Exception var5) {
            }
         }

         try {
            ((VolumeControl)((Player)j[var0]).getControl("VolumeControl")).setLevel(c);
         } catch (Exception var4) {
         }

         try {
            if (var1) {
               ((Player)j[var0]).start();
            }

            o = var0;
         } catch (Exception var3) {
         }
      }
   }

   public static final void a(r var0) {
      b = new x(var0);
   }

   private static boolean g() {
      try {
         return o >= 0 && j[o] != null && ((Player)j[o]).getState() == 400;
      } catch (Exception var0) {
         return false;
      }
   }

   private static void e(int var0) {
      if (var0 >= 0 && j[var0] != null) {
         try {
            if (((Player)j[var0]).getState() == 400) {
               ((Player)j[var0]).stop();
            }

            return;
         } catch (Exception var1) {
         }
      }
   }

   public static void c() {
      if (j != null) {
         try {
            for (int var0 = 0; var0 < j.length; var0++) {
               e(var0);
            }

            return;
         } catch (Exception var1) {
         }
      }
   }

   public static void d() {
      byte var0 = 110;
      long var1;
      if ((var1 = System.currentTimeMillis()) >= p) {
         try {
            Display.getDisplay(NET_Lizard.a).vibrate(110);
         } catch (Exception var3) {
         }

         p = var1 + 110L + 7L;
      }
   }
}
