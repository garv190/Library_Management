package com.example.librarymngmnet.LibraryManagement.service;

import com.example.librarymngmnet.LibraryManagement.dto.request.CreateBookRequest;
import com.example.librarymngmnet.LibraryManagement.dto.response.CreateBookResponse;
import com.example.librarymngmnet.LibraryManagement.models.*;
import com.example.librarymngmnet.LibraryManagement.repository.authorrepo;
import com.example.librarymngmnet.LibraryManagement.repository.bookrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class bookservice {
    @Autowired
    private authorrepo authorrepo;

    @Autowired
    private bookrepo bookrepo;
    public ResponseEntity<?> create(CreateBookRequest createBookRequest) {
       try {
           UUID uuid = UUID.randomUUID();
           bookmodel book = new bookmodel();
           authormodel author = new authormodel();
           author.setName(createBookRequest.getAuthorname());
           author.setEmail(createBookRequest.getAuthoremail());

           authorrepo.save(author);
           book.setName(createBookRequest.getBookname());
           book.setCost(createBookRequest.getCost());
           book.setBooktype(createBookRequest.getBooktype());
           book.setAuthorId(author.getId());
           book.setBookNo(uuid.toString());
           bookrepo.save(book);
           List<bookmodel> books = new ArrayList<>();
           books.add(book);
           author.setBooks(books);
           authorrepo.save(author);
           CreateBookResponse createBookResponse = new CreateBookResponse();
           createBookResponse.setAuthormodel(author);
           createBookResponse.setBookmodel(book);
           return new ResponseEntity<>(createBookResponse,HttpStatus.CREATED);

       }catch (Exception e){
           return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
       }
    }
    public List<bookmodel> findBooks(bookFilterType bookFilterType , String value, operationType operationType) {
        switch (operationType){
            case EQUALS: {
                switch (bookFilterType) {
                    case BOOKNUMBER:
                        return bookrepo.findByBookNo(value);
                    case BOOKTYPE:
                        return bookrepo.findByBooktype(booktype.valueOf(value));
                    case AUTHORNAME: {
                        authormodel authormodel = authorrepo.findByName(value);
                        return authormodel.getBooks();
                    }
                    case COST:
                        return bookrepo.findByCost(Double.valueOf(value));
                }
            }

            case LESSTHAN: {
                switch (bookFilterType) {
                    case COST:
                        return bookrepo.findByCostLessThan(Double.valueOf(value));
                }
            }
            case GREATERTHAN: {
                switch (bookFilterType) {
                    case COST:
                        return bookrepo.findByCostGreaterThan(Double.valueOf(value));
                }
            }
            default: {
                return new ArrayList<>();
            }
        }
    }
    public bookmodel update(bookmodel bookmodel) {
        return bookrepo.save(bookmodel);
    }
}
