/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.DonorDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Donor;
import service.DonorService;

/**
 *
 * @author PC
 */
public class DonorServiceImp extends UnicastRemoteObject implements DonorService{
    
    
    // calling of dao
    DonorDao dao = new DonorDao();
    
    public DonorServiceImp()throws RemoteException{
        
    }

    @Override
    public Donor registerDonorRecord(Donor theDonor) throws RemoteException {
       return dao.registerDonor(theDonor);
    }

    @Override
    public Donor updateDonorRecord(Donor theDonor) throws RemoteException {
       return dao.updateDonor(theDonor);
    }

    @Override
    public Donor deleteDonorRecord(Donor theDonor) throws RemoteException {
       return dao.deleteDonor(theDonor);
    }

    @Override
    public Donor findDonorRecordById(Donor theDonor) throws RemoteException {
       return dao.findDonorById(theDonor);
    }

    @Override
    public List<Donor> findAllDonorRecords() throws RemoteException {
       return dao.findAllDonor();
    }
    
}
