package com.hexaware.controller;

import com.hexaware.entity.Student;
import com.hexaware.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")  // better use "/student"
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST -> Create Student
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student stud) {
        Student savedStudent = studentService.createUser(stud);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // (Optional) GET -> Fetch Student by Id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        Student student = studentService.getStudentById(id);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }
}
