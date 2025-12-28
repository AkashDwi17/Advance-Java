package com.example.course_service.service;

import com.example.course_service.dto.CourseDto;
import com.example.course_service.entity.Course;
import com.example.course_service.exception.ResourceNotFoundException;
import com.example.course_service.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository repository;

    public CourseDto create(CourseDto dto) {
        Course course = Course.builder()
                .courseName(dto.getCourseName())
                .courseDescription(dto.getCourseDescription())
                .duration(dto.getDuration())
                .build();

        return mapToDto(repository.save(course));
    }

    public List<CourseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public CourseDto getById(Long id) {
        Course course = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return mapToDto(course);
    }

    public CourseDto update(Long id, CourseDto dto) {
        Course course = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        course.setCourseName(dto.getCourseName());
        course.setCourseDescription(dto.getCourseDescription());
        course.setDuration(dto.getDuration());

        return mapToDto(repository.save(course));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private CourseDto mapToDto(Course course) {
        return CourseDto.builder()
                .courseId(course.getCourseId())
                .courseName(course.getCourseName())
                .courseDescription(course.getCourseDescription())
                .duration(course.getDuration())
                .build();
    }
}
