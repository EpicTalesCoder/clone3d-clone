/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

public class m
extends Canvas {
    static int[] a;

    public m() {
        this.setFullScreenMode(true);
    }

    static final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        n6 = graphics.getTranslateX();
        int n8 = graphics.getTranslateY();
        graphics.translate(-n6, -n8);
        n2 += n6;
        n3 += n8;
        int n9 = 480;
        if (480 < n4) {
            n9 = n4;
        }
        if (a != null && n9 < a.length) {
            n9 = a.length;
        }
        boolean bl = true;
        try {
            n7 = 0 + (n7 << 24);
            if (Display.getDisplay((MIDlet)NET_Lizard.a).numAlphaLevels() > 2) {
                if (a == null || a.length != n9 || a[0] != n7) {
                    if (a == null || a.length != n9) {
                        if (a != null) {
                            a = null;
                        }
                        a = new int[n9];
                    }
                    int[] nArray = a;
                    int n10 = 0;
                    while (n10 < nArray.length) {
                        nArray[n10] = n7;
                        ++n10;
                    }
                }
                graphics.drawRGB(a, 0, 0, n2, n3, n4, n5, true);
                bl = false;
            }
        }
        catch (Exception exception) {}
        if (bl) {
            try {
                n7 = graphics.getColor();
                graphics.setColor(0);
                graphics.fillRect(n2, n3, n4, n5);
                graphics.setColor(n7);
            }
            catch (Exception exception) {}
        }
        graphics.translate(n6, n8);
    }

    public int getHeight() {
        return 320;
    }

    public int getWidth() {
        return 240;
    }

    public void paint(Graphics graphics) {
    }
}

