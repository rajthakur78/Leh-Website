package com.Leh.Admin.repository;

import com.Leh.Admin.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByCourse(String course);

    @Query("SELECT DISTINCT q.course FROM Question q")
    List<String> findAllCourses();

    @Modifying
    @Transactional
    @Query("DELETE FROM Question q WHERE q.course = :course")
    void deleteByCourse(@Param("course") String course);
}
