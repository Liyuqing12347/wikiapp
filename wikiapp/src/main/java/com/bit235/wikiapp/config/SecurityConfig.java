package com.bit235.wikiapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Bean configuration for the application.
 * Provides the BCrypt password encoder used to hash and verify account passwords.
 * Only the crypto module is used; access control is handled with HttpSession
 * checks in the controller/interceptor layer (no full security filter chain).
 */
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
