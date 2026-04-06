package com.example.demo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.ClassModel;

@Repository
public interface ClassRepository extends MongoRepository<ClassModel, String> {
    boolean existsByClassId(String classId);

    boolean existsByClassName(String className);

    List<ClassModel> findByTeacherId(String teacherId);
    
}


