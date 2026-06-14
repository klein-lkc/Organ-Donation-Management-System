/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.BloodDetailsDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.BloodDetails;
import service.BloodService;

/**
 *
 * @author PC
 */
public class BloodServiceImp extends UnicastRemoteObject implements BloodService{
    
    // calling of dao 
    BloodDetailsDao dao = new BloodDetailsDao();
    
    public BloodServiceImp()throws RemoteException{
        
    };

    @Override
    public BloodDetails registerBloodDetailsRecord(BloodDetails theBloodDetails) throws RemoteException {
       return dao.registerBloodDetails(theBloodDetails);
    }

    @Override
    public BloodDetails updateBloodDetailsRecord(BloodDetails theBloodDetails) throws RemoteException {
       return dao.updateBloodDetails(theBloodDetails);
    }

    @Override
    public BloodDetails deleteBloodDetailsRecord(BloodDetails theBloodDetails) throws RemoteException {
       return dao.deleteBloodDetails(theBloodDetails);
    }

    @Override
    public BloodDetails findBloodDetailsRecordById(BloodDetails theBloodDetails) throws RemoteException {
       return dao.findBloodDetailsById(theBloodDetails);
    }

    public List<BloodDetails> findAllBloodDetailsRecord() {
       return dao.findAllBloodDetails();
    }

    @Override
    public List<BloodDetails> findAllBloodDetailRecord() {
     return dao.findAllBloodDetails();
    }
    
}
