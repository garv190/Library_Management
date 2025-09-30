package com.example.librarymngmnet.LibraryManagement.dto.request;

import com.example.librarymngmnet.LibraryManagement.models.booktype;
import lombok.Data;

@Data
public class CreateBookRequest {
    private String bookname;
    private String authoremail;
    private String authorname;
    private Double cost;
    private booktype booktype;

}
