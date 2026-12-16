
package com.skillgap.skill_gap_analyzer.repository;

import com.skillgap.skill_gap_analyzer.entity.SkillAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillAssessmentRepository
        extends JpaRepository<SkillAssessment, Long> {

    List<SkillAssessment> findByStudentId(Long studentId);

    List<SkillAssessment> findByStudentIdAndCareer(
            Long studentId, String career);
}
