package com.student.microservices.student_detail_service.service.impl;

import com.student.microservices.student_detail_service.repository.StudentRepository;
import com.student.microservices.student_detail_service.dto.StudentDto;
import com.student.microservices.student_detail_service.exception.ResourceNotFoundException;
import com.student.microservices.student_detail_service.model.Student;
import com.student.microservices.student_detail_service.rowmapper.StudentMapper;
import com.student.microservices.student_detail_service.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;

    @Override
    public StudentDto createStudentDetail(StudentDto studentDto) {
        Student student = StudentMapper.mapToStudent(studentDto);
        studentRepository.save(student);
        return StudentMapper.mapToStudentDto(student);
    }

    @Override
    public StudentDto getStudentDetailById(Long studentId) throws ResourceNotFoundException {
        Student student =null;
        student = studentRepository.findById(studentId).
                orElseThrow(() ->
                        new ResourceNotFoundException("No Student exists with the given studentId : " + studentId));
        return StudentMapper.mapToStudentDto(student);
    }

    @Override
    public List<StudentDto> getAllStudentDetail() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(StudentMapper::mapToStudentDto).collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudentDetailById(Long id , StudentDto updatedStudent) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No Student Matching with the given id : " + id));

        student.setName(updatedStudent.getName());
        student.setGrade(updatedStudent.getGrade());
        student.setRollNumber(updatedStudent.getRollNumber());
        Student savedStudent = studentRepository.save(student);

        return StudentMapper.mapToStudentDto(savedStudent);
    }

    @Override
    public void deleteStudentDetailById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No Student Matching with the given Id : " + id));
        studentRepository.deleteById(id);
    }
}
