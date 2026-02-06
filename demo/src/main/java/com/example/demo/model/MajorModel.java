package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Document(collection = "majors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class MajorModel {
    @Id
    private String majorId;
    private String majorName;
    
    
}
