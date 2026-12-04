import java.util.Enumeration;
import javax.bluetooth.BluetoothStateException;
import javax.bluetooth.DataElement;
import javax.bluetooth.DiscoveryAgent;
import javax.bluetooth.L2CAPConnection;
import javax.bluetooth.L2CAPConnectionNotifier;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;
import javax.bluetooth.UUID;
import javax.microedition.io.Connector;

public final class k implements Runnable {
   private String k = "1020304050d0708093a1b121d1e1f101";
   static boolean a;
   static String b;
   private int[] l = new int[1];
   private String m;
   private L2CAPConnection n;
   static boolean c;
   byte[] d;
   byte[] e;
   private Enumeration o;
   private DiscoveryAgent p;
   boolean f;
   byte g;
   private a q;
   private LocalDevice r;
   private LocalDevice s;
   private String t;
   static boolean h;
   static boolean i = false;
   private t u;
   private L2CAPConnectionNotifier v;
   String j;
   private ServiceRecord w;
   private Thread x;

   public k(int var1) {
      this.l[0] = 256;
      this.n = null;
      this.v = null;
      this.m = null;
      this.w = null;
      this.r = null;
      this.q = null;
      this.u = null;
      this.s = null;
      this.p = null;
      this.o = null;
      this.x = null;
      b = null;
      h = false;
      this.f = false;
      this.d = new byte[385];
      this.e = new byte[385];
   }

   private void c() {
      try {
         this.s = LocalDevice.getLocalDevice();
         this.p = this.s.getDiscoveryAgent();
         this.q = new a(this);
         this.s.setDiscoverable(10390323);
         synchronized (this.q) {
            this.p.startInquiry(10390323, this.q);

            try {
               this.q.wait();
            } catch (InterruptedException var7) {
               c = false;
               return;
            }
         }

         this.o = this.q.a.elements();
         UUID[] var10 = new UUID[]{new UUID(this.k, false)};
         int[] var2 = new int[]{256};
         this.u = new t(this);

         while (this.o.hasMoreElements()) {
            synchronized (this.u) {
               this.p.searchServices(var2, var10, (RemoteDevice)this.o.nextElement(), this.u);

               try {
                  this.u.wait();
               } catch (InterruptedException var5) {
                  c = false;
                  return;
               }
            }
         }
      } catch (BluetoothStateException var9) {
         c = false;
         return;
      }

      if (this.u.a != null) {
         try {
            this.j = this.u.a.getHostDevice().getFriendlyName(true);
            LocalDevice.getLocalDevice().getFriendlyName();
            b = this.u.a.getConnectionURL(0, false);
            this.n = (L2CAPConnection)Connector.open(b);
            c = true;
         } catch (Exception var4) {
            c = false;
         }
      } else {
         c = false;
      }
   }

   final void a() {
      try {
         this.n.close();
      } catch (Exception var2) {
      }

      try {
         this.v.close();
      } catch (Exception var1) {
      }

      c = false;
      this.v = null;
   }

   public final void run() {
      i = true;
      label151:
      if (this.f) {
         k var1 = this;

         try {
            var1.s = LocalDevice.getLocalDevice();
            var1.p = var1.s.getDiscoveryAgent();
            var1.q = new a(var1);
            var1.s.setDiscoverable(10390323);
            synchronized (var1.q) {
               var1.p.startInquiry(10390323, var1.q);

               try {
                  var1.q.wait();
               } catch (InterruptedException var16) {
                  c = false;
                  break label151;
               }
            }

            var1.o = var1.q.a.elements();
            UUID[] var22 = new UUID[]{new UUID(var1.k, false)};
            int[] var3 = new int[]{256};
            var1.u = new t(var1);

            while (var1.o.hasMoreElements()) {
               synchronized (var1.u) {
                  var1.p.searchServices(var3, var22, (RemoteDevice)var1.o.nextElement(), var1.u);

                  try {
                     var1.u.wait();
                  } catch (InterruptedException var14) {
                     c = false;
                     break label151;
                  }
               }
            }
         } catch (BluetoothStateException var18) {
            c = false;
            break label151;
         }

         if (var1.u.a != null) {
            try {
               var1.j = var1.u.a.getHostDevice().getFriendlyName(true);
               LocalDevice.getLocalDevice().getFriendlyName();
               b = var1.u.a.getConnectionURL(0, false);
            } catch (Exception var11) {
            }
         }
      } else {
         if (a) {
            k var19 = this;

            try {
               var19.r = LocalDevice.getLocalDevice();
               var19.r.setDiscoverable(10390323);
               var19.v = (L2CAPConnectionNotifier)Connector.open("btl2cap://localhost:" + var19.k);
               var19.w = var19.r.getRecord(var19.v);
               var19.t = var19.r.getFriendlyName();
               var19.w.setAttributeValue(var19.l[0], new DataElement(32, var19.t));
               b = (b = var19.w.getConnectionURL(0, true).substring(10, var19.w.getConnectionURL(0, true).length())).substring(0, b.indexOf(";"));
               var19.n = var19.v.acceptAndOpen();
               var19.v.close();
               k var23 = var19;
               h = false;
               var23.e[0] = r.y;

               try {
                  var23.n.send(var23.e);
                  h = true;
               } catch (Exception var9) {
                  var23.d();
               }

               c = true;
            } catch (Exception var10) {
               c = false;
            }
         } else if (b == null) {
            this.c();
         } else {
            k var20 = this;

            try {
               var20.n = (L2CAPConnection)Connector.open(b);
               c = true;
            } catch (Exception var8) {
               c = false;
            }

            k var24 = var20;
            h = false;

            try {
               var24.n.receive(var24.d);
               h = true;
               r.y = var24.d[0];
               var24.g = 1;
            } catch (Exception var7) {
               var24.d();
               var24.g = -1;
            }
         }

         if (c) {
            byte[] var21 = this.d;
            byte[] var25 = this.e;
            h = false;

            label127:
            while (true) {
               while (true) {
                  if (!c) {
                     break label127;
                  }

                  try {
                     Thread.yield();
                  } catch (Exception var6) {
                  }

                  if (!h) {
                     System.currentTimeMillis();
                     if (a) {
                        try {
                           this.n.send(var25);
                           this.n.receive(var21);
                           h = true;
                           break;
                        } catch (Exception var12) {
                           this.d();
                        }
                     } else {
                        try {
                           this.n.receive(var21);
                           this.n.send(var25);
                           h = true;
                           break;
                        } catch (Exception var13) {
                           this.d();
                        }
                     }
                  }
               }

               System.currentTimeMillis();
            }
         }

         try {
            this.n.close();
         } catch (Exception var5) {
         }

         this.n = null;
         h = false;
         this.v = null;
         this.m = null;
         this.w = null;
         this.r = null;
         this.q = null;
         this.u = null;
         this.s = null;
         this.p = null;
         this.o = null;
         b = null;
         c = false;
         this.f = false;
      }

      this.f = false;
      i = false;
   }

   public final void b() {
      this.x = null;
      c = false;
      this.x = new Thread(this);
      this.x.start();
   }

   private void d() {
      c = false;

      try {
         this.n.close();
      } catch (Exception var1) {
      }

      this.n = null;
      this.f = false;
      h = false;
      this.v = null;
      this.m = null;
      this.w = null;
      this.r = null;
      this.q = null;
      this.u = null;
      this.s = null;
      this.p = null;
      this.o = null;
      b = null;
   }
}
