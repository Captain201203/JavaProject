package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.SubjectModel;
import com.example.demo.repository.MajorRepository;
import com.example.demo.repository.SubjectRepository;


@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private MajorRepository majorRepository;
    
    public List<SubjectModel> getSubjectList() {
        return subjectRepository.findAll();
    }
    
    public SubjectModel getSubjectById(String subjectId) {
        return subjectRepository.findById(subjectId).orElseThrow();
    }
    
    public SubjectModel createSubject(SubjectModel subjectModel) {
        if (subjectRepository.existsBySubjectId(subjectModel.getSubjectId())) {
            throw new RuntimeException("Lỗi: Môn học này đã tồn tại trong hệ thống!");
        }
        if (!majorRepository.existsByMajorName(subjectModel.getMajorName())) {
            throw new RuntimeException("Lỗi: Chuyên ngành này không tồn tại trong hệ thống!");
        }
        return subjectRepository.save(subjectModel);
    }
    
    public SubjectModel updateSubject(String subjectId, SubjectModel subjectModel) {
        SubjectModel s = subjectRepository.findById(subjectId).orElseThrow(()->new RuntimeException("Lỗi: Môn học này không tồn tại trong hệ thống!"));
        if (!majorRepository.existsByMajorName(subjectModel.getMajorName())) {
            throw new RuntimeException("Lỗi: Chuyên ngành này không tồn tại trong hệ thống!");
        }
        s.setSubjectName(subjectModel.getSubjectName());
        s.setMajorName(subjectModel.getMajorName());
        return subjectRepository.save(s);
    }
    
    public void deleteSubject(String subjectId) {
        if (!subjectRepository.existsById(subjectId)) {
            throw new RuntimeException("Lỗi: Môn học này không tồn tại trong hệ thống!");
        }
        subjectRepository.deleteById(subjectId);
    }
    
}
