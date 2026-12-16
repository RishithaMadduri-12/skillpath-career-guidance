
package com.skillgap.skill_gap_analyzer.controller;

import com.skillgap.skill_gap_analyzer.entity.RoadmapProgress;
import com.skillgap.skill_gap_analyzer.service.RoadmapProgressService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/roadmap")
@CrossOrigin
public class RoadmapProgressController {

    private final RoadmapProgressService service;

    public RoadmapProgressController(RoadmapProgressService service) {
        this.service = service;
    }

    // Save or update task completion
    @PostMapping("/save")
    public ResponseEntity<?> saveProgress(
            @RequestBody RoadmapProgress progress) {

        if (progress.getStudentId() == null ||
            progress.getCareer() == null ||
            progress.getTaskKey() == null ||
            progress.getCompleted() == null) {

            return ResponseEntity.badRequest().body(
                Map.of("message", "Invalid roadmap progress data.")
            );
        }

        RoadmapProgress saved = service.saveProgress(progress);

        return ResponseEntity.ok(
            Map.of(
                "message", "Roadmap progress saved successfully!",
                "id", saved.getId()
            )
        );
    }

    // Get roadmap progress
    @GetMapping("/{studentId}/{career}")
    public ResponseEntity<List<RoadmapProgress>> getProgress(
            @PathVariable Long studentId,
            @PathVariable String career) {

        return ResponseEntity.ok(
            service.getProgress(studentId, career)
        );
    }
}
