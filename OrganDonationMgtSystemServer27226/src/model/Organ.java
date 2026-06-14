/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

/**
 *
 * @author PC
 */
@Entity
public class Organ implements Serializable{
    
    public static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column(name= "organ_id" ,unique = true, nullable =false)
    private int organId;
    
    
    @Enumerated(EnumType.STRING)
    private EOrganType organType;
    
    @Enumerated(EnumType.STRING)
    private EConservation conservationStatus;
    
    @Column(name = "harvest_time")
    private Date harvestTime;
    
    @Column(name = "max_survival_hours")
    private int maxSurvivalHours;
    
    @Enumerated(EnumType.STRING)
    private ETransplantation transplantationProgress;
    
    @Column(name = "note" )
    private String O_notes;
    
    @ManyToOne
    @JoinColumn(name = "donor_id" , nullable = true)
    private Donor donor;

    public Organ() {
    }

    public Organ(int organId, EOrganType organType, EConservation conservationStatus, Date harvestTime, int maxSurvivalHours, ETransplantation transplantationProgress, String O_notes, Donor donor) {
        this.organId = organId;
        this.organType = organType;
        this.conservationStatus = conservationStatus;
        this.harvestTime = harvestTime;
        this.maxSurvivalHours = maxSurvivalHours;
        this.transplantationProgress = transplantationProgress;
        this.O_notes = O_notes;
        this.donor = donor;
    }

    public int getOrganId() {
        return organId;
    }

    public void setOrganId(int organId) {
        this.organId = organId;
    }

    public EOrganType getOrganType() {
        return organType;
    }

    public void setOrganType(EOrganType organType) {
        this.organType = organType;
    }

    public EConservation getConservationStatus() {
        return conservationStatus;
    }

    public void setConservationStatus(EConservation conservationStatus) {
        this.conservationStatus = conservationStatus;
    }

    public Date getHarvestTime() {
        return harvestTime;
    }

    public void setHarvestTime(Date harvestTime) {
        this.harvestTime = harvestTime;
    }

    public int getMaxSurvivalHours() {
        return maxSurvivalHours;
    }

    public void setMaxSurvivalHours(int maxSurvivalHours) {
        this.maxSurvivalHours = maxSurvivalHours;
    }

    public ETransplantation isTransplantationProgress() {
        return transplantationProgress;
    }

    public void setTransplantationProgress(ETransplantation transplantationProgress) {
        this.transplantationProgress = transplantationProgress;
    }

    public String getO_notes() {
        return O_notes;
    }

    public void setO_notes(String O_notes) {
        this.O_notes = O_notes;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }  
    
}
