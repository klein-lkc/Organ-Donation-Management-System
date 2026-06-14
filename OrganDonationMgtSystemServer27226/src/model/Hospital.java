
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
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
public class Hospital implements Serializable{
    
    public static final long serialVersionUID = 1L;

    @Id
    @Column(name = "hospitalId")
    private String hospitalId;
    
    @Column(name = "hospital_name", nullable = false)
    private String hospitalName;
    
    private String address;
    
    @Column(name ="phone" , nullable = false)
    private String H_phone;
    
    private String email;
    
    @Column(name = "code_postal")
    private String codePostal;
    
    private String city;
    
    @OneToMany(mappedBy = "hospital")
    private List<Patient> patient;

    public Hospital() {
    }

    public Hospital(String hospitalId, String hospitalName, String address, String H_phone, String email, String codePostal, String city, List<Patient> patient) {
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
        this.address = address;
        this.H_phone = H_phone;
        this.email = email;
        this.codePostal = codePostal;
        this.city = city;
        this.patient = patient;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getH_phone() {
        return H_phone;
    }

    public void setH_phone(String H_phone) {
        this.H_phone = H_phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Patient> getPatient() {
        return patient;
    }

    public void setPatient(List<Patient> patient) {
        this.patient = patient;
    }
    
    
}
