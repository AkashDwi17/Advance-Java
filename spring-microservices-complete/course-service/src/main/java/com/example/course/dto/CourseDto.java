package com.example.course.dto;


import jakarta.validation.constraints.NotBlank;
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

    private String courseDescription;
    private Integer duration;
}
