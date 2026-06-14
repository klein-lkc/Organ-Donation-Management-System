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
public class MatchTest implements Serializable{
    
    public static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int testId;
    
    @Column(name = "test_date")
    private Date testdate;
    
    @Column(name = "compatibility_score")
    private double compatibilityScore;
    
    @Column(name = "result")
    private String result;
    
    @Column(name = "note")
    private String M_notes;
    
    @Column(name = "blood_compatible" , nullable = false)
    private boolean bloodCompatible;
    
    @Column(name = "tissue_compatible", nullable = false)
    private boolean tissueCompatible;
    
    @ManyToOne
    @JoinColumn(name = "donor_id" , nullable = false)
    private Donor donor;
    
    @ManyToOne
    @JoinColumn(name = "patientId" , nullable = false)
    private Patient patient;

    public MatchTest() {
    }

    public MatchTest(int testId, Date testdate, double compatibilityScore, String result, String M_notes, boolean bloodCompatible, boolean tissueCompatible, Donor donor, Patient patient) {
        this.testId = testId;
        this.testdate = testdate;
        this.compatibilityScore = compatibilityScore;
        this.result = result;
        this.M_notes = M_notes;
        this.bloodCompatible = bloodCompatible;
        this.tissueCompatible = tissueCompatible;
        this.donor = donor;
        this.patient = patient;
    }

    public int getTestId() {
        return testId;
    }

    public void setTestId(int testId) {
        this.testId = testId;
    }

    public Date getTestdate() {
        return testdate;
    }

    public void setTestdate(Date testdate) {
        this.testdate = testdate;
    }

    public double getCompatibilityScore() {
        return compatibilityScore;
    }

    public void setCompatibilityScore(double compatibilityScore) {
        this.compatibilityScore = compatibilityScore;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getM_notes() {
        return M_notes;
    }

    public void setM_notes(String M_notes) {
        this.M_notes = M_notes;
    }

    public boolean isBloodCompatible() {
        return bloodCompatible;
    }

    public void setBloodCompatible(boolean bloodCompatible) {
        this.bloodCompatible = bloodCompatible;
    }

    public boolean isTissueCompatible() {
        return tissueCompatible;
    }

    public void setTissueCompatible(boolean tissueCompatible) {
        this.tissueCompatible = tissueCompatible;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    
}
