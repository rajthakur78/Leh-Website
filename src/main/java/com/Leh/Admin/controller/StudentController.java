package com.Leh.Admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Leh.Admin.model.Appointment;
import com.Leh.Admin.model.Student;
import com.Leh.Admin.service.AppointmentService;
import com.Leh.Admin.service.ConfigService;
import com.Leh.Admin.service.StudentService;
import com.Leh.Admin.util.CertificateGenerator;

import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;
    
    @Autowired  
    private ConfigService configService;
    
    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password-hash}")
    private String adminPasswordHash;
    
    @GetMapping("/")
    public String home() {
        return "main/home";  
    }

    @GetMapping("/home")
    public String homePage() {
        return "main/home";  
    }

	
	  @GetMapping("/course") public String course() { return "main/course"; }
	 
    
    @GetMapping("/hackathon")
    public String hackathon() {
        return "main/hackathon";  
    }
    
	/*
	 * @GetMapping("/contactus") public String contactus() { return
	 * "main/contactus"; }
	 */

    @GetMapping("/aboutus")
    public String aboutus() {
        return "main/aboutus";  
    }

    @GetMapping("/services")
    public String services() {
        return "main/services";  
    }

    @GetMapping("/student-login")
    public String login() {
        return "auth/login";  
    }

    @GetMapping("/contactus")
    public String contactUs(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "main/contactus";
    }

    @PostMapping("/contactus")
    public String bookAppointment(@ModelAttribute Appointment appointment, 
                                 RedirectAttributes redirectAttributes) {
        try {
            System.out.println("=== APPOINTMENT DATA RECEIVED ===");
            System.out.println("Name: " + appointment.getFirstName() + " " + appointment.getLastName());
            System.out.println("Email: " + appointment.getEmail());
            System.out.println("Phone: " + appointment.getPhone());
            System.out.println("Date: " + appointment.getPreferredDate());
            System.out.println("Time: " + appointment.getPreferredTime());
            System.out.println("Course: " + appointment.getCourseInterested());
            System.out.println("Message: " + appointment.getAdditionalMessage());
            
            // Save appointment
            appointmentService.saveAppointment(appointment);
            System.out.println("=== APPOINTMENT SAVED SUCCESSFULLY ===");
            
            redirectAttributes.addFlashAttribute("success", true);
            redirectAttributes.addFlashAttribute("message", "Appointment booked successfully! We will contact you shortly.");
            return "redirect:/contactus?success";
            
        } catch (Exception e) {
            System.out.println("=== ERROR SAVING APPOINTMENT ===");
            e.printStackTrace();
            
            redirectAttributes.addFlashAttribute("error", true);
            redirectAttributes.addFlashAttribute("message", "Error booking appointment: " + e.getMessage());
            return "redirect:/contactus?error";
        }
    }
    
    @PostMapping("/student-login")
    public String login(@RequestParam String referenceId,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {

        System.out.println("🔐 Login attempt - ReferenceId: " + referenceId);

        // Admin login check (BCrypt)
        if (referenceId.equals(adminUsername) && passwordEncoder.matches(password, adminPasswordHash)) {
            session.setAttribute("admin", true);
            System.out.println("✅ Admin login successful");
            return "redirect:/admin-certificates"; 
        }

        try {
            // Student login
            Student student = service.login(referenceId, password);
            if (student != null) {
                session.setAttribute("student", student);
                model.addAttribute("student", student);
                System.out.println("✅ Student login successful: " + student.getReferenceId());
                return "redirect:/dashboard";
            } else {
                model.addAttribute("error", "Invalid credentials");
                System.out.println("❌ Student not found");
            }
        } catch (RuntimeException e) {
            model.addAttribute("error", "Invalid credentials");
            System.out.println("❌ Login error: " + e.getMessage());
        }

        return "auth/login";
    }

    @GetMapping("/certificate/{refId}")
    public ResponseEntity<byte[]> generateCertificate(@PathVariable String refId) {
        try {
            Student student = service.getStudent(refId);
            if (student == null) {
                return ResponseEntity.status(404).build();
            }
            
            if (!student.isCertificateAllowed()) {
                return ResponseEntity.status(403).body("Certificate not allowed for this student".getBytes());
            }

            byte[] pdf = CertificateGenerator.generate(student);
            
            return ResponseEntity.ok()
                    .header("Content-Type", "application/pdf")
                    .header("Content-Disposition", "inline; filename=certificate-" + refId + ".pdf")
                    .header("Cache-Control", "no-cache, no-store, must-revalidate")
                    .header("Pragma", "no-cache")
                    .header("Expires", "0")
                    .body(pdf);
                    
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/add-member")
    public String addSmember(@RequestParam String referenceId,
                             @RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String course,
                             @RequestParam String duration,
                             @RequestParam String batchTime,
                             @RequestParam String dob,
                             HttpSession session) {

        //  Admin access check
        if (session.getAttribute("admin") == null) {
            return "redirect:/student-login";
        }

        // ✅ Create and populate Student object
        Student student = new Student();
        student.setReferenceId(referenceId);
        student.setUsername(username);
        student.setPassword(passwordEncoder.encode(password));
        student.setCourse(course);
        student.setDuration(duration);
        student.setBatchTime(batchTime);
        student.setDob(dob);
        student.setCertificateAllowed(false); // default value

        // Save to database
        service.saveStudent(student);

        // Redirect with success flag
        return "redirect:/add-member?success=true";
    }
    
    @GetMapping("/add-member")
    public String showAddMemberForm(@RequestParam(required = false) String success,
                                    Model model,
                                    HttpSession session) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/student-login";
        }

        if ("true".equals(success)) {
            model.addAttribute("successMessage", "✅ Student added successfully!");
        }

        return "admin/add-member"; // Make sure this HTML file exists in templates/admin/
    }


    @GetMapping("/dashboard")
    public String showStudentDashboard(@RequestParam(required = false) String ref,
                                       HttpSession session,
                                       Model model) {
        Student student = null;
        
        if (ref != null) {
            student = service.getStudent(ref);
        } else {
            student = (Student) session.getAttribute("student");
        }
        
        if (student == null) {
            return "redirect:/student-login";
        }
        
        // Refresh student data from database
        Student updatedStudent = service.getStudent(student.getReferenceId());
        session.setAttribute("student", updatedStudent);
        model.addAttribute("student", updatedStudent);
        
        // ADD THIS: Get global quiz settings
        boolean isQuizEnabled = configService.isQuizEnabled();
        String quizMessage = configService.getQuizMessage();
        
        model.addAttribute("isQuizEnabled", isQuizEnabled);
        model.addAttribute("quizMessage", quizMessage);
        
        return "student/dashboard";
    }

    @PostMapping("/update-links")
    public String updateLinks(@RequestParam String referenceId,
                              @RequestParam String linkedInLink,
                              @RequestParam String githubLink,
                              HttpSession session,
                              Model model) {

        try {
            Student student = service.getStudent(referenceId);
            if (student != null) {
                // Validate and format URLs
                if (linkedInLink != null && !linkedInLink.trim().isEmpty()) {
                    if (!linkedInLink.startsWith("http")) {
                        linkedInLink = "https://" + linkedInLink;
                    }
                }
                
                if (githubLink != null && !githubLink.trim().isEmpty()) {
                    if (!githubLink.startsWith("http")) {
                        githubLink = "https://" + githubLink;
                    }
                }
                
                student.setLinkedInLink(linkedInLink);
                student.setGithubLink(githubLink);
                service.saveStudent(student);
                
                // Update session with latest data
                session.setAttribute("student", student);
                
                //  Add success message
                model.addAttribute("success", "Links updated successfully!");
            } else {
                model.addAttribute("error", "Student not found!");
            }

        } catch (Exception e) {
            model.addAttribute("error", "Error updating links: " + e.getMessage());
        }

        // Refresh data for the model
        Student updatedStudent = service.getStudent(referenceId);
        model.addAttribute("student", updatedStudent);
        model.addAttribute("isQuizEnabled", configService.isQuizEnabled());
        model.addAttribute("quizMessage", configService.getQuizMessage());
        
     


        return "student/dashboard";
    }
}