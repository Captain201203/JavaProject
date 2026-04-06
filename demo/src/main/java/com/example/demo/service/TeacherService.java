package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.AccountModel;
import com.example.demo.model.RoleModel;
import com.example.demo.model.TeacherModel;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.TeacherRepository;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<TeacherModel> getTeacherList() {
        return teacherRepository.findAll();
    }

    public TeacherModel getTeacherById(String teacherId) {
        return teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher does not exist"));
    }

    @Transactional
    public TeacherModel createTeacher(TeacherModel teacher) {
        // 1. Kiểm tra tồn tại Mã giảng viên (ID)
        if (teacherRepository.existsById(teacher.getTeacherId())) {
            throw new RuntimeException("Teacher ID " + teacher.getTeacherId() + " already exists");
        }

        // 2. Kiểm tra trùng lặp Email trong bảng Account
        if (accountRepository.existsByUsername(teacher.getTeacherEmail())) {
            throw new RuntimeException("Email already used for another account");
        }

        // 3. Lưu thông tin giảng viên vào DB
        TeacherModel savedTeacher = teacherRepository.save(teacher);

        // 4. Tạo tài khoản cho giảng viên
        AccountModel newAccount = new AccountModel();
        newAccount.setUsername(savedTeacher.getTeacherEmail()); // Username là Email
        newAccount.setPassword(passwordEncoder.encode(savedTeacher.getTeacherId())); // Pass là mã GV đã mã hóa
        newAccount.setAccountId(savedTeacher.getTeacherId()); // Liên kết ID

        // 5. Tìm Role ID của "TEACHER"
        String roleId = roleRepository.findByRoleType("TEACHER")
                .map(RoleModel::getRoleId)
                .orElseThrow(() -> new RuntimeException("Hệ thống chưa cấu hình Role TEACHER!"));
        
        newAccount.setRoleId(roleId);

        // 6. Lưu tài khoản
        accountRepository.save(newAccount);

        return savedTeacher;
    }

    public TeacherModel updateTeacher(String teacherId, TeacherModel teacher) {
        TeacherModel t = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher does not exist"));
        
        t.setTeacherName(teacher.getTeacherName());
        t.setTeacherEmail(teacher.getTeacherEmail());
        t.setTeacherPhone(teacher.getTeacherPhone());
        // Bổ sung các trường khác của TeacherModel nếu có
        
        return teacherRepository.save(t);
    }

    public void deleteTeacher(String teacherId) {
        // Lưu ý: Bạn có thể cân nhắc xóa luôn account liên quan khi xóa giảng viên
        teacherRepository.deleteById(teacherId);
    }
}