
package com.skillgap.skill_gap_analyzer.controller;

import com.skillgap.skill_gap_analyzer.entity.Student;
import com.skillgap.skill_gap_analyzer.service.StudentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.registerStudent(student);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                    "message", "Registration successful!",
                    "id", savedStudent.getId(),
                    "name", savedStudent.getName(),
                    "email", savedStudent.getEmail()
                )
            );

        } catch (RuntimeException exception) {
            return ResponseEntity.badRequest().body(
                Map.of("message", exception.getMessage())
            );
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginStudent(
            @RequestBody Map<String, String> loginData) {

        try {
            String email = loginData.get("email");
            String password = loginData.get("password");

            if (email == null || email.isBlank()
                    || password == null || password.isBlank()) {
                return ResponseEntity.badRequest().body(
                    Map.of("message", "Email and password are required.")
                );
            }

            Student student = studentService.loginStudent(email, password);

            return ResponseEntity.ok(
                Map.of(
                    "message", "Login successful!",
                    "id", student.getId(),
                    "name", student.getName(),
                    "email", student.getEmail()
                )
            );

        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                Map.of("message", exception.getMessage())
            );
        }
    }
}
