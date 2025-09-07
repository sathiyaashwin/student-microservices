package com.student.microservices.student_detail_service.service;

import com.student.microservices.student_detail_service.dto.StudentDto;

import java.util.List;

public interface StudentService {

    StudentDto createStudentDetail(StudentDto studentDto);

    StudentDto getStudentDetailById(Long id);

    List<StudentDto> getAllStudentDetail();

    StudentDto updateStudentDetailById(Long id , StudentDto studentDto);

    void deleteStudentDetailById(Long id);
}
