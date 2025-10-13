package com.Leh.Admin.service;

import com.Leh.Admin.model.Student;
import com.Leh.Admin.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository repo;
    
    public List<Student> getAllStudents() {
        return repo.findAll();
    }
    
    public Student getStudent(String referenceId) {
        return repo.findByReferenceId(referenceId);
    }
    
    public Student saveStudent(Student student) {
        return repo.save(student);
    }
    
//    public Student login(String referenceId, String password) {
//        Student student = repo.findByReferenceId(referenceId);
//        if (student != null && student.getPassword().equals(password)) {
//            return student;
//        }
//        throw new RuntimeException("Invalid credentials");
//    }
//    
//    // ✅ Check if student exists
//    public boolean studentExists(String referenceId) {
//        return repo.existsByReferenceId(referenceId);
//    }
//    
    public Student login(String referenceId, String password) {
        System.out.println("🔍 Searching for student with referenceId: " + referenceId);
        
        Student student = repo.findByReferenceId(referenceId);
        
        if (student == null) {
            System.out.println("❌ Student not found with referenceId: " + referenceId);
            throw new RuntimeException("Invalid credentials");
        }
        
        System.out.println("✅ Student found: " + student.getUsername());
        System.out.println("🔑 Stored password: " + student.getPassword());
        System.out.println("🔑 Entered password: " + password);
        
        if (student.getPassword().equals(password)) {
            System.out.println("🎉 Password matched! Login successful");
            return student;
        } else {
            System.out.println("❌ Password mismatch!");
            throw new RuntimeException("Invalid credentials");
        }
    }
    
    // ✅ Update certificate permission
    public void updateCertificatePermission(String referenceId, boolean certificateAllowed) {
        Student student = getStudent(referenceId);
        if (student != null) {
            student.setCertificateAllowed(certificateAllowed);
            repo.save(student);
        }
    }
    
    // ✅ Update quiz result
    public void updateQuizResult(String referenceId, Integer score) {
        Student student = getStudent(referenceId);
        if (student != null) {
            student.setQuizScore(score);
            
            student.setQuizCompleted(true);
            repo.save(student);
        }
    }
    
    // ✅ Get students by course
    public List<Student> getStudentsByCourse(String course) {
        return repo.findByCourse(course);
    }
    
    // ✅ Get students with pending quiz
    public List<Student> getStudentsWithPendingQuiz() {
        return repo.findByQuizCompletedFalse();
    }
    
    // ✅ Get students who completed quiz
    public List<Student> getStudentsWithCompletedQuiz() {
        return repo.findByQuizCompletedTrue();
    }
}