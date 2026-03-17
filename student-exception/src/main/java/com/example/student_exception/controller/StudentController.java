package com.example.student_exception.controller;

import com.example.student_exception.exception.StudentNotFoundException;
import com.example.student_exception.exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }

        if (studentId != 1) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return "Student Found: ID = " + studentId + ", Name = Sushma";
    }
}