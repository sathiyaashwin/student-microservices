package com.student.microservices.course_service.repository;

import com.student.microservices.course_service.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Course findByStudentId(Long id);
}
