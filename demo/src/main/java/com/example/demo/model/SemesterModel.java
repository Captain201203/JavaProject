package com.example.demo.model;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Document(collection = "semesters")
@Getter
@Setter
@NoArgsConstructor  
@AllArgsConstructor

public class SemesterModel {

    @Id
    private String semesterId;
    private String semesterName;
    private Date startDate;
    private Date endDate;
    
}
