package com.example.librarymngmnet.LibraryManagement.controller;

import com.example.librarymngmnet.LibraryManagement.dto.request.CreateStudentRequest;
import com.example.librarymngmnet.LibraryManagement.models.operationType;
import com.example.librarymngmnet.LibraryManagement.models.studentmodel;
import com.example.librarymngmnet.LibraryManagement.service.studentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private studentService studentservice;

    @PostMapping("/create")
    public ResponseEntity<?> createStudent(@RequestBody CreateStudentRequest createStudentRequest) {
        return studentservice.create(createStudentRequest);
    }

}
