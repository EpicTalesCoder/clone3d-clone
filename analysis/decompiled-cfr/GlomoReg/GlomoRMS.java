/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.InvalidRecordIDException
 *  javax.microedition.rms.RecordStore
 *  javax.microedition.rms.RecordStoreException
 *  javax.microedition.rms.RecordStoreFullException
 *  javax.microedition.rms.RecordStoreNotOpenException
 */
package GlomoReg;

import GlomoReg.GlomoConfig;
import GlomoReg.GlomoConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotOpenException;

public class GlomoRMS
implements GlomoConstants {
    public static boolean SaveLastModified = true;

    public static final int CurrentCountry() {
        return (Integer)GlomoRMS.RMS_load("generalInfo", 1, (Object)new Integer(-1));
    }

    public static final int CurrentCountry(int n2) {
        return (Integer)GlomoRMS.RMS_save("generalInfo", 1, new Integer(n2));
    }

    public static final long ActivationKey() {
        return (Long)GlomoRMS.RMS_load("generalInfo", 7, (Object)new Long(0L));
    }

    public static final long ActivationKey(long l2) {
        return (Long)GlomoRMS.RMS_save("generalInfo", 7, new Long(l2));
    }

    public static final long LastModified() {
        return (Long)GlomoRMS.RMS_load("generalInfo", 2, (Object)new Long(0L));
    }

    public static final long LastModified(long l2) {
        return (Long)GlomoRMS.RMS_save("generalInfo", 2, new Long(l2), false);
    }

    public static final long LastModified_update() {
        return GlomoRMS.LastModified(System.currentTimeMillis());
    }

    public static final long RunsCount_Update() {
        return (Long)GlomoRMS.RMS_save("generalInfo", 3, new Long(GlomoRMS.RunsCount() + 1L));
    }

    public static final long RunsCount() {
        return (Long)GlomoRMS.RMS_load("generalInfo", 3, (Object)new Long(0L));
    }

    public static final String Platform_Update() {
        return (String)GlomoRMS.RMS_save("generalInfo", 4, System.getProperty("microedition.platform"));
    }

    public static final String Platform() {
        return (String)GlomoRMS.RMS_load("generalInfo", 4, (Object)new String(""));
    }

    public static final long SubscriptionKey() {
        return (Long)GlomoRMS.RMS_load("generalInfo", 12, (Object)new Long(0L));
    }

    public static final long SubscriptionKey(long l2) {
        return (Long)GlomoRMS.RMS_save("generalInfo", 12, new Long(l2));
    }

    public static final String EnteredKey(String string) {
        return (String)GlomoRMS.RMS_save("generalInfo", 6, new String(string));
    }

    public static final String EnteredKey() {
        return (String)GlomoRMS.RMS_load("generalInfo", 6, (Object)new String(""));
    }

    public static final int SubscribtionMode() {
        return (Integer)GlomoRMS.RMS_load("generalInfo", 13, (Object)new Integer(0));
    }

    public static final int SubscribtionMode(int n2) {
        return (Integer)GlomoRMS.RMS_save("generalInfo", 13, new Integer(n2));
    }

    public static final long RememberBonus(long l2, int n2) {
        return (Long)GlomoRMS.RMS_save("bonuses", -1, new Long(l2 * 10L + (long)n2));
    }

    public static final int IncreaseSendFriendAttemptCounter() {
        return (Integer)GlomoRMS.RMS_save("generalInfo", 8, new Integer(GlomoRMS.SendFriendAttemptsCounter() + 1));
    }

    public static final int SendFriendAttemptsCounter() {
        return (Integer)GlomoRMS.RMS_load("generalInfo", 8, (Object)new Integer(0));
    }

    public static final long ExpirationDate() {
        return (Long)GlomoRMS.RMS_load("generalInfo", 9, (Object)new Long(0L));
    }

    public static final long ExpirationDate(long l2) {
        return (Long)GlomoRMS.RMS_save("generalInfo", 9, new Long(l2));
    }

    public static final int RegistrationType(int n2) {
        return (Integer)GlomoRMS.RMS_save("generalInfo", 10, new Integer(n2));
    }

    public static final int RegistrationType() {
        return (Integer)GlomoRMS.RMS_load("generalInfo", 10, (Object)new Integer(-1));
    }

    public static final int DemoModeElapsed(int n2) {
        return (Integer)GlomoRMS.RMS_save("generalInfo", 14, new Integer(n2));
    }

    public static final int DemoModeElapsed() {
        return (Integer)GlomoRMS.RMS_load("generalInfo", 14, (Object)new Integer(0));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final long CheckBonus(long var0) {
        block9: {
            block8: {
                var2_1 = null;
                try {
                    var3_2 = 1;
                    for (var4_4 = 0; var4_4 < Integer.parseInt(GlomoConfig.distInfo.keySize_Bonus()); var3_2 *= 10, ++var4_4) {
                    }
                    var0 %= (long)var3_2;
                    var2_1 = GlomoRMS.open_store("bonuses");
                    var4_4 = 1;
lbl9:
                    // 2 sources

                    while (var4_4 <= var2_1.getNumRecords()) {
                        var5_5 = (Long)GlomoRMS.RMS_load(var2_1, var4_4, (Object)new Long(0L)) % (long)(var3_2 * 10);
                        if (var5_5 - var5_5 % 10L == var0 * 10L) {
                            var2_1.deleteRecord(var4_4);
                            var7_6 = var5_5;
                            break block8;
                        }
                        ** GOTO lbl-1000
                    }
                    break block9;
                }
                catch (Exception var3_3) {
                    var3_3.printStackTrace();
                    break block9;
                }
                catch (Throwable var9_7) {
                    GlomoRMS.close_store(var2_1);
                    throw var9_7;
                }
            }
            GlomoRMS.close_store(var2_1);
            return var7_6;
lbl-1000:
            // 1 sources

            {
                ++var4_4;
                ** GOTO lbl9
            }
        }
        GlomoRMS.close_store(var2_1);
        return 0L;
    }

    public static RecordStore open_store(String string) {
        try {
            return RecordStore.openRecordStore((String)string, (boolean)true);
        }
        catch (RecordStoreException recordStoreException) {
            recordStoreException.printStackTrace();
            return null;
        }
    }

    public static void create_records_before(int n2, RecordStore recordStore) {
        try {
            int n3 = recordStore.getNumRecords();
            if (n3 < n2) {
                for (int i2 = n3 + 1; i2 <= n2; ++i2) {
                    recordStore.addRecord(null, 0, 0);
                }
            }
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            recordStoreNotOpenException.printStackTrace();
        }
        catch (RecordStoreException recordStoreException) {
            recordStoreException.printStackTrace();
        }
    }

    public static void close_store(RecordStore recordStore) {
        if (recordStore == null) {
            return;
        }
        try {
            recordStore.closeRecordStore();
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            recordStoreNotOpenException.printStackTrace();
        }
        catch (RecordStoreException recordStoreException) {
            recordStoreException.printStackTrace();
        }
    }

    public static Object RMS_save(String string, int n2, Object object) {
        return GlomoRMS.RMS_save(string, n2, object, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Object RMS_save(String string, int n2, Object object, boolean bl) {
        RecordStore recordStore = null;
        long l2 = -1L;
        long l3 = 0L;
        long l4 = 0L;
        long l5 = 0L;
        try {
            try {
                recordStore = GlomoRMS.open_store(string);
                if (n2 < 1) {
                    n2 = recordStore.getNextRecordID();
                }
                l3 = recordStore.getNumRecords();
                GlomoRMS.create_records_before(n2, recordStore);
                l4 = recordStore.getNumRecords();
                l2 = -2L;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                if (object.getClass().getName().compareTo("java.lang.Integer") == 0) {
                    dataOutputStream.writeInt((Integer)object);
                } else if (object.getClass().getName().compareTo("java.lang.Long") == 0) {
                    dataOutputStream.writeLong((Long)object);
                } else if (object.getClass().getName().compareTo("java.lang.Byte") == 0) {
                    dataOutputStream.writeByte(((Byte)object).byteValue());
                } else if (object.getClass().getName().compareTo("java.lang.Boolean") == 0) {
                    dataOutputStream.writeBoolean((Boolean)object);
                } else if (object.getClass().getName().compareTo("java.lang.String") == 0) {
                    dataOutputStream.writeUTF((String)object);
                }
                l2 = -3L;
                dataOutputStream.flush();
                byteArrayOutputStream.flush();
                l2 = -4L;
                byte[] byArray = byteArrayOutputStream.toByteArray();
                l2 = -5L;
                recordStore.setRecord(n2, byArray, 0, byArray.length);
                l2 = -6L;
                dataOutputStream.close();
                byteArrayOutputStream.close();
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                l2 += -10L;
            }
            catch (InvalidRecordIDException invalidRecordIDException) {
                l2 += -20L;
            }
            catch (RecordStoreFullException recordStoreFullException) {
                l2 += -30L;
            }
            catch (RecordStoreException recordStoreException) {
                l2 += -40L;
            }
            catch (SecurityException securityException) {
                l2 += -50L;
            }
            catch (Exception exception) {
                l2 += -60L;
                exception.printStackTrace();
            }
            if (l2 <= -10L && object.getClass().getName().compareTo("java.lang.Long") == 0) {
                object = new Long((l2 * 1000L - l3) * 1000L - l4);
            }
        }
        finally {
            GlomoRMS.close_store(recordStore);
        }
        if (bl && SaveLastModified) {
            GlomoRMS.LastModified_update();
        }
        return object;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Object RMS_load(String string, int n2, Object object) {
        RecordStore recordStore = null;
        Object object2 = object;
        try {
            try {
                recordStore = GlomoRMS.open_store(string);
                object2 = GlomoRMS.RMS_load(recordStore, n2, object);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        finally {
            GlomoRMS.close_store(recordStore);
        }
        return object2;
    }

    public static Object RMS_load(RecordStore recordStore, int n2, Object object) throws Exception {
        try {
            byte[] byArray = recordStore.getRecord(n2);
            if (byArray == null || object == null) {
                return object;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            if (object.getClass().getName().compareTo("java.lang.Integer") == 0) {
                return new Integer(dataInputStream.readInt());
            }
            if (object.getClass().getName().compareTo("java.lang.Long") == 0) {
                return new Long(dataInputStream.readLong());
            }
            if (object.getClass().getName().compareTo("java.lang.Byte") == 0) {
                return new Byte(dataInputStream.readByte());
            }
            if (object.getClass().getName().compareTo("java.lang.Boolean") == 0) {
                return new Boolean(dataInputStream.readBoolean());
            }
            if (object.getClass().getName().compareTo("java.lang.String") == 0) {
                return new String(dataInputStream.readUTF());
            }
            dataInputStream.close();
            byteArrayInputStream.close();
        }
        catch (Exception exception) {
            throw new Exception(exception.getMessage());
        }
        return object;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final long LastModified_current() {
        RecordStore recordStore = null;
        long l2 = 0L;
        try {
            try {
                recordStore = GlomoRMS.open_store("generalInfo");
                l2 = recordStore.getLastModified();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        finally {
            GlomoRMS.close_store(recordStore);
        }
        return l2;
    }
}

