package com.example.student.Service;


import com.example.student.dto.StudentDto;
import com.example.student.entity.Student;
import com.example.student.exception.ResourceNotFoundException;
import com.example.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    public StudentDto register(StudentDto dto) {
        Student student = Student.builder()
                .name(dto.getName())
                .course(dto.getCourse())
                .email(dto.getEmail())
                .marks(dto.getMarks())
                .build();

        return mapToDto(repository.save(student));
    }

    public List<StudentDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public StudentDto getById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return mapToDto(student);
    }

    public StudentDto update(Long id, StudentDto dto) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        student.setName(dto.getName());
        student.setCourse(dto.getCourse());
        student.setEmail(dto.getEmail());
        student.setMarks(dto.getMarks());

        return mapToDto(repository.save(student));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private StudentDto mapToDto(Student student) {
        return StudentDto.builder()
                .studentId(student.getStudentId())
                .name(student.getName())
                .course(student.getCourse())
                .email(student.getEmail())
                .marks(student.getMarks())
                .build();
    }
}
