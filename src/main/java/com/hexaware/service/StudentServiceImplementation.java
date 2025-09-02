package com.hexaware.service;

import com.hexaware.repository.StudentRepository;
import com.hexaware.entity.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImplementation implements  StudentService{
    private StudentRepository studentRepo;

    public StudentServiceImplementation(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }
    @Override
    public Student createUser(Student stud) {
        return studentRepo.save(stud);
    }

    @Override
    public Student getStudentById(int id) {
        return null;
    }

}