package GlomoReg;

import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public class GlomoSMS {
   private static MessageConnection conn = null;
   private static boolean sent = false;

   public static boolean send(String var0, String var1) throws Exception {
      sent = false;
      if (var0.length() > 0) {
         try {
            if (conn != null) {
               conn.close();
               conn = null;
            }

            conn = (MessageConnection)Connector.open("sms://" + var0);
            TextMessage var2 = (TextMessage)conn.newMessage("text");
            var2.setPayloadText(var1);
            conn.send(var2);
            conn.close();
            conn = null;
            sent = true;
         } catch (Exception var3) {
            var3.printStackTrace();
            throw var3;
         }
      }

      return sent;
   }

   public static boolean isSent() {
      return sent;
   }
}
