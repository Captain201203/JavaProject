package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.AccountModel;
import com.example.demo.repository.AccountRepository;

@Service
public class AuthService {

    @Autowired
    private AccountRepository accountRepository;

    public AccountModel authenticate(String userName, String password) {
        // Tìm tài khoản dựa trên Email sinh viên đã lưu
        AccountModel account = accountRepository.findByUsername(userName)
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại!"));

        // So sánh mật khẩu (MSSV sinh viên)
        if (!account.getPassword().equals(password)) {
            throw new RuntimeException("Mật khẩu không chính xác!");
        }

        // Ẩn mật khẩu trước khi gửi về Frontend để bảo mật
        account.setPassword(null);
        return account;
    }
}