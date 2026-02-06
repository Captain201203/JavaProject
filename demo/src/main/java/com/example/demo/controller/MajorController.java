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

import com.example.demo.model.MajorModel;
import com.example.demo.service.MajorService;

@RestController
@RequestMapping("/api/majors")
@CrossOrigin(origins = "*")

public class MajorController {
    @Autowired
    private MajorService majorService;

    @GetMapping
    public ResponseEntity<List<MajorModel>> getMajorList() {
        return ResponseEntity.ok(majorService.getMajorList());
    }

    @GetMapping("/{majorId}")
    public ResponseEntity<MajorModel> getMajorById(@PathVariable String majorId) {
        return ResponseEntity.ok(majorService.getMajorById(majorId));
    }

    @PostMapping
    public ResponseEntity<MajorModel> createMajor(@RequestBody MajorModel major) {
        return ResponseEntity.ok(majorService.createMajor(major));
    }

    @PutMapping("/{majorId}")
    public ResponseEntity<MajorModel> updateMajor(@PathVariable String majorId, @RequestBody MajorModel major) {
        return ResponseEntity.ok(majorService.updateMajor(majorId, major));
    }

    @DeleteMapping("/{majorId}")
    public ResponseEntity<Void> deleteMajor(@PathVariable String majorId) {
        majorService.deleteMajor(majorId);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
    
}
