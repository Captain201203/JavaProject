package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.SubjectModel;

@Repository
public interface SubjectRepository extends MongoRepository<SubjectModel, String> {  
    boolean existsBySubjectId(String subjectId);

}
