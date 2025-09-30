package com.example.librarymngmnet.LibraryManagement.service;

import com.example.librarymngmnet.LibraryManagement.dto.request.CreateTransctionRequest;
import com.example.librarymngmnet.LibraryManagement.dto.response.CreateTxnResponse;
import com.example.librarymngmnet.LibraryManagement.models.*;
import com.example.librarymngmnet.LibraryManagement.repository.txnrepo;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class txnservice {
    @Autowired
    private studentService studentService;
    @Autowired
    private bookservice bookService;
    @Autowired
    private txnrepo txnrepo;

    @Value("${studentmodel.valid.days}")
    private String validDays;

    public String create(CreateTransctionRequest createTransctionRequest) {
        try {
            studentmodel studentmodel = studentService.findStudent(studentFilterType.CONTACT, createTransctionRequest.getStudentContact(), operationType.EQUALS);
            bookmodel bookmodel1 = bookService.findBooks(bookFilterType.BOOKNUMBER, createTransctionRequest.getBookNo(), operationType.EQUALS).get(0);
            bookmodel1.setStudentId(studentmodel.getId());
            bookService.update(bookmodel1);
            txnmodel txnmodel = new txnmodel();
            txnmodel.setPaidcost(createTransctionRequest.getPaidAmount());
            txnmodel.setBookid(String.valueOf(bookmodel1.getId()));
            txnmodel.setTxnid(UUID.randomUUID().toString());
            txnmodel.setStudentid(studentmodel.getId());
            txnrepo.save(txnmodel);

            return txnmodel.getTxnid();
        } catch (Exception e) {
            e.printStackTrace();
            return e.getMessage();
        }
    }

    public ResponseEntity<?> returnBook(CreateTransctionRequest createTransctionRequest) {
        try{
            studentmodel studentmodel = studentService.findStudent(studentFilterType.CONTACT, createTransctionRequest.getStudentContact(), operationType.EQUALS);
            bookmodel bookmodel1 = bookService.findBooks(bookFilterType.BOOKNUMBER, createTransctionRequest.getBookNo(), operationType.EQUALS).get(0);
            txnmodel txnmodel = txnrepo.findByStudentidAndBookidOrderByCreatedAtDesc(studentmodel.getId(), String.valueOf(bookmodel1.getId()));
            txnmodel.setPaidcost(settlementAmount(txnmodel));
            txnrepo.save(txnmodel);
            bookmodel1.setStudentId(null);
            bookService.update(bookmodel1);
            CreateTxnResponse createTxnResponse = new CreateTxnResponse();
            createTxnResponse.setSettlementamount(settlementAmount(txnmodel));
            createTxnResponse.setTxnid(txnmodel.getTxnid());
            return new ResponseEntity<>(createTxnResponse,HttpStatus.OK);
        }

        catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private int settlementAmount(txnmodel txnmodel) {
        Long issueTime = txnmodel.getCreationDate().getTime();
        Long returnTime = System.currentTimeMillis();
        Long difference = returnTime - issueTime;
        int daysPassed=(int)(TimeUnit.DAYS.convert(difference, TimeUnit.MILLISECONDS));
        if(daysPassed>Integer.parseInt(validDays)){
            return txnmodel.getPaidcost()-((daysPassed-Integer.parseInt(validDays))*2);
        }
        return txnmodel.getPaidcost();
    }
}
