package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.AccountModel;
import com.example.demo.model.StudentModel;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.ClassRepository;
import com.example.demo.repository.StudentRepository;

@Service

public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ClassRepository classRepository;

    @Autowired
    private AccountRepository accountRepository;



    public List<StudentModel> getStudentList() {
        return studentRepository.findAll();
    }

    public StudentModel getStudentById(String mssv) {
        return studentRepository.findById(mssv).orElseThrow();
    }

    @Transactional
    public StudentModel createStudent(StudentModel student) {
        // 1. Kiểm tra tồn tại MSSV
        if (studentRepository.existsById(student.getMssv())) {
            throw new RuntimeException("Student with MSSV " + student.getMssv() + " already exists");
        }

        // 2. Kiểm tra tồn tại Lớp học
        if (classRepository.findById(student.getClassId()).isEmpty()) {
            throw new RuntimeException("Class does not exist");
        }

        // 3. Kiểm tra trùng lặp Email trong bảng Account (để tránh lỗi trùng username)
        if (accountRepository.existsByUserName(student.getEmail())) {
            throw new RuntimeException("Email already used for another account");
        }

        // 4. Lưu sinh viên vào DB
        StudentModel savedStudent = studentRepository.save(student);

        // 5. Tạo và lưu Account
        AccountModel newAccount = new AccountModel();
        newAccount.setUserName(savedStudent.getEmail());
        newAccount.setPassword(savedStudent.getMssv()); 
        newAccount.setRole("STUDENT");

        accountRepository.save(newAccount);

        // 6. Trả về kết quả cuối cùng sau khi đã làm xong mọi việc
        return savedStudent;
    }

    public StudentModel updateStudent(String mssv, StudentModel student) {
        StudentModel s = studentRepository.findById(mssv).orElseThrow(()->new RuntimeException("Student does not exist"));        
        
        if(classRepository.findById(student.getClassId()).isEmpty()){
            throw new RuntimeException("Class does not exist");
        }
        
        s.setName(student.getName());
        s.setEmail(student.getEmail());
        s.setPhone(student.getPhone());
        return studentRepository.save(s);
    }

    public void deleteStudent(String mssv) {
        studentRepository.deleteById(mssv);

    }

    
}
