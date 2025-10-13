package com.Leh.Admin.repository;

import com.Leh.Admin.model.Submission;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
	Submission findByReferenceId(String referenceId);
	   
	    
	    // ✅ Optional: Find all submissions by referenceId
	    List<Submission> findAllByReferenceId(String referenceId);
}
