package com.student.microservices.student_detail_service.rowmapper;

import com.student.microservices.student_detail_service.dto.StudentDto;
import com.student.microservices.student_detail_service.model.Student;

public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student){
        return new StudentDto(
                student.getId(),
                student.getName(),
                student.getGrade(),
                student.getRollNumber()
        );
    }

    public static Student mapToStudent(StudentDto studentDto){
        return new Student(
                studentDto.getId(),
                studentDto.getName(),
                studentDto.getGrade(),
                studentDto.getRollNumber()
        );
    }
}