package GlomoReg;

import java.util.Hashtable;
import javax.microedition.midlet.MIDlet;

public class GlomoInfoObject implements GlomoConstants {
   public final Hashtable infoHash = new Hashtable(12);
   protected MIDlet mid;

   public final String info(String var1) {
      return (String)this.infoHash.get(var1);
   }

   public final String info(String var1, String var2) {
      this.infoHash.put(var1, var2);
      return var2;
   }

   public final boolean flag(String var1) {
      String var2 = this.info(var1);
      return var2.compareTo("0") != 0 && var2.compareTo("") != 0;
   }

   public final boolean flag(String var1, boolean var2) {
      this.infoHash.put(var1, var2 ? "1" : "0");
      return var2;
   }

   public final int infoInt(String var1) {
      String var2 = this.info(var1);

      try {
         return var2 == "" ? 0 : Integer.parseInt(var2);
      } catch (Exception var4) {
         return 0;
      }
   }

   public final int infoInt(String var1, int var2) {
      this.infoHash.put(var1, String.valueOf(var2));
      return var2;
   }

   public final void init(MIDlet var1) {
      this.mid = var1;
   }

   public final String JAD(String var1) {
      return GlomoUtil.JAD(this.mid, var1);
   }

   public final void readFieldsFromArray(String[] var1, String[] var2) {
      for (int var3 = 0; var3 < var2.length && var3 < var1.length; var3++) {
         if (var1[var3].compareTo("") != 0) {
            this.info(var1[var3], var2[var3]);
         }
      }
   }
}
