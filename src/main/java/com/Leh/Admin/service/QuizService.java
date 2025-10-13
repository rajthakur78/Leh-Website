package com.Leh.Admin.service;

import com.Leh.Admin.model.Question;
import com.Leh.Admin.model.Student;
import com.Leh.Admin.model.Submission;
import com.Leh.Admin.repository.QuestionRepository;
import com.Leh.Admin.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class QuizService {

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private SubmissionRepository submissionRepo;

    @Autowired
    private StudentService studentService;

    // ✅ Get questions by student's course
    public List<Question> getQuestionsForStudent(String referenceId) {
        try {
            Student student = studentService.getStudent(referenceId);
            if (student != null && student.getCourse() != null) {
                List<Question> questions = questionRepo.findByCourse(student.getCourse());
                System.out.println("🎯 Found " + questions.size() + " questions for course: " + student.getCourse());
                return questions;
            }
            System.out.println("❌ Student or course not found for: " + referenceId);
            return List.of();
        } catch (Exception e) {
            System.out.println("❌ Error getting questions: " + e.getMessage());
            return List.of();
        }
    }

    // ✅ Evaluate quiz and overwrite submission
    public Integer evaluateQuiz(String referenceId, Map<Long, Integer> answers) {
        try {
            Student student = studentService.getStudent(referenceId);
            if (student == null) {
                System.out.println("❌ No student found for referenceId: " + referenceId);
                return 0;
            }

            List<Question> questions = getQuestionsForStudent(referenceId);
            int score = 0;

            System.out.println("📊 Evaluating quiz for: " + referenceId);
            System.out.println("📝 Total questions: " + questions.size());
            System.out.println("🎯 Answers submitted: " + answers.size());

            for (Question question : questions) {
                Long questionId = question.getId();
                Integer selectedIndex = answers.get(questionId);

                if (selectedIndex != null) {
                    boolean isCorrect = selectedIndex == question.getCorrectOptionIndex();

                    if (isCorrect) {
                        score++;
                        System.out.println("✅ Correct answer for question " + questionId);
                    } else {
                        System.out.println("❌ Wrong answer for question " + questionId);
                    }
                } else {
                    System.out.println("⏭️ No answer for question " + questionId);
                }
            }

            // ✅ Overwrite or create submission
            Submission submission = submissionRepo.findByReferenceId(referenceId);
            if (submission == null) {
                submission = new Submission();
                submission.setReferenceId(referenceId);
                submission.setStudent(student);
            } else {
                System.out.println("🔁 Overwriting existing submission for: " + referenceId);
            }

            submission.setScore(score);
            submission.setAnswers(answers);
            submission.setSubmissionDate(LocalDateTime.now());

            submissionRepo.save(submission);
            System.out.println("✅ Submission saved for: " + referenceId);
            System.out.println("📦 Answers stored: " + submission.getAnswers());

            studentService.updateQuizResult(referenceId, score);
            System.out.println("🎉 Final score: " + score + "/" + questions.size());

            return score;

        } catch (Exception e) {
            System.out.println("❌ Error evaluating quiz: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    // ✅ Generate feedback for admin/student view
    public List<Map<String, Object>> getFeedbackForStudent(String referenceId) {
        List<Question> questions = getQuestionsForStudent(referenceId);
        Submission submission = submissionRepo.findByReferenceId(referenceId);

        if (submission == null) {
            System.out.println("❌ No submission found for referenceId: " + referenceId);
            return List.of();
        }

        Map<Long, Integer> answers = submission.getAnswers();

        if (answers == null || answers.isEmpty()) {
            System.out.println("⚠️ Submission has no answers stored.");
            return List.of();
        }

        List<Map<String, Object>> feedback = new ArrayList<>();

        for (Question question : questions) {
            Long questionId = question.getId();
            Integer selectedIndex = answers.get(questionId);
            int correctIndex = question.getCorrectOptionIndex();

            String selected = "Not Answered";
            boolean isCorrect = false;

            if (selectedIndex != null) {
                if (selectedIndex >= 0 && selectedIndex < question.getOptions().size()) {
                    selected = question.getOptions().get(selectedIndex);
                    isCorrect = selectedIndex == correctIndex;
                } else {
                    selected = "Invalid";
                    System.out.println("⚠️ Selected index out of bounds for question " + questionId);
                }
            }

            String correct = question.getOptions().get(correctIndex);

            Map<String, Object> item = new HashMap<>();
            item.put("question", question.getQuestionText());
            item.put("selected", selected);
            item.put("correct", correct);
            item.put("isCorrect", isCorrect);

            feedback.add(item);
        }

        return feedback;
    }
}
