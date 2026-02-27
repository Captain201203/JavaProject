package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.ClassModel;

@Repository
public interface ClassRepository extends MongoRepository<ClassModel, String> {
    boolean existsByClassId(String classId);

    boolean existsByClassName(String className);
    
}


