/*
 * Decompiled with CFR 0.152.
 */
package GlomoReg;

import GlomoReg.GlomoConfig;
import GlomoReg.GlomoInfoObject;
import GlomoReg.GlomoUtil;
import java.util.Hashtable;

public class GlomoDistributer
extends GlomoInfoObject {
    public Hashtable DistrFieldsOrder = new Hashtable(4);

    public GlomoDistributer() {
        String[] stringArray = new String[]{"", "DistID", "SubDistID", "DistName", "DistWWW", "DistWWWTitle", "DistMoreGamesLink", "DistMoreGamesTitle", "DistLetter", "DistFlags", "RegisterSizeKey", "BonusSizeKey", "RegisterSizeKeyType1", "RegisterSizeKeyType2", "RegisterSizeKeyType3", "RegisterSizeKeyType4", "TailSeparator", "SmsKeyVersion"};
        String[] stringArray2 = GlomoUtil.split(",", ",id,chId,name,glink,glinkTtl,mglink,mglinkTtl,pflag,gflag,kszReg,kszBns,kszSub1,kszSub2,kszSub3,kszSub4,tailSepar,smsKeyVer");
        this.DistrFieldsOrder.put("CFG_1", stringArray);
        this.DistrFieldsOrder.put("JAD_1", stringArray2);
        this.DistrFieldsOrder.put("CFG_2", stringArray);
        this.DistrFieldsOrder.put("JAD_2", stringArray2);
        this.id("0001");
        this.channelId("00");
        this.name("GlowingMobile");
        this.gameLink("www.glowingmobile.com");
        this.gameLinkTitle("Game link title");
        this.moreGamesLink("www.glomogames.com");
        this.moreGamesTitle("More games");
        this.partnerFlags("A");
        this.gameFlags("FLAG");
        this.keySize_Register("6");
        this.keySize_Bonus("4");
        this.keySize_SubscribeType1("6");
        this.keySize_SubscribeType2("6");
        this.keySize_SubscribeType3("6");
        this.keySize_SubscribeType4("6");
        this.smsCustomTailSeparator("#");
        this.smsKeyVersion("0");
    }

    public final String id() {
        return this.info("DistID");
    }

    public final String channelId() {
        String string = this.info("SubDistID");
        while (string.length() < (GlomoConfig.versionInt() > 1 ? 5 : 2)) {
            string = "0" + string;
        }
        return string;
    }

    public final String name() {
        return this.info("DistName");
    }

    public final String gameLink() {
        return this.info("DistWWW");
    }

    public final String gameLinkTitle() {
        return this.info("DistWWWTitle");
    }

    public final String moreGamesLink() {
        return this.info("DistMoreGamesLink");
    }

    public final String moreGamesTitle() {
        return this.info("DistMoreGamesTitle");
    }

    public final String partnerFlags() {
        return this.info("DistLetter");
    }

    public final String gameFlags() {
        return this.info("DistFlags");
    }

    public final String keySize_Register() {
        return this.info("RegisterSizeKey");
    }

    public final String keySize_Bonus() {
        return this.info("BonusSizeKey");
    }

    public final String keySize_SubscribtionType1() {
        return this.info("RegisterSizeKeyType1");
    }

    public final String keySize_SubscribtionType2() {
        return this.info("RegisterSizeKeyType2");
    }

    public final String keySize_SubscribtionType3() {
        return this.info("RegisterSizeKeyType3");
    }

    public final String keySize_SubscribtionType4() {
        return this.info("RegisterSizeKeyType4");
    }

    public final String smsCustomTailSeparator() {
        return this.info("TailSeparator");
    }

    public final String smsKeyVersion() {
        return this.info("SmsKeyVersion");
    }

    public final String id(String string) {
        return this.info("DistID", string);
    }

    public final String channelId(String string) {
        return this.info("SubDistID", string);
    }

    public final String name(String string) {
        return this.info("DistName", string);
    }

    public final String gameLinkTitle(String string) {
        return this.info("DistWWWTitle", string);
    }

    public final String gameLink(String string) {
        return this.info("DistWWW", string);
    }

    public final String moreGamesLink(String string) {
        return this.info("DistMoreGamesLink", string);
    }

    public final String moreGamesTitle(String string) {
        return this.info("DistMoreGamesTitle", string);
    }

    public final String partnerFlags(String string) {
        return this.info("DistLetter", string);
    }

    public final String gameFlags(String string) {
        return this.info("DistFlags", string);
    }

    public final String keySize_Register(String string) {
        return this.info("RegisterSizeKey", string);
    }

    public final String keySize_Bonus(String string) {
        return this.info("BonusSizeKey", string);
    }

    public final String keySize_SubscribeType1(String string) {
        return this.info("RegisterSizeKeyType1", string);
    }

    public final String keySize_SubscribeType2(String string) {
        return this.info("RegisterSizeKeyType2", string);
    }

    public final String keySize_SubscribeType3(String string) {
        return this.info("RegisterSizeKeyType3", string);
    }

    public final String keySize_SubscribeType4(String string) {
        return this.info("RegisterSizeKeyType4", string);
    }

    public final String smsCustomTailSeparator(String string) {
        return this.info("TailSeparator", string);
    }

    public final String smsKeyVersion(String string) {
        return this.info("SmsKeyVersion", string);
    }

    public final boolean checkGameFlag(String string) {
        return this.gameFlags().indexOf(string) > -1 || this.flag(string);
    }

    public final void readFromArray(String[] stringArray) {
        this.readConfig_from_JAD(stringArray);
        this.readFieldsFromArray((String[])this.DistrFieldsOrder.get("CFG_" + GlomoConfig.version()), stringArray);
    }

    public final String[] readConfig_from_JAD(String[] stringArray) {
        String[] stringArray2 = (String[])this.DistrFieldsOrder.get("JAD_" + GlomoConfig.version());
        for (int i2 = 0; i2 < stringArray2.length; ++i2) {
            if (i2 >= stringArray.length || stringArray2[i2].compareTo("") == 0 || this.JAD("dst_" + stringArray2[i2]).compareTo("") == 0) continue;
            stringArray[i2] = this.JAD("dst_" + stringArray2[i2]);
        }
        return stringArray;
    }

    public final void readConfig_from_CFG(String[] stringArray) {
        this.readConfig_from_CFG(stringArray, 0, 1);
    }

    public final void readConfig_from_CFG(String[] stringArray, int n2, int n3) {
        for (int i2 = n2; i2 < n3 && i2 < stringArray.length; ++i2) {
            String[] stringArray2 = GlomoUtil.split(";", stringArray[i2]);
            if (stringArray2.length <= 1) continue;
            this.readFromArray(stringArray2);
        }
    }
}

