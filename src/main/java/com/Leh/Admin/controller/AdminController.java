package com.Leh.Admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.Leh.Admin.model.Student;
import com.Leh.Admin.model.Question;
import com.Leh.Admin.repository.QuestionRepository;
import com.Leh.Admin.service.ConfigService;
import com.Leh.Admin.service.StudentService;
import com.Leh.Admin.service.QuizService; // ✅ Add this import

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
public class AdminController {

    @Autowired
    private StudentService service;

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private ConfigService configService;

    @Autowired
    private QuizService quizService; // ✅ Inject quizService

    // Certificate Management
    @GetMapping("/admin-certificates")
    public String showCertificateForm(Model model) {
        List<Student> students = service.getAllStudents();
        model.addAttribute("students", students);
        return "admin/admin-certificates";
    }

    @PostMapping("/update-certificate")
    public String updateCertificate(@RequestParam String referenceId,
                                    @RequestParam boolean certificateAllowed) {
        Student student = service.getStudent(referenceId);
        if (student != null) {
            student.setCertificateAllowed(certificateAllowed);
            service.saveStudent(student);
        }
        return "redirect:/admin-certificates";
    }

    // Quiz Management
    @GetMapping("/admin-quiz")
    public String showQuizManagement(Model model) {
        List<Student> students = service.getAllStudents();
        List<Question> questions = questionRepo.findAll();

        model.addAttribute("students", students);
        model.addAttribute("questions", questions);
        model.addAttribute("appConfig", configService.getAppConfig());

        return "admin/admin-quiz";
    }

    @PostMapping("/admin/toggle-quiz")
    public String toggleQuiz(@RequestParam boolean quizEnabled,
                             @RequestParam(required = false) String quizMessage) {
        configService.setQuizEnabled(quizEnabled);
        if (quizMessage != null && !quizMessage.trim().isEmpty()) {
            configService.setQuizMessage(quizMessage);
        }
        return "redirect:/admin-quiz";
    }

    @PostMapping("/admin/reset-all-quizzes")
    public String resetAllQuizzes() {
        List<Student> students = service.getAllStudents();
        for (Student student : students) {
            student.setQuizCompleted(false);
            student.setQuizScore(null);
            service.saveStudent(student);
        }
        return "redirect:/admin-quiz";
    }

    @PostMapping("/admin/reset-student-quiz")
    public String resetStudentQuiz(@RequestParam String referenceId) {
        Student student = service.getStudent(referenceId);
        if (student != null) {
            student.setQuizCompleted(false);
            student.setQuizScore(null);
            service.saveStudent(student);
        }
        return "redirect:/admin-quiz";
    }

    // Add Question
    @GetMapping("/admin/add-question")
    public String showAddQuestionForm(Model model) {
        return "admin/add-question";
    }

    @PostMapping("/admin/add-question")
    public String addQuestion(@RequestParam String questionText,
                              @RequestParam String option1,
                              @RequestParam String option2,
                              @RequestParam String option3,
                              @RequestParam String option4,
                              @RequestParam int correctOptionIndex,
                              @RequestParam String course) {
        List<String> options = Arrays.asList(option1, option2, option3, option4);
        Question question = new Question(questionText, options, correctOptionIndex, course);
        questionRepo.save(question);
        return "redirect:/admin-quiz";
    }

    // ✅ View Student Quiz History
    @GetMapping("/admin/view-history")
    public String viewStudentHistory(@RequestParam String referenceId, Model model) {
        Student student = service.getStudent(referenceId); // ✅ Use correct service name
        List<Map<String, Object>> feedback = quizService.getFeedbackForStudent(referenceId);
        if (feedback.isEmpty()) {
            model.addAttribute("error", "No submission found for this student.");
        }


        model.addAttribute("student", student);
        model.addAttribute("feedback", feedback);
        model.addAttribute("score", student.getQuizScore());
        model.addAttribute("total", feedback.size());
        
        

        return "admin/student-history";
    }
}
