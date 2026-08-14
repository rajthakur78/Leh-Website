package com.Leh.Admin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF (for dev only)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // Allow all endpoints without login
            )
            .formLogin(form -> form.disable()) // Disable Spring Security login
            .httpBasic(basic -> basic.disable()); // Disable basic auth

        return http.build();
    }
}
