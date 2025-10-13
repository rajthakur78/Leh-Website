package com.Leh.Admin.repository;

import com.Leh.Admin.model.AppConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface AppConfigRepository extends JpaRepository<AppConfig, Long> {
    
    // ✅ Simple query without manual ID reference
    @Query("SELECT c FROM AppConfig c ORDER BY c.id")
    Optional<AppConfig> findFirst();
}