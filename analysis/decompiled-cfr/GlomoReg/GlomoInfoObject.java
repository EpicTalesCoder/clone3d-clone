/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.midlet.MIDlet
 */
package GlomoReg;

import GlomoReg.GlomoConstants;
import GlomoReg.GlomoUtil;
import java.util.Hashtable;
import javax.microedition.midlet.MIDlet;

public class GlomoInfoObject
implements GlomoConstants {
    public final Hashtable infoHash = new Hashtable(12);
    protected MIDlet mid;

    public final String info(String string) {
        return (String)this.infoHash.get(string);
    }

    public final String info(String string, String string2) {
        this.infoHash.put(string, string2);
        return string2;
    }

    public final boolean flag(String string) {
        String string2 = this.info(string);
        return string2.compareTo("0") != 0 && string2.compareTo("") != 0;
    }

    public final boolean flag(String string, boolean bl) {
        this.infoHash.put(string, bl ? "1" : "0");
        return bl;
    }

    public final int infoInt(String string) {
        String string2 = this.info(string);
        try {
            return string2 == "" ? 0 : Integer.parseInt(string2);
        }
        catch (Exception exception) {
            return 0;
        }
    }

    public final int infoInt(String string, int n2) {
        this.infoHash.put(string, String.valueOf(n2));
        return n2;
    }

    public final void init(MIDlet mIDlet) {
        this.mid = mIDlet;
    }

    public final String JAD(String string) {
        return GlomoUtil.JAD(this.mid, string);
    }

    public final void readFieldsFromArray(String[] stringArray, String[] stringArray2) {
        for (int i2 = 0; i2 < stringArray2.length && i2 < stringArray.length; ++i2) {
            if (stringArray[i2].compareTo("") == 0) continue;
            this.info(stringArray[i2], stringArray2[i2]);
        }
    }
}

