package com.example.librarymngmnet.LibraryManagement.repository;

import com.example.librarymngmnet.LibraryManagement.models.bookmodel;
import com.example.librarymngmnet.LibraryManagement.models.booktype;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface bookrepo extends JpaRepository<bookmodel, Integer> {
    List<bookmodel> findByBookNo(String bookNo);


    List<bookmodel> findByCost(Double cost);
    List<bookmodel> findByBooktype(booktype booktype);
    List<bookmodel> findByCostGreaterThan(Double cost);
    List<bookmodel> findByCostLessThan(Double cost);


}
