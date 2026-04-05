package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Thêm import này
import org.springframework.stereotype.Service;

import com.example.demo.model.AccountModel;
import com.example.demo.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Tiêm PasswordEncoder đã cấu hình trong SecurityConfig

    public List<AccountModel> getAccountList() {
        return accountRepository.findAll();
    }

    public AccountModel getAccountById(String accountId) {
        return accountRepository.findById(accountId).orElseThrow();
    }

    public AccountModel createAccount(AccountModel accountModel) {
        // ✨ MÃ HÓA mật khẩu trước khi lưu mới
        accountModel.setPassword(passwordEncoder.encode(accountModel.getPassword()));
        return accountRepository.save(accountModel);
    }

    public AccountModel updateAccount(String accountId, AccountModel accountModel) {
        AccountModel a = accountRepository.findById(accountId).orElseThrow();
        a.setUsername(accountModel.getUsername());
        
        // ✨ Kiểm tra nếu mật khẩu thay đổi thì mới mã hóa và cập nhật
        if (accountModel.getPassword() != null && !accountModel.getPassword().isEmpty()) {
            a.setPassword(passwordEncoder.encode(accountModel.getPassword()));
        }
        
        a.setRole(accountModel.getRole());
        return accountRepository.save(a);
    }

    public void deleteAccount(String accountId) {
        accountRepository.deleteById(accountId);
    }
}