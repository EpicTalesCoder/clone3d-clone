import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;

final class t implements DiscoveryListener {
   public ServiceRecord a;

   public t(k var1) {
   }

   public final void deviceDiscovered(RemoteDevice var1, DeviceClass var2) {
   }

   public final void inquiryCompleted(int var1) {
   }

   public final void serviceSearchCompleted(int var1, int var2) {
      synchronized (this) {
         this.notify();
      }
   }

   public final void servicesDiscovered(int var1, ServiceRecord[] var2) {
      this.a = var2[0];
   }
}
