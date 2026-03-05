package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.ScoreModel;

@Repository
public interface ScoreRepository extends MongoRepository<ScoreModel, String> {
    boolean existsByStudentIdAndSubjectIdAndSemester(String studentId, String subjectId, String semester);
    
}