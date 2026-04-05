package com.example.demo.config;

import java.util.Arrays;
import java.util.Collections;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.demo.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter) throws Exception {
        http
            // 1. Kích hoạt CORS với cấu hình bên dưới
            .cors(cors -> cors.configurationSource(corsConfigurationSource())) 
            // 2. Disable CSRF (Bắt buộc khi dùng JWT)
            .csrf(csrf -> csrf.disable())
            // 3. Quản lý Session Stateless
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // 4. Cấu hình phân quyền API
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()   // Đăng nhập
                .requestMatchers("/api/roles/**").permitAll()  // Mở để tạo Role mẫu
                .requestMatchers("/api/accounts/**").permitAll() 
                .anyRequest().authenticated()
            );

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // ✨ GIẢI PHÁP 1: Sử dụng AllowedOriginPatterns thay vì Origins nếu vẫn lỗi dấu *
        // Cách này linh hoạt hơn và tránh lỗi xung đột Credentials
        configuration.setAllowedOriginPatterns(Collections.singletonList("*")); 
        
        // ✨ GIẢI PHÁP 2: Nếu muốn bảo mật tuyệt đối, hãy liệt kê chính xác các nguồn
        // configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://127.0.0.1:3000"));

        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        
        // Cho phép tất cả Headers để tránh lỗi thiếu Authorization hoặc Content-Type
        configuration.setAllowedHeaders(Collections.singletonList("*"));
        
        configuration.setAllowCredentials(true); 
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}