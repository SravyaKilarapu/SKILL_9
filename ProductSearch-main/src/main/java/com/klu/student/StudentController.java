package com.klu.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.exception.InvalidInputException;
import com.klu.exception.StudentNotFoundException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentRepo repo;

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        // triggers InvalidInputException
        if(!id.matches("\\d+")){
            throw new InvalidInputException("Student ID must be numeric");
        }

        Long studentId = Long.parseLong(id);

        return repo.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student ID "+id+" not found"));
    }
}