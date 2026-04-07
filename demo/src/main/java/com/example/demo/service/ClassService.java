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
        // Sử dụng existsByClassId đã định nghĩa trong Repository
        if(classRepository.existsByClassId(classModel.getClassId())){
            throw new RuntimeException("Class already exist");
        }
        return classRepository.save(classModel);
    }
    
    public ClassModel updateClass(String classId, ClassModel classModel) {
        // 1. Tìm lớp cũ
        ClassModel c = classRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class does not exist"));
        
        // 2. Cập nhật ĐẦY ĐỦ các trường từ classModel truyền vào
        c.setClassName(classModel.getClassName());
        
        // ✨ THÊM 2 DÒNG NÀY ĐỂ FIX LỖI NULL
        c.setTeacherId(classModel.getTeacherId()); 
        c.setTeacherName(classModel.getTeacherName());
        
        // Nếu bạn có trường majorName trong Model, hãy thêm cả dòng này:
        // c.setMajorName(classModel.getMajorName()); 

        // 3. Lưu lại
        return classRepository.save(c);
    }
    
    public void deleteClass(String classId) {
        if(!classRepository.existsById(classId)){
            throw new RuntimeException("Class does not exist");
        }
        classRepository.deleteById(classId);
    }

    public List<ClassModel> getClassesByTeacher(String teacherId) {
        return classRepository.findByTeacherId(teacherId);
    }
    
    
}
