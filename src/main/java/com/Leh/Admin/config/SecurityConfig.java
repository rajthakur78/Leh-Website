package com.Leh.Admin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz -> authz
                // ✅ ALLOW EVERYTHING WITHOUT AUTHENTICATION
                .anyRequest().permitAll()
            )
            .formLogin(form -> form.disable())  // ✅ Disable Spring Security login
            .logout(logout -> logout.disable()) // ✅ Disable Spring Security logout
            .httpBasic(httpBasic -> httpBasic.disable()); // ✅ Disable HTTP Basic auth
        
        return http.build();
    }
}