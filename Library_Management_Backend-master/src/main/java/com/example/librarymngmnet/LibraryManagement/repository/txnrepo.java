package com.example.librarymngmnet.LibraryManagement.repository;

import com.example.librarymngmnet.LibraryManagement.models.txnmodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface txnrepo extends JpaRepository<txnmodel,Integer> {
    txnmodel findByStudentidAndBookidOrderByCreatedAtDesc(Integer studentid, String bookid);
}
