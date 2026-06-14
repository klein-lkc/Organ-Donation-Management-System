/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

/**
 *
 * @author PC
 */
@Entity
public class BloodDetails implements Serializable{
    
    public static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bloodId;
    
    @Enumerated(EnumType.STRING)
    private EBloodType bloodType;
    
    @Column(name = "hemoglobin_level" , nullable = false)
    private double hemoglobinLevel;
    
    @Column(name = "last_testDate")
    private Date lastTestDate;
    
    @Column(name = "VIH_negative" , nullable = false)
    private boolean hivNegative;
    
    @Column(name = "hepatitis_negative" , nullable = false)
    private boolean hepatitisNegative;
    
    @OneToOne
    @JoinColumn(name = "donor_id", nullable =false)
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
