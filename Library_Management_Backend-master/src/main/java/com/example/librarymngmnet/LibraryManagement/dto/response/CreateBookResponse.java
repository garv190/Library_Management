package com.example.librarymngmnet.LibraryManagement.dto.response;

import com.example.librarymngmnet.LibraryManagement.models.authormodel;
import com.example.librarymngmnet.LibraryManagement.models.bookmodel;
import lombok.Data;

@Data

public class CreateBookResponse {
    private bookmodel bookmodel;
    private authormodel authormodel;

}
