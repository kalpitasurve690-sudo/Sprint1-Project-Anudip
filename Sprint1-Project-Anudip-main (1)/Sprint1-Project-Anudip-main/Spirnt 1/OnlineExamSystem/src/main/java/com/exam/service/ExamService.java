package com.exam.service;

import com.exam.dao.ExamDao;
import com.exam.dao.QuestionDao;
import com.exam.dao.ResultDao;
import com.exam.entity.Exam;
import com.exam.entity.Question;
import com.exam.entity.Result;

import java.util.List;

public class ExamService {

    private final ExamDao examDao;
    private final QuestionDao questionDao;
    private final ResultDao resultDao;

    public ExamService() {
        this.examDao = new ExamDao();
        this.questionDao = new QuestionDao();
        this.resultDao = new ResultDao();
    }

    // ---------------- EXAM CRUD ----------------
    public void createExam(Exam exam) { examDao.saveExam(exam); }

    public List<Exam> getAllExams() { return examDao.getAllExams(); }

    public Exam getExamById(int examId) { return examDao.getExamById(examId); }

    public void updateExam(Exam exam) { examDao.updateExam(exam); }

    public void deleteExam(Exam exam) { examDao.deleteExam(exam); }

    // ---------------- QUESTION CRUD ----------------
    public void addQuestion(Question question) { questionDao.save(question); }

    public List<Question> getQuestionsByExamId(int examId) { return questionDao.getQuestionsByExamId(examId); }

    public void updateQuestion(Question question) { questionDao.update(question); }

    public void deleteQuestion(Question question) { questionDao.delete(question); }

    public Question getQuestionById(int questionId) { return questionDao.getById(questionId); }

    // ---------------- RESULT METHODS ----------------
    public void saveResult(Result result) { resultDao.save(result); }

    public List<Result> getResultsByStudentId(int studentId) { return resultDao.getResultsByStudentId(studentId); }

    public List<Result> getResultsByExamId(int examId) { return resultDao.getResultsByExamId(examId); }
}
