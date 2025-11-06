// src/main/java/com/example/fanfictionplatform/config/SecurityConfig.java
package com.example.fanfiction_platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/fanfics/**", "/register", "/css/**", "/js/**").permitAll() // Публичные URL
                        .anyRequest().authenticated() // Все остальные требуют аутентификации
                )
                .formLogin(form -> form
                        .loginPage("/login") // URL для страницы логина
                        .defaultSuccessUrl("/", true) // Куда перенаправлять после логина
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/") // Куда перенаправлять после логаута
                        .permitAll()
                );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Используется для хеширования паролей
        return new BCryptPasswordEncoder();
    }
}