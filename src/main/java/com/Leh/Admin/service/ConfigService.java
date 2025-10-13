package com.Leh.Admin.service;

import com.Leh.Admin.model.AppConfig;
import com.Leh.Admin.repository.AppConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.Optional;

@Service
public class ConfigService {
    
    @Autowired
    private AppConfigRepository configRepo;
    
    private AppConfig appConfig;
    
    // ✅ Fixed initialization without manual ID
    @PostConstruct
    public void init() {
        Optional<AppConfig> configOpt = configRepo.findFirst();
        if (configOpt.isEmpty()) {
            // ✅ Don't set ID manually, let JPA handle it
            appConfig = new AppConfig(false, "Quiz is currently disabled by admin");
            appConfig = configRepo.save(appConfig); // Save and get managed entity
        } else {
            appConfig = configOpt.get();
        }
    }
    
    public boolean isQuizEnabled() {
        return appConfig != null && appConfig.isQuizEnabled();
    }
    
    public void setQuizEnabled(boolean enabled) {
        if (appConfig != null) {
            appConfig.setQuizEnabled(enabled);
            appConfig = configRepo.save(appConfig); // Always get managed entity back
        }
    }
    
    public String getQuizMessage() {
        return appConfig != null ? appConfig.getQuizMessage() : "Quiz is currently unavailable";
    }
    
    public void setQuizMessage(String message) {
        if (appConfig != null) {
            appConfig.setQuizMessage(message);
            appConfig = configRepo.save(appConfig);
        }
    }
    
    public AppConfig getAppConfig() {
        return appConfig;
    }
}