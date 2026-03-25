
package com.example.studentapp.controller;

import org.springframework.web.bind.annotation.*;
import com.example.studentapp.model.Student;
import com.example.studentapp.exception.StudentNotFoundException;
import com.example.studentapp.exception.InvalidInputException;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if(id <= 0){
            throw new InvalidInputException("Student ID must be positive");
        }

        if(id != 101){
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return new Student(101,"Althaf","Computer Science");
    }
}
