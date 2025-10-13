package com.Leh.Admin.repository;

import com.Leh.Admin.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // ✅ Add this method to find student by referenceId
    Student findByReferenceId(String referenceId);
    
    // ✅ Optional: If you want to use Optional for null safety
    Optional<Student> findOptionalByReferenceId(String referenceId);
    
    // ✅ Check if referenceId already exists
    boolean existsByReferenceId(String referenceId);
    
    // ✅ Find students by course
    List<Student> findByCourse(String course);
    
    // ✅ Find students who have completed quiz
    List<Student> findByQuizCompletedTrue();
    
    // ✅ Find students who haven't completed quiz
    List<Student> findByQuizCompletedFalse();
    
    // ✅ Custom query example (if needed)
    @Query("SELECT s FROM Student s WHERE s.course = :course AND s.quizCompleted = false")
    List<Student> findStudentsByCourseWithPendingQuiz(@Param("course") String course);
}