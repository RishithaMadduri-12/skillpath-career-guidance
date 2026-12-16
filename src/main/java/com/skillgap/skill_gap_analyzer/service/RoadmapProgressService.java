
package com.skillgap.skill_gap_analyzer.service;

import com.skillgap.skill_gap_analyzer.entity.RoadmapProgress;
import com.skillgap.skill_gap_analyzer.repository.RoadmapProgressRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoadmapProgressService {

    private final RoadmapProgressRepository repository;

    public RoadmapProgressService(RoadmapProgressRepository repository) {
        this.repository = repository;
    }

    // Save or update a roadmap task
    public RoadmapProgress saveProgress(RoadmapProgress progress) {

        RoadmapProgress existing = repository
            .findByStudentIdAndCareerAndTaskKey(
                progress.getStudentId(),
                progress.getCareer(),
                progress.getTaskKey()
            )
            .orElse(null);

        if (existing != null) {
            existing.setCompleted(progress.getCompleted());
            return repository.save(existing);
        }

        return repository.save(progress);
    }

    // Get all roadmap tasks for a student and career
    public List<RoadmapProgress> getProgress(Long studentId, String career) {
        return repository.findByStudentIdAndCareer(studentId, career);
    }
}
