package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.MajorModel;
import com.example.demo.repository.MajorRepository;


@Service


public class MajorService {

    @Autowired
    private MajorRepository majorRepository;

    public List<MajorModel> getMajorList() {
        return majorRepository.findAll();
    }

    public MajorModel getMajorById(String majorId) {
        return majorRepository.findById(majorId).orElseThrow();
    }

    public MajorModel createMajor(MajorModel major) {
        return majorRepository.save(major);
    }

    public MajorModel updateMajor(String majorId, MajorModel major) {
        MajorModel m = majorRepository.findById(majorId).orElseThrow();
        m.setMajorName(major.getMajorName());
        return majorRepository.save(m);
    }

    public void deleteMajor(String majorId) {
        majorRepository.deleteById(majorId);
    }
    
}
