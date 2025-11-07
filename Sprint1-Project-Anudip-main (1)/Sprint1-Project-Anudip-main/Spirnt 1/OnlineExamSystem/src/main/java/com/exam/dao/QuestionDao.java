package com.exam.dao;

import com.exam.entity.Question;
import com.exam.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class QuestionDao {

    // Save a new question
    public void save(Question question) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(question);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all questions for a specific exam
    public List<Question> getQuestionsByExamId(int examId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Question q WHERE q.exam.id = :examId";
            Query<Question> query = session.createQuery(hql, Question.class);
            query.setParameter("examId", examId);
            return query.list();
        }
    }

    // Update a question
    public void update(Question question) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(question);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete a question
    public void delete(Question question) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.delete(question);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get question by ID
    public Question getById(int questionId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Question.class, questionId);
        }
    }
}
