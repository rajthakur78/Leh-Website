package com.Leh.Admin.repository;



import com.Leh.Admin.controller.*;
import com.Leh.Admin.model.Appointment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    
    List<Appointment> findByEmail(String email);
    List<Appointment> findByPreferredDate(LocalDate preferredDate);
    List<Appointment> findByStatus(String status);
    boolean existsByEmailAndPreferredDateAndPreferredTime(String email, LocalDate preferredDate, String preferredTime);
}
