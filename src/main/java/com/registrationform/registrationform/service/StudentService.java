package com.registrationform.registrationform.service;

import com.registrationform.registrationform.entity.Student;
import com.registrationform.registrationform.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }
}