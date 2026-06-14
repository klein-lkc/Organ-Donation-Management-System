/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.Date;


/**
 *
 * @author PC
 */
public class BloodDetails implements Serializable{
    
    public static final long serialVersionUID = 1L;


    private int bloodId;
    private EBloodType bloodType;
    private double hemoglobinLevel;
    private Date lastTestDate;
    private boolean hivNegative;
    private boolean hepatitisNegative;
    private Donor donor; 

    public BloodDetails() {
    }

    public BloodDetails(int bloodId, EBloodType bloodType, double hemoglobinLevel, Date lastTestDate, boolean hivNegative, boolean hepatitisNegative, Donor donor) {
        this.bloodId = bloodId;
        this.bloodType = bloodType;
        this.hemoglobinLevel = hemoglobinLevel;
        this.lastTestDate = lastTestDate;
        this.hivNegative = hivNegative;
        this.hepatitisNegative = hepatitisNegative;
        this.donor = donor;
    }

    public int getBloodId() {
        return bloodId;
    }

    public void setBloodId(int bloodId) {
        this.bloodId = bloodId;
    }

    public EBloodType getBloodType() {
        return bloodType;
    }

    public void setBloodType(EBloodType bloodType) {
        this.bloodType = bloodType;
    }

    public double getHemoglobinLevel() {
        return hemoglobinLevel;
    }

    public void setHemoglobinLevel(double hemoglobinLevel) {
        this.hemoglobinLevel = hemoglobinLevel;
    }

    public Date getLastTestDate() {
        return lastTestDate;
    }

    public void setLastTestDate(Date lastTestDate) {
        this.lastTestDate = lastTestDate;
    }

    public boolean isHivNegative() {
        return hivNegative;
    }

    public void setHivNegative(boolean hivNegative) {
        this.hivNegative = hivNegative;
    }

    public boolean isHepatitisNegative() {
        return hepatitisNegative;
    }

    public void setHepatitisNegative(boolean hepatitisNegative) {
        this.hepatitisNegative = hepatitisNegative;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }
    
    
    
}
