package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Thêm import này
import org.springframework.stereotype.Service;

import com.example.demo.model.AccountModel;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.RoleRepository; // Thêm import này để truy vấn RoleType trong AccountService

@Service
public class AccountService {
    @Autowired private AccountRepository accountRepository;
    @Autowired private RoleRepository roleRepository; // ✨ Thêm repository này
    @Autowired private PasswordEncoder passwordEncoder;

    public List<AccountModel> getAccountList() {
        return accountRepository.findAll();
    }

    public AccountModel getAccountById(String accountId) {
        return accountRepository.findById(accountId).orElseThrow();
    }

    public AccountModel createAccount(AccountModel accountModel) {
        // Kiểm tra xem RoleId gửi lên có tồn tại trong bảng Roles không
        if (accountModel.getRoleId() != null) {
            roleRepository.findById(accountModel.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role ID không tồn tại!"));
        }
        
        accountModel.setPassword(passwordEncoder.encode(accountModel.getPassword()));
        return accountRepository.save(accountModel);
    }

    public AccountModel updateAccount(String accountId, AccountModel accountModel) {
        AccountModel a = accountRepository.findById(accountId).orElseThrow();
        a.setUsername(accountModel.getUsername());
        
        if (accountModel.getPassword() != null && !accountModel.getPassword().isEmpty()) {
            a.setPassword(passwordEncoder.encode(accountModel.getPassword()));
        }
        
        // ✨ Cập nhật RoleId thay vì gán String role trực tiếp
        a.setRoleId(accountModel.getRoleId()); 
        return accountRepository.save(a);
    }

    public void deleteAccount(String accountId) {
        accountRepository.deleteById(accountId);
    }
}