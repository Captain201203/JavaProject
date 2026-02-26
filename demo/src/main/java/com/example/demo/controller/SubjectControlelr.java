package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.SubjectModel;
import com.example.demo.service.SubjectService;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*")

public class SubjectControlelr {
    @Autowired
    private SubjectService subjectService;

    @GetMapping
    public ResponseEntity<List<SubjectModel>> getSubjectList() {
        return ResponseEntity.ok(subjectService.getSubjectList());
    }

    @GetMapping("/{subjectId}")
    public ResponseEntity<SubjectModel> getSubjectById(@PathVariable String subjectId) {
        return ResponseEntity.ok(subjectService.getSubjectById(subjectId));
    }

    @PostMapping
    public ResponseEntity<?> createSubject(@RequestBody SubjectModel subject) {
        try {
            SubjectModel created = subjectService.createSubject(subject);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            // Trả về lỗi 400 (Bad Request) kèm tin nhắn lỗi từ Service
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{subjectId}")
    public ResponseEntity<SubjectModel> updateSubject(@PathVariable String subjectId, @RequestBody SubjectModel subject) {
        return ResponseEntity.ok(subjectService.updateSubject(subjectId, subject));
    }

    @DeleteMapping("/{subjectId}")
    public ResponseEntity<Void> deleteSubject(@PathVariable String subjectId) {
        subjectService.deleteSubject(subjectId);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
    
}
