
package dao;

import java.util.Collections;
import java.util.List;
import model.Donor;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author PC
 */
public class DonorDao {
    // Crud operations: register a donor 
    public Donor registerDonor(Donor donorObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(donorObj);
            tr.commit();
            ss.close();
            return donorObj;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;      
    }
    
    // crud operations : update a donor 
    public Donor updateDonor(Donor donorObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(donorObj);
            tr.commit();
            ss.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;       
    }
    
    // crud operations : delete a donor 
    public Donor deleteDonor(Donor donorObj){
       Session ss = null;
    Transaction tr = null;
    try {
        ss = HibernateUtil.getSessionFactory().openSession();
        tr = ss.beginTransaction();
        Donor donorToDelete = (Donor) ss.get(Donor.class, donorObj.getDonorId());
        if (donorToDelete != null) {
            ss.delete(donorToDelete);
            tr.commit();
            return donorObj;
        }
    } catch (Exception ex) {
        if (tr != null && tr.isActive()) tr.rollback();
        ex.printStackTrace();
    } finally {
        if (ss != null) ss.close();
    }
    return null;      
    }
    
    public Donor findDonorById(Donor donorObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
        Donor foundId = (Donor)ss.get(Donor.class,donorObj.getDonorId());
        ss.close();
        return foundId;
        
        }catch(Exception ex){
            ex.printStackTrace();
        }   
        return null;
        
    }
    
    
    // operations to find all donor 
    public List<Donor> findAllDonor(){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
         List<Donor> donors = ss.createQuery("FROM Donor ").list();
         ss.close();
         return donors;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return Collections.EMPTY_LIST;
        
    }
    
    //find by id return String 
    public Donor findDonorById(String donorId) {
    try {
        Session ss = HibernateUtil.getSessionFactory().openSession();
        Donor donor = (Donor) ss.get(Donor.class, donorId);
        ss.close();
        return donor;
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return null;
}
}
