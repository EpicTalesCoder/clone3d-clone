package GlomoReg;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotOpenException;

public class GlomoRMS implements GlomoConstants {
   public static boolean SaveLastModified = true;

   public static final int CurrentCountry() {
      return (Integer)RMS_load("generalInfo", 1, new Integer(-1));
   }

   public static final int CurrentCountry(int var0) {
      return (Integer)RMS_save("generalInfo", 1, new Integer(var0));
   }

   public static final long ActivationKey() {
      return (Long)RMS_load("generalInfo", 7, new Long(0L));
   }

   public static final long ActivationKey(long var0) {
      return (Long)RMS_save("generalInfo", 7, new Long(var0));
   }

   public static final long LastModified() {
      return (Long)RMS_load("generalInfo", 2, new Long(0L));
   }

   public static final long LastModified(long var0) {
      return (Long)RMS_save("generalInfo", 2, new Long(var0), false);
   }

   public static final long LastModified_update() {
      return LastModified(System.currentTimeMillis());
   }

   public static final long RunsCount_Update() {
      return (Long)RMS_save("generalInfo", 3, new Long(RunsCount() + 1L));
   }

   public static final long RunsCount() {
      return (Long)RMS_load("generalInfo", 3, new Long(0L));
   }

   public static final String Platform_Update() {
      return (String)RMS_save("generalInfo", 4, System.getProperty("microedition.platform"));
   }

   public static final String Platform() {
      return (String)RMS_load("generalInfo", 4, new String(""));
   }

   public static final long SubscriptionKey() {
      return (Long)RMS_load("generalInfo", 12, new Long(0L));
   }

   public static final long SubscriptionKey(long var0) {
      return (Long)RMS_save("generalInfo", 12, new Long(var0));
   }

   public static final String EnteredKey(String var0) {
      return (String)RMS_save("generalInfo", 6, new String(var0));
   }

   public static final String EnteredKey() {
      return (String)RMS_load("generalInfo", 6, new String(""));
   }

   public static final int SubscribtionMode() {
      return (Integer)RMS_load("generalInfo", 13, new Integer(0));
   }

   public static final int SubscribtionMode(int var0) {
      return (Integer)RMS_save("generalInfo", 13, new Integer(var0));
   }

   public static final long RememberBonus(long var0, int var2) {
      return (Long)RMS_save("bonuses", -1, new Long(var0 * 10L + var2));
   }

   public static final int IncreaseSendFriendAttemptCounter() {
      return (Integer)RMS_save("generalInfo", 8, new Integer(SendFriendAttemptsCounter() + 1));
   }

   public static final int SendFriendAttemptsCounter() {
      return (Integer)RMS_load("generalInfo", 8, new Integer(0));
   }

   public static final long ExpirationDate() {
      return (Long)RMS_load("generalInfo", 9, new Long(0L));
   }

   public static final long ExpirationDate(long var0) {
      return (Long)RMS_save("generalInfo", 9, new Long(var0));
   }

   public static final int RegistrationType(int var0) {
      return (Integer)RMS_save("generalInfo", 10, new Integer(var0));
   }

   public static final int RegistrationType() {
      return (Integer)RMS_load("generalInfo", 10, new Integer(-1));
   }

   public static final int DemoModeElapsed(int var0) {
      return (Integer)RMS_save("generalInfo", 14, new Integer(var0));
   }

   public static final int DemoModeElapsed() {
      return (Integer)RMS_load("generalInfo", 14, new Integer(0));
   }

   public static final long CheckBonus(long var0) {
      RecordStore var2 = null;

      try {
         byte var3 = 1;

         for (int var4 = 0; var4 < Integer.parseInt(GlomoConfig.distInfo.keySize_Bonus()); var4++) {
            var3 *= 10;
         }

         var0 %= var3;
         var2 = open_store("bonuses");

         for (int var15 = 1; var15 <= var2.getNumRecords(); var15++) {
            long var5 = (Long)RMS_load(var2, var15, new Long(0L)) % (var3 * 10);
            if (var5 - var5 % 10L == var0 * 10L) {
               var2.deleteRecord(var15);
               return var5;
            }
         }
      } catch (Exception var12) {
         var12.printStackTrace();
      } finally {
         close_store(var2);
      }

      return 0L;
   }

   public static RecordStore open_store(String var0) {
      try {
         return RecordStore.openRecordStore(var0, true);
      } catch (RecordStoreException var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static void create_records_before(int var0, RecordStore var1) {
      try {
         int var2 = var1.getNumRecords();
         if (var2 < var0) {
            for (int var3 = var2 + 1; var3 <= var0; var3++) {
               var1.addRecord(null, 0, 0);
            }
         }
      } catch (RecordStoreNotOpenException var4) {
         var4.printStackTrace();
      } catch (RecordStoreException var5) {
         var5.printStackTrace();
      }
   }

   public static void close_store(RecordStore var0) {
      if (var0 != null) {
         try {
            var0.closeRecordStore();
         } catch (RecordStoreNotOpenException var2) {
            var2.printStackTrace();
         } catch (RecordStoreException var3) {
            var3.printStackTrace();
         }
      }
   }

   public static Object RMS_save(String var0, int var1, Object var2) {
      return RMS_save(var0, var1, var2, true);
   }

   public static Object RMS_save(String var0, int var1, Object var2, boolean var3) {
      RecordStore var4 = null;
      long var5 = -1L;
      long var7 = 0L;
      long var9 = 0L;
      long var11 = 0L;

      try {
         try {
            var4 = open_store(var0);
            if (var1 < 1) {
               var1 = var4.getNextRecordID();
            }

            var7 = var4.getNumRecords();
            create_records_before(var1, var4);
            var9 = var4.getNumRecords();
            var5 = -2L;
            ByteArrayOutputStream var13 = new ByteArrayOutputStream();
            DataOutputStream var14 = new DataOutputStream(var13);
            if (var2.getClass().getName().compareTo("java.lang.Integer") == 0) {
               var14.writeInt((Integer)var2);
            } else if (var2.getClass().getName().compareTo("java.lang.Long") == 0) {
               var14.writeLong((Long)var2);
            } else if (var2.getClass().getName().compareTo("java.lang.Byte") == 0) {
               var14.writeByte((Byte)var2);
            } else if (var2.getClass().getName().compareTo("java.lang.Boolean") == 0) {
               var14.writeBoolean((Boolean)var2);
            } else if (var2.getClass().getName().compareTo("java.lang.String") == 0) {
               var14.writeUTF((String)var2);
            }

            var5 = -3L;
            var14.flush();
            var13.flush();
            var5 = -4L;
            byte[] var15 = var13.toByteArray();
            var5 = -5L;
            var4.setRecord(var1, var15, 0, var15.length);
            var5 = -6L;
            var14.close();
            var13.close();
         } catch (RecordStoreNotOpenException var24) {
            var5 += -10L;
         } catch (InvalidRecordIDException var25) {
            var5 += -20L;
         } catch (RecordStoreFullException var26) {
            var5 += -30L;
         } catch (RecordStoreException var27) {
            var5 += -40L;
         } catch (SecurityException var28) {
            var5 += -50L;
         } catch (Exception var29) {
            var5 += -60L;
            var29.printStackTrace();
         }

         if (var5 <= -10L && var2.getClass().getName().compareTo("java.lang.Long") == 0) {
            var2 = new Long((var5 * 1000L - var7) * 1000L - var9);
         }
      } finally {
         close_store(var4);
      }

      if (var3 && SaveLastModified) {
         LastModified_update();
      }

      return var2;
   }

   public static Object RMS_load(String var0, int var1, Object var2) {
      RecordStore var3 = null;
      Object var4 = var2;

      try {
         var3 = open_store(var0);
         var4 = RMS_load(var3, var1, var2);
      } catch (Exception var9) {
         var9.printStackTrace();
      } finally {
         close_store(var3);
      }

      return var4;
   }

   public static Object RMS_load(RecordStore var0, int var1, Object var2) throws Exception {
      try {
         byte[] var3 = var0.getRecord(var1);
         if (var3 != null && var2 != null) {
            ByteArrayInputStream var4 = new ByteArrayInputStream(var3);
            DataInputStream var5 = new DataInputStream(var4);
            if (var2.getClass().getName().compareTo("java.lang.Integer") == 0) {
               return new Integer(var5.readInt());
            }

            if (var2.getClass().getName().compareTo("java.lang.Long") == 0) {
               return new Long(var5.readLong());
            }

            if (var2.getClass().getName().compareTo("java.lang.Byte") == 0) {
               return new Byte(var5.readByte());
            }

            if (var2.getClass().getName().compareTo("java.lang.Boolean") == 0) {
               return new Boolean(var5.readBoolean());
            }

            if (var2.getClass().getName().compareTo("java.lang.String") == 0) {
               return new String(var5.readUTF());
            }

            var5.close();
            var4.close();
            return var2;
         } else {
            return var2;
         }
      } catch (Exception var6) {
         throw new Exception(var6.getMessage());
      }
   }

   public static final long LastModified_current() {
      RecordStore var0 = null;
      long var1 = 0L;

      try {
         var0 = open_store("generalInfo");
         var1 = var0.getLastModified();
      } catch (Exception var7) {
         var7.printStackTrace();
      } finally {
         close_store(var0);
      }

      return var1;
   }
}
