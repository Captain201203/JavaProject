package com.example.demo.model;

import java.util.Date;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "scores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Tạo Index duy nhất giống như bên Mongoose của bạn
@CompoundIndex(name = "student_subject_semester_idx", 
               def = "{'studentId': 1, 'subjectId': 1, 'semester': 1}", 
               unique = true)
public class ScoreModel {

    @Id
    private String id; // MongoDB dùng String cho ObjectId

    private String studentId;
    private String subjectId;
    private String subjectName;
    private String className;

    private Double ex1Score;
    private Double ex2Score;
    private Double examScore;

    private Double finalScore;
    private Double gpa;
    private String letterGrade;

    private String semester;

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date updatedAt;

    // Hàm logic tính toán (giống pre-save)
    public void calculateGrades() {
        double rawFinal = (this.ex1Score * 0.1) + (this.ex2Score * 0.3) + (this.examScore * 0.6);
        this.finalScore = Math.round(rawFinal * 10.0) / 10.0;

        if (this.finalScore >= 9.0) { this.letterGrade = "A+"; this.gpa = 4.0; }
        else if (this.finalScore >= 8.5) { this.letterGrade = "A";  this.gpa = 3.7; }
        else if (this.finalScore >= 8.0) { this.letterGrade = "B+"; this.gpa = 3.3; }
        else if (this.finalScore >= 7.0) { this.letterGrade = "B";  this.gpa = 3.0; }
        else if (this.finalScore >= 6.5) { this.letterGrade = "C+"; this.gpa = 2.7; }
        else if (this.finalScore >= 6.3) { this.letterGrade = "C";  this.gpa = 2.3; }
        else if (this.finalScore >= 4.8) { this.letterGrade = "D+"; this.gpa = 2.0; }
        else if (this.finalScore >= 4.0) { this.letterGrade = "D";  this.gpa = 1.7; }
        else { this.letterGrade = "F"; this.gpa = 0.0; }
    }
}