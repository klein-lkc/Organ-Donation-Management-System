/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

/**
 *
 * @author PC
 */
@Entity 
public class Donor implements Serializable{
    
    public static final long serialVersionUID = 1L;

    @Id
    @Column(name = "donorId")
    private String donorId;
    
    
    @Column(name = "fullName", nullable = false)
    private String D_fullName;
    
    private int age;
    
    private String email;
    
    @Column(name = "registration_Date")
    private Date D_registrationDate;
    
    @Column(name = "medicall_apt",nullable = true)
    private boolean medicallApt;
    
    @Enumerated(EnumType.STRING)
    private EBloodType D_bloodGroup;
    
    @OneToOne(mappedBy = "donor")
    private BloodDetails bloodDetails;

    @OneToMany(mappedBy = "donor")
    private List<Organ> organs;
    
    @OneToMany(mappedBy = "donor")
    private List<MatchTest> matchTest;

    public Donor() {
    }

    public Donor(String donorId,String D_fullName, int age, String email, Date D_registrationDate,boolean medicallApt, EBloodType D_bloodGroup, BloodDetails bloodDetails, List<Organ> organs, List<MatchTest> matchTest) {
        this.donorId = donorId;
        this.D_fullName = D_fullName;
        this.age = age;
        this.email = email;
        this.D_registrationDate = D_registrationDate;
        this.medicallApt = medicallApt;
        this.D_bloodGroup = D_bloodGroup;
        this.bloodDetails = bloodDetails;
        this.organs = organs;
        this.matchTest = matchTest;
    }

    public String getDonorId() {
        return donorId;
    }

    public void setDonorId(String donorId) {
        this.donorId = donorId;
    }


    public String getD_fullName() {
        return D_fullName;
    }

    public void setD_fullName(String D_fullName) {
        this.D_fullName = D_fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getD_registrationDate() {
        return D_registrationDate;
    }

    public void setD_registrationDate(Date D_registrationDate) {
        this.D_registrationDate = D_registrationDate;
    }

    public boolean isMedicallApt() {
        return medicallApt;
    }

    public void setMedicallApt(boolean medicallApt) {
        this.medicallApt = medicallApt;
    }

    public EBloodType getD_bloodGroup() {
        return D_bloodGroup;
    }

    public void setD_bloodGroup(EBloodType D_bloodGroup) {
        this.D_bloodGroup = D_bloodGroup;
    }

    public BloodDetails getBloodDetails() {
        return bloodDetails;
    }

    public void setBloodDetails(BloodDetails bloodDetails) {
        this.bloodDetails = bloodDetails;
    }

    public List<Organ> getOrgans() {
        return organs;
    }

    public void setOrgans(List<Organ> organs) {
        this.organs = organs;
    }

    public List<MatchTest> getMatchTest() {
        return matchTest;
    }

    public void setMatchTest(List<MatchTest> matchTest) {
        this.matchTest = matchTest;
    }

    
    
    
}
