package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.ScoreModel;
import com.example.demo.repository.ClassRepository;
import com.example.demo.repository.ScoreRepository;
import com.example.demo.repository.SemesterRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.SubjectRepository;


@Service
public class ScoreService {

    @Autowired
    private ScoreRepository scoreRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private ClassRepository classRepository;
    @Autowired
    private SemesterRepository semesterRepository;

    public List<ScoreModel> getAllScores() {
        return scoreRepository.findAll();
    }

    public Optional<ScoreModel> getScoreById(String id) {
        return scoreRepository.findById(id);
    }

    public ScoreModel createScore(ScoreModel score) {
        // 1. Kiểm tra Sinh viên: Ném lỗi cụ thể kèm MSSV nếu không tìm thấy
        if (!studentRepository.existsById(score.getStudentId())) {
            throw new RuntimeException("Sinh viên có mã " + score.getStudentId() + " không tồn tại hệ thống.");
        }

        // 2. Kiểm tra & Tự lấy thông tin Môn học: Tránh việc sai lệch subjectName từ Frontend
        var existSubject = subjectRepository.findById(score.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Môn học mã " + score.getSubjectId() + " không hợp lệ."));
        score.setSubjectName(existSubject.getSubjectName()); // Tự gán tên chuẩn từ DB

        // 3. Kiểm tra Học kỳ
        if (!semesterRepository.existsById(score.getSemester())) {
            throw new RuntimeException("Học kỳ '" + score.getSemester() + "' chưa được thiết lập.");
        }

        // 4. Kiểm tra Lớp học
        if (!classRepository.existsByClassName(score.getClassName())) {
            throw new RuntimeException("Lớp " + score.getClassName() + " không có trong danh sách quản lý.");
        }

        // Kiểm tra 2 bảng điểm trùng học kì, nếu trùng mã học kì thì ko được phép thêm mới
        if (score.getId() == null) {
                boolean isExisted = scoreRepository.existsByStudentIdAndSubjectIdAndSemester(
                    score.getStudentId(), 
                    score.getSubjectId(), 
                    score.getSemester()
                );

            if (isExisted) {
                throw new RuntimeException("Sinh viên " + score.getStudentId() + 
                    " đã có điểm môn " + score.getSubjectId() + " trong học kỳ này.");
            }
        }
  

        // 5. Kiểm tra logic điểm số (Validation thủ công bổ sung)
        validateScore(score.getEx1Score(), "Điểm cột 1");
        validateScore(score.getEx2Score(), "Điểm cột 2");
        validateScore(score.getExamScore(), "Điểm thi");

        // Gọi hàm tính toán điểm và xếp loại trước khi lưu
        score.calculateGrades(); 

        return scoreRepository.save(score);
    }

    public ScoreModel updateScore(String id, ScoreModel scoreDetails) {
        return scoreRepository.findById(id).map(existingScore -> {
            // Cập nhật các cột điểm
            existingScore.setEx1Score(scoreDetails.getEx1Score());
            existingScore.setEx2Score(scoreDetails.getEx2Score());
            existingScore.setExamScore(scoreDetails.getExamScore());
            existingScore.setSemester(scoreDetails.getSemester());
            
            // Tính toán lại các chỉ số sau khi cập nhật điểm
            existingScore.calculateGrades(); 
            
            return scoreRepository.save(existingScore);
        }).orElseThrow(() -> new RuntimeException("Không tìm thấy bản ghi điểm có mã ID: " + id));
    }

    private void validateScore(Double score, String label) {
        if (score == null || score < 0 || score > 10) {
            throw new RuntimeException(label + " phải nằm trong khoảng từ 0 đến 10.");
        }
    }

    public void deleteScore(String id) {
        if (!scoreRepository.existsById(id)) {
            throw new RuntimeException("Yêu cầu xóa thất bại: Không tìm thấy ID điểm này.");
        }
        scoreRepository.deleteById(id);
    }
}