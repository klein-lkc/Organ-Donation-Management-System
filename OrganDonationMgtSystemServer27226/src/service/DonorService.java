/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Donor;

/**
 *
 * @author PC
 */
public interface DonorService extends Remote{
    // method signature / definition 
    Donor registerDonorRecord(Donor theDonor) throws RemoteException;
    Donor updateDonorRecord(Donor theDonor)throws RemoteException;
    Donor deleteDonorRecord(Donor theDonor)throws RemoteException;
    Donor findDonorRecordById(Donor theDonor)throws RemoteException;
    List<Donor> findAllDonorRecords()throws RemoteException;
}
