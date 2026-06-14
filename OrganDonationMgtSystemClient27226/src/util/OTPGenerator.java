/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;
import java.util.Random;

/**
 *
 * @author PC
 */
public class OTPGenerator {
     public static String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // entre 100000 et 999999
        return String.valueOf(otp);
    }
}
