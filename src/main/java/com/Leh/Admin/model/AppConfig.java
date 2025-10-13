package com.Leh.Admin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_config")
public class AppConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // ✅ Add version field for optimistic locking
    @Version
    private Integer version;
    
    private boolean quizEnabled = false;
    private String quizMessage = "Quiz is currently disabled by admin";
    
    // Constructors
    public AppConfig() {}
    
    public AppConfig(boolean quizEnabled, String quizMessage) {
        this.quizEnabled = quizEnabled;
        this.quizMessage = quizMessage;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getVersion() {
        return version;
    }
    
    public void setVersion(Integer version) {
        this.version = version;
    }
    
    public boolean isQuizEnabled() {
        return quizEnabled;
    }
    
    public void setQuizEnabled(boolean quizEnabled) {
        this.quizEnabled = quizEnabled;
    }
    
    public String getQuizMessage() {
        return quizMessage;
    }
    
    public void setQuizMessage(String quizMessage) {
        this.quizMessage = quizMessage;
    }
}