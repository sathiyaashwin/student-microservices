package com.student.microservices.student_detail_service.controller;

import com.student.microservices.student_detail_service.dto.StudentDto;
import com.student.microservices.student_detail_service.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/studentDetails/v1")
public class StudentController {

    private StudentService studentService;

    // API To Add New Student Details
    @PostMapping()
    public ResponseEntity<StudentDto> createStudentDetails(@RequestBody StudentDto studentDto){
        StudentDto savedStudent = studentService.createStudentDetail(studentDto);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // API To Find Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentDetailById(@PathVariable("id") Long id){
        StudentDto studentDto = studentService.getStudentDetailById(id);
        return ResponseEntity.ok(studentDto);
    }

    // API To Find All Student Details
    @GetMapping()
    public ResponseEntity<List<StudentDto>> getAllStudentDetails(){
        List<StudentDto> studentDto = studentService.getAllStudentDetail();
        return ResponseEntity.ok(studentDto);
    }

    @GetMapping("/getAllDetails")
    public ResponseEntity<List<StudentDto>> getAllStudentDetailsStudents(){
        List<StudentDto> studentDto = studentService.getAllStudentDetail();
        return ResponseEntity.ok(studentDto);
    }

    // API To Update Student Details By ID
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentDetailById(@PathVariable("id") Long id, @RequestBody StudentDto studentDto){
        StudentDto updatedStudent = studentService.updateStudentDetailById(id,studentDto);
        return ResponseEntity.ok(updatedStudent);
    }

    // API To Delete Student Details By ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentDetailById(@PathVariable("id") Long id){
        studentService.deleteStudentDetailById(id);
        return ResponseEntity.ok("Your Noo Longer Our Problem Number " + id);
    }
}
