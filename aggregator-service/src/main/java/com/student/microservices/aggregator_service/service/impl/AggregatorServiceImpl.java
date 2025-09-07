package com.student.microservices.aggregator_service.service.impl;

import com.student.microservices.aggregator_service.client.CourseClient;
import com.student.microservices.aggregator_service.client.StudentClient;
import com.student.microservices.aggregator_service.dto.CourseDto;
import com.student.microservices.aggregator_service.dto.StudentDto;
import com.student.microservices.aggregator_service.service.AggregatorService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AggregatorServiceImpl implements AggregatorService {

    private final StudentClient studentClient;
    private final CourseClient courseClient;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public Map<String, Object> convertToMap(Object obj) {
        return objectMapper.convertValue(obj, Map.class);
    }

    public Map<String, Object> getAllDetails() {
        List<StudentDto> students = studentClient.getAllStudents();
        List<CourseDto> courses = courseClient.getAllCourses();
        return Map.of("students", students, "courses", courses);
    }

    @Override
    public Map<String, Object> getSpecificStudentDetails(Long id) {
        StudentDto student = studentClient.getStudentById(id);
        CourseDto course = courseClient.getCourseByStudentId(id);
        Map<String,Object> data  =  new HashMap<>();

        if(student != null){
//            data.put("StudentID",student.getId());
//            data.put("Grade",student.getGrade());
//            data.put("RollNumber",student.getRollNumber());
            data.putAll(convertToMap(student));
        }
        if(course != null){
//            data.put("Course",course.getCourseName());
//            data.put("Description",course.getDescription());
            data.putAll(convertToMap(course));
        }
        return Map.of(student != null ? student.getName() : "",data);
    }
}