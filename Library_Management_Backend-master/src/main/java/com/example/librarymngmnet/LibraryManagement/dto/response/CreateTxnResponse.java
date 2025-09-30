package com.example.librarymngmnet.LibraryManagement.dto.response;

import lombok.Data;

@Data
public class CreateTxnResponse {
    private String txnid;
    private int settlementamount;
}
