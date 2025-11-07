package com.exam.service;

import com.exam.dao.UserDao;
import com.exam.entity.User;
import com.exam.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List; // For List<User>


public class AuthService {
    private UserDao userDao = new UserDao();

    // ---------------------- LOGIN ----------------------
    public User login(String username, String password) {
        return userDao.authenticate(username, password);
    }

    // ---------------------- GET USER BY ID ----------------------
    public User getUserById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(User.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    // -------------------Create New Student ------------------------
    public void createStudent(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(User.Role.STUDENT); // assign STUDENT role
        userDao.saveUser(user);
    }

 // Get all students
    public List<User> getAllStudents() {
        return userDao.getUsersByRole(User.Role.STUDENT);
    }

    // Delete a student
    public void deleteStudent(User student) {
        userDao.delete(student);
    }

}
