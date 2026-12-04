/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.midlet.MIDlet
 */
package GlomoReg;

import GlomoReg.GlomoConfig;
import GlomoReg.GlomoCountry;
import GlomoReg.GlomoRMS;
import GlomoReg.GlomoSMS;
import GlomoReg.GlomoUtil;
import java.util.Date;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;

public final class GlomoRegistrator {
    private static final String registratorVersion = "0.8";
    private MIDlet mid;
    public GlomoConfig cfg;

    public GlomoRegistrator(MIDlet mIDlet) {
        this.mid = mIDlet;
        this.cfg = new GlomoConfig(mIDlet);
        this.cfg.readConfig();
        this.isSubscribed();
    }

    public static String CheckMidletsSecutiry(MIDlet mIDlet, String[] stringArray) {
        String string = "";
        int n2 = 0;
        try {
            for (n2 = 0; n2 < stringArray.length && string == ""; ++n2) {
                String string2 = mIDlet.getAppProperty("MIDlet-" + String.valueOf(n2 + 1));
                if (string2 == null) {
                    string = string + "+midlet1";
                    continue;
                }
                if (string2.trim().compareTo(stringArray[n2].trim()) == 0) continue;
                string = string + "+midlet2";
            }
            if (mIDlet.getAppProperty("MIDlet-" + String.valueOf(n2 + 1)) != null) {
                string = string + "+midlet3";
            }
        }
        catch (Exception exception) {
            string = string + "+midlet4";
        }
        long l2 = GlomoRMS.LastModified();
        long l3 = GlomoRMS.LastModified_current();
        if (GlomoRMS.RunsCount_Update() == 1L) {
            GlomoRMS.Platform_Update();
        } else {
            if (GlomoRMS.RunsCount() > 100000L) {
                string = string + "+runs";
            }
            if (GlomoRMS.Platform().compareTo(System.getProperty("microedition.platform")) != 0) {
                string = string + "+platform";
            }
            if (l3 - l2 > 2000L) {
                string = string + "+lm";
                GlomoRMS.SaveLastModified = false;
                GlomoRMS.LastModified(l2);
                GlomoRMS.EnteredKey("000000");
            }
        }
        return string;
    }

    public static boolean CheckLastModified() {
        long l2 = GlomoRMS.LastModified();
        long l3 = GlomoRMS.LastModified_current();
        return l2 == 0L || l3 >= l2 && l3 - l2 < 500L;
    }

    public final boolean setCountry(int n2) {
        return this.cfg.setCountry(n2);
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

    public final String getActivationKey(String string) {
        if (string == null) {
            string = "";
        }
        if (this.getRegistrationType() == -1) {
            this.setRegistrationType(0);
        }
        long l2 = GlomoRMS.ActivationKey();
        System.out.println("Prefix: [" + GlomoConfig.countryInfo.prefix() + "]");
        String string2 = GlomoUtil.generateKeyOfType(0, GlomoConfig.countryInfo.prefix(), l2 != 0L ? l2 : GlomoRMS.ActivationKey(GlomoUtil.generateRandomKey(0))) + (string.compareTo("") == 0 ? "" : GlomoConfig.distInfo.smsCustomTailSeparator() + string);
        return string2;
    }

    public final String getSubscriptionKey(int n2) {
        return this.getSubscriptionKey(n2, "");
    }

    public final String getSubscriptionKey(int n2, String string) {
        if (string == null) {
            string = "";
        }
        long l2 = GlomoRMS.SubscriptionKey();
        String string2 = GlomoUtil.generateKeyOfType(n2, GlomoConfig.countryInfo.prefix_subscribe(n2), l2 != 0L ? l2 : GlomoRMS.SubscriptionKey(GlomoUtil.generateRandomKey(0))) + (string.compareTo("") == 0 ? "" : GlomoConfig.distInfo.smsCustomTailSeparator() + string);
        return string2;
    }

    public final boolean requestSerial() {
        return this.requestSerial("");
    }

    public final boolean requestSerial(String string) {
        this.setRegistrationType(0);
        return this.sendSMS(GlomoConfig.countryInfo.srvNumReg(), this.getActivationKey(string));
    }

    public final boolean requestSubscription(int n2) {
        return this.requestSubscription(n2, "");
    }

    public final boolean requestSubscription(int n2, String string) {
        boolean bl;
        boolean bl2 = bl = this.setRegistrationType(n2) == n2;
        if (bl) {
            bl = this.sendSMS(GlomoConfig.countryInfo.srvNumSubscribe(n2), this.getSubscriptionKey(n2, string));
        }
        return bl;
    }

    public final boolean checkSerial(String string) {
        return this.checkSerial(string, this.getRegistrationType());
    }

    public final boolean checkSerial(String string, int n2) {
        boolean bl;
        System.out.println("" + this.isActivated() + " " + !this.isActivated());
        boolean bl2 = bl = !this.isActivated() && n2 > -1 && string != null && string.compareTo("") != 0;
        if (bl) {
            GlomoRMS.EnteredKey(string);
            if (n2 == 0) {
                bl = this.isRegistered();
            } else if (n2 == 5 || n2 == 6 || n2 == 7 || n2 == 8) {
                bl = this.isSubscribed(false);
                if (bl) {
                    if (this.SubscribtionMode() == 0) {
                        long l2 = this.CalcRegistrationDate(n2).getTime();
                        GlomoRMS.ExpirationDate(l2);
                    } else if (this.SubscribtionMode() == 1) {
                        GlomoRMS.SubscriptionKey(0L);
                    }
                }
            } else {
                bl = false;
            }
            if (!bl) {
                GlomoRMS.EnteredKey("");
            }
        }
        return bl;
    }

    private final Date CalcRegistrationDate(int n2) {
        Date date = new Date();
        date.setTime(date.getTime() + this.getDelta(n2));
        return date;
    }

    private final long getDelta(int n2) {
        return Long.parseLong(this.getCountryInfo().durationSubscribe(n2)) * 24L * 60L * 60L * 1000L;
    }

    public final boolean isRegistred() {
        return this.isRegistered();
    }

    public final boolean isRegistered() {
        boolean bl = false;
        try {
            bl = Long.parseLong(GlomoUtil.decrypt(GlomoRMS.EnteredKey(), 0)) == GlomoRMS.ActivationKey();
        }
        catch (Exception exception) {
            // empty catch block
        }
        return bl;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed(true);
    }

    public final boolean isSubscribed(boolean bl) {
        boolean bl2 = false;
        try {
            bl2 = Long.parseLong(GlomoUtil.decrypt(GlomoRMS.EnteredKey(), 0)) == GlomoRMS.SubscriptionKey();
        }
        catch (Exception exception) {
            // empty catch block
        }
        boolean bl3 = this.SubscribtionMode() == 1 || !bl ? true : new Date().getTime() <= GlomoRMS.ExpirationDate();
        boolean bl4 = bl2 && bl3;
        return bl4;
    }

    public final int SubscribtionMode() {
        return GlomoRMS.SubscribtionMode();
    }

    public final int SubscribtionMode(int n2) {
        return GlomoRMS.SubscribtionMode(n2);
    }

    public final boolean isActivated() {
        return this.isRegistered() || this.isSubscribed();
    }

    public final String getBonusKey(int n2) {
        return this.getBonusKey(n2, "");
    }

    public final String getBonusKey(int n2, String string) {
        return this.getBonusKey(n2, string, GlomoUtil.generateRandomKey(0));
    }

    public final String getBonusKey(int n2, String string, long l2) {
        if (string == null) {
            string = "";
        }
        String string2 = GlomoUtil.generateKeyOfType(n2, GlomoConfig.countryInfo.prefix_bonus(n2), l2) + (string.compareTo("") == 0 ? "" : GlomoConfig.distInfo.smsCustomTailSeparator() + string);
        return string2;
    }

    public final boolean requestBonus(int n2) {
        return this.requestBonus(n2, false, "");
    }

    public final boolean requestBonus(int n2, String string) {
        return this.requestBonus(n2, false, string);
    }

    public final boolean requestBonus(int n2, boolean bl) {
        return this.requestBonus(n2, bl, "");
    }

    public final boolean requestBonus(int n2, boolean bl, String string) {
        long l2 = GlomoUtil.generateRandomKey(0);
        return this.requestBonus(n2, bl, string, l2);
    }

    public final boolean requestBonus(int n2, boolean bl, String string, long l2) {
        String string2 = this.getBonusKey(n2, string, l2);
        if (this.sendSMS(GlomoConfig.countryInfo.srvNumBonus(n2), string2)) {
            if (bl) {
                GlomoRMS.RememberBonus(l2, n2);
            }
            return true;
        }
        return false;
    }

    public final boolean checkBonus(String string) {
        return GlomoRMS.CheckBonus(Long.parseLong(string)) != 0L;
    }

    public final int checkBonusAndType(String string) {
        return (int)(GlomoRMS.CheckBonus(Long.parseLong(string)) % 10L);
    }

    public final boolean sendSMS(String string, String string2) {
        boolean bl = false;
        try {
            bl = GlomoSMS.send(string, string2);
        }
        catch (Exception exception) {
            bl = false;
        }
        return bl;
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

    public final boolean sendFriendSms(String string) {
        return this.sendFriendSms(string, false);
    }

    public final boolean sendFriendSms(String string, boolean bl) {
        boolean bl2 = false;
        try {
            bl2 = GlomoSMS.send(string, this.getGameLink());
            if (bl2 && bl) {
                GlomoRMS.IncreaseSendFriendAttemptCounter();
            }
        }
        catch (Exception exception) {
            bl2 = false;
        }
        return bl2;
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

    public final int setRegistrationType(int n2) {
        return GlomoRMS.RegistrationType(n2);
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

    public final int getSubscribtionKeySize(int n2) {
        String string = String.valueOf(this.getActivationKeySize());
        if (n2 == 5) {
            string = GlomoConfig.distInfo.keySize_SubscribtionType1();
        } else if (n2 == 6) {
            string = GlomoConfig.distInfo.keySize_SubscribtionType2();
        } else if (n2 == 7) {
            string = GlomoConfig.distInfo.keySize_SubscribtionType3();
        } else if (n2 == 8) {
            string = GlomoConfig.distInfo.keySize_SubscribtionType4();
        }
        return Integer.parseInt(string);
    }

    public static final String getRegistratorVersion() {
        return registratorVersion;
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

    public final int setDemoModeElapsed(int n2) {
        return GlomoRMS.DemoModeElapsed(n2);
    }
}

