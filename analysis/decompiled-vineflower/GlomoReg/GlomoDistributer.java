package GlomoReg;

import java.util.Hashtable;

public class GlomoDistributer extends GlomoInfoObject {
   public Hashtable DistrFieldsOrder = new Hashtable(4);

   public GlomoDistributer() {
      String[] var1 = new String[]{
         "",
         "DistID",
         "SubDistID",
         "DistName",
         "DistWWW",
         "DistWWWTitle",
         "DistMoreGamesLink",
         "DistMoreGamesTitle",
         "DistLetter",
         "DistFlags",
         "RegisterSizeKey",
         "BonusSizeKey",
         "RegisterSizeKeyType1",
         "RegisterSizeKeyType2",
         "RegisterSizeKeyType3",
         "RegisterSizeKeyType4",
         "TailSeparator",
         "SmsKeyVersion"
      };
      String[] var2 = GlomoUtil.split(
         ",", ",id,chId,name,glink,glinkTtl,mglink,mglinkTtl,pflag,gflag,kszReg,kszBns,kszSub1,kszSub2,kszSub3,kszSub4,tailSepar,smsKeyVer"
      );
      this.DistrFieldsOrder.put("CFG_1", var1);
      this.DistrFieldsOrder.put("JAD_1", var2);
      this.DistrFieldsOrder.put("CFG_2", var1);
      this.DistrFieldsOrder.put("JAD_2", var2);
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
      String var1 = this.info("SubDistID");

      while (var1.length() < (GlomoConfig.versionInt() > 1 ? 5 : 2)) {
         var1 = "0" + var1;
      }

      return var1;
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

   public final String id(String var1) {
      return this.info("DistID", var1);
   }

   public final String channelId(String var1) {
      return this.info("SubDistID", var1);
   }

   public final String name(String var1) {
      return this.info("DistName", var1);
   }

   public final String gameLinkTitle(String var1) {
      return this.info("DistWWWTitle", var1);
   }

   public final String gameLink(String var1) {
      return this.info("DistWWW", var1);
   }

   public final String moreGamesLink(String var1) {
      return this.info("DistMoreGamesLink", var1);
   }

   public final String moreGamesTitle(String var1) {
      return this.info("DistMoreGamesTitle", var1);
   }

   public final String partnerFlags(String var1) {
      return this.info("DistLetter", var1);
   }

   public final String gameFlags(String var1) {
      return this.info("DistFlags", var1);
   }

   public final String keySize_Register(String var1) {
      return this.info("RegisterSizeKey", var1);
   }

   public final String keySize_Bonus(String var1) {
      return this.info("BonusSizeKey", var1);
   }

   public final String keySize_SubscribeType1(String var1) {
      return this.info("RegisterSizeKeyType1", var1);
   }

   public final String keySize_SubscribeType2(String var1) {
      return this.info("RegisterSizeKeyType2", var1);
   }

   public final String keySize_SubscribeType3(String var1) {
      return this.info("RegisterSizeKeyType3", var1);
   }

   public final String keySize_SubscribeType4(String var1) {
      return this.info("RegisterSizeKeyType4", var1);
   }

   public final String smsCustomTailSeparator(String var1) {
      return this.info("TailSeparator", var1);
   }

   public final String smsKeyVersion(String var1) {
      return this.info("SmsKeyVersion", var1);
   }

   public final boolean checkGameFlag(String var1) {
      return this.gameFlags().indexOf(var1) > -1 || this.flag(var1);
   }

   public final void readFromArray(String[] var1) {
      this.readConfig_from_JAD(var1);
      this.readFieldsFromArray((String[])this.DistrFieldsOrder.get("CFG_" + GlomoConfig.version()), var1);
   }

   public final String[] readConfig_from_JAD(String[] var1) {
      String[] var2 = (String[])this.DistrFieldsOrder.get("JAD_" + GlomoConfig.version());

      for (int var3 = 0; var3 < var2.length; var3++) {
         if (var3 < var1.length && var2[var3].compareTo("") != 0 && this.JAD("dst_" + var2[var3]).compareTo("") != 0) {
            var1[var3] = this.JAD("dst_" + var2[var3]);
         }
      }

      return var1;
   }

   public final void readConfig_from_CFG(String[] var1) {
      this.readConfig_from_CFG(var1, 0, 1);
   }

   public final void readConfig_from_CFG(String[] var1, int var2, int var3) {
      for (int var5 = var2; var5 < var3 && var5 < var1.length; var5++) {
         String[] var4 = GlomoUtil.split(";", var1[var5]);
         if (var4.length > 1) {
            this.readFromArray(var4);
         }
      }
   }
}
