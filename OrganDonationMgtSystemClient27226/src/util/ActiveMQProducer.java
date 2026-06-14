/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import org.apache.activemq.ActiveMQConnectionFactory;
/**
 *
 * @author PC
 */
public class ActiveMQProducer {
     private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String QUEUE_NAME = "OTP_QUEUE";

    public static void sendOTP(String phoneNumber, String otp) {
        Connection connection = null;
        Session session = null;

        try {
            // Connexion au broker ActiveMQ
            ConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);
            connection = factory.createConnection();
            connection.start();

            // Créer session et queue
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue(QUEUE_NAME);
            MessageProducer producer = session.createProducer(destination);

            // Message format : "phoneNumber|otp"
            TextMessage message = session.createTextMessage(phoneNumber + "|" + otp);
            producer.send(message);

            System.out.println("✅ OTP sent to queue: " + otp + " for " + phoneNumber);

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
    }
}
