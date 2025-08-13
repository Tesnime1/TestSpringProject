package com.example.demo.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable()) // pour éviter le blocage POST en test
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/auth/**", "/login", "/css/**", "/js/**","/admin/**","/users/**","/user/FormulaireUser","/formulaires/**","/success","/formulaires","/FormulaireAdmin","/favicon.ico").permitAll()
            .anyRequest().authenticated()
        )
        .logout(logout -> logout.permitAll());

    return http.build();
}
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
