package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.SemesterModel;
import com.example.demo.repository.SemesterRepository;


@Service
public class SemesterService {

    @Autowired
    private SemesterRepository semesterRepository;
    
    public List<SemesterModel> getSemesterList() {
        return semesterRepository.findAll();
    }
    
    public SemesterModel getSemesterById(String semesterId) {
        return semesterRepository.findById(semesterId).orElseThrow();
    }
    
    public SemesterModel createSemester(SemesterModel semesterModel) {
        return semesterRepository.save(semesterModel);
    }
    
    public SemesterModel updateSemester(String semesterId, SemesterModel semesterModel) {
        SemesterModel s = semesterRepository.findById(semesterId).orElseThrow();
        s.setSemesterName(semesterModel.getSemesterName());
        s.setStartDate(semesterModel.getStartDate());
        s.setEndDate(semesterModel.getEndDate());
        return semesterRepository.save(s);
    }
    
    public void deleteSemester(String semesterId) {
        semesterRepository.deleteById(semesterId);
    }
    
}
