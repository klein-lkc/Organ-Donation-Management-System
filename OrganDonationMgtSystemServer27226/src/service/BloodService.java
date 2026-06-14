/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.BloodDetails;

/**
 *
 * @author PC
 */
public interface BloodService extends Remote{
    BloodDetails registerBloodDetailsRecord(BloodDetails theBloodDetails)throws RemoteException;
    BloodDetails updateBloodDetailsRecord(BloodDetails theBloodDetails)throws RemoteException;
    BloodDetails deleteBloodDetailsRecord(BloodDetails theBloodDetails)throws RemoteException;
    BloodDetails findBloodDetailsRecordById(BloodDetails theBloodDetails)throws RemoteException;
    List<BloodDetails> findAllBloodDetailRecord()throws RemoteException;
    
}
