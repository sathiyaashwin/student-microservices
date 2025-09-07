package com.student.microservices.aggregator_service.client;

import com.student.microservices.aggregator_service.dto.StudentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "student-details-service")
public interface StudentClient {
    @GetMapping("/studentDetails/v1/getAllDetails")
    List<StudentDto> getAllStudents();

    @GetMapping("/studentDetails/v1/{id}")
    StudentDto getStudentById(@PathVariable("id") Long id);
}
