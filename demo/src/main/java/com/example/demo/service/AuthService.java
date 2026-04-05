package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.AccountModel;
import com.example.demo.repository.AccountRepository;

@Service
public class AuthService {
    @Autowired private AccountRepository accountRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    // Đổi tên thành authenticate và trả về AccountModel
    public AccountModel authenticate(String username, String password) {
        AccountModel account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại!"));

        // Kiểm tra mật khẩu đã mã hóa
        if (!passwordEncoder.matches(password, account.getPassword())) {
            throw new RuntimeException("Mật khẩu không chính xác!");
        }

        return account; // Trả về object để Controller lấy thông tin Role, ID
    }
}