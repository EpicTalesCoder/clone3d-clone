package GlomoReg;

import java.util.Date;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;

public final class GlomoRegistrator {
   private static final String registratorVersion = "0.8";
   private MIDlet mid;
   public GlomoConfig cfg;

   public GlomoRegistrator(MIDlet var1) {
      this.mid = var1;
      this.cfg = new GlomoConfig(var1);
      this.cfg.readConfig();
      this.isSubscribed();
   }

   public static String CheckMidletsSecutiry(MIDlet var0, String[] var1) {
      String var2 = "";
      int var4 = 0;

      try {
         for (var4 = 0; var4 < var1.length && var2 == ""; var4++) {
            String var3 = var0.getAppProperty("MIDlet-" + String.valueOf(var4 + 1));
            if (var3 == null) {
               var2 = var2 + "+midlet1";
            } else if (var3.trim().compareTo(var1[var4].trim()) != 0) {
               var2 = var2 + "+midlet2";
            }
         }

         if (var0.getAppProperty("MIDlet-" + String.valueOf(var4 + 1)) != null) {
            var2 = var2 + "+midlet3";
         }
      } catch (Exception var9) {
         var2 = var2 + "+midlet4";
      }

      long var5 = GlomoRMS.LastModified();
      long var7 = GlomoRMS.LastModified_current();
      if (GlomoRMS.RunsCount_Update() == 1L) {
         GlomoRMS.Platform_Update();
      } else {
         if (GlomoRMS.RunsCount() > 100000L) {
            var2 = var2 + "+runs";
         }

         if (GlomoRMS.Platform().compareTo(System.getProperty("microedition.platform")) != 0) {
            var2 = var2 + "+platform";
         }

         if (var7 - var5 > 2000L) {
            var2 = var2 + "+lm";
            GlomoRMS.SaveLastModified = false;
            GlomoRMS.LastModified(var5);
            GlomoRMS.EnteredKey("000000");
         }
      }

      return var2;
   }

   public static boolean CheckLastModified() {
      long var0 = GlomoRMS.LastModified();
      long var2 = GlomoRMS.LastModified_current();
      return var0 == 0L || var2 >= var0 && var2 - var0 < 500L;
   }

   public final boolean setCountry(int var1) {
      return this.cfg.setCountry(var1);
   }

   public final Vector getCountriesList() {
      return GlomoCountry.countriesList;
   }

   public final GlomoCountry getCountryInfo() {
      return GlomoConfig.countryInfo;
   }

   public final String getActivationKey() {
      return this.getActivationKey("");
   }

   public final String getActivationKey(String var1) {
      if (var1 == null) {
         var1 = "";
      }

      if (this.getRegistrationType() == -1) {
         this.setRegistrationType(0);
      }

      long var2 = GlomoRMS.ActivationKey();
      System.out.println("Prefix: [" + GlomoConfig.countryInfo.prefix() + "]");
      return GlomoUtil.generateKeyOfType(0, GlomoConfig.countryInfo.prefix(), var2 != 0L ? var2 : GlomoRMS.ActivationKey(GlomoUtil.generateRandomKey(0)))
         + (var1.compareTo("") == 0 ? "" : GlomoConfig.distInfo.smsCustomTailSeparator() + var1);
   }

   public final String getSubscriptionKey(int var1) {
      return this.getSubscriptionKey(var1, "");
   }

   public final String getSubscriptionKey(int var1, String var2) {
      if (var2 == null) {
         var2 = "";
      }

      long var3 = GlomoRMS.SubscriptionKey();
      return GlomoUtil.generateKeyOfType(
            var1, GlomoConfig.countryInfo.prefix_subscribe(var1), var3 != 0L ? var3 : GlomoRMS.SubscriptionKey(GlomoUtil.generateRandomKey(0))
         )
         + (var2.compareTo("") == 0 ? "" : GlomoConfig.distInfo.smsCustomTailSeparator() + var2);
   }

   public final boolean requestSerial() {
      return this.requestSerial("");
   }

   public final boolean requestSerial(String var1) {
      this.setRegistrationType(0);
      return this.sendSMS(GlomoConfig.countryInfo.srvNumReg(), this.getActivationKey(var1));
   }

   public final boolean requestSubscription(int var1) {
      return this.requestSubscription(var1, "");
   }

   public final boolean requestSubscription(int var1, String var2) {
      boolean var3 = this.setRegistrationType(var1) == var1;
      if (var3) {
         var3 = this.sendSMS(GlomoConfig.countryInfo.srvNumSubscribe(var1), this.getSubscriptionKey(var1, var2));
      }

      return var3;
   }

   public final boolean checkSerial(String var1) {
      return this.checkSerial(var1, this.getRegistrationType());
   }

   public final boolean checkSerial(String var1, int var2) {
      System.out.println("" + this.isActivated() + " " + !this.isActivated());
      boolean var3 = !this.isActivated() && var2 > -1 && var1 != null && var1.compareTo("") != 0;
      if (var3) {
         GlomoRMS.EnteredKey(var1);
         if (var2 == 0) {
            var3 = this.isRegistered();
         } else if (var2 != 5 && var2 != 6 && var2 != 7 && var2 != 8) {
            var3 = false;
         } else {
            var3 = this.isSubscribed(false);
            if (var3) {
               if (this.SubscribtionMode() == 0) {
                  long var4 = this.CalcRegistrationDate(var2).getTime();
                  GlomoRMS.ExpirationDate(var4);
               } else if (this.SubscribtionMode() == 1) {
                  GlomoRMS.SubscriptionKey(0L);
               }
            }
         }

         if (!var3) {
            GlomoRMS.EnteredKey("");
         }
      }

      return var3;
   }

   private final Date CalcRegistrationDate(int var1) {
      Date var2 = new Date();
      var2.setTime(var2.getTime() + this.getDelta(var1));
      return var2;
   }

   private final long getDelta(int var1) {
      return Long.parseLong(this.getCountryInfo().durationSubscribe(var1)) * 24L * 60L * 60L * 1000L;
   }

   /** @deprecated */
   public final boolean isRegistred() {
      return this.isRegistered();
   }

   public final boolean isRegistered() {
      boolean var1 = false;

      try {
         var1 = Long.parseLong(GlomoUtil.decrypt(GlomoRMS.EnteredKey(), 0)) == GlomoRMS.ActivationKey();
      } catch (Exception var3) {
      }

      return var1;
   }

   public final boolean isSubscribed() {
      return this.isSubscribed(true);
   }

   public final boolean isSubscribed(boolean var1) {
      boolean var2 = false;

      try {
         var2 = Long.parseLong(GlomoUtil.decrypt(GlomoRMS.EnteredKey(), 0)) == GlomoRMS.SubscriptionKey();
      } catch (Exception var5) {
      }

      boolean var3 = this.SubscribtionMode() != 1 && var1 ? new Date().getTime() <= GlomoRMS.ExpirationDate() : true;
      return var2 && var3;
   }

   public final int SubscribtionMode() {
      return GlomoRMS.SubscribtionMode();
   }

   public final int SubscribtionMode(int var1) {
      return GlomoRMS.SubscribtionMode(var1);
   }

   public final boolean isActivated() {
      return this.isRegistered() || this.isSubscribed();
   }

   public final String getBonusKey(int var1) {
      return this.getBonusKey(var1, "");
   }

   public final String getBonusKey(int var1, String var2) {
      return this.getBonusKey(var1, var2, GlomoUtil.generateRandomKey(0));
   }

   public final String getBonusKey(int var1, String var2, long var3) {
      if (var2 == null) {
         var2 = "";
      }

      return GlomoUtil.generateKeyOfType(var1, GlomoConfig.countryInfo.prefix_bonus(var1), var3)
         + (var2.compareTo("") == 0 ? "" : GlomoConfig.distInfo.smsCustomTailSeparator() + var2);
   }

   public final boolean requestBonus(int var1) {
      return this.requestBonus(var1, false, "");
   }

   public final boolean requestBonus(int var1, String var2) {
      return this.requestBonus(var1, false, var2);
   }

   public final boolean requestBonus(int var1, boolean var2) {
      return this.requestBonus(var1, var2, "");
   }

   public final boolean requestBonus(int var1, boolean var2, String var3) {
      long var4 = GlomoUtil.generateRandomKey(0);
      return this.requestBonus(var1, var2, var3, var4);
   }

   public final boolean requestBonus(int var1, boolean var2, String var3, long var4) {
      String var6 = this.getBonusKey(var1, var3, var4);
      if (this.sendSMS(GlomoConfig.countryInfo.srvNumBonus(var1), var6)) {
         if (var2) {
            GlomoRMS.RememberBonus(var4, var1);
         }

         return true;
      } else {
         return false;
      }
   }

   public final boolean checkBonus(String var1) {
      return GlomoRMS.CheckBonus(Long.parseLong(var1)) != 0L;
   }

   public final int checkBonusAndType(String var1) {
      return (int)(GlomoRMS.CheckBonus(Long.parseLong(var1)) % 10L);
   }

   public final boolean sendSMS(String var1, String var2) {
      boolean var3 = false;

      try {
         var3 = GlomoSMS.send(var1, var2);
      } catch (Exception var5) {
         var3 = false;
      }

      return var3;
   }

   public final String getGameLink() {
      return GlomoConfig.distInfo.gameLink();
   }

   public final String getGameLinkTitle() {
      return GlomoConfig.distInfo.gameLinkTitle();
   }

   public final String getMoreGamesTitle() {
      return GlomoConfig.distInfo.moreGamesTitle();
   }

   public final String getMoreGamesLink() {
      return GlomoConfig.distInfo.moreGamesLink();
   }

   public final boolean sendFriendSms(String var1) {
      return this.sendFriendSms(var1, false);
   }

   public final boolean sendFriendSms(String var1, boolean var2) {
      boolean var3 = false;

      try {
         var3 = GlomoSMS.send(var1, this.getGameLink());
         if (var3 && var2) {
            GlomoRMS.IncreaseSendFriendAttemptCounter();
         }
      } catch (Exception var5) {
         var3 = false;
      }

      return var3;
   }

   public final int getSendFriendSmsAttemptsCounter() {
      return GlomoRMS.SendFriendAttemptsCounter();
   }

   public final long getExpirationDate() {
      return GlomoRMS.ExpirationDate();
   }

   public final int getRegistrationType() {
      return GlomoRMS.RegistrationType();
   }

   public final int setRegistrationType(int var1) {
      return GlomoRMS.RegistrationType(var1);
   }

   public final int getActivationKeySize() {
      return Integer.parseInt(GlomoConfig.distInfo.keySize_Register());
   }

   public final int getBonusKeySize() {
      return Integer.parseInt(GlomoConfig.distInfo.keySize_Bonus());
   }

   public final int getCurrentSubscribtionKeySize() {
      return this.getSubscribtionKeySize(this.getRegistrationType());
   }

   public final int getSubscribtionKeySize(int var1) {
      String var2 = String.valueOf(this.getActivationKeySize());
      if (var1 == 5) {
         var2 = GlomoConfig.distInfo.keySize_SubscribtionType1();
      } else if (var1 == 6) {
         var2 = GlomoConfig.distInfo.keySize_SubscribtionType2();
      } else if (var1 == 7) {
         var2 = GlomoConfig.distInfo.keySize_SubscribtionType3();
      } else if (var1 == 8) {
         var2 = GlomoConfig.distInfo.keySize_SubscribtionType4();
      }

      return Integer.parseInt(var2);
   }

   public static final String getRegistratorVersion() {
      return "0.8";
   }

   public final String getConfigVersion() {
      return GlomoConfig.version();
   }

   public final String getSmsCodeVersion() {
      return GlomoConfig.sms_key_version();
   }

   public final int getDemoModeElapsed() {
      return GlomoRMS.DemoModeElapsed();
   }

   public final int setDemoModeElapsed(int var1) {
      return GlomoRMS.DemoModeElapsed(var1);
   }
}
