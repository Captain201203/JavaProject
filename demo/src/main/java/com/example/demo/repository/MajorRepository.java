package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.MajorModel;

@Repository
public interface MajorRepository extends MongoRepository<MajorModel, String> {


    boolean existsByMajorName(String majorName);
    
}
