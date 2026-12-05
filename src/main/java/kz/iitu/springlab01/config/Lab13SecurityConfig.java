package kz.iitu.springlab01.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Profile("lab13")
public class Lab13SecurityConfig {
    // ONLY for local lab13 benchmarks. Remove before any production merge.
    @Bean
    @Order(1)
    SecurityFilterChain lab13PerformanceChain(HttpSecurity http) throws Exception {
        return http.securityMatcher("/api/slow", "/api/lab13/**", "/actuator/caches")
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .csrf(csrf -> csrf.disable())
                .build();
    }
}
