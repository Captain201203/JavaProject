package com.example.demo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.StudentModel;

@Repository
public interface StudentRepository extends MongoRepository<StudentModel, String> {
    boolean existsById(String id);

    List<StudentModel> findByClassId(String classId);

}
