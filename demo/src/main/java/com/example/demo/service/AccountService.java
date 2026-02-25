package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.AccountModel;
import com.example.demo.repository.AccountRepository;

@Service

public class AccountService {

    @Autowired
    private AccountRepository accountRepository;
    
    public List<AccountModel> getAccountList() {
        return accountRepository.findAll();
    }
    
    public AccountModel getAccountById(String accountId) {
        return accountRepository.findById(accountId).orElseThrow();
    }
    
    public AccountModel createAccount(AccountModel accountModel) {
        return accountRepository.save(accountModel);
    }
    
    public AccountModel updateAccount(String accountId, AccountModel accountModel) {
        AccountModel a = accountRepository.findById(accountId).orElseThrow();
        a.setUserName(accountModel.getUserName());
        a.setPassword(accountModel.getPassword());
        a.setRole(accountModel.getRole());
        return accountRepository.save(a);
    }
    
    public void deleteAccount(String accountId) {
        accountRepository.deleteById(accountId);
    }
    
}
