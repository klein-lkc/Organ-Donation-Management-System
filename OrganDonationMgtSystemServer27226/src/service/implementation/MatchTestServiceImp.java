/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.BloodDetailsDao;
import dao.DonorDao;
import dao.MatchTestDao;
import dao.PatientDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;
import logic.compatibilityCheckerLogic;
import model.BloodDetails;
import model.Donor;
import model.MatchTest;
import model.Patient;
import service.MatchTestService;
import logic.CompatibilityResult;
/**
 *
 * @author PC
 */
public class MatchTestServiceImp extends UnicastRemoteObject implements MatchTestService{
    
    // calling of dao
    MatchTestDao dao = new MatchTestDao();
    DonorDao donorDao = new DonorDao();
    PatientDao patientDao = new PatientDao();
    BloodDetailsDao bloodDao = new BloodDetailsDao();
    
    
    public MatchTestServiceImp()throws RemoteException{
        
    }

    @Override
    public MatchTest registerMatchTestRecord(MatchTest theMatchTest) throws RemoteException {
       try{
           Donor donor = donorDao.findDonorById(theMatchTest.getDonor().getDonorId());
           Patient patient = patientDao.findPatientById(theMatchTest.getPatient().getPatientID());
           BloodDetails bloodDetails = bloodDao.findBloodDetailsByDonorId(donor.getDonorId());
           
           // Calcule 
           CompatibilityResult cr = compatibilityCheckerLogic.check(donor, patient, bloodDetails);
           
           theMatchTest.setBloodCompatible(cr.bloodCompatible);
           theMatchTest.setTissueCompatible(cr.infectionCompatible);
           theMatchTest.setCompatibilityScore(cr.score);
           theMatchTest.setResult(cr.result);
           theMatchTest.setTestdate(new Date());
            return dao.registerMatchTest(theMatchTest);
            
       }catch(Exception ex){
           ex.printStackTrace();
       } 
        return null;
    }

    @Override
    public MatchTest updateMatchTestRecord(MatchTest theMatchTest) throws RemoteException {
       return dao.updateMatchTest(theMatchTest);
    }

    @Override
    public MatchTest deleteMatchTestRecord(MatchTest theMatchTest) throws RemoteException {
       return dao.deleteMatchTest(theMatchTest);
    }

    @Override
    public MatchTest findMatchTestRecordById(MatchTest theMatchTest) throws RemoteException {
       return dao.findMatchTestById(theMatchTest);
    }

    @Override
    public List<MatchTest> findAllMatchTestRecord() throws RemoteException {
       return dao.findAllMatchTest();
    }
    
}
