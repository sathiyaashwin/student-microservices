package com.student.microservices.course_service.dto;

import lombok.Data;

@Data
public class StudentDto {
    private Long id;
    private String name;
    private String email;
}
