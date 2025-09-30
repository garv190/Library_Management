package com.example.librarymngmnet.LibraryManagement.dto.request;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class CreateTransctionRequest {
    private String studentContact;
    private String bookNo;
    private Integer paidAmount;

}
