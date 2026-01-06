package com.dev.project.dev.project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class Secutityconfiguration {

    @Autowired
    private JWTUtil jwtUtil;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        // Disable CSRF
        http.csrf().disable();

        // Authorization rules (your style, fixed)
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**")   // Add your public endpoints here
                .permitAll()
                .anyRequest()
                .authenticated()
        );

        return http.build();
    }
}