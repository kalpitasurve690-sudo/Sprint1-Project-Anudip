package com.exam.dao;

import com.exam.entity.Exam;
import com.exam.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
//import org.hibernate.query.Query;

import java.util.List;

public class ExamDao {

    // Save a new exam
    public void saveExam(Exam exam) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(exam);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all exams
    public List<Exam> getAllExams() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Exam", Exam.class).list();
        }
    }

    // Get exam by ID
    public Exam getExamById(int examId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Exam.class, examId);
        }
    }

    // Update exam
    public void updateExam(Exam exam) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(exam);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete exam
    public void deleteExam(Exam exam) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.delete(exam);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
