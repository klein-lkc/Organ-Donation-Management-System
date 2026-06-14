/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.Collections;
import java.util.List;
import model.Patient;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author PC
 */
public class PatientDao {
    
    // register a patient Crud
    public Patient registerPatient(Patient patientObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(patientObj);
            tr.commit();
            ss.close();
            return patientObj;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;
        
    }
    
    // update a patient 
    public Patient updatePatient(Patient patientObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(patientObj);
            tr.commit();
            ss.close();
            return patientObj;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;
        
    }
    
    // delete a patient 
    public Patient deletePatient(Patient patientObj){
        Session ss = null;
    Transaction tr = null;
    try {
        ss = HibernateUtil.getSessionFactory().openSession();
        tr = ss.beginTransaction();
        Patient patientToDelete = (Patient) ss.get(Patient.class, patientObj.getPatientID());
        if (patientToDelete != null) {
            ss.delete(patientToDelete);
            tr.commit();
            return patientObj;
        }
    } catch (Exception ex) {
        if (tr != null && tr.isActive()) tr.rollback();
        ex.printStackTrace();
    } finally {
        if (ss != null) ss.close();
    }
    return null;
    }
    
    // find patient by id 
    public Patient findPatientById(Patient patientObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Patient foundId = (Patient)ss.get(Patient.class,patientObj.getPatientID());
            ss.close();
            return foundId;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;      
    }
    
    // find all patient 
    public List<Patient> findAllPatient(){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Patient> patients = ss.createQuery("FROM Patient").list();
            ss.close();
            
            return patients;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        return Collections.EMPTY_LIST;
    }
    
    public Patient findPatientById(String patientId) {
   try {
        Session ss = HibernateUtil.getSessionFactory().openSession();
        Patient patient = (Patient) ss.get(Patient.class, patientId);
        ss.close();
        return patient;
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return null;
}
}
