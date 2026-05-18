package com.registrationform.registrationform.controller;

import com.registrationform.registrationform.entity.Student;
import com.registrationform.registrationform.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")

public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }
}
