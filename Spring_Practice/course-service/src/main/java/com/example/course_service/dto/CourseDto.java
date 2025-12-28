package com.example.course_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {

    private Long courseId;

    @NotBlank
    private String courseName;

    @NotBlank
    private String courseDescription;

    @Positive
    private int duration;
}
