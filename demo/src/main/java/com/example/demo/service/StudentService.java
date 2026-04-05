package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Thêm import này để mã hóa mật khẩu

import com.example.demo.model.AccountModel;
import com.example.demo.model.RoleModel;
import com.example.demo.model.StudentModel;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.ClassRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.StudentRepository;

@Service

public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ClassRepository classRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired 
    private PasswordEncoder passwordEncoder;



    public List<StudentModel> getStudentList() {
        return studentRepository.findAll();
    }

    public List<StudentModel> getStudentByClass(String classId) {
        return studentRepository.findByClassId(classId);
    }

    public StudentModel getStudentById(String studentId) {
        return studentRepository.findById(studentId).orElseThrow(()->new RuntimeException("Student does not exist"));
    }

   @Transactional
    public StudentModel createStudent(StudentModel student) {
        // 1. Kiểm tra tồn tại MSSV
        if (studentRepository.existsById(student.getStudentId())) {
            throw new RuntimeException("Student with MSSV " + student.getStudentId() + " already exists");
        }

        // 2. Kiểm tra tồn tại Lớp học
        if (classRepository.findById(student.getClassId()).isEmpty()) {
            throw new RuntimeException("Class does not exist");
        }

        // 3. Kiểm tra trùng lặp Email
        if (accountRepository.existsByUsername(student.getEmail())) {
            throw new RuntimeException("Email already used for another account");
        }

        // 4. Lưu sinh viên vào DB
        StudentModel savedStudent = studentRepository.save(student);

        // 5. Tạo và lưu Account
        AccountModel newAccount = new AccountModel();
        newAccount.setUsername(savedStudent.getEmail());
        
        // ✨ MÃ HÓA MẬT KHẨU: Dùng MSSV làm pass và mã hóa nó
        newAccount.setPassword(passwordEncoder.encode(savedStudent.getStudentId()));

        // ✨ LẤY ROLE ID TỪ DATABASE (Đảm bảo ID chính xác)
        String roleId = roleRepository.findByRoleType("STUDENT")
                .map(RoleModel::getRoleId)
                .orElseThrow(() -> new RuntimeException("Hệ thống chưa cấu hình Role STUDENT!"));
        
        newAccount.setRoleId(roleId);

        accountRepository.save(newAccount);

        return savedStudent;
    }

    public StudentModel updateStudent(String mssv, StudentModel student) {
        StudentModel s = studentRepository.findById(mssv).orElseThrow(()->new RuntimeException("Student does not exist"));        
        
        if(classRepository.findById(student.getClassId()).isEmpty()){
            throw new RuntimeException("Class does not exist");
        }
        
        s.setStudentName(student.getStudentName());
        s.setEmail(student.getEmail());
        s.setPhone(student.getPhone());
        return studentRepository.save(s);
    }

    public void deleteStudent(String mssv) {
        studentRepository.deleteById(mssv);

    }

    
}
