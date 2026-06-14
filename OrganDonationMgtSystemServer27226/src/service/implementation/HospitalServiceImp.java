/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.HospitalDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Hospital;
import service.HospitalService;

/**
 *
 * @author PC
 */
public class HospitalServiceImp extends UnicastRemoteObject implements HospitalService{
    
    // calling of dao 
    HospitalDao dao = new HospitalDao();
    
    public HospitalServiceImp()throws RemoteException{
        
    }

    @Override
    public Hospital registerHospitalRecord(Hospital theHospital) throws RemoteException {
       return dao.registerHospital(theHospital);
       
    }

    @Override
    public Hospital updateHospitalRecord(Hospital theHospital) throws RemoteException {
        return dao.UpdateHospital(theHospital);
    }

    @Override
    public Hospital deleteHospitalRecord(Hospital theHospital) throws RemoteException {
       return dao.deleteHospital(theHospital);
    }

    @Override
    public Hospital findHospitalRecordById(Hospital theHospital) throws RemoteException {
       return dao.findHospitalId(theHospital);
    }

    @Override
    public List<Hospital> findAllHospitalRecord() throws RemoteException {
       return dao.findAllHospital();
    }
    
}
