/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.midlet.MIDlet;

public final class NET_Lizard
extends MIDlet {
    static NET_Lizard a;
    static r b;

    public NET_Lizard() {
        a = this;
        o.d();
        b = new r();
    }

    public final void destroyApp(boolean bl) {
        this.notifyDestroyed();
    }

    public final void pauseApp() {
        this.notifyPaused();
    }

    public static void a() {
        o.c();
        boolean bl = true;
        NET_Lizard nET_Lizard = a;
        nET_Lizard.notifyDestroyed();
        a.notifyDestroyed();
        a = null;
    }

    public final void startApp() {
        b.d();
    }
}

