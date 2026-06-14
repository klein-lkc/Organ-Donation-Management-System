
package dao;

import java.util.Collections;
import java.util.List;
import model.MatchTest;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author PC
 */
public class MatchTestDao {
    // Crud operations: register a donor 
    public MatchTest registerMatchTest(MatchTest testObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(testObj);
            tr.commit();
            ss.close();
            return testObj;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;      
    }
    
    // crud operations : update a donor 
    public MatchTest updateMatchTest(MatchTest testObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(testObj);
            tr.commit();
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return null;       
    }
    
    // crud operations : delete a donor 
    public MatchTest deleteMatchTest(MatchTest testObj){
      Session ss = null;
    Transaction tr = null;
    try {
        ss = HibernateUtil.getSessionFactory().openSession();
        tr = ss.beginTransaction();
        MatchTest testToDelete = (MatchTest) ss.get(MatchTest.class, testObj.getTestId());
        if (testToDelete != null) {
            ss.delete(testToDelete);
            tr.commit();
            return testObj;
        }
    } catch (Exception ex) {
        if (tr != null && tr.isActive()) tr.rollback();
        ex.printStackTrace();
    } finally {
        if (ss != null) ss.close();
    }
    return null;  
    }
    
    public MatchTest findMatchTestById(MatchTest testObj){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
        MatchTest foundId = (MatchTest)ss.get(MatchTest.class,testObj.getTestId());
        ss.close();
        return foundId;
        
        }catch(Exception ex){
            ex.printStackTrace();
        }   
        return null;
        
    }
    
    
    // operations to find all donor 
    public List<MatchTest> findAllMatchTest(){
        try{
            Session ss = HibernateUtil.getSessionFactory().openSession();
         List<MatchTest> donors = ss.createQuery("FROM MatchTest").list();
         ss.close();
         return donors;
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return Collections.EMPTY_LIST;
        
    }
    
}
