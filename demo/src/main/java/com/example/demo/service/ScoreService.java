package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.ScoreModel;
import com.example.demo.repository.ScoreRepository;

@Service
public class ScoreService {

    @Autowired
    private ScoreRepository scoreRepository;

    // Lấy tất cả điểm
    public List<ScoreModel> getAllScores() {
        return scoreRepository.findAll();
    }

    // Lấy điểm theo ID
    public Optional<ScoreModel> getScoreById(String id) {
        return scoreRepository.findById(id);
    }

    // Tạo mới hoặc Cập nhật điểm
    public ScoreModel saveOrUpdateScore(ScoreModel score) {
        // Callback sẽ tự động gọi calculateGrades() trước khi lưu xuống DB
        return scoreRepository.save(score);
    }

    // Xóa điểm
    public void deleteScore(String id) {
        scoreRepository.deleteById(id);
    }
}