package com.example.librarymngmnet.LibraryManagement.repository;

import com.example.librarymngmnet.LibraryManagement.models.usermodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userrepo extends JpaRepository<usermodel,Integer> {
}
