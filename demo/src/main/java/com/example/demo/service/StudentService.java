package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.StudentModel;
import com.example.demo.repository.StudentRepository;

@Service

public class StudentService {

    @Autowired

    private StudentRepository studentRepository;

    public List<StudentModel> getStudentList() {
        return studentRepository.findAll();
    }

    public StudentModel getStudentById(String mssv) {
        return studentRepository.findById(mssv).orElseThrow();
    }

    public StudentModel createStudent(StudentModel student) {
        return studentRepository.save(student);
    }

    public StudentModel updateStudent(String mssv, StudentModel student) {
        StudentModel s = studentRepository.findById(mssv).orElseThrow();
        
        s.setName(student.getName());
        s.setEmail(student.getEmail());
        s.setPhone(student.getPhone());
        return studentRepository.save(s);
    }

    public void deleteStudent(String mssv) {
        studentRepository.deleteById(mssv);

    }

    
}
