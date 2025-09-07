package com.student.microservices.course_service.mapper;

import com.student.microservices.course_service.dto.CourseDto;
import com.student.microservices.course_service.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseDto toDto(Course entity) {
        CourseDto dto = new CourseDto();
        dto.setId(entity.getId());
        dto.setCourseName(entity.getCourseName());
        dto.setDescription(entity.getDescription());
        dto.setStudentId(entity.getStudentId());
        return dto;
    }

    public Course toEntity(CourseDto dto) {
        Course entity = new Course();
        entity.setId(dto.getId());
        entity.setCourseName(dto.getCourseName());
        entity.setDescription(dto.getDescription());
        entity.setStudentId(dto.getStudentId());
        return entity;
    }
}
