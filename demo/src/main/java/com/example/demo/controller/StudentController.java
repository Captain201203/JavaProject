package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.StudentModel;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/api/students")




public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentModel>> getStudentList() {
        return ResponseEntity.ok(studentService.getStudentList());
    }

    @GetMapping("/{mssv}")
    public ResponseEntity<StudentModel> getStudentById(@PathVariable String mssv) {
        return ResponseEntity.ok(studentService.getStudentById(mssv));
    }

    @GetMapping("/by-class/{classId}")
        public List<StudentModel> getByClass(@PathVariable String classId) {
        return studentService.getStudentByClass(classId);
    }

    @PostMapping
    public ResponseEntity<StudentModel> createStudent(@RequestBody StudentModel student) {
        return ResponseEntity.ok(studentService.createStudent(student));
    }

    @PutMapping("/{mssv}")
    public ResponseEntity<StudentModel> updateStudent(@PathVariable String mssv, @RequestBody StudentModel student) {
        return ResponseEntity.ok(studentService.updateStudent(mssv, student));
    }

    @DeleteMapping("/{mssv}")
    public ResponseEntity<Void> deleteStudent(@PathVariable String mssv) {
        studentService.deleteStudent(mssv);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
    
}
