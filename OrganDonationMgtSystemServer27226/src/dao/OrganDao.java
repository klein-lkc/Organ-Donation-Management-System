
package dao;

import java.util.Collections;
import java.util.List;
import model.Organ;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author PC
 */
public class OrganDao {
    // Crud operations: register a donor 
    public Organ registerOrgan(Organ organObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(organObj);
            tr.commit();
            ss.close();
            return organObj;
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;      
    }
    
    // crud operations : update a donor 
    public Organ updateOrgan(Organ organObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(organObj);
            tr.commit();
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;       
    }
    
    // crud operations : delete a donor 
    public Organ deleteOrgan(Organ organObj){
      Session ss = null;
    Transaction tr = null;
    try {
        ss = HibernateUtil.getSessionFactory().openSession();
        tr = ss.beginTransaction();
        Organ organToDelete = (Organ) ss.get(Organ.class, organObj.getOrganId());
        if (organToDelete != null) {
            ss.delete(organToDelete);
            tr.commit();
            return organObj;
        }
    } catch (Exception ex) {
        if (tr != null && tr.isActive()) tr.rollback();
        ex.printStackTrace();
    } finally {
        if (ss != null) ss.close();
    }
    return null;     
    }
    
    public Organ findOrganById(Organ organObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
        Organ foundId = (Organ)ss.get(Organ.class,organObj.getOrganId());
        ss.close();
        return foundId;
        
        }catch(Exception ex){
            ex.printStackTrace();
        }   
        return null;
        
    }
    
    
    // operations to find all donor 
    public List<Organ> findAllOrgan(){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
         List<Organ> donors = ss.createQuery("FROM Organ ").list();
         ss.close();
         return donors;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return Collections.EMPTY_LIST;
        
    }
}
