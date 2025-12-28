package com.example.student.controller;

import com.example.student.dto.StudentDto;
import com.example.student.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    // 1️⃣ Register Student
    @PostMapping
    public ResponseEntity<StudentDto> register(
            @Valid @RequestBody StudentDto dto) {
        return new ResponseEntity<>(service.register(dto), HttpStatus.CREATED);
    }

    // 2️⃣ Get All Students
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // 3️⃣ Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // 4️⃣ Update Student
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> update(
            @PathVariable Long id,
            @Valid @RequestBody StudentDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    // 5️⃣ Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
}
