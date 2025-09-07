package com.student.microservices.aggregator_service.client;

import com.student.microservices.aggregator_service.dto.CourseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "course-service")
public interface CourseClient {
    @GetMapping("/courseDetails/v1")
    List<CourseDto> getAllCourses();

    @GetMapping("/courseDetails/v1/courseStudent/{id}")
    CourseDto getCourseByStudentId(@PathVariable("id") Long id);
}
