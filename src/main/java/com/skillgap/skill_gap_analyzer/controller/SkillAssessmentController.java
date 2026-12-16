
package com.skillgap.skill_gap_analyzer.controller;

import com.skillgap.skill_gap_analyzer.entity.SkillAssessment;
import com.skillgap.skill_gap_analyzer.service.SkillAssessmentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assessments")
@CrossOrigin
public class SkillAssessmentController {

    private final SkillAssessmentService service;

    public SkillAssessmentController(SkillAssessmentService service) {
        this.service = service;
    }

    // Save student skill assessment
    @PostMapping("/save")
    public ResponseEntity<?> saveAssessment(
            @RequestBody List<SkillAssessment> assessments) {

        // Check empty assessment list
        if (assessments == null || assessments.isEmpty()) {
            return ResponseEntity.badRequest().body(
                Map.of("message", "Assessment data is required.")
            );
        }

        // Validate every assessment
        for (SkillAssessment assessment : assessments) {

            if (assessment == null ||
                assessment.getStudentId() == null ||
                assessment.getStudentId() <= 0 ||
                assessment.getCareer() == null ||
                assessment.getCareer().isBlank() ||
                assessment.getSkill() == null ||
                assessment.getSkill().isBlank() ||
                assessment.getCurrentLevel() == null ||
                assessment.getRequiredLevel() == null ||
                assessment.getCurrentLevel() < 0 ||
                assessment.getCurrentLevel() > 4 ||
                assessment.getRequiredLevel() < 1 ||
                assessment.getRequiredLevel() > 4) {

                return ResponseEntity.badRequest().body(
                    Map.of("message", "Invalid assessment data.")
                );
            }
        }

        // Save assessment records
        List<SkillAssessment> saved =
                service.saveAssessments(assessments);

        return ResponseEntity.ok(
            Map.of(
                "message", "Assessment saved successfully!",
                "count", saved.size()
            )
        );
    }

    // Get all assessments for a student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentAssessments(
            @PathVariable Long studentId) {

        if (studentId == null || studentId <= 0) {
            return ResponseEntity.badRequest().body(
                Map.of("message", "Invalid student ID.")
            );
        }

        List<SkillAssessment> assessments =
                service.getStudentAssessments(studentId);

        return ResponseEntity.ok(assessments);
    }
}
