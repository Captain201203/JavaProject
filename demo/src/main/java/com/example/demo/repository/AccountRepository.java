package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.AccountModel;

@Repository
public interface AccountRepository extends MongoRepository<AccountModel, String> {

    boolean existsByUsername(String username);

    Optional<AccountModel> findByUsername(String username);

}
