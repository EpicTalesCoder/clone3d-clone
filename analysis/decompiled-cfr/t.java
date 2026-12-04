/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.DeviceClass
 *  javax.bluetooth.DiscoveryListener
 *  javax.bluetooth.RemoteDevice
 *  javax.bluetooth.ServiceRecord
 */
import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;

final class t
implements DiscoveryListener {
    public ServiceRecord a;

    public t(k k2) {
    }

    public final void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass) {
    }

    public final void inquiryCompleted(int n2) {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void serviceSearchCompleted(int n2, int n3) {
        t t2 = this;
        synchronized (t2) {
            this.notify();
            return;
        }
    }

    public final void servicesDiscovered(int n2, ServiceRecord[] serviceRecordArray) {
        this.a = serviceRecordArray[0];
    }
}

