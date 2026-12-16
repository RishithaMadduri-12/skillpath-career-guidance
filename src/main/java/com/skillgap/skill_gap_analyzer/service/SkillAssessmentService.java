
package com.skillgap.skill_gap_analyzer.service;

import com.skillgap.skill_gap_analyzer.entity.SkillAssessment;
import com.skillgap.skill_gap_analyzer.repository.SkillAssessmentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SkillAssessmentService {

    private final SkillAssessmentRepository repository;

    public SkillAssessmentService(
            SkillAssessmentRepository repository) {
        this.repository = repository;
    }

    // Save student skill assessments
    @Transactional
    public List<SkillAssessment> saveAssessments(
            List<SkillAssessment> assessments) {

        if (assessments == null || assessments.isEmpty()) {
            throw new IllegalArgumentException(
                "Assessment data is required."
            );
        }

        return repository.saveAll(assessments);
    }

    // Get all assessments for a student
    @Transactional(readOnly = true)
    public List<SkillAssessment> getStudentAssessments(
            Long studentId) {

        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException(
                "Invalid student ID."
            );
        }

        return repository.findByStudentId(studentId);
    }

    // Get assessments for a specific student and career
    @Transactional(readOnly = true)
    public List<SkillAssessment> getStudentCareerAssessments(
            Long studentId, String career) {

        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException(
                "Invalid student ID."
            );
        }

        if (career == null || career.isBlank()) {
            throw new IllegalArgumentException(
                "Career name is required."
            );
        }

        return repository.findByStudentIdAndCareer(
                studentId, career
        );
    }
}
