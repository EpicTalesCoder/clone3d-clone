/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.wireless.messaging.Message
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
package GlomoReg;

import javax.microedition.io.Connector;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public class GlomoSMS {
    private static MessageConnection conn = null;
    private static boolean sent = false;

    public static boolean send(String string, String string2) throws Exception {
        sent = false;
        if (string.length() > 0) {
            try {
                if (conn != null) {
                    conn.close();
                    conn = null;
                }
                conn = (MessageConnection)Connector.open((String)("sms://" + string));
                TextMessage textMessage = (TextMessage)conn.newMessage("text");
                textMessage.setPayloadText(string2);
                conn.send((Message)textMessage);
                conn.close();
                conn = null;
                sent = true;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                throw exception;
            }
        }
        return sent;
    }

    public static boolean isSent() {
        return sent;
    }
}

