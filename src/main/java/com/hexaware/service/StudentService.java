package com.hexaware.service;

import com.hexaware.entity.Student;

public interface StudentService {
    Student createUser(Student spud);

    Student getStudentById(int id);
}