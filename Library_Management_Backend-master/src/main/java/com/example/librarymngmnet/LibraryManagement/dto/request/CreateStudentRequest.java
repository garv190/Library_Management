package com.example.librarymngmnet.LibraryManagement.dto.request;

import lombok.Data;

@Data
public class CreateStudentRequest {
    private String studentName;
    private String studentPassword;
    private String studentEmail;
    private String studentContact;
    private String studentAddress;

}
