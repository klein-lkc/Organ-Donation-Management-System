/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.PatientDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Patient;
import service.PatientService;


/**
 *
 * @author PC
 */
public class PatientServiceImp extends UnicastRemoteObject implements PatientService{
    
    // calling of dao
    PatientDao dao = new PatientDao();
    public PatientServiceImp()throws RemoteException{
        
    }

    @Override
    public Patient registerPatientRecord(Patient thePatient) throws RemoteException {
        return dao.registerPatient(thePatient);  
    }

    @Override
    public Patient updatePatientRecord(Patient thePatient) throws RemoteException {
        return dao.updatePatient(thePatient);
    }

    @Override
    public Patient deletePatientRecord(Patient thePatient) throws RemoteException {
        return dao.deletePatient(thePatient);
    }

    @Override
    public Patient findPatientRecordById(Patient thePatient) throws RemoteException {
        return dao.findPatientById(thePatient);
    }

    @Override
    public List<Patient> findAllPatientRecord() throws RemoteException {
        return dao.findAllPatient();
    }

    
}
