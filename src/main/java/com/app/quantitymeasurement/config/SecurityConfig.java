package com.app.quantitymeasurement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                // =========================================
                // CSRF DISABLE
                // =========================================

                .csrf(AbstractHttpConfigurer::disable)

                // =========================================
                // H2 CONSOLE SUPPORT
                // =========================================

                .headers(headers ->
                        headers.frameOptions(
                                frame -> frame.disable()
                        )
                )

                // =========================================
                // SESSION MANAGEMENT
                // =========================================

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // =========================================
                // REQUEST AUTHORIZATION
                // =========================================

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(

                                // Swagger
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",

                                // H2 Console
                                "/h2-console/**",

                                // Actuator
                                "/actuator/**",

                                // APIs
                                "/api/v1/**"

                        ).permitAll()

                        .anyRequest().authenticated()
                )

                // =========================================
                // BASIC AUTH
                // =========================================

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}