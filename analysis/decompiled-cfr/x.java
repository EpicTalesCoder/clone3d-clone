/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 *  javax.microedition.midlet.MIDlet
 */
import java.io.InputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.midlet.MIDlet;

public final class x
implements Runnable {
    static int a;
    private static boolean d;
    private static r e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static Object[] j;
    private static boolean k;
    private static boolean l;
    static x b;
    private static int m;
    private static int n;
    private static int o;
    private static long p;
    static int c;

    static {
        i = false;
        k = true;
        h = false;
        g = false;
        d = false;
        l = false;
        n = -1;
        c = 100;
        a = -1;
        f = true;
        o = -1;
        p = 0L;
    }

    private x(r r2) {
        e = r2;
    }

    public static void a(String string, int n2) {
        x.j[n2] = null;
        InputStream inputStream = null;
        try {
            string = string.substring(0, string.length() - 4) + ".mp3";
        }
        catch (Exception exception) {}
        try {
            try {
                inputStream = e.getClass().getResourceAsStream(string);
            }
            catch (Exception exception) {}
            try {
                if (inputStream == null && !string.endsWith(".mp3")) {
                    string = string.substring(0, string.length() - 4) + ".mp3";
                    inputStream = e.getClass().getResourceAsStream(string);
                }
            }
            catch (Exception exception) {}
            try {
                if (inputStream == null && !string.endsWith(".wav")) {
                    string = string.substring(0, string.length() - 4) + ".wav";
                    inputStream = e.getClass().getResourceAsStream(string);
                }
            }
            catch (Exception exception) {}
            try {
                if (inputStream == null && !string.endsWith(".amr")) {
                    string = string.substring(0, string.length() - 4) + ".amr";
                    inputStream = e.getClass().getResourceAsStream(string);
                }
            }
            catch (Exception exception) {}
        }
        catch (OutOfMemoryError outOfMemoryError) {}
        boolean bl = true;
        int n3 = 0;
        do {
            ++n3;
            try {
                try {
                    if (inputStream == null && !string.endsWith(".mid")) {
                        bl = false;
                        string = string.substring(0, string.length() - 4) + ".mid";
                        inputStream = e.getClass().getResourceAsStream(string);
                    }
                }
                catch (Exception exception) {}
                try {
                    String string2 = "audio/midi";
                    if (string.endsWith(".amr")) {
                        string2 = "audio/amr";
                    }
                    if (string.endsWith(".wav")) {
                        string2 = "audio/X-wav";
                    }
                    if (string.endsWith(".mp3")) {
                        string2 = "audio/mpeg";
                    }
                    x.j[n2] = Manager.createPlayer((InputStream)inputStream, (String)string2);
                    ((Player)j[n2]).realize();
                    ((Player)j[n2]).prefetch();
                    bl = false;
                }
                catch (Exception exception) {}
            }
            catch (OutOfMemoryError outOfMemoryError) {}
        } while (bl && n3 <= 3);
    }

    private static void c(int n2) {
        if (j == null) {
            j = new Player[r.v + 1];
        }
        if (j[n2] != null && ((Player)j[n2]).getState() != 0) {
            return;
        }
        String string = "/" + n2 + ".mp3";
        if (n2 == r.v) {
            string = "/mm.mid";
        }
        x.a(string, n2);
    }

    private static void e() {
        if (j == null) {
            x.f();
        }
    }

    private static void f() {
        if (j == null) {
            j = new Player[r.v + 1];
        }
        int n2 = 0;
        while (n2 < j.length) {
            if (j[n2] == null) {
                x.c(n2);
            }
            ++n2;
        }
    }

    public final void run() {
        if (j == null) {
            x.f();
        }
        int n2 = -1;
        while (f) {
            if (n >= 0 && n2 >= 0 && n2 != n && !x.g()) {
                x.a(n, false);
                o = n2 = n;
            }
            try {
                Thread.sleep(3L);
            }
            catch (Exception exception) {}
            if (m >= 0) {
                x.d(m);
                n2 = m;
                m = -1;
            }
            try {
                Thread.sleep(17L);
            }
            catch (Exception exception) {}
        }
    }

    public static final void a() {
        if (x.g()) {
            try {
                ((VolumeControl)((Player)j[o]).getControl("VolumeControl")).setLevel(c);
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static final void a(int n2) {
        if (j == null) {
            x.e();
        }
        x.d(n2);
    }

    private static void d(int n2) {
        if (j == null) {
            x.e();
        }
        x.a(n2, true);
    }

    public static final void b(int n2) {
        try {
            if (((Player)j[n2]).getState() == 400) {
                ((Player)j[n2]).stop();
            }
            ((Player)j[n2]).close();
        }
        catch (Exception exception) {}
        x.j[n2] = null;
    }

    public static void b() {
        m = -1;
        n = -1;
        if (j != null) {
            try {
                int n2 = 0;
                while (n2 < j.length) {
                    x.b(n2);
                    ++n2;
                }
            }
            catch (Exception exception) {}
        }
        j = null;
    }

    private static void a(int n2, boolean bl) {
        if (k && x.g() && n2 < o && o != r.v && o != 3 && o != 4) {
            return;
        }
        if (o >= 0) {
            x.e(o);
        }
        int n3 = n2;
        try {
            if (j[n3] == null) {
                x.c(n3);
            }
            if (j[n3] != null) {
                if (((Player)j[n3]).getState() == 0) {
                    x.c(n3);
                }
                if (((Player)j[n3]).getState() == 100) {
                    ((Player)j[n3]).realize();
                }
                if (((Player)j[n3]).getState() == 200) {
                    ((Player)j[n3]).prefetch();
                }
            }
        }
        catch (Exception exception) {}
        try {
            ((Player)j[n2]).setMediaTime(-1L);
        }
        catch (Exception exception) {}
        if (bl) {
            try {
                n3 = 1;
                if (n2 == r.v) {
                    n3 = 3;
                }
                if (n2 == a) {
                    n3 = 100;
                }
                ((Player)j[n2]).setLoopCount(n3);
            }
            catch (Exception exception) {}
        }
        try {
            ((VolumeControl)((Player)j[n2]).getControl("VolumeControl")).setLevel(c);
        }
        catch (Exception exception) {}
        try {
            if (bl) {
                ((Player)j[n2]).start();
            }
            o = n2;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final void a(r r2) {
        b = new x(r2);
    }

    private static boolean g() {
        try {
            return o >= 0 && j[o] != null && ((Player)j[o]).getState() == 400;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static void e(int n2) {
        if (n2 >= 0 && j[n2] != null) {
            try {
                if (((Player)j[n2]).getState() == 400) {
                    ((Player)j[n2]).stop();
                }
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static void c() {
        if (j != null) {
            try {
                int n2 = 0;
                while (n2 < j.length) {
                    x.e(n2);
                    ++n2;
                }
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static void d() {
        int n2 = 110;
        long l2 = System.currentTimeMillis();
        if (l2 >= p) {
            try {
                Display.getDisplay((MIDlet)NET_Lizard.a).vibrate(110);
            }
            catch (Exception exception) {}
            p = l2 + 110L + 7L;
        }
    }
}

