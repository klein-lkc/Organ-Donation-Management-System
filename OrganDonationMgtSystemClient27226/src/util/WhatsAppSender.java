/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

/**
 *
 * @author PC
 */
public class WhatsAppSender {
    
    public static final String ACCOUNT_SID = "-------------------";
public static final String AUTH_TOKEN = "---------------------------";
    
    
     // Numéro Twilio WhatsApp Sandbox
    private static final String FROM_NUMBER = "whatsapp:+14155238886";

    public static void sendOTPWhatsApp(String toPhoneNumber, String otp) {
        try {
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

            Message message = Message.creator(
                new PhoneNumber("whatsapp:" + toPhoneNumber), // ex: +250788123456
                new PhoneNumber(FROM_NUMBER),
                " Organ Donation System\n\n" +
                "Your OTP verification code is:\n\n" +
                "*" + otp + "*\n\n" +
                "This code expires in 5 minutes.\n" +
                "Do not share this code with anyone."
            ).create();

            System.out.println("WhatsApp OTP sent! SID: " + message.getSid());

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
