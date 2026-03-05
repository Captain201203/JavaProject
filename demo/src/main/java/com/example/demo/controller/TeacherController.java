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

import com.example.demo.model.TeacherModel;
import com.example.demo.service.TeacherService;


@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public ResponseEntity<List<TeacherModel>> getTeacherList() {
        return ResponseEntity.ok(teacherService.getTeacherList());
    }

    @GetMapping("/{teacherId}")
    public ResponseEntity<TeacherModel> getTeacherById(@PathVariable String teacherId) {
        return ResponseEntity.ok(teacherService.getTeacherById(teacherId));
    }

    @PostMapping
    public ResponseEntity<TeacherModel> createTeacher(@RequestBody TeacherModel teacher) {
        return ResponseEntity.ok(teacherService.createTeacher(teacher));
    }

    @PutMapping("/{teacherId}")
    public ResponseEntity<TeacherModel> updateTeacher(@PathVariable String teacherId, @RequestBody TeacherModel teacher) {
        return ResponseEntity.ok(teacherService.updateTeacher(teacherId, teacher));
    }

    @DeleteMapping("/{teacherId}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable String teacherId) {
        teacherService.deleteTeacher(teacherId);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
    
}
