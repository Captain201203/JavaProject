package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequest; // Import thêm cái này
import com.example.demo.dto.LoginResponse;
import com.example.demo.model.AccountModel;
import com.example.demo.security.JwtTokenProvider;
import com.example.demo.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtTokenProvider tokenProvider; // Tiêm provider vào để tạo token

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 1. Xác thực người dùng
            AccountModel user = authService.authenticate(
                loginRequest.getUsername(),
                loginRequest.getPassword()
            );

            // 2. Tạo JWT Token
            String token = tokenProvider.generateToken(user.getUsername(), user.getRole());

            // 3. Trả về thông tin cần thiết cho Next.js
            return ResponseEntity.ok(new LoginResponse(
                token, 
                user.getUsername(), 
                user.getRole(), 
                user.getAccountId()
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}