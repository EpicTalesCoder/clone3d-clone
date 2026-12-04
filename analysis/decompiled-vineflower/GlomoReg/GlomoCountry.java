package GlomoReg;

import java.util.Hashtable;
import java.util.Vector;

public class GlomoCountry extends GlomoInfoObject {
   public static final Vector countriesList = new Vector(0);
   public static final Hashtable countriesIdList = new Hashtable(0);
   public static final Hashtable countriesNamesList = new Hashtable(0);
   public static final Hashtable countriesCodesList = new Hashtable(0);
   public static final Hashtable CntryFieldsOrder = new Hashtable(4);

   public GlomoCountry() {
      String[] var1 = new String[]{
         "name",
         "prefix",
         "numReg",
         "priceReg",
         "prefix_bonus1",
         "numBonus1",
         "priceBonus1",
         "prefix_spec",
         "numSpec",
         "priceSpec",
         "prefix_subscribe_type1",
         "numSubscribeType1",
         "priceSubscribeType1",
         "durationSubscribeType1",
         "prefix_subscribe_type2",
         "numSubscribeType2",
         "priceSubscribeType2",
         "durationSubscribeType2",
         "prefix_subscribe_type3",
         "numSubscribeType3",
         "priceSubscribeType3",
         "durationSubscribeType3",
         "prefix_subscribe_type4",
         "numSubscribeType4",
         "priceSubscribeType4",
         "durationSubscribeType4",
         "specParam1",
         "specParam2",
         "specParam3",
         "specParam4"
      };
      String var2 = "name,pfxReg,snReg,priceReg,pfxBns1,snBns1,priceBns1,pfxSpec,snSpec,priceSpec,pfxSub1,snSub1,priceSub1,prmSub1,pfxSub2,snSub2,priceSub2,prmSub2,pfxSub3,snSub3,priceSub3,prmSub3,pfxSub4,snSub4,priceSub4,prmSub4,param1,param2,param3,param4";
      String[] var3 = new String[]{
         "name",
         "code",
         "prefix",
         "numReg",
         "priceReg",
         "paramReg",
         "prefix_bonus1",
         "numBonus1",
         "priceBonus1",
         "paramBonus1",
         "prefix_bonus2",
         "numBonus2",
         "priceBonus2",
         "paramBonus2",
         "prefix_bonus3",
         "numBonus3",
         "priceBonus3",
         "paramBonus3",
         "prefix_bonus4",
         "numBonus4",
         "priceBonus4",
         "paramBonus4",
         "prefix_subscribe_type1",
         "numSubscribeType1",
         "priceSubscribeType1",
         "durationSubscribeType1",
         "prefix_subscribe_type2",
         "numSubscribeType2",
         "priceSubscribeType2",
         "durationSubscribeType2",
         "prefix_subscribe_type3",
         "numSubscribeType3",
         "priceSubscribeType3",
         "durationSubscribeType3",
         "prefix_subscribe_type4",
         "numSubscribeType4",
         "priceSubscribeType4",
         "durationSubscribeType4",
         "prefix_spec",
         "numSpec",
         "priceSpec",
         "paramSpec",
         "specParam1",
         "specParam2",
         "specParam3",
         "specParam4"
      };
      String var4 = "name,code,pfxReg,snReg,priceReg,prmReg,pfxBns1,snBns1,priceBns1,prmBns1,pfxBns2,snBns2,priceBns2,prmBns2,pfxBns3,snBns3,priceBns3,prmBns3,pfxBns4,snBns4,priceBns4,prmBns4,pfxSub1,snSub1,priceSub1,prmSub1,pfxSub2,snSub2,priceSub2,prmSub2,pfxSub3,snSub3,priceSub3,prmSub3,pfxSub4,snSub4,priceSub4,prmSub4,pfxSpec,snSpec,priceSpec,prmSpec,param1,param2,param3,param4";
      if (!CntryFieldsOrder.contains("CFG_1")) {
         CntryFieldsOrder.put("CFG_1", var1);
      }

      if (!CntryFieldsOrder.contains("JAD_1")) {
         CntryFieldsOrder.put("JAD_1", GlomoUtil.split(",", var2));
      }

      if (!CntryFieldsOrder.contains("CFG_2")) {
         CntryFieldsOrder.put("CFG_2", var3);
      }

      if (!CntryFieldsOrder.contains("JAD_2")) {
         CntryFieldsOrder.put("JAD_2", GlomoUtil.split(",", var4));
      }

      this.id("-1");
      this.name("Russia");
      this.code("");
      this.prefix("BOMB");
      this.srvNumReg("1132");
      this.priceReg("94.00 RUR ex. VAT");
      this.paramReg("");
      this.prefix_bonus(1, "BOMB");
      this.srvNumBonus(1, "1132");
      this.priceBonus(1, "7.50 RUR ex. VAT");
      this.paramBonus(1, "");
      this.prefix_spec("SPEC");
      this.srvNumSpec("1136");
      this.priceSpec("50 RUR ex.VAT");
      this.paramSpec("");
      this.prefix_subscribe(5, "SUB1");
      this.srvNumSubscribe(5, "1133");
      this.priceSubscribe(5, "5.00 RUR ex. VAT");
      this.durationSubscribe(5, "1");
      this.prefix_subscribe(6, "SUB2");
      this.srvNumSubscribe(6, "1134");
      this.priceSubscribe(6, "25.00 RUR ex. VAT");
      this.durationSubscribe(6, "7");
      this.prefix_subscribe(7, "SUB3");
      this.srvNumSubscribe(7, "1135");
      this.priceSubscribe(7, "50.00 RUR ex. VAT");
      this.durationSubscribe(7, "14");
      this.prefix_subscribe(8, "SUB4");
      this.srvNumSubscribe(8, "1137");
      this.priceSubscribe(8, "100.00 RUR ex. VAT");
      this.durationSubscribe(8, "30");
      this.specParam1("");
      this.specParam2("");
      this.specParam3("");
      this.specParam4("");
   }

   public final String id() {
      return this.info("id");
   }

   public final int id_int() {
      return this.infoInt("id");
   }

   public final String name() {
      return this.info("name");
   }

   public final String code() {
      return this.info("code");
   }

   public final String prefix() {
      return this.info("prefix");
   }

   public final String prefix_bonus() {
      return this.prefix_bonus(1);
   }

   public final String prefix_bonus(int var1) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "prefix_bonus2" : (var1 == 3 ? "prefix_bonus3" : (var1 == 4 ? "prefix_bonus4" : "prefix_bonus1")))
            : "prefix_bonus1"
      );
   }

   public final String prefix_spec() {
      return this.info("prefix_spec");
   }

   public final String prefix_subscribe(int var1) {
      return this.info(
         var1 == 5
            ? "prefix_subscribe_type1"
            : (
               var1 == 6
                  ? "prefix_subscribe_type2"
                  : (var1 == 7 ? "prefix_subscribe_type3" : (var1 == 8 ? "prefix_subscribe_type4" : "prefix_subscribe_type1"))
            )
      );
   }

   public final String srvNumReg() {
      return this.info("numReg");
   }

   public final String srvNumBonus() {
      return this.srvNumBonus(1);
   }

   public final String srvNumBonus(int var1) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "numBonus2" : (var1 == 3 ? "numBonus3" : (var1 == 4 ? "numBonus4" : "numBonus1")))
            : "numBonus1"
      );
   }

   public final String srvNumSubscribe(int var1) {
      return this.info(
         var1 == 5
            ? "numSubscribeType1"
            : (var1 == 6 ? "numSubscribeType2" : (var1 == 7 ? "numSubscribeType3" : (var1 == 8 ? "numSubscribeType4" : "numSubscribeType1")))
      );
   }

   public final String srvNumSpec() {
      return this.info("numSpec");
   }

   public final String priceReg() {
      return this.info("priceReg");
   }

   public final String priceBonus() {
      return this.priceBonus(1);
   }

   public final String priceBonus(int var1) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "priceBonus2" : (var1 == 3 ? "priceBonus3" : (var1 == 4 ? "priceBonus4" : "priceBonus1")))
            : "priceBonus1"
      );
   }

   public final String priceSubscribe(int var1) {
      return this.info(
         var1 == 5
            ? "priceSubscribeType1"
            : (var1 == 6 ? "priceSubscribeType2" : (var1 == 7 ? "priceSubscribeType3" : (var1 == 8 ? "priceSubscribeType4" : "priceSubscribeType1")))
      );
   }

   public final String priceSpec() {
      return this.info("priceSpec");
   }

   public final String durationSubscribe(int var1) {
      return this.info(
         var1 == 5
            ? "durationSubscribeType1"
            : (
               var1 == 6
                  ? "durationSubscribeType2"
                  : (var1 == 7 ? "durationSubscribeType3" : (var1 == 8 ? "durationSubscribeType4" : "durationSubscribeType1"))
            )
      );
   }

   public final String paramReg() {
      return this.info("paramReg");
   }

   public final String paramBonus(int var1) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "paramBonus2" : (var1 == 3 ? "paramBonus3" : (var1 == 4 ? "paramBonus4" : "paramBonus1")))
            : "paramBonus1"
      );
   }

   public final String paramSpec() {
      return this.info("paramSpec");
   }

   public final String specParam1() {
      return this.info("specParam1");
   }

   public final String specParam2() {
      return this.info("specParam2");
   }

   public final String specParam3() {
      return this.info("specParam3");
   }

   public final String specParam4() {
      return this.info("specParam4");
   }

   public final String id(String var1) {
      return this.info("id", var1);
   }

   public final String name(String var1) {
      return this.info("name", var1);
   }

   public final String code(String var1) {
      return this.info("code", var1);
   }

   public final String prefix(String var1) {
      return this.info("prefix", var1);
   }

   public final String prefix_spec(String var1) {
      return this.info("prefix_spec", var1);
   }

   public final String prefix_bonus(int var1, String var2) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "prefix_bonus2" : (var1 == 3 ? "prefix_bonus3" : (var1 == 4 ? "prefix_bonus4" : "prefix_bonus1")))
            : "prefix_bonus1",
         var2
      );
   }

   public final String prefix_subscribe(int var1, String var2) {
      return this.info(
         var1 == 5
            ? "prefix_subscribe_type1"
            : (
               var1 == 6
                  ? "prefix_subscribe_type2"
                  : (var1 == 7 ? "prefix_subscribe_type3" : (var1 == 8 ? "prefix_subscribe_type4" : "prefix_subscribe_type1"))
            ),
         var2
      );
   }

   public final String srvNumReg(String var1) {
      return this.info("numReg", var1);
   }

   public final String srvNumBonus(int var1, String var2) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "numBonus2" : (var1 == 3 ? "numBonus3" : (var1 == 4 ? "numBonus4" : "numBonus1")))
            : "numBonus1",
         var2
      );
   }

   public final String srvNumSpec(String var1) {
      return this.info("numSpec", var1);
   }

   public final String srvNumSubscribe(int var1, String var2) {
      return this.info(
         var1 == 5
            ? "numSubscribeType1"
            : (var1 == 6 ? "numSubscribeType2" : (var1 == 7 ? "numSubscribeType3" : (var1 == 8 ? "numSubscribeType4" : "numSubscribeType1"))),
         var2
      );
   }

   public final String priceReg(String var1) {
      return this.info("priceReg", var1);
   }

   public final String priceBonus(int var1, String var2) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "priceBonus2" : (var1 == 3 ? "priceBonus3" : (var1 == 4 ? "priceBonus4" : "priceBonus1")))
            : "priceBonus1",
         var2
      );
   }

   public final String priceSpec(String var1) {
      return this.info("priceSpec", var1);
   }

   public final String priceSubscribe(int var1, String var2) {
      return this.info(
         var1 == 5
            ? "priceSubscribeType1"
            : (var1 == 6 ? "priceSubscribeType2" : (var1 == 7 ? "priceSubscribeType3" : (var1 == 8 ? "priceSubscribeType4" : "priceSubscribeType1"))),
         var2
      );
   }

   public final String durationSubscribe(int var1, String var2) {
      return this.info(
         var1 == 5
            ? "durationSubscribeType1"
            : (
               var1 == 6
                  ? "durationSubscribeType2"
                  : (var1 == 7 ? "durationSubscribeType3" : (var1 == 8 ? "durationSubscribeType4" : "durationSubscribeType1"))
            ),
         var2
      );
   }

   public final String paramReg(String var1) {
      return this.info("paramReg", var1);
   }

   public final String paramBonus(int var1, String var2) {
      return this.info(
         !GlomoConfig.version_is("1") && var1 != 1
            ? (var1 == 2 ? "paramBonus2" : (var1 == 3 ? "paramBonus3" : (var1 == 4 ? "paramBonus4" : "paramBonus1")))
            : "paramBonus1",
         var2
      );
   }

   public final String paramSpec(String var1) {
      return this.info("paramSpec", var1);
   }

   public final String specParam1(String var1) {
      return this.info("specParam1", var1);
   }

   public final String specParam2(String var1) {
      return this.info("specParam2", var1);
   }

   public final String specParam3(String var1) {
      return this.info("specParam3", var1);
   }

   public final String specParam4(String var1) {
      return this.info("specParam4", var1);
   }

   public final int addCountry(GlomoCountry var1, int var2) {
      return this.addCountry(var1.id_int(), var2, var1.name(), var1.code());
   }

   public final int addCountry(int var1, int var2, String var3, String var4) {
      int var5 = countriesList.size();
      countriesList.setSize(var5 + 1);
      countriesList.setElementAt(new GlomoCountry.GlomoCountryShort(var1, var3, var4), var5);
      countriesIdList.put(new Integer(GlomoConfig.is_JAD_config() ? var2 : var1), new Integer(var5));
      return var5;
   }

   public final int mapCountry(int var1) {
      if (var1 >= 0 && var1 < countriesList.size()) {
         GlomoCountry.GlomoCountryShort var2 = (GlomoCountry.GlomoCountryShort)countriesList.elementAt(var1);
         countriesNamesList.put(var2.name(), new Integer(var2.id()));
         countriesCodesList.put(var2.code(), new Integer(var2.id()));
         return var1;
      } else {
         return -1;
      }
   }

   public final GlomoCountry readFromArray(int var1, String[] var2) {
      this.id(String.valueOf(var1));
      this.readFieldsFromArray((String[])CntryFieldsOrder.get("CFG_" + GlomoConfig.version()), var2);
      return this;
   }

   public final int readCountriesList_from_JAD(String[] var1) {
      this.readCountriesList_from_CFG(var1);
      this.clearCountries();
      String var2 = "";
      String var3 = "";

      for (int var4 = 0;
         ((var2 = this.JAD("c_" + String.valueOf(var4) + "_code")) + (var3 = this.JAD("c_" + String.valueOf(var4) + "_name"))).compareTo("") != 0;
         var4++
      ) {
         int var6 = -1;
         GlomoCountry var5;
         if (null != (var5 = this.findMappedCountry_in_CFG(var1, var3, var2))) {
            var6 = var5.id_int();
         }

         if (var3.compareTo("") == 0) {
            var3 = var5 != null ? var5.name() : var2;
         } else if (var2.compareTo("") == 0) {
            var2 = var5 != null ? var5.code() : var3;
         }

         ((GlomoCountry.GlomoCountryShort)countriesList.elementAt(this.addCountry(var4, var6, var3, var2))).sec_id(var6);
      }

      return countriesList.size();
   }

   public final int readCountriesList_from_CFG(String[] var1) {
      GlomoCountry var2 = new GlomoCountry();
      this.clearCountries();
      this.clearMaps();
      byte var4 = 1;

      for (int var5 = var4; var5 < var1.length; var5++) {
         String[] var3 = GlomoUtil.split(";", var1[var5]);
         var2.readFromArray(var5, var3);
         if (var3.length > 1) {
            this.mapCountry(this.addCountry(var2, var2.id_int()));
         }
      }

      return countriesList.size();
   }

   public final int readCountriesList(String[] var1) {
      return GlomoConfig.is_JAD_config() ? this.readCountriesList_from_JAD(var1) : this.readCountriesList_from_CFG(var1);
   }

   public final GlomoCountry findMappedCountry_in_CFG(String[] var1, String var2, String var3) {
      int var4 = -1;
      if (var3.compareTo("") != 0 && countriesCodesList.containsKey(var3)) {
         var4 = (Integer)countriesCodesList.get(var3);
      } else if (var2.compareTo("") != 0 && countriesNamesList.containsKey(var2)) {
         var4 = (Integer)countriesNamesList.get(var2);
      }

      return var4 >= 0 ? this.readCountry_from_CFG(var1, var4) : null;
   }

   public final GlomoCountry.GlomoCountryShort getCountry_from_countriesList_by_id(int var1) {
      return (GlomoCountry.GlomoCountryShort)countriesList.elementAt((Integer)countriesIdList.get(new Integer(var1)));
   }

   public final GlomoCountry readCountry_from_JAD(String[] var1, int var2) {
      if (var2 < 0) {
         return null;
      }

      GlomoCountry var3 = this.readCountry_from_CFG(var1, this.getCountry_from_countriesList_by_id(var2).sec_id());
      String[] var4 = (String[])CntryFieldsOrder.get("JAD_" + GlomoConfig.version());
      String[] var5 = (String[])CntryFieldsOrder.get("CFG_" + GlomoConfig.version());

      for (int var6 = 0; var6 < var4.length; var6++) {
         String var7 = this.JAD("c_" + String.valueOf(((Integer)countriesIdList.get(new Integer(var2))).intValue()) + "_" + var4[var6]);
         if (var7.compareTo("") != 0) {
            var3.info(var5[var6], var7);
         }
      }

      return var3;
   }

   public final GlomoCountry readCountry_from_CFG(String[] var1, int var2) {
      if (var2 < var1.length && var2 >= 0) {
         GlomoCountry var3 = new GlomoCountry();
         var3.init(this.mid);
         var3.readFromArray(var2, GlomoUtil.split(";", var1[var2]));
         return var3;
      } else {
         return null;
      }
   }

   public final GlomoCountry readCountry_by_id(String[] var1, int var2) {
      return GlomoConfig.is_JAD_config() ? this.readCountry_from_JAD(var1, var2) : this.readCountry_from_CFG(var1, var2);
   }

   public static final int readCountry_ID_by_NUM(int var0) {
      if (var0 >= 0 && var0 < countriesList.size()) {
         return GlomoConfig.is_JAD_config()
            ? ((GlomoCountry.GlomoCountryShort)countriesList.elementAt(var0)).sec_id()
            : ((GlomoCountry.GlomoCountryShort)countriesList.elementAt(var0)).id();
      } else {
         return -1;
      }
   }

   public static final int readCountry_NUM_by_ID(int var0) {
      Integer var1 = (Integer)countriesIdList.get(new Integer(var0));
      return var1 == null ? -1 : var1;
   }

   public final void clearCountries() {
      countriesList.setSize(0);
      countriesIdList.clear();
   }

   public final void clearMaps() {
      countriesCodesList.clear();
      countriesNamesList.clear();
   }

   public final class GlomoCountryShort {
      private int _id = -1;
      private int _sec_id = -1;
      private String _name = "";
      private String _code = "";

      public GlomoCountryShort(int var2, String var3, String var4) {
         this._id = var2;
         this._sec_id = var2;
         this._name = var3;
         this._code = var4;
      }

      public String name() {
         return this._name == "" ? this._code : this._name;
      }

      public String code() {
         return this._code;
      }

      public String name(String var1) {
         return this._name = var1;
      }

      public String code(String var1) {
         return this._code = var1;
      }

      public int id() {
         return this._id;
      }

      public int sec_id() {
         return this._sec_id;
      }

      public int sec_id(int var1) {
         return this._sec_id = var1;
      }
   }
}
