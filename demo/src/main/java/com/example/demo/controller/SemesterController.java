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


import com.example.demo.model.SemesterModel;
import com.example.demo.service.SemesterService;

@RestController
@RequestMapping("/api/semesters")
@CrossOrigin(origins = "*")

public class SemesterController {
    @Autowired
    private SemesterService semesterService;

    @GetMapping
    public ResponseEntity<List<SemesterModel>> getSemesterList() {
        return ResponseEntity.ok(semesterService.getSemesterList());
    }

    @GetMapping("/{semesterId}")
    public ResponseEntity<SemesterModel> getSemesterById(@PathVariable String semesterId) {
        return ResponseEntity.ok(semesterService.getSemesterById(semesterId));
    }

    @PostMapping
    public ResponseEntity<SemesterModel> createSemester(@RequestBody SemesterModel semester) {
        return ResponseEntity.ok(semesterService.createSemester(semester));
    }

    @PutMapping("/{semesterId}")
    public ResponseEntity<SemesterModel> updateSemester(@PathVariable String semesterId, @RequestBody SemesterModel semester) {
        return ResponseEntity.ok(semesterService.updateSemester(semesterId, semester));
    }

    @DeleteMapping("/{semesterId}")
    public ResponseEntity<Void> deleteSemester(@PathVariable String semesterId) {
        semesterService.deleteSemester(semesterId);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
    
}
