package com.student.microservices.course_service.dto;

import lombok.Data;

@Data
public class CourseDto {
    private Long id;
    private String courseName;
    private String description;
    private Long studentId;  // FK to Student
}
