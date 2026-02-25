package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AccountModel;
import com.example.demo.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")

public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping
    public ResponseEntity<List<AccountModel>> getAccountList() {
        return ResponseEntity.ok(accountService.getAccountList());
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountModel> getAccountById(@PathVariable String accountId) {
        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }

    @PostMapping
    public ResponseEntity<AccountModel> createAccount(@RequestBody AccountModel account) {
        return ResponseEntity.ok(accountService.createAccount(account));
    }

    @PutMapping("/{accountId}")
    public ResponseEntity<AccountModel> updateAccount(@PathVariable String accountId, @RequestBody AccountModel account) {
        return ResponseEntity.ok(accountService.updateAccount(accountId, account));
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
    
}
