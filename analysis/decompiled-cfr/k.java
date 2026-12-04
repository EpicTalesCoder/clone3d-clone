/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.BluetoothStateException
 *  javax.bluetooth.DataElement
 *  javax.bluetooth.DiscoveryAgent
 *  javax.bluetooth.DiscoveryListener
 *  javax.bluetooth.L2CAPConnection
 *  javax.bluetooth.L2CAPConnectionNotifier
 *  javax.bluetooth.LocalDevice
 *  javax.bluetooth.RemoteDevice
 *  javax.bluetooth.ServiceRecord
 *  javax.bluetooth.UUID
 *  javax.microedition.io.Connection
 *  javax.microedition.io.Connector
 */
import java.util.Enumeration;
import javax.bluetooth.BluetoothStateException;
import javax.bluetooth.DataElement;
import javax.bluetooth.DiscoveryAgent;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.L2CAPConnection;
import javax.bluetooth.L2CAPConnectionNotifier;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;
import javax.bluetooth.UUID;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;

public final class k
implements Runnable {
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
    static boolean i;
    private t u;
    private L2CAPConnectionNotifier v;
    String j;
    private ServiceRecord w;
    private Thread x;

    static {
        i = false;
    }

    public k(int n2) {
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void c() {
        try {
            this.s = LocalDevice.getLocalDevice();
            this.p = this.s.getDiscoveryAgent();
            this.q = new a(this);
            this.s.setDiscoverable(10390323);
            UUID[] uUIDArray = this.q;
            synchronized (this.q) {
                this.p.startInquiry(10390323, (DiscoveryListener)this.q);
                try {
                    this.q.wait();
                }
                catch (InterruptedException interruptedException) {
                    c = false;
                    // ** MonitorExit[var1_1] (shouldn't be in output)
                    return;
                }
                this.o = this.q.a.elements();
                uUIDArray = new UUID[]{new UUID(this.k, false)};
                int[] nArray = new int[]{256};
                this.u = new t(this);
                while (this.o.hasMoreElements()) {
                    t t2 = this.u;
                    synchronized (t2) {
                        this.p.searchServices(nArray, uUIDArray, (RemoteDevice)this.o.nextElement(), (DiscoveryListener)this.u);
                        try {
                            this.u.wait();
                        }
                        catch (InterruptedException interruptedException) {
                            c = false;
                            return;
                        }
                    }
                }
            }
        }
        catch (BluetoothStateException bluetoothStateException) {
            c = false;
            return;
        }
        {
            if (this.u.a != null) {
                try {
                    this.j = this.u.a.getHostDevice().getFriendlyName(true);
                    LocalDevice.getLocalDevice().getFriendlyName();
                    b = this.u.a.getConnectionURL(0, false);
                    this.n = (L2CAPConnection)Connector.open((String)b);
                    c = true;
                }
                catch (Exception exception) {
                    c = false;
                    return;
                }
            } else {
                c = false;
                return;
            }
            return;
        }
    }

    final void a() {
        try {
            this.n.close();
        }
        catch (Exception exception) {}
        try {
            this.v.close();
        }
        catch (Exception exception) {}
        c = false;
        this.v = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void run() {
        block39: {
            i = true;
            if (this.f) {
                k k2 = this;
                try {
                    k2.s = LocalDevice.getLocalDevice();
                    k2.p = k2.s.getDiscoveryAgent();
                    k2.q = new a(k2);
                    k2.s.setDiscoverable(10390323);
                    UUID[] uUIDArray = k2.q;
                    // MONITORENTER : k2.q
                    k2.p.startInquiry(10390323, (DiscoveryListener)k2.q);
                    try {
                        k2.q.wait();
                    }
                    catch (InterruptedException interruptedException) {
                        c = false;
                        // MONITOREXIT : uUIDArray
                        break block39;
                    }
                    k2.o = k2.q.a.elements();
                    uUIDArray = new UUID[]{new UUID(k2.k, false)};
                    int[] nArray = new int[]{256};
                    k2.u = new t(k2);
                    while (k2.o.hasMoreElements()) {
                        t t2 = k2.u;
                        // MONITORENTER : t2
                        k2.p.searchServices(nArray, uUIDArray, (RemoteDevice)k2.o.nextElement(), (DiscoveryListener)k2.u);
                        try {
                            k2.u.wait();
                        }
                        catch (InterruptedException interruptedException) {
                            c = false;
                            // MONITOREXIT : t2
                            break block39;
                        }
                    }
                }
                catch (BluetoothStateException bluetoothStateException) {
                    c = false;
                    break block39;
                }
                if (k2.u.a != null) {
                    try {
                        k2.j = k2.u.a.getHostDevice().getFriendlyName(true);
                        LocalDevice.getLocalDevice().getFriendlyName();
                        b = k2.u.a.getConnectionURL(0, false);
                    }
                    catch (Exception exception) {}
                }
            } else {
                Object object;
                Object object2;
                if (a) {
                    object2 = this;
                    try {
                        ((k)object2).r = LocalDevice.getLocalDevice();
                        ((k)object2).r.setDiscoverable(10390323);
                        ((k)object2).v = (L2CAPConnectionNotifier)Connector.open((String)("btl2cap://localhost:" + ((k)object2).k));
                        ((k)object2).w = ((k)object2).r.getRecord((Connection)((k)object2).v);
                        ((k)object2).t = ((k)object2).r.getFriendlyName();
                        ((k)object2).w.setAttributeValue(((k)object2).l[0], new DataElement(32, (Object)((k)object2).t));
                        b = ((k)object2).w.getConnectionURL(0, true).substring(10, ((k)object2).w.getConnectionURL(0, true).length());
                        b = b.substring(0, b.indexOf(";"));
                        ((k)object2).n = ((k)object2).v.acceptAndOpen();
                        ((k)object2).v.close();
                        object = object2;
                        h = false;
                        ((k)object).e[0] = r.y;
                        try {
                            ((k)object).n.send(((k)object).e);
                            h = true;
                        }
                        catch (Exception exception) {
                            super.d();
                        }
                        c = true;
                    }
                    catch (Exception exception) {
                        c = false;
                    }
                } else if (b == null) {
                    this.c();
                } else {
                    object2 = this;
                    try {
                        ((k)object2).n = (L2CAPConnection)Connector.open((String)b);
                        c = true;
                    }
                    catch (Exception exception) {
                        c = false;
                    }
                    object = object2;
                    h = false;
                    try {
                        ((k)object).n.receive(((k)object).d);
                        h = true;
                        r.y = ((k)object).d[0];
                        ((k)object).g = 1;
                    }
                    catch (Exception exception) {
                        super.d();
                        ((k)object).g = (byte)-1;
                    }
                }
                if (c) {
                    object2 = this.d;
                    object = this.e;
                    h = false;
                    while (c) {
                        block40: {
                            try {
                                Thread.yield();
                            }
                            catch (Exception exception) {}
                            if (h) continue;
                            System.currentTimeMillis();
                            if (a) {
                                try {
                                    this.n.send((byte[])object);
                                    this.n.receive((byte[])object2);
                                    h = true;
                                    break block40;
                                }
                                catch (Exception exception) {
                                    this.d();
                                    continue;
                                }
                            }
                            try {
                                this.n.receive((byte[])object2);
                                this.n.send((byte[])object);
                                h = true;
                            }
                            catch (Exception exception) {
                                this.d();
                                continue;
                            }
                        }
                        System.currentTimeMillis();
                    }
                }
                try {
                    this.n.close();
                }
                catch (Exception exception) {}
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
        }
        catch (Exception exception) {}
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

