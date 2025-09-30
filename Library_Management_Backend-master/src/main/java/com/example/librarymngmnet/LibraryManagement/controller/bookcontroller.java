package com.example.librarymngmnet.LibraryManagement.controller;

import com.example.librarymngmnet.LibraryManagement.dto.request.CreateBookRequest;
import com.example.librarymngmnet.LibraryManagement.service.bookservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
public class bookcontroller {

    @Autowired
    private bookservice bookservice;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody CreateBookRequest createBookRequest) {
        return bookservice.create(createBookRequest);
    }

}
