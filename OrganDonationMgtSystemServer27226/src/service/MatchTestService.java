/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.MatchTest;

/**
 *
 * @author PC
 */
public interface MatchTestService extends Remote{
    
    MatchTest registerMatchTestRecord(MatchTest theMatchTest)throws RemoteException;
    MatchTest updateMatchTestRecord(MatchTest theMatchTest)throws RemoteException;
    MatchTest deleteMatchTestRecord(MatchTest theMatchTest)throws RemoteException;
    MatchTest findMatchTestRecordById(MatchTest theMatchTest)throws RemoteException;
    List<MatchTest> findAllMatchTestRecord()throws RemoteException;
}
