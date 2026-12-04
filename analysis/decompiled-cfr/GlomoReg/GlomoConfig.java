/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.midlet.MIDlet
 */
package GlomoReg;

import GlomoReg.GlomoConstants;
import GlomoReg.GlomoCountry;
import GlomoReg.GlomoDistributer;
import GlomoReg.GlomoRMS;
import GlomoReg.GlomoUtil;
import javax.microedition.midlet.MIDlet;

public class GlomoConfig
implements GlomoConstants {
    private static String _version = "0";
    public static GlomoDistributer distInfo = new GlomoDistributer();
    public static GlomoCountry countryInfo = new GlomoCountry();
    public static final int cfgScheme = 1;
    private static MIDlet mid;
    private static String _sms_key_version;
    private static String[] _cfgContents;
    private static int _cfgContents_usage_count;

    public GlomoConfig(MIDlet mIDlet) {
        mid = mIDlet;
        distInfo.init(mIDlet);
        countryInfo.init(mIDlet);
    }

    public static String version() {
        return _version;
    }

    public static int versionInt() {
        return Integer.parseInt(_version);
    }

    public static boolean version_is(String string) {
        return string == _version;
    }

    public static String sms_key_version() {
        return distInfo.smsKeyVersion();
    }

    public static String[] cfgContents() {
        if (_cfgContents == null) {
            _cfgContents = GlomoUtil.readResourceAsArr(mid, "/glomo.cfg");
            _cfgContents_usage_count = 0;
        }
        ++_cfgContents_usage_count;
        return _cfgContents;
    }

    public static void release_cfgContents() {
        if (_cfgContents != null) {
            --_cfgContents_usage_count;
        }
        if (_cfgContents_usage_count == 0) {
            _cfgContents = null;
            _cfgContents_usage_count = 0;
        }
    }

    public final boolean setCountry(int n2) {
        if (n2 < 0) {
            return false;
        }
        GlomoCountry glomoCountry = countryInfo.readCountry_by_id(GlomoConfig.cfgContents(), GlomoCountry.readCountry_ID_by_NUM(n2));
        GlomoConfig.release_cfgContents();
        return this.setCountry(glomoCountry);
    }

    public final boolean setCountry(GlomoCountry glomoCountry) {
        GlomoRMS.CurrentCountry(glomoCountry == null ? -1 : GlomoCountry.readCountry_NUM_by_ID(glomoCountry.id_int()));
        if (glomoCountry != null) {
            countryInfo = glomoCountry;
        } else {
            countryInfo.id("-1");
        }
        return GlomoRMS.CurrentCountry() != -1;
    }

    public final boolean readConfig() {
        return this.readConfig(GlomoRMS.CurrentCountry());
    }

    public final String readCfgVersion() {
        _version = GlomoUtil.split(";", GlomoConfig.cfgContents()[0])[0];
        GlomoConfig.release_cfgContents();
        return _version;
    }

    public final boolean readConfig(int n2) {
        String[] stringArray = GlomoConfig.cfgContents();
        this.readCfgVersion();
        distInfo.readConfig_from_CFG(stringArray);
        if (countryInfo.readCountriesList(stringArray) <= n2) {
            n2 = -1;
        }
        GlomoConfig.release_cfgContents();
        return this.setCountry(n2);
    }

    public static final boolean is_JAD_config() {
        return GlomoUtil.JAD(mid, "c_0_code").compareTo("") != 0 || GlomoUtil.JAD(mid, "c_0_name").compareTo("") != 0;
    }

    static {
        _sms_key_version = "0";
        _cfgContents_usage_count = 0;
    }
}

