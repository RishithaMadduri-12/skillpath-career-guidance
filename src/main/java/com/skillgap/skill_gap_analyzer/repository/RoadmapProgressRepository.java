
package com.skillgap.skill_gap_analyzer.repository;

import com.skillgap.skill_gap_analyzer.entity.RoadmapProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoadmapProgressRepository
        extends JpaRepository<RoadmapProgress, Long> {

    List<RoadmapProgress> findByStudentIdAndCareer(
        Long studentId,
        String career
    );

    Optional<RoadmapProgress> findByStudentIdAndCareerAndTaskKey(
        Long studentId,
        String career,
        String taskKey
    );
}
