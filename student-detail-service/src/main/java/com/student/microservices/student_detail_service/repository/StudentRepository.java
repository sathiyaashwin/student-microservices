package com.student.microservices.student_detail_service.repository;

import com.student.microservices.student_detail_service.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
