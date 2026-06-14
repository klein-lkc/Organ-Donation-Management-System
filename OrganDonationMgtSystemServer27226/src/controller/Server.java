/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.implementation.BloodServiceImp;
import service.implementation.DonorServiceImp;
import service.implementation.HospitalServiceImp;
import service.implementation.MatchTestServiceImp;
import service.implementation.OrganServiceImp;
import service.implementation.PatientServiceImp;

/**
 *
 * @author PC
 */
public class Server {
    public static void main(String[] args) {
        try{
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry theRegistry = LocateRegistry.createRegistry(3159);
           
            theRegistry.rebind("Donor-service",new DonorServiceImp());
            theRegistry.rebind("Hospital-service",new HospitalServiceImp());
            theRegistry.rebind("MatchTest-service",new MatchTestServiceImp());
            theRegistry.rebind("Organ-service",new OrganServiceImp());
            theRegistry.rebind("Patient-service",new PatientServiceImp());
            theRegistry.rebind("Blood-Service" , new BloodServiceImp());
            
            System.out.println("Server running on port 3159 ");
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
