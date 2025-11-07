package com.exam;

import com.exam.entity.*;
import com.exam.service.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final AuthService authService = new AuthService();
    private static final ExamService examService = new ExamService();

    public static void main(String[] args) {
        System.out.println("🎓 Welcome to Online Examination System\n");

        while (true) {
            System.out.print("Enter username: ");
            String username = sc.nextLine().trim();
            System.out.print("Enter password: ");
            String password = sc.nextLine().trim();

            User user = authService.login(username, password);

            if (user == null) {
                System.out.println("❌ Invalid credentials! Try again.\n");
            } else if (user.getRole() == User.Role.ADMIN) {
                adminMenu();
            } else if (user.getRole() == User.Role.STUDENT) {
                studentMenu(user);
            }
        }
    }

    // ---------------- ADMIN MENU ----------------
    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Create Exam");
            System.out.println("2. View All Results");
            System.out.println("3. Add Questions to Exam");
            System.out.println("4. Edit Exam");
            System.out.println("5. Delete Exam");
            System.out.println("6. Edit Question");
            System.out.println("7. Delete Question");
            System.out.println("8. Add New Student");
            System.out.println("9. Delete Student");
            System.out.println("10. Logout");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
            case 1 -> createExam();
            case 2 -> viewAllResults();
            case 3 -> addQuestionsToExam();
            case 4 -> editExam();
            case 5 -> deleteExam();
            case 6 -> editQuestion();
            case 7 -> deleteQuestion();
            case 8 -> addNewStudent();
            case 9 -> deleteStudent();   // ✅ Now actually deletes a student
            case 10 -> { return; }      // Logout
            default -> System.out.println("❌ Invalid choice!");
        }

        }
    }
    
    // ---------------- ADD STUDENT ----------------
    private static void addNewStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter student username: ");
        String username = sc.nextLine().trim();
        System.out.print("Enter student password: ");
        String password = sc.nextLine().trim();

        authService.createStudent(username, password);
        System.out.println("✅ Student added successfully!");
    }
    
 // ---------------- DELETE STUDENT ----------------
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        List<User> students = authService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("⚠️ No students found.");
            return;
        }

        System.out.println("Available Students:");
        students.forEach(s -> System.out.println(s.getId() + ". " + s.getUsername()));

        System.out.print("Enter Student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        User student = students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
        if (student == null) {
            System.out.println("❌ Invalid ID!");
            return;
        }

        authService.deleteStudent(student);
        System.out.println("✅ Student deleted successfully!");
    }


    // ---------------- CREATE EXAM ----------------
    private static void createExam() {
        System.out.print("Exam Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Subject: ");
        String subject = sc.nextLine().trim();
        System.out.print("Total Questions: ");
        int totalQuestions = Integer.parseInt(sc.nextLine());
        System.out.print("Duration (minutes): ");
        int duration = Integer.parseInt(sc.nextLine());

        Exam exam = new Exam(title, subject, totalQuestions, duration);
        examService.createExam(exam);
        System.out.println("✅ Exam created successfully!");
    }

    // ---------------- ADD QUESTIONS ----------------
    private static void addQuestionsToExam() {
        List<Exam> exams = examService.getAllExams();
        if (exams.isEmpty()) {
            System.out.println("⚠️ No exams available. Create an exam first.");
            return;
        }

        System.out.println("\nAvailable Exams:");
        for (Exam e : exams) System.out.println(e.getId() + ". " + e.getTitle() + " (" + e.getSubject() + ")");

        System.out.print("Enter exam ID to add questions: ");
        int examId = Integer.parseInt(sc.nextLine());
        Exam selectedExam = examService.getExamById(examId);
        if (selectedExam == null) { System.out.println("❌ Invalid exam ID!"); return; }

        while (true) {
            System.out.print("\nEnter question text: ");
            String questionText = sc.nextLine().trim();
            System.out.print("Option A: ");
            String optionA = sc.nextLine().trim();
            System.out.print("Option B: ");
            String optionB = sc.nextLine().trim();
            System.out.print("Option C: ");
            String optionC = sc.nextLine().trim();
            System.out.print("Option D: ");
            String optionD = sc.nextLine().trim();
            System.out.print("Correct answer (A/B/C/D): ");
            String correctAnswer = sc.nextLine().trim().toUpperCase();

            Question question = new Question(selectedExam, questionText, optionA, optionB, optionC, optionD, correctAnswer);
            examService.addQuestion(question);

            System.out.println("✅ Question added successfully!");

            System.out.print("Add another question? (y/n): ");
            if (!sc.nextLine().trim().equalsIgnoreCase("y")) break;
        }
    }

    // ---------------- VIEW ALL RESULTS ----------------
    private static void viewAllResults() {
        List<Exam> exams = examService.getAllExams();
        if (exams.isEmpty()) { System.out.println("⚠️ No exams found."); return; }

        for (Exam exam : exams) {
            System.out.println("\nExam: " + exam.getTitle() + " (" + exam.getSubject() + ")");
            List<Result> results = examService.getResultsByExamId(exam.getId());

            if (results.isEmpty()) System.out.println("No results yet for this exam.");
            else results.forEach(r -> System.out.println(r.getResultSummary()));
        }
    }

    // ---------------- EDIT EXAM ----------------
    private static void editExam() {
        List<Exam> exams = examService.getAllExams();
        if (exams.isEmpty()) { System.out.println("⚠️ No exams found."); return; }

        System.out.println("\nAvailable Exams:");
        exams.forEach(e -> System.out.println(e.getId() + ". " + e.getTitle()));
        System.out.print("Enter exam ID to edit: ");
        int examId = Integer.parseInt(sc.nextLine());
        Exam exam = examService.getExamById(examId);
        if (exam == null) { System.out.println("❌ Invalid ID!"); return; }

        System.out.print("New Title (" + exam.getTitle() + "): ");
        String title = sc.nextLine().trim(); if (!title.isEmpty()) exam.setTitle(title);
        System.out.print("New Subject (" + exam.getSubject() + "): ");
        String subject = sc.nextLine().trim(); if (!subject.isEmpty()) exam.setSubject(subject);
        System.out.print("New Total Questions (" + exam.getTotalQuestions() + "): ");
        String tq = sc.nextLine().trim(); if (!tq.isEmpty()) exam.setTotalQuestions(Integer.parseInt(tq));
        System.out.print("New Duration (" + exam.getDuration() + "): ");
        String dur = sc.nextLine().trim(); if (!dur.isEmpty()) exam.setDuration(Integer.parseInt(dur));

        examService.updateExam(exam);
        System.out.println("✅ Exam updated!");
    }

    // ---------------- DELETE EXAM ----------------
    private static void deleteExam() {
        List<Exam> exams = examService.getAllExams();
        if (exams.isEmpty()) { System.out.println("⚠️ No exams found."); return; }

        System.out.println("\nAvailable Exams:");
        exams.forEach(e -> System.out.println(e.getId() + ". " + e.getTitle()));
        System.out.print("Enter exam ID to delete: ");
        int examId = Integer.parseInt(sc.nextLine());
        Exam exam = examService.getExamById(examId);
        if (exam == null) { System.out.println("❌ Invalid ID!"); return; }

        examService.deleteExam(exam);
        System.out.println("✅ Exam deleted!");
    }

    // ---------------- EDIT QUESTION ----------------
    private static void editQuestion() {
        System.out.print("Enter exam ID to select questions from: ");
        int examId = Integer.parseInt(sc.nextLine());
        List<Question> questions = examService.getQuestionsByExamId(examId);
        if (questions.isEmpty()) { System.out.println("⚠️ No questions found."); return; }

        questions.forEach(q -> System.out.println(q.getId() + ". " + q.getQuestionText()));
        System.out.print("Enter question ID to edit: ");
        int qId = Integer.parseInt(sc.nextLine());
        Question question = questions.stream().filter(q -> q.getId() == qId).findFirst().orElse(null);
        if (question == null) { System.out.println("❌ Invalid ID!"); return; }

        System.out.print("New Text (" + question.getQuestionText() + "): ");
        String text = sc.nextLine().trim(); if (!text.isEmpty()) question.setQuestionText(text);
        System.out.print("Option A (" + question.getOptionA() + "): ");
        String a = sc.nextLine().trim(); if (!a.isEmpty()) question.setOptionA(a);
        System.out.print("Option B (" + question.getOptionB() + "): ");
        String b = sc.nextLine().trim(); if (!b.isEmpty()) question.setOptionB(b);
        System.out.print("Option C (" + question.getOptionC() + "): ");
        String c = sc.nextLine().trim(); if (!c.isEmpty()) question.setOptionC(c);
        System.out.print("Option D (" + question.getOptionD() + "): ");
        String d = sc.nextLine().trim(); if (!d.isEmpty()) question.setOptionD(d);
        System.out.print("Correct Answer (" + question.getCorrectAnswer() + "): ");
        String ca = sc.nextLine().trim().toUpperCase(); if (!ca.isEmpty()) question.setCorrectAnswer(ca);

        examService.updateQuestion(question);
        System.out.println("✅ Question updated!");
    }

    // ---------------- DELETE QUESTION ----------------
    private static void deleteQuestion() {
        System.out.print("Enter exam ID to select questions from: ");
        int examId = Integer.parseInt(sc.nextLine());
        List<Question> questions = examService.getQuestionsByExamId(examId);
        if (questions.isEmpty()) { System.out.println("⚠️ No questions found."); return; }

        questions.forEach(q -> System.out.println(q.getId() + ". " + q.getQuestionText()));
        System.out.print("Enter question ID to delete: ");
        int qId = Integer.parseInt(sc.nextLine());
        Question question = questions.stream().filter(q -> q.getId() == qId).findFirst().orElse(null);
        if (question == null) { System.out.println("❌ Invalid ID!"); return; }

        examService.deleteQuestion(question);
        System.out.println("✅ Question deleted!");
    }

    // ---------------- STUDENT MENU ----------------
    private static void studentMenu(User student) {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Take Exam");
            System.out.println("2. View Results");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> takeExam(student);
                case 2 -> viewResults(student);
                case 3 -> { return; }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    // ---------------- TAKE EXAM ----------------
    private static void takeExam(User student) {
        List<Exam> exams = examService.getAllExams();
        if (exams.isEmpty()) { System.out.println("⚠️ No exams available."); return; }

        System.out.println("\nAvailable Exams:");
        exams.forEach(e -> System.out.println(e.getId() + ". " + e.getTitle() + " (" + e.getSubject() + ")"));
        System.out.print("Enter exam ID to take: ");
        int examId = Integer.parseInt(sc.nextLine());
        Exam exam = examService.getExamById(examId);
        if (exam == null) { System.out.println("❌ Invalid exam ID!"); return; }

        List<Question> questions = examService.getQuestionsByExamId(examId);
        if (questions.isEmpty()) { System.out.println("⚠️ No questions available for this exam!"); return; }

        int score = 0;
        for (Question q : questions) {
            System.out.println("\n" + q.getQuestionText());
            System.out.println("A. " + q.getOptionA());
            System.out.println("B. " + q.getOptionB());
            System.out.println("C. " + q.getOptionC());
            System.out.println("D. " + q.getOptionD());
            System.out.print("Enter your answer (A/B/C/D): ");
            String ans = sc.nextLine().trim().toUpperCase();
            if (!ans.isEmpty() && ans.charAt(0) == q.getCorrectAnswer().charAt(0)) score++;
        }

        Result result = new Result(student, exam, score, questions.size(), LocalDateTime.now());
        examService.saveResult(result);

        System.out.println("\n✅ Exam completed!");
        System.out.println("Your Score: " + score + " / " + questions.size());
    }

    // ---------------- VIEW STUDENT RESULTS ----------------
    private static void viewResults(User student) {
        List<Result> results = examService.getResultsByStudentId(student.getId());
        if (results.isEmpty()) System.out.println("⚠️ No results found.");
        else results.forEach(r -> System.out.println(r.getResultSummary()));
    }
}
