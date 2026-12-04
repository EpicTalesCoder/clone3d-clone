import javax.microedition.midlet.MIDlet;

public final class NET_Lizard extends MIDlet {
   static NET_Lizard a;
   static r b;

   public NET_Lizard() {
      a = this;
      o.d();
      b = new r();
   }

   public final void destroyApp(boolean var1) {
      this.notifyDestroyed();
   }

   public final void pauseApp() {
      this.notifyPaused();
   }

   public static void a() {
      o.c();
      boolean var0 = true;
      NET_Lizard var1 = a;
      a.notifyDestroyed();
      a.notifyDestroyed();
      a = null;
   }

   public final void startApp() {
      b.d();
   }
}
