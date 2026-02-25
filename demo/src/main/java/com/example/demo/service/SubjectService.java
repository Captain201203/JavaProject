package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.SubjectModel;
import com.example.demo.repository.SubjectRepository;


@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;
    
    public List<SubjectModel> getSubjectList() {
        return subjectRepository.findAll();
    }
    
    public SubjectModel getSubjectById(String subjectId) {
        return subjectRepository.findById(subjectId).orElseThrow();
    }
    
    public SubjectModel createSubject(SubjectModel subjectModel) {
        return subjectRepository.save(subjectModel);
    }
    
    public SubjectModel updateSubject(String subjectId, SubjectModel subjectModel) {
        SubjectModel s = subjectRepository.findById(subjectId).orElseThrow();
        s.setSubjectName(subjectModel.getSubjectName());
        s.setMajorName(subjectModel.getMajorName());
        return subjectRepository.save(s);
    }
    
    public void deleteSubject(String subjectId) {
        subjectRepository.deleteById(subjectId);
    }
    
}
