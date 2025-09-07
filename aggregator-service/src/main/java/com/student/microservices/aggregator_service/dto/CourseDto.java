package com.student.microservices.aggregator_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CourseDto {

    private Long studentId;
    private String courseName;
    private String description;
    private LocalDateTime registeredOn;
}
