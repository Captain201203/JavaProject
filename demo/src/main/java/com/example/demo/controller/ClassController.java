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

import com.example.demo.model.ClassModel;
import com.example.demo.service.ClassService;


@RestController
@RequestMapping("/api/classes")


public class ClassController {

    @Autowired
    private ClassService classService;

    @GetMapping
    public ResponseEntity<List<ClassModel>> getClassList() {
        return ResponseEntity.ok(classService.getClassList());
    }

    @GetMapping("/{classId}")
    public ResponseEntity<ClassModel> getClassById(@PathVariable String classId) {
        return ResponseEntity.ok(classService.getClassById(classId));
    }

    @PostMapping
    public ResponseEntity<ClassModel> createClass(@RequestBody ClassModel classModel) {
        return ResponseEntity.ok(classService.createClass(classModel));
    }

    @PutMapping("/{classId}")
    public ResponseEntity<ClassModel> updateClass(@PathVariable String classId, @RequestBody ClassModel classModel) {
        return ResponseEntity.ok(classService.updateClass(classId, classModel));
    }

    @DeleteMapping("/{classId}")
    public ResponseEntity<Void> deleteClass(@PathVariable String classId) {
        classService.deleteClass(classId);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<ClassModel>> getClassesByTeacher(@PathVariable String teacherId) {
        return ResponseEntity.ok(classService.getClassesByTeacher(teacherId));
    }

    
}
