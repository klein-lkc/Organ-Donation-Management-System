/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.RemoteException;
import java.util.List;
import model.Patient;

/**
 *
 * @author PC
 */
public interface PatientService extends java.rmi.Remote{
    
    Patient registerPatientRecord(Patient thePatient)throws RemoteException;
    Patient updatePatientRecord(Patient thePatient)throws RemoteException;
    Patient deletePatientRecord(Patient thePatient)throws RemoteException;
    Patient findPatientRecordById(Patient thePatient)throws RemoteException;
    List<Patient> findAllPatientRecord()throws RemoteException;
}
