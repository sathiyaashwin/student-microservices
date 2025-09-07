package com.student.microservices.course_service.service;

import com.student.microservices.course_service.dto.CourseDto;

import java.util.List;

public interface CourseService {
    CourseDto createCourse(CourseDto dto);
    CourseDto getCourse(Long id);
    List<CourseDto> getAllCourses();
    CourseDto getCourseByStudentId(Long id);
}
