/*
 * Decompiled with CFR 0.152.
 */
package GlomoReg;

import GlomoReg.GlomoConfig;
import GlomoReg.GlomoInfoObject;
import GlomoReg.GlomoUtil;
import java.util.Hashtable;
import java.util.Vector;

public class GlomoCountry
extends GlomoInfoObject {
    public static final Vector countriesList = new Vector(0);
    public static final Hashtable countriesIdList = new Hashtable(0);
    public static final Hashtable countriesNamesList = new Hashtable(0);
    public static final Hashtable countriesCodesList = new Hashtable(0);
    public static final Hashtable CntryFieldsOrder = new Hashtable(4);

    public GlomoCountry() {
        String[] stringArray = new String[]{"name", "prefix", "numReg", "priceReg", "prefix_bonus1", "numBonus1", "priceBonus1", "prefix_spec", "numSpec", "priceSpec", "prefix_subscribe_type1", "numSubscribeType1", "priceSubscribeType1", "durationSubscribeType1", "prefix_subscribe_type2", "numSubscribeType2", "priceSubscribeType2", "durationSubscribeType2", "prefix_subscribe_type3", "numSubscribeType3", "priceSubscribeType3", "durationSubscribeType3", "prefix_subscribe_type4", "numSubscribeType4", "priceSubscribeType4", "durationSubscribeType4", "specParam1", "specParam2", "specParam3", "specParam4"};
        String string = "name,pfxReg,snReg,priceReg,pfxBns1,snBns1,priceBns1,pfxSpec,snSpec,priceSpec,pfxSub1,snSub1,priceSub1,prmSub1,pfxSub2,snSub2,priceSub2,prmSub2,pfxSub3,snSub3,priceSub3,prmSub3,pfxSub4,snSub4,priceSub4,prmSub4,param1,param2,param3,param4";
        String[] stringArray2 = new String[]{"name", "code", "prefix", "numReg", "priceReg", "paramReg", "prefix_bonus1", "numBonus1", "priceBonus1", "paramBonus1", "prefix_bonus2", "numBonus2", "priceBonus2", "paramBonus2", "prefix_bonus3", "numBonus3", "priceBonus3", "paramBonus3", "prefix_bonus4", "numBonus4", "priceBonus4", "paramBonus4", "prefix_subscribe_type1", "numSubscribeType1", "priceSubscribeType1", "durationSubscribeType1", "prefix_subscribe_type2", "numSubscribeType2", "priceSubscribeType2", "durationSubscribeType2", "prefix_subscribe_type3", "numSubscribeType3", "priceSubscribeType3", "durationSubscribeType3", "prefix_subscribe_type4", "numSubscribeType4", "priceSubscribeType4", "durationSubscribeType4", "prefix_spec", "numSpec", "priceSpec", "paramSpec", "specParam1", "specParam2", "specParam3", "specParam4"};
        String string2 = "name,code,pfxReg,snReg,priceReg,prmReg,pfxBns1,snBns1,priceBns1,prmBns1,pfxBns2,snBns2,priceBns2,prmBns2,pfxBns3,snBns3,priceBns3,prmBns3,pfxBns4,snBns4,priceBns4,prmBns4,pfxSub1,snSub1,priceSub1,prmSub1,pfxSub2,snSub2,priceSub2,prmSub2,pfxSub3,snSub3,priceSub3,prmSub3,pfxSub4,snSub4,priceSub4,prmSub4,pfxSpec,snSpec,priceSpec,prmSpec,param1,param2,param3,param4";
        if (!CntryFieldsOrder.contains("CFG_1")) {
            CntryFieldsOrder.put("CFG_1", stringArray);
        }
        if (!CntryFieldsOrder.contains("JAD_1")) {
            CntryFieldsOrder.put("JAD_1", GlomoUtil.split(",", string));
        }
        if (!CntryFieldsOrder.contains("CFG_2")) {
            CntryFieldsOrder.put("CFG_2", stringArray2);
        }
        if (!CntryFieldsOrder.contains("JAD_2")) {
            CntryFieldsOrder.put("JAD_2", GlomoUtil.split(",", string2));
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

    public final String prefix_bonus(int n2) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "prefix_bonus1" : (n2 == 2 ? "prefix_bonus2" : (n2 == 3 ? "prefix_bonus3" : (n2 == 4 ? "prefix_bonus4" : "prefix_bonus1"))));
    }

    public final String prefix_spec() {
        return this.info("prefix_spec");
    }

    public final String prefix_subscribe(int n2) {
        return this.info(n2 == 5 ? "prefix_subscribe_type1" : (n2 == 6 ? "prefix_subscribe_type2" : (n2 == 7 ? "prefix_subscribe_type3" : (n2 == 8 ? "prefix_subscribe_type4" : "prefix_subscribe_type1"))));
    }

    public final String srvNumReg() {
        return this.info("numReg");
    }

    public final String srvNumBonus() {
        return this.srvNumBonus(1);
    }

    public final String srvNumBonus(int n2) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "numBonus1" : (n2 == 2 ? "numBonus2" : (n2 == 3 ? "numBonus3" : (n2 == 4 ? "numBonus4" : "numBonus1"))));
    }

    public final String srvNumSubscribe(int n2) {
        return this.info(n2 == 5 ? "numSubscribeType1" : (n2 == 6 ? "numSubscribeType2" : (n2 == 7 ? "numSubscribeType3" : (n2 == 8 ? "numSubscribeType4" : "numSubscribeType1"))));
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

    public final String priceBonus(int n2) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "priceBonus1" : (n2 == 2 ? "priceBonus2" : (n2 == 3 ? "priceBonus3" : (n2 == 4 ? "priceBonus4" : "priceBonus1"))));
    }

    public final String priceSubscribe(int n2) {
        return this.info(n2 == 5 ? "priceSubscribeType1" : (n2 == 6 ? "priceSubscribeType2" : (n2 == 7 ? "priceSubscribeType3" : (n2 == 8 ? "priceSubscribeType4" : "priceSubscribeType1"))));
    }

    public final String priceSpec() {
        return this.info("priceSpec");
    }

    public final String durationSubscribe(int n2) {
        return this.info(n2 == 5 ? "durationSubscribeType1" : (n2 == 6 ? "durationSubscribeType2" : (n2 == 7 ? "durationSubscribeType3" : (n2 == 8 ? "durationSubscribeType4" : "durationSubscribeType1"))));
    }

    public final String paramReg() {
        return this.info("paramReg");
    }

    public final String paramBonus(int n2) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "paramBonus1" : (n2 == 2 ? "paramBonus2" : (n2 == 3 ? "paramBonus3" : (n2 == 4 ? "paramBonus4" : "paramBonus1"))));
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

    public final String id(String string) {
        return this.info("id", string);
    }

    public final String name(String string) {
        return this.info("name", string);
    }

    public final String code(String string) {
        return this.info("code", string);
    }

    public final String prefix(String string) {
        return this.info("prefix", string);
    }

    public final String prefix_spec(String string) {
        return this.info("prefix_spec", string);
    }

    public final String prefix_bonus(int n2, String string) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "prefix_bonus1" : (n2 == 2 ? "prefix_bonus2" : (n2 == 3 ? "prefix_bonus3" : (n2 == 4 ? "prefix_bonus4" : "prefix_bonus1"))), string);
    }

    public final String prefix_subscribe(int n2, String string) {
        return this.info(n2 == 5 ? "prefix_subscribe_type1" : (n2 == 6 ? "prefix_subscribe_type2" : (n2 == 7 ? "prefix_subscribe_type3" : (n2 == 8 ? "prefix_subscribe_type4" : "prefix_subscribe_type1"))), string);
    }

    public final String srvNumReg(String string) {
        return this.info("numReg", string);
    }

    public final String srvNumBonus(int n2, String string) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "numBonus1" : (n2 == 2 ? "numBonus2" : (n2 == 3 ? "numBonus3" : (n2 == 4 ? "numBonus4" : "numBonus1"))), string);
    }

    public final String srvNumSpec(String string) {
        return this.info("numSpec", string);
    }

    public final String srvNumSubscribe(int n2, String string) {
        return this.info(n2 == 5 ? "numSubscribeType1" : (n2 == 6 ? "numSubscribeType2" : (n2 == 7 ? "numSubscribeType3" : (n2 == 8 ? "numSubscribeType4" : "numSubscribeType1"))), string);
    }

    public final String priceReg(String string) {
        return this.info("priceReg", string);
    }

    public final String priceBonus(int n2, String string) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "priceBonus1" : (n2 == 2 ? "priceBonus2" : (n2 == 3 ? "priceBonus3" : (n2 == 4 ? "priceBonus4" : "priceBonus1"))), string);
    }

    public final String priceSpec(String string) {
        return this.info("priceSpec", string);
    }

    public final String priceSubscribe(int n2, String string) {
        return this.info(n2 == 5 ? "priceSubscribeType1" : (n2 == 6 ? "priceSubscribeType2" : (n2 == 7 ? "priceSubscribeType3" : (n2 == 8 ? "priceSubscribeType4" : "priceSubscribeType1"))), string);
    }

    public final String durationSubscribe(int n2, String string) {
        return this.info(n2 == 5 ? "durationSubscribeType1" : (n2 == 6 ? "durationSubscribeType2" : (n2 == 7 ? "durationSubscribeType3" : (n2 == 8 ? "durationSubscribeType4" : "durationSubscribeType1"))), string);
    }

    public final String paramReg(String string) {
        return this.info("paramReg", string);
    }

    public final String paramBonus(int n2, String string) {
        return this.info(GlomoConfig.version_is("1") || n2 == 1 ? "paramBonus1" : (n2 == 2 ? "paramBonus2" : (n2 == 3 ? "paramBonus3" : (n2 == 4 ? "paramBonus4" : "paramBonus1"))), string);
    }

    public final String paramSpec(String string) {
        return this.info("paramSpec", string);
    }

    public final String specParam1(String string) {
        return this.info("specParam1", string);
    }

    public final String specParam2(String string) {
        return this.info("specParam2", string);
    }

    public final String specParam3(String string) {
        return this.info("specParam3", string);
    }

    public final String specParam4(String string) {
        return this.info("specParam4", string);
    }

    public final int addCountry(GlomoCountry glomoCountry, int n2) {
        return this.addCountry(glomoCountry.id_int(), n2, glomoCountry.name(), glomoCountry.code());
    }

    public final int addCountry(int n2, int n3, String string, String string2) {
        int n4 = countriesList.size();
        countriesList.setSize(n4 + 1);
        countriesList.setElementAt(new GlomoCountryShort(n2, string, string2), n4);
        countriesIdList.put(new Integer(GlomoConfig.is_JAD_config() ? n3 : n2), new Integer(n4));
        return n4;
    }

    public final int mapCountry(int n2) {
        if (n2 >= 0 && n2 < countriesList.size()) {
            GlomoCountryShort glomoCountryShort = (GlomoCountryShort)countriesList.elementAt(n2);
            countriesNamesList.put(glomoCountryShort.name(), new Integer(glomoCountryShort.id()));
            countriesCodesList.put(glomoCountryShort.code(), new Integer(glomoCountryShort.id()));
            return n2;
        }
        return -1;
    }

    public final GlomoCountry readFromArray(int n2, String[] stringArray) {
        this.id(String.valueOf(n2));
        this.readFieldsFromArray((String[])CntryFieldsOrder.get("CFG_" + GlomoConfig.version()), stringArray);
        return this;
    }

    public final int readCountriesList_from_JAD(String[] stringArray) {
        this.readCountriesList_from_CFG(stringArray);
        this.clearCountries();
        String string = "";
        String string2 = "";
        int n2 = 0;
        while (true) {
            string = this.JAD("c_" + String.valueOf(n2) + "_code");
            string2 = this.JAD("c_" + String.valueOf(n2) + "_name");
            if ((string + string2).compareTo("") == 0) break;
            int n3 = -1;
            GlomoCountry glomoCountry = this.findMappedCountry_in_CFG(stringArray, string2, string);
            if (null != glomoCountry) {
                n3 = glomoCountry.id_int();
            }
            if (string2.compareTo("") == 0) {
                string2 = glomoCountry != null ? glomoCountry.name() : string;
            } else if (string.compareTo("") == 0) {
                string = glomoCountry != null ? glomoCountry.code() : string2;
            }
            ((GlomoCountryShort)countriesList.elementAt(this.addCountry(n2, n3, string2, string))).sec_id(n3);
            ++n2;
        }
        return countriesList.size();
    }

    public final int readCountriesList_from_CFG(String[] stringArray) {
        int n2;
        GlomoCountry glomoCountry = new GlomoCountry();
        this.clearCountries();
        this.clearMaps();
        for (int i2 = n2 = 1; i2 < stringArray.length; ++i2) {
            String[] stringArray2 = GlomoUtil.split(";", stringArray[i2]);
            glomoCountry.readFromArray(i2, stringArray2);
            if (stringArray2.length <= 1) continue;
            this.mapCountry(this.addCountry(glomoCountry, glomoCountry.id_int()));
        }
        return countriesList.size();
    }

    public final int readCountriesList(String[] stringArray) {
        if (GlomoConfig.is_JAD_config()) {
            return this.readCountriesList_from_JAD(stringArray);
        }
        return this.readCountriesList_from_CFG(stringArray);
    }

    public final GlomoCountry findMappedCountry_in_CFG(String[] stringArray, String string, String string2) {
        int n2 = -1;
        if (string2.compareTo("") != 0 && countriesCodesList.containsKey(string2)) {
            n2 = (Integer)countriesCodesList.get(string2);
        } else if (string.compareTo("") != 0 && countriesNamesList.containsKey(string)) {
            n2 = (Integer)countriesNamesList.get(string);
        }
        if (n2 >= 0) {
            return this.readCountry_from_CFG(stringArray, n2);
        }
        return null;
    }

    public final GlomoCountryShort getCountry_from_countriesList_by_id(int n2) {
        return (GlomoCountryShort)countriesList.elementAt((Integer)countriesIdList.get(new Integer(n2)));
    }

    public final GlomoCountry readCountry_from_JAD(String[] stringArray, int n2) {
        if (n2 < 0) {
            return null;
        }
        GlomoCountry glomoCountry = this.readCountry_from_CFG(stringArray, this.getCountry_from_countriesList_by_id(n2).sec_id());
        String[] stringArray2 = (String[])CntryFieldsOrder.get("JAD_" + GlomoConfig.version());
        String[] stringArray3 = (String[])CntryFieldsOrder.get("CFG_" + GlomoConfig.version());
        for (int i2 = 0; i2 < stringArray2.length; ++i2) {
            String string = this.JAD("c_" + String.valueOf((Integer)countriesIdList.get(new Integer(n2))) + "_" + stringArray2[i2]);
            if (string.compareTo("") == 0) continue;
            glomoCountry.info(stringArray3[i2], string);
        }
        return glomoCountry;
    }

    public final GlomoCountry readCountry_from_CFG(String[] stringArray, int n2) {
        if (n2 >= stringArray.length || n2 < 0) {
            return null;
        }
        GlomoCountry glomoCountry = new GlomoCountry();
        glomoCountry.init(this.mid);
        glomoCountry.readFromArray(n2, GlomoUtil.split(";", stringArray[n2]));
        return glomoCountry;
    }

    public final GlomoCountry readCountry_by_id(String[] stringArray, int n2) {
        if (GlomoConfig.is_JAD_config()) {
            return this.readCountry_from_JAD(stringArray, n2);
        }
        return this.readCountry_from_CFG(stringArray, n2);
    }

    public static final int readCountry_ID_by_NUM(int n2) {
        if (n2 < 0 || n2 >= countriesList.size()) {
            return -1;
        }
        return GlomoConfig.is_JAD_config() ? ((GlomoCountryShort)countriesList.elementAt(n2)).sec_id() : ((GlomoCountryShort)countriesList.elementAt(n2)).id();
    }

    public static final int readCountry_NUM_by_ID(int n2) {
        Integer n3 = (Integer)countriesIdList.get(new Integer(n2));
        return n3 == null ? -1 : n3;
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

        public GlomoCountryShort(int n2, String string, String string2) {
            this._id = n2;
            this._sec_id = n2;
            this._name = string;
            this._code = string2;
        }

        public String name() {
            return this._name == "" ? this._code : this._name;
        }

        public String code() {
            return this._code;
        }

        public String name(String string) {
            this._name = string;
            return this._name;
        }

        public String code(String string) {
            this._code = string;
            return this._code;
        }

        public int id() {
            return this._id;
        }

        public int sec_id() {
            return this._sec_id;
        }

        public int sec_id(int n2) {
            this._sec_id = n2;
            return this._sec_id;
        }
    }
}

