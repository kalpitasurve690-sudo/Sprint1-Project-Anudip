   package com.exam.dao;

   import com.exam.entity.User;
   import com.exam.util.HibernateUtil;
   import org.hibernate.Session;
   import org.hibernate.Transaction;
   import java.util.List;          // For List<User>
   import org.hibernate.query.Query; // For Query<User>


   public class UserDao {
       public User authenticate(String username, String password) {
           try (Session session = HibernateUtil.getSessionFactory().openSession()) {
               return session.createQuery("FROM User WHERE username = :u AND password = :p", User.class)
                       .setParameter("u", username).setParameter("p", password).uniqueResult();
           }
       }

       public void save(User user) {
           Transaction tx = null;
           try (Session session = HibernateUtil.getSessionFactory().openSession()) {
               tx = session.beginTransaction();
               session.save(user);
               tx.commit();
           } catch (Exception e) {
               if (tx != null) tx.rollback();
               e.printStackTrace();
           }
       }
       public void saveUser(User user) {
    	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
    	        Transaction tx = session.beginTransaction();
    	        session.save(user);
    	        tx.commit();
    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }
    	}

    // Get users by role
       public List<User> getUsersByRole(User.Role role) {
           try (Session session = HibernateUtil.getSessionFactory().openSession()) {
               Query<User> query = session.createQuery("FROM User WHERE role = :role", User.class);
               query.setParameter("role", role);
               return query.list();
           }
       }

       // Delete user
       public void delete(User user) {
           try (Session session = HibernateUtil.getSessionFactory().openSession()) {
               session.beginTransaction();
               session.delete(user);
               session.getTransaction().commit();
           }
       }

   }
   