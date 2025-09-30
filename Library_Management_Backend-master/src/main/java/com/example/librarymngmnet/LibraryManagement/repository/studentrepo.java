package com.example.librarymngmnet.LibraryManagement.repository;

import com.example.librarymngmnet.LibraryManagement.models.studentmodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentrepo extends JpaRepository<studentmodel,Integer> {
    studentmodel findByEmail(String email);
    studentmodel findByContact(String contact);
}
