package com.nguyentu.spring_boot_test;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @PostMapping("/students")
    public ResponseEntity<String> createStudent(@Valid Student student) {

        return ResponseEntity.ok("Student created: " + student.getUsername());
    }
}
