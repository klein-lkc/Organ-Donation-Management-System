/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.OrganDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Organ;
import service.OrganService;

/**
 *
 * @author PC
 */
public class OrganServiceImp extends UnicastRemoteObject implements OrganService{
    
    // callinf of dao 
    OrganDao dao = new OrganDao();
    
    public OrganServiceImp()throws RemoteException{
        
    }

    @Override
    public Organ registerOrganRecord(Organ theOrgan) throws RemoteException {
        return dao.registerOrgan(theOrgan);
    }

    @Override
    public Organ updateOrganRecord(Organ theOrgan) throws RemoteException {
        return dao.updateOrgan(theOrgan);
    }

    @Override
    public Organ deleteOrganRecord(Organ theOrgan) throws RemoteException {
        return dao.deleteOrgan(theOrgan);
    }

    @Override
    public Organ findOrganRecordById(Organ theOrgan) throws RemoteException {
        return dao.findOrganById(theOrgan);
    }

    @Override
    public List<Organ> findAllOrganRecord() throws RemoteException {
        return dao.findAllOrgan();
    }
    
}
