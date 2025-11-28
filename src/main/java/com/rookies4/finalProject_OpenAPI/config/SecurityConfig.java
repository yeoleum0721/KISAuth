package com.rookies4.finalProject_OpenAPI.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCryptPasswordEncoder는 가장 흔하게 사용되는 PasswordEncoder 구현체입니다.
        return new BCryptPasswordEncoder();
    }
}