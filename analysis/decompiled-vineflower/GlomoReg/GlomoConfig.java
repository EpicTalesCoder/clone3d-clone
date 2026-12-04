package GlomoReg;

import javax.microedition.midlet.MIDlet;

public class GlomoConfig implements GlomoConstants {
   private static String _version = "0";
   public static GlomoDistributer distInfo = new GlomoDistributer();
   public static GlomoCountry countryInfo = new GlomoCountry();
   public static final int cfgScheme = 1;
   private static MIDlet mid;
   private static String _sms_key_version = "0";
   private static String[] _cfgContents;
   private static int _cfgContents_usage_count = 0;

   public GlomoConfig(MIDlet var1) {
      mid = var1;
      distInfo.init(var1);
      countryInfo.init(var1);
   }

   public static String version() {
      return _version;
   }

   public static int versionInt() {
      return Integer.parseInt(_version);
   }

   public static boolean version_is(String var0) {
      return var0 == _version;
   }

   public static String sms_key_version() {
      return distInfo.smsKeyVersion();
   }

   public static String[] cfgContents() {
      if (_cfgContents == null) {
         _cfgContents = GlomoUtil.readResourceAsArr(mid, "/glomo.cfg");
         _cfgContents_usage_count = 0;
      }

      _cfgContents_usage_count++;
      return _cfgContents;
   }

   public static void release_cfgContents() {
      if (_cfgContents != null) {
         _cfgContents_usage_count--;
      }

      if (_cfgContents_usage_count == 0) {
         _cfgContents = null;
         _cfgContents_usage_count = 0;
      }
   }

   public final boolean setCountry(int var1) {
      if (var1 < 0) {
         return false;
      }

      GlomoCountry var2 = countryInfo.readCountry_by_id(cfgContents(), GlomoCountry.readCountry_ID_by_NUM(var1));
      release_cfgContents();
      return this.setCountry(var2);
   }

   public final boolean setCountry(GlomoCountry var1) {
      GlomoRMS.CurrentCountry(var1 == null ? -1 : GlomoCountry.readCountry_NUM_by_ID(var1.id_int()));
      if (var1 != null) {
         countryInfo = var1;
      } else {
         countryInfo.id("-1");
      }

      return GlomoRMS.CurrentCountry() != -1;
   }

   public final boolean readConfig() {
      return this.readConfig(GlomoRMS.CurrentCountry());
   }

   public final String readCfgVersion() {
      _version = GlomoUtil.split(";", cfgContents()[0])[0];
      release_cfgContents();
      return _version;
   }

   public final boolean readConfig(int var1) {
      String[] var2 = cfgContents();
      this.readCfgVersion();
      distInfo.readConfig_from_CFG(var2);
      if (countryInfo.readCountriesList(var2) <= var1) {
         var1 = -1;
      }

      release_cfgContents();
      return this.setCountry(var1);
   }

   public static final boolean is_JAD_config() {
      return GlomoUtil.JAD(mid, "c_0_code").compareTo("") != 0 || GlomoUtil.JAD(mid, "c_0_name").compareTo("") != 0;
   }
}
