/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import util.WhatsAppSender;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import org.apache.activemq.ActiveMQConnectionFactory;

/**
 *
 * @author PC
 */


public class ActiveMQConsumer {
    
    
    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String QUEUE_NAME = "OTP_QUEUE";

    public static void consumeAndSendWhatsApp() {
        new Thread(() -> {
            Connection connection = null;
            Session session = null;

            try {
                ConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);
                connection = factory.createConnection();
                connection.start();

                session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
                Destination destination = session.createQueue(QUEUE_NAME);
                MessageConsumer consumer = session.createConsumer(destination);

                // Attendre le message (timeout 10 secondes)
                TextMessage message = (TextMessage) consumer.receive(10000);

                if (message != null) {
                    String[] parts = message.getText().split("\\|");
                    String phoneNumber = parts[0]; // ex: +250788123456
                    String otp         = parts[1];

                    // Envoyer via WhatsApp
                    WhatsAppSender.sendOTPWhatsApp(phoneNumber, otp);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            } finally {
                try {
                    if (session != null) session.close();
                    if (connection != null) connection.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
