package com.Leh.Admin.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String referenceId;
    
    @Column(nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    private String course;
    private String duration;
    private String batchTime;
    private String dob;
    private String linkedInLink;
    private String githubLink;
    
    // Certificate permission
    private boolean certificateAllowed = false;
    
    // Quiz related fields
    private Integer quizScore;
    private Boolean quizCompleted = false;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Submission> submissions = new ArrayList<>();
    
    // Default Constructor
    public Student() {
        this.submissions = new ArrayList<>();
    }
    
    // Parameterized Constructor
    public Student(String referenceId, String username, String password, String course, 
                   String duration, String batchTime, String dob) {
        this.referenceId = referenceId;
        this.username = username;
        this.password = password;
        this.course = course;
        this.duration = duration;
        this.batchTime = batchTime;
        this.dob = dob;
        this.certificateAllowed = false;
        this.quizCompleted = false;
        this.submissions = new ArrayList<>();
    }
    
    // Getters and Setters
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getReferenceId() {
        return referenceId;
    }
    
    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getCourse() {
        return course;
    }
    
    public void setCourse(String course) {
        this.course = course;
    }
    
    public String getDuration() {
        return duration;
    }
    
    public void setDuration(String duration) {
        this.duration = duration;
    }
    
    public String getBatchTime() {
        return batchTime;
    }
    
    public void setBatchTime(String batchTime) {
        this.batchTime = batchTime;
    }
    
    public String getDob() {
        return dob;
    }
    
    public void setDob(String dob) {
        this.dob = dob;
    }
    
    public String getLinkedInLink() {
        return linkedInLink;
    }
    
    public void setLinkedInLink(String linkedInLink) {
        this.linkedInLink = linkedInLink;
    }
    
    public String getGithubLink() {
        return githubLink;
    }
    
    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
    }
    
    public boolean isCertificateAllowed() {
        return certificateAllowed;
    }
    
    public void setCertificateAllowed(boolean certificateAllowed) {
        this.certificateAllowed = certificateAllowed;
    }
    
    public Integer getQuizScore() {
        return quizScore;
    }
    
    public void setQuizScore(Integer quizScore) {
        this.quizScore = quizScore;
    }
    
    public Boolean getQuizCompleted() {
        return quizCompleted;
    }
    
    public void setQuizCompleted(Boolean quizCompleted) {
        this.quizCompleted = quizCompleted;
    }
    
    public List<Submission> getSubmissions() {
        return submissions;
    }
    
    public void setSubmissions(List<Submission> submissions) {
        this.submissions = submissions;
    }
    
    // Helper methods
    
    public void addSubmission(Submission submission) {
        submissions.add(submission);
        submission.setStudent(this);
    }
    
    public void removeSubmission(Submission submission) {
        submissions.remove(submission);
        submission.setStudent(null);
    }
    
    // toString method for debugging
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", referenceId='" + referenceId + '\'' +
                ", username='" + username + '\'' +
                ", course='" + course + '\'' +
                ", quizCompleted=" + quizCompleted +
                ", quizScore=" + quizScore +
                '}';
    }
    
    // equals and hashCode methods
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        
        Student student = (Student) o;
        
        return getReferenceId() != null ? 
               getReferenceId().equals(student.getReferenceId()) : 
               student.getReferenceId() == null;
    }
    
    @Override
    public int hashCode() {
        return getReferenceId() != null ? getReferenceId().hashCode() : 0;
    }
}