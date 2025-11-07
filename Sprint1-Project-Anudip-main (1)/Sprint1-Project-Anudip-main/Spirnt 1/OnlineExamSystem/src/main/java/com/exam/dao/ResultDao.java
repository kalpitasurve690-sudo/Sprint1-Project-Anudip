package com.exam.dao;

import com.exam.entity.Result;
import com.exam.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ResultDao {

    // Save result
    public void save(Result result) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(result);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get results by student ID
    public List<Result> getResultsByStudentId(int studentId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Result r WHERE r.student.id = :studentId ORDER BY r.submittedAt DESC";
            Query<Result> query = session.createQuery(hql, Result.class);
            query.setParameter("studentId", studentId);
            return query.list();
        }
    }

    // Get results by exam ID (for admin)
    public List<Result> getResultsByExamId(int examId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Result r WHERE r.exam.id = :examId ORDER BY r.submittedAt DESC";
            Query<Result> query = session.createQuery(hql, Result.class);
            query.setParameter("examId", examId);
            return query.list();
        }
    }

    // Optional: delete a result
    public void delete(Result result) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.delete(result);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Optional: update a result
    public void update(Result result) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(result);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
