package com.Leh.Admin.controller;

import com.Leh.Admin.model.Question;
import com.Leh.Admin.model.Student;
import com.Leh.Admin.service.QuizService;
import com.Leh.Admin.service.StudentService;
import com.Leh.Admin.service.ConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.*;

@Controller
public class QuizController {

    @Autowired
    private QuizService quizService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private ConfigService configService;

    @GetMapping("/quiz")
    public String showQuiz(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/student-login";
        }

        if (!configService.isQuizEnabled()) {
            model.addAttribute("error", configService.getQuizMessage());
            model.addAttribute("student", student);
            return "student/dashboard";
        }

        if (Boolean.TRUE.equals(student.getQuizCompleted())) {
            model.addAttribute("error", "You have already completed the quiz.");
            model.addAttribute("student", student);
            return "student/dashboard";
        }

        List<Question> questions = quizService.getQuestionsForStudent(student.getReferenceId());

        if (questions.isEmpty()) {
            model.addAttribute("error", "No questions available for your course: " + student.getCourse());
            return "student/dashboard";
        }

        model.addAttribute("questions", questions);
        model.addAttribute("referenceId", student.getReferenceId());
        return "student/quiz";
    }

    @PostMapping("/submit-quiz")
    public String submitQuiz(@RequestParam Map<String, String> params,
                             HttpSession session,
                             Model model) {
        try {
            Student student = (Student) session.getAttribute("student");

            if (student == null) {
                return "redirect:/student-login";
            }

            if (!configService.isQuizEnabled()) {
                model.addAttribute("error", configService.getQuizMessage());
                model.addAttribute("student", student);
                return "student/dashboard";
            }

            String referenceId = student.getReferenceId();

            System.out.println("🎯 QUIZ SUBMISSION STARTED FOR: " + referenceId);
            System.out.println("📦 ALL PARAMETERS: " + params);

            // ✅ Convert form answers to Map<Long, Integer>
            Map<Long, Integer> convertedAnswers = new HashMap<>();
            for (Map.Entry<String, String> entry : params.entrySet()) {
                if (entry.getKey().startsWith("q_")) {
                    try {
                        Long questionId = Long.parseLong(entry.getKey().replace("q_", ""));
                        Integer selectedIndex = Integer.parseInt(entry.getValue());
                        convertedAnswers.put(questionId, selectedIndex);
                        System.out.println("🎯 Parsed Answer: " + questionId + " = " + selectedIndex);
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️ Invalid answer format: " + entry);
                    }
                }
            }

            System.out.println("📝 TOTAL VALID ANSWERS: " + convertedAnswers.size());

            // ✅ Evaluate and save submission
            Integer score = quizService.evaluateQuiz(referenceId, convertedAnswers);
            List<Question> questions = quizService.getQuestionsForStudent(referenceId);

            System.out.println("✅ QUIZ EVALUATED - SCORE: " + score + "/" + questions.size());

            // ✅ Get feedback
            List<Map<String, Object>> feedback = quizService.getFeedbackForStudent(referenceId);

            // ✅ Update student record
            Student updatedStudent = studentService.getStudent(referenceId);
            updatedStudent.setQuizScore(score);
            updatedStudent.setQuizCompleted(true);
            studentService.saveStudent(updatedStudent);
            session.setAttribute("student", updatedStudent);

            model.addAttribute("score", score);
            model.addAttribute("total", questions.size());
            model.addAttribute("referenceId", referenceId);
            model.addAttribute("feedback", feedback);

            return "student/result";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Error submitting quiz: " + e.getMessage());
            return "student/dashboard";
        }
    }
}
