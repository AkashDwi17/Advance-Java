package com.example.student.dto;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDto {

    private Long studentId;

    @NotBlank
    private String name;

    @NotBlank
    private String course;

    @Email
    @NotBlank
    private String email;

    @Min(0)
    @Max(100)
    private Double marks;
}
