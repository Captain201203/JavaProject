package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Document(collection = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class SubjectModel {
    
    @Id
    private String subjectId;
    private String subjectName;
    private String majorName;
    
}

