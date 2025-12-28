package com.example.Spring_Practice.repository;

import com.example.Spring_Practice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
