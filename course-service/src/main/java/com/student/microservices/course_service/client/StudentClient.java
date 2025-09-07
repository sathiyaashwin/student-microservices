package com.student.microservices.course_service.client;

import com.student.microservices.course_service.dto.StudentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "student-detail-service", path = "/studentDetails/v1/students")
public interface StudentClient {

    @GetMapping("/{id}")
    StudentDto getStudentById(@PathVariable("id") Long id);
}
