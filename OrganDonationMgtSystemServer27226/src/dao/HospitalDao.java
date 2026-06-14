/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Hospital;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author PC
 */
public class HospitalDao {
    // Crud operations 
    // Operation register a hospital 
    public Hospital registerHospital(Hospital hospitalObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(hospitalObj);
            tr.commit();
            ss.close();
            return hospitalObj;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        return null;
        
    }
    
    // operations Update a hospital informations 
    public Hospital UpdateHospital(Hospital hospitalObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(hospitalObj);
            tr.commit();
            ss.close();
            return hospitalObj;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        return null;   
    }
    
    //operations delete a hospital informations 
    public Hospital deleteHospital(Hospital hospitalObj){
     Session ss = null;
        Transaction tr = null;
        try {
            ss = HibernateUtil.getSessionFactory().openSession();
            tr = ss.beginTransaction();
            
            // 1. On récupère l'entité persistante rattachée à la session active via son ID
            Hospital hospitalToDelete = (Hospital) ss.get(Hospital.class, hospitalObj.getHospitalId());
            
            if (hospitalToDelete != null) {
                // 2. Si elle existe, on la supprime
                ss.delete(hospitalToDelete);
                tr.commit(); // On valide la suppression en base de données
                System.out.println("👉 HIBERNATE DAO: Hospital supprimé avec succès ! ID: " + hospitalObj.getHospitalId());
                return hospitalObj;
            } else {
                System.out.println("❌ HIBERNATE DAO: Aucun Hospital trouvé avec l'ID: " + hospitalObj.getHospitalId());
                return null;
            }
        } catch (Exception ex) {
            // En cas d'erreur (ex: clé étrangère liée à un patient), on annule proprement
            if (tr != null && tr.isActive()) {
                tr.rollback();
            }
            System.err.println("🔥 ERREUR DANS LE DAO LORS DE LA SUPPRESSION :");
            ex.printStackTrace();
        } finally {
            // Le bloc finally s'exécute TOUJOURS pour éviter les fuites de connexion
            if (ss != null) {
                ss.close();
            }
        }
        return null;
       
    }
    
    // operations find hospital by id 
    public Hospital findHospitalId(Hospital hospitalObj){
       try{
           Session ss = HibernateUtil.getSessionFactory().openSession();
           Hospital foundId = (Hospital)ss.get(Hospital.class,hospitalObj.getHospitalId());
           ss.close();
           return foundId;
           
       }catch(Exception ex){
           ex.printStackTrace();
       } 
        return null;
    }
    
    // Operation to findAll hospital
    public List<Hospital> findAllHospital(){
        try{
           Session ss = HibernateUtil.getSessionFactory().openSession();
           List<Hospital> hospitals = ss.createQuery("FROM Hospital").list();
           ss.close();
           return hospitals;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;
        
    }
}




