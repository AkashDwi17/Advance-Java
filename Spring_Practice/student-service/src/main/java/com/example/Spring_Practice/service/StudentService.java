package com.example.Spring_Practice.service;

import com.example.Spring_Practice.dto.StudentDto;
import com.example.Spring_Practice.entity.Student;
import com.example.Spring_Practice.exception.ResourceNotFoundException;
import com.example.Spring_Practice.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    private Student toEntity(StudentDto dto) {
        return Student.builder()
                .studentId(dto.getStudentId())
                .name(dto.getName())
                .course(dto.getCourse())
                .email(dto.getEmail())
                .marks(dto.getMarks())
                .build();
    }

    private StudentDto toDto(Student student) {
        return StudentDto.builder()
                .studentId(student.getStudentId())
                .name(student.getName())
                .course(student.getCourse())
                .email(student.getEmail())
                .marks(student.getMarks())
                .build();
    }

    public StudentDto register(StudentDto dto) {
        return toDto(repository.save(toEntity(dto)));
    }

    public List<StudentDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public StudentDto getById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id " + id));
        return toDto(student);
    }

    public StudentDto update(Long id, StudentDto dto) {
        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id " + id));

        student.setName(dto.getName());
        student.setCourse(dto.getCourse());
        student.setEmail(dto.getEmail());
        student.setMarks(dto.getMarks());

        return toDto(repository.save(student));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id " + id);
        }
        repository.deleteById(id);
    }
}
