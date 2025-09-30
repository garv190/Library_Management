package com.example.librarymngmnet.LibraryManagement.repository;

import com.example.librarymngmnet.LibraryManagement.models.authormodel;
import com.example.librarymngmnet.LibraryManagement.models.bookmodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface authorrepo extends JpaRepository<authormodel, Integer> {
    authormodel findByName(String authorName);

}
