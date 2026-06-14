/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Organ;

/**
 *
 * @author PC
 */
public interface OrganService extends Remote{
    
    Organ registerOrganRecord(Organ theOrgan)throws RemoteException;
    Organ updateOrganRecord(Organ theOrgan)throws RemoteException;
    Organ deleteOrganRecord(Organ theOrgan)throws RemoteException;
    Organ findOrganRecordById(Organ theOrgan)throws RemoteException;
    List<Organ> findAllOrganRecord()throws RemoteException;
}
