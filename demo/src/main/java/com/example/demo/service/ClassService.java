package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.ClassModel;
import com.example.demo.repository.ClassRepository;

@Service

public class ClassService {
    @Autowired
    private ClassRepository classRepository;

    public List<ClassModel> getClassList() {
        return classRepository.findAll();
    }
    
    public ClassModel getClassById(String classId) {
        return classRepository.findById(classId).orElseThrow();
    }
    
    public ClassModel createClass(ClassModel classModel) {
        return classRepository.save(classModel);
    }
    
    public ClassModel updateClass(String classId, ClassModel classModel) {
        ClassModel c = classRepository.findById(classId).orElseThrow();
        c.setClassName(classModel.getClassName());
        return classRepository.save(c);
    }
    
    public void deleteClass(String classId) {
        classRepository.deleteById(classId);
    }
    
    
}
