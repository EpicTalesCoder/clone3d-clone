import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;

public class m extends Canvas {
   static int[] a;

   public m() {
      this.setFullScreenMode(true);
   }

   static final void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var5 = var0.getTranslateX();
      int var7 = var0.getTranslateY();
      var0.translate(-var5, -var7);
      var1 += var5;
      var2 += var7;
      int var8 = 480;
      if (480 < var3) {
         var8 = var3;
      }

      if (a != null && var8 < a.length) {
         var8 = a.length;
      }

      boolean var9 = true;

      try {
         var6 = 0 + (var6 << 24);
         if (Display.getDisplay(NET_Lizard.a).numAlphaLevels() > 2) {
            if (a == null || a.length != var8 || a[0] != var6) {
               if (a == null || a.length != var8) {
                  if (a != null) {
                     a = null;
                  }

                  a = new int[var8];
               }

               int[] var18 = a;

               for (int var10 = 0; var10 < var18.length; var10++) {
                  var18[var10] = var6;
               }
            }

            var0.drawRGB(a, 0, 0, var1, var2, var3, var4, true);
            var9 = false;
         }
      } catch (Exception var12) {
      }

      if (var9) {
         try {
            var6 = var0.getColor();
            var0.setColor(0);
            var0.fillRect(var1, var2, var3, var4);
            var0.setColor(var6);
         } catch (Exception var11) {
         }
      }

      var0.translate(var5, var7);
   }

   public int getHeight() {
      return 320;
   }

   public int getWidth() {
      return 240;
   }

   public void paint(Graphics var1) {
   }
}
