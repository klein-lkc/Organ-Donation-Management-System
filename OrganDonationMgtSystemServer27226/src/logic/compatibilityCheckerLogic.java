/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package logic;

import model.BloodDetails;
import model.Donor;
import model.EBloodType;
import model.Patient;

/**
 *
 * @author PC
 */
public class compatibilityCheckerLogic {
    // function to verified Blood compatibility 
    public static boolean IsBloodCompatible(EBloodType donorBlood, EBloodType patientBlood){
        switch(donorBlood){
            case O_NEGATIVE:
            return true;
            
            case O_POSITIVE:
             return patientBlood == EBloodType.O_POSITIVE ||
                    patientBlood == EBloodType.B_POSITIVE ||
                    patientBlood == EBloodType.A_POSITIVE ||
                    patientBlood == EBloodType.AB_POSITIVE;
            
            case B_NEGATIVE:
                return patientBlood == EBloodType.B_NEGATIVE ||
                       patientBlood == EBloodType.B_POSITIVE ||
                       patientBlood == EBloodType.AB_NEGATIVE ||
                       patientBlood == EBloodType.AB_POSITIVE;
                
            case B_POSITIVE:
                return patientBlood == EBloodType.B_POSITIVE ||
                       patientBlood == EBloodType.AB_POSITIVE;
             
            case A_NEGATIVE:
                return patientBlood == EBloodType.A_NEGATIVE ||
                       patientBlood == EBloodType.A_POSITIVE ||
                       patientBlood == EBloodType.AB_NEGATIVE ||
                       patientBlood == EBloodType.AB_POSITIVE;
            case A_POSITIVE:
                return patientBlood == EBloodType.A_POSITIVE ||
                       patientBlood == EBloodType.AB_POSITIVE;
            case AB_NEGATIVE:
                return patientBlood == EBloodType.AB_NEGATIVE ||
                       patientBlood == EBloodType.AB_POSITIVE;
            case AB_POSITIVE:
                return patientBlood == EBloodType.AB_POSITIVE;
            
            default:
                return false;
        }
        
    }
    
    // Checks for infectious diseases (HIV, Hepatitis) to ensure recipient safety.
    public static boolean IsInfectionCompatible(BloodDetails bloodDetails){
      if(bloodDetails == null){
          return false;
      }  
      return bloodDetails.isHivNegative() && bloodDetails.isHepatitisNegative();
    }
    
    // calculate Score of compatibility 
    public static double calculateScore(boolean bloodCompatible,boolean infectionCompatible){
        if(!bloodCompatible && !infectionCompatible){
            return 0.0;
        }
        if(bloodCompatible && !infectionCompatible){
            return 30.0;
        }
        if(!bloodCompatible && infectionCompatible){
            return 20.0;
        }
        return 100.0;
    }
    
    // final result compatibilityb test 
    public static String determineResult(double score){
        if(score == 100){
            return "HIGH COMPATIBLE";
        }
        if(score >= 50){
            return "PARTIALLY COMPATIBLE";
        }
        if(score > 0){
            return "LOW COMPATIBILITY";
        }
        return "NOT COMPATIBILITY";
    }
    
    public static CompatibilityResult check(Donor donor,Patient patient,BloodDetails bloodDetails){
        boolean bloodCompat = IsBloodCompatible(donor.getD_bloodGroup(),patient.getP_bloodGroup());
        boolean infectCompat = IsInfectionCompatible(bloodDetails);
        double score = calculateScore(bloodCompat,infectCompat);
        String result = determineResult(score);
        
        return new CompatibilityResult (bloodCompat,infectCompat,score,result);
            
    }
    
    
 
     
    
}


