package com.example.course.controller;

import com.example.course.dto.CourseDto;
import com.example.course.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService service;

    // 1️⃣ Create Course
    @PostMapping
    public ResponseEntity<CourseDto> create(
            @Valid @RequestBody CourseDto dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    // 2️⃣ Get All Courses
    @GetMapping
    public ResponseEntity<List<CourseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // 3️⃣ Get Course By ID
    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // 4️⃣ Update Course
    @PutMapping("/{id}")
    public ResponseEntity<CourseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody CourseDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    // 5️⃣ Delete Course
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Course deleted successfully");
    }
}
