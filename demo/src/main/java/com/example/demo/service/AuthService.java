package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.AccountModel;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.RoleRepository;

@Service
public class AuthService {
    @Autowired private AccountRepository accountRepository;
    @Autowired private RoleRepository roleRepository; // ✨ Thêm vào
    @Autowired private PasswordEncoder passwordEncoder;

    public AccountModel authenticate(String username, String password) {
        AccountModel account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại!"));

        if (!passwordEncoder.matches(password, account.getPassword())) {
            throw new RuntimeException("Mật khẩu không chính xác!");
        }

        // ✨ Truy vấn bảng Roles để lấy chi tiết RoleType
        if (account.getRoleId() != null) {
            roleRepository.findById(account.getRoleId())
                .ifPresent(account::setRoleDetails); 
        }

        return account;
    }
}