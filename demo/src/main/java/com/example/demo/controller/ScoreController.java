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

import com.example.demo.model.ScoreModel;
import com.example.demo.service.ScoreService;

@RestController
@RequestMapping("/api/scores")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    // GET: /api/scores
    @GetMapping
    public List<ScoreModel> getAll() {
        return scoreService.getAllScores();
    }

    // GET: /api/scores/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ScoreModel> getById(@PathVariable String id) {
        return scoreService.getScoreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: /api/scores (Tạo mới)
    @PostMapping
    public ScoreModel create(@RequestBody ScoreModel score) {
        return scoreService.saveOrUpdateScore(score);
    }

    // PUT: /api/scores/{id} (Cập nhật)
    @PutMapping("/{id}")
    public ResponseEntity<ScoreModel> update(@PathVariable String id, @RequestBody ScoreModel scoreDetails) {
        return scoreService.getScoreById(id).map(existingScore -> {
            existingScore.setStudentId(scoreDetails.getStudentId());
            existingScore.setSubjectId(scoreDetails.getSubjectId());
            existingScore.setSubjectName(scoreDetails.getSubjectName());
            existingScore.setClassName(scoreDetails.getClassName());
            existingScore.setEx1Score(scoreDetails.getEx1Score());
            existingScore.setEx2Score(scoreDetails.getEx2Score());
            existingScore.setExamScore(scoreDetails.getExamScore());
            existingScore.setSemester(scoreDetails.getSemester());
            
            ScoreModel updatedScore = scoreService.saveOrUpdateScore(existingScore);
            return ResponseEntity.ok(updatedScore);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE: /api/scores/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        scoreService.deleteScore(id);
        return ResponseEntity.noContent().build();
    }
}