package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.TeacherModel;
import com.example.demo.repository.TeacherRepository;

@Service


public class TeacherService {
    @Autowired
    private TeacherRepository teacherRepository;

    public List<TeacherModel> getTeacherList() {
        return teacherRepository.findAll();
    }
    
    public TeacherModel getTeacherById(String teacherId) {
        return teacherRepository.findById(teacherId).orElseThrow();
    }
    
    public TeacherModel createTeacher(TeacherModel teacher) {
        return teacherRepository.save(teacher);
    }
    
    public TeacherModel updateTeacher(String teacherId, TeacherModel teacher) {
        TeacherModel t = teacherRepository.findById(teacherId).orElseThrow();
        t.setTeacherName(teacher.getTeacherName());
        return teacherRepository.save(t);
    }
    
    public void deleteTeacher(String teacherId) {
        teacherRepository.deleteById(teacherId);
    }
    
}
