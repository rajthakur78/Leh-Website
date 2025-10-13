//package com.Leh.Admin;
//
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
//
//    private final StudentRepository studentRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    public CustomUserDetailsService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
//        this.studentRepository = studentRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String referenceId) throws UsernameNotFoundException {
//        // ✅ Hardcoded Admin check
//        if ("Leh".equals(referenceId)) {
//            return User.builder()
//                    .username("Leh")
//                    .password(passwordEncoder.encode("Leh123")) // Encoded password
//                    .roles("ADMIN")
//                    .build();
//        }
//
//        // ✅ Student database lookup
//        Optional<Student> studentOpt = studentRepository.findByReferenceId(referenceId);
//        if (studentOpt.isEmpty()) {
//            throw new UsernameNotFoundException("Student not found: " + referenceId);
//        }
//
//        Student student = studentOpt.get();
//        
//        return User.builder()
//                .username(student.getReferenceId())
//                .password(student.getPassword()) // Already stored password (plain/encoded)
//                .roles("STUDENT")
//                .build();
//    }
//}


