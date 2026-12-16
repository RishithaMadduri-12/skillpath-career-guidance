
package com.skillgap.skill_gap_analyzer.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "skill_assessments")
public class SkillAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private String career;

    @Column(nullable = false)
    private String skill;

    @Column(name = "current_level", nullable = false)
    private Integer currentLevel;

    @Column(name = "required_level", nullable = false)
    private Integer requiredLevel;

    @Column(name = "assessment_date", nullable = false)
    private LocalDateTime assessmentDate;

    public SkillAssessment() {
    }

    // Automatically set assessment date before saving
    @PrePersist
    protected void onCreate() {
        if (assessmentDate == null) {
            assessmentDate = LocalDateTime.now();
        }
    }

    // Automatically update assessment date before updating
    @PreUpdate
    protected void onUpdate() {
        assessmentDate = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getCareer() {
        return career;
    }

    public void setCareer(String career) {
        this.career = career;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public Integer getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(Integer currentLevel) {
        this.currentLevel = currentLevel;
    }

    public Integer getRequiredLevel() {
        return requiredLevel;
    }

    public void setRequiredLevel(Integer requiredLevel) {
        this.requiredLevel = requiredLevel;
    }

    public LocalDateTime getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDateTime assessmentDate) {
        this.assessmentDate = assessmentDate;
    }
}
