package com.medical.config;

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
                .authorizeHttpRequests(authz -> authz
                        // Autoriser l'accès à toutes les URLs sans authentification
                        .anyRequest().permitAll()
                )
                // Désactiver CSRF pour permettre les requêtes POST
                .csrf(csrf -> csrf.disable())
                // Désactiver les en-têtes de sécurité pour H2 Console
                .headers(headers -> headers
                        .frameOptions().disable()
                );

        return http.build();
    }
}