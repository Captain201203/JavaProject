package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.AccountModel;

@Repository
public interface AccountRepository extends MongoRepository<AccountModel, String> {

    boolean existsByUserName(String userName);

}
