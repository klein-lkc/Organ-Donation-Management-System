/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Hospital;

/**
 *
 * @author PC
 */
public interface HospitalService extends Remote{
    
    Hospital registerHospitalRecord(Hospital theHospital)throws RemoteException;
    Hospital updateHospitalRecord(Hospital theHospital)throws RemoteException;
    Hospital deleteHospitalRecord(Hospital theHospital)throws RemoteException;
    Hospital findHospitalRecordById(Hospital theHospital)throws RemoteException;
    List<Hospital> findAllHospitalRecord()throws RemoteException;
}
