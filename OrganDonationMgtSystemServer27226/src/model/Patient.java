/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.List;
import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

/**
 *
 * @author PC
 */
@Entity
public class Patient implements Serializable{
    
    public static final long serialVersionUID = 1L;
    
    @Id
    @Column(name = "patientID")
    private String patientID;
    
    private String gender;
    
    @Column(name ="fullName" , nullable = false)
    private String P_fullName;
    
    private int Patient_age ;
    
    @Enumerated(EnumType.STRING)
    private EBloodType P_bloodGroup;
    
    @Enumerated(EnumType.STRING)
    private EOrganType neededOrgan;
    
    @Enumerated(EnumType.STRING)
    private EUrgencyLevel urgencyLevel;
    
    
    @Column(name = "registration_date")
    @Temporal(TemporalType.DATE)
    private Date P_registrationDate;
        
    @OneToMany(mappedBy = "patient")
    private List<MatchTest> matchTest;
    
    @ManyToOne
    @JoinColumn(name = "hospital_id" , nullable = true)
    private Hospital hospital;

    public Patient() {
    }

    public Patient(String patientID,String gender, String P_fullName, int Patient_age, EBloodType P_bloodGroup, EOrganType neededOrgan, EUrgencyLevel urgencyLevel, Date P_registrationDate, List<MatchTest> matchTest, Hospital hospital) {
        this.patientID = patientID;
        this.P_fullName = P_fullName;
        this.Patient_age = Patient_age;
        this.P_bloodGroup = P_bloodGroup;
        this.neededOrgan = neededOrgan;
        this.urgencyLevel = urgencyLevel;
        this.P_registrationDate = P_registrationDate;
        this.matchTest = matchTest;
        this.hospital = hospital;
        this.gender = gender;
    }

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

   

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    
    

    public String getP_fullName() {
        return P_fullName;
    }

    public void setP_fullName(String P_fullName) {
        this.P_fullName = P_fullName;
    }

    public int getPatient_age() {
        return Patient_age;
    }

    public void setPatient_age(int Patient_age) {
        this.Patient_age = Patient_age;
    }

    public EBloodType getP_bloodGroup() {
        return P_bloodGroup;
    }

    public void setP_bloodGroup(EBloodType P_bloodGroup) {
        this.P_bloodGroup = P_bloodGroup;
    }

    public EOrganType getNeededOrgan() {
        return neededOrgan;
    }

    public void setNeededOrgan(EOrganType neededOrgan) {
        this.neededOrgan = neededOrgan;
    }

    public EUrgencyLevel getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(EUrgencyLevel urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }


    public Date getP_registrationDate() {
        return P_registrationDate;
    }

    public void setP_registrationDate(Date P_registrationDate) {
        this.P_registrationDate = P_registrationDate;
    }


    public List<MatchTest> getMatchTest() {
        return matchTest;
    }

    public void setMatchTest(List<MatchTest> matchTest) {
        this.matchTest = matchTest;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public void setHospital(Hospital hospital) {
        this.hospital = hospital;
    }
    
    
}
