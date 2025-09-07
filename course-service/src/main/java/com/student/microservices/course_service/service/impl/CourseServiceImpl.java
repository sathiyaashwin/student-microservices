package com.student.microservices.course_service.service.impl;

import com.student.microservices.course_service.client.StudentClient;
import com.student.microservices.course_service.dto.CourseDto;
import com.student.microservices.course_service.dto.StudentDto;
import com.student.microservices.course_service.entity.Course;
import com.student.microservices.course_service.mapper.CourseMapper;
import com.student.microservices.course_service.repository.CourseRepository;
import com.student.microservices.course_service.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentClient studentClient;
    private final CourseMapper courseMapper;

    @Override
    public CourseDto createCourse(CourseDto dto) {
        Course course = courseMapper.toEntity(dto);
        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }

    @Override
    public CourseDto getCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // ✅ Fetch student details from Student Service
        StudentDto student = studentClient.getStudentById(course.getStudentId());

        CourseDto dto = courseMapper.toDto(course);
        dto.setStudentId(student.getId()); // enrich if needed
        return dto;
    }

    @Override
    public List<CourseDto> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(courseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CourseDto getCourseByStudentId(Long id) {
        return courseMapper.toDto(courseRepository.findByStudentId(id));
    }
}
