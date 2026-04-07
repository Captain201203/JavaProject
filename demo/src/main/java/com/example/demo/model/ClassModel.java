package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document(collection = "classes")
@NoArgsConstructor
@AllArgsConstructor
public class ClassModel {
    @Id
    private String classId;
    private String className;


    private String teacherId; 


    private String teacherName; 
}
