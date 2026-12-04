/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.DeviceClass
 *  javax.bluetooth.DiscoveryListener
 *  javax.bluetooth.RemoteDevice
 *  javax.bluetooth.ServiceRecord
 */
import java.util.Vector;
import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;

final class a
implements DiscoveryListener {
    public Vector a = new Vector();

    public a(k k2) {
    }

    public final void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass) {
        deviceClass.getMajorDeviceClass();
        if (!this.a.contains(remoteDevice)) {
            this.a.addElement(remoteDevice);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void inquiryCompleted(int n2) {
        a a2 = this;
        synchronized (a2) {
            this.notify();
            return;
        }
    }

    public final void serviceSearchCompleted(int n2, int n3) {
    }

    public final void servicesDiscovered(int n2, ServiceRecord[] serviceRecordArray) {
    }
}

