
package com.skillgap.skill_gap_analyzer.service;

import com.skillgap.skill_gap_analyzer.entity.Student;
import com.skillgap.skill_gap_analyzer.repository.StudentRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Student Registration
    public Student registerStudent(Student student) {

        if (student.getEmail() == null ||
                student.getEmail().isBlank()) {
            throw new RuntimeException("Email is required.");
        }

        if (student.getPasswordHash() == null ||
                student.getPasswordHash().isBlank()) {
            throw new RuntimeException("Password is required.");
        }

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already registered.");
        }

        // Encrypt password and store in password_hash column
        student.setPasswordHash(
                passwordEncoder.encode(student.getPasswordHash())
        );

        return studentRepository.save(student);
    }

    // Student Login
    public Student loginStudent(String email, String password) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password.")
                );

        if (!passwordEncoder.matches(
                password, student.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password.");
        }

        return student;
    }
}
