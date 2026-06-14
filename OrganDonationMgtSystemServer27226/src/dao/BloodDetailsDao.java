
package dao;

import java.util.Collections;
import java.util.List;
import model.BloodDetails;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author PC
 */
public class BloodDetailsDao {
    // Crud operations: register a donor 
    public BloodDetails registerBloodDetails(BloodDetails bloodObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(bloodObj);
            tr.commit();
            ss.close();
            return bloodObj;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;      
    }
    
    // crud operations : update a donor 
    public BloodDetails updateBloodDetails(BloodDetails bloodObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(bloodObj);
            tr.commit();
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;       
    }
    
    // crud operations : delete a donor 
    public BloodDetails deleteBloodDetails(BloodDetails bloodObj){
    Session ss = null;
    Transaction tr = null;
    try {
        ss = HibernateUtil.getSessionFactory().openSession();
        tr = ss.beginTransaction();
        BloodDetails bloodToDelete = (BloodDetails) ss.get(BloodDetails.class, bloodObj.getBloodId());
        if (bloodToDelete != null) {
            ss.delete(bloodToDelete);
            tr.commit();
            return bloodObj;
        }
    } catch (Exception ex) {
        if (tr != null && tr.isActive()) tr.rollback();
        ex.printStackTrace();
    } finally {
        if (ss != null) ss.close();
    }
    return null;
    }
    
    public BloodDetails findBloodDetailsById(BloodDetails bloodObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
        BloodDetails foundId = (BloodDetails)ss.get(BloodDetails.class,bloodObj.getBloodId());
        ss.close();
        return foundId;
        
        }catch(Exception ex){
            ex.printStackTrace();
        }   
        return null;
        
    }
    
    
    // operations to find all donor 
    public List<BloodDetails> findAllBloodDetails(){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
         List<BloodDetails> bloodDetails = ss.createQuery("FROM BloodDetails ").list();
         ss.close();
         return bloodDetails;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return Collections.EMPTY_LIST;
        
    }
    
    
    //////
    public BloodDetails findBloodDetailsByDonorId(String donorId) {
    try {
        Session ss = HibernateUtil.getSessionFactory().openSession();
        List<BloodDetails> results = ss.createQuery(
            "FROM BloodDetails WHERE donor.donorId = :donorId"
        ).setParameter("donorId", donorId).list();
        ss.close();
        if (results != null && !results.isEmpty()) {
            return results.get(0);
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return null;
}
}
