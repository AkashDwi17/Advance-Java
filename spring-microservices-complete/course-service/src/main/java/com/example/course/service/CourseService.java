package com.example.course.service;

import com.example.course.dto.CourseDto;
import com.example.course.entity.Course;
import com.example.course.exception.ResourceNotFoundException;
import com.example.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository repository;

    // 1️⃣ Create Course
    public CourseDto create(CourseDto dto) {
        Course course = Course.builder()
                .courseName(dto.getCourseName())
                .courseDescription(dto.getCourseDescription())
                .duration(dto.getDuration())
                .build();

        return mapToDto(repository.save(course));
    }

    // 2️⃣ Get All Courses
    public List<CourseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // 3️⃣ Get Course By ID
    public CourseDto getById(Long id) {
        Course course = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id));
        return mapToDto(course);
    }

    // 4️⃣ Update Course
    public CourseDto update(Long id, CourseDto dto) {
        Course course = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id));

        course.setCourseName(dto.getCourseName());
        course.setCourseDescription(dto.getCourseDescription());
        course.setDuration(dto.getDuration());

        return mapToDto(repository.save(course));
    }

    // 5️⃣ Delete Course
    public void delete(Long id) {
        Course course = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id));
        repository.delete(course);
    }

    // 🔁 Entity → DTO
    private CourseDto mapToDto(Course course) {
        return CourseDto.builder()
                .courseId(course.getCourseId())
                .courseName(course.getCourseName())
                .courseDescription(course.getCourseDescription())
                .duration(course.getDuration())
                .build();
    }
}
