package com.example.discography.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desactiva el bloqueo de Postman
            .authorizeHttpRequests(auth -> auth
                .anyRequest().authenticated() // Todo requiere contraseña
            )
            .httpBasic(Customizer.withDefaults()); // (usuario/password)
        
        return http.build();
    }
}