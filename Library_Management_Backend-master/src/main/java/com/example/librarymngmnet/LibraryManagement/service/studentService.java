package com.example.librarymngmnet.LibraryManagement.service;

import com.example.librarymngmnet.LibraryManagement.dto.request.CreateStudentRequest;
import com.example.librarymngmnet.LibraryManagement.models.*;
import com.example.librarymngmnet.LibraryManagement.repository.studentrepo;
import com.example.librarymngmnet.LibraryManagement.repository.userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class studentService {
    @Autowired
    private studentrepo studentrepo;
    @Autowired
    private userrepo userrepo;

    public studentmodel findStudent(studentFilterType studentFilter, String value, operationType operationtype) {
        switch (operationtype){
            case EQUALS:
                switch (studentFilter){
                    case EMAIL:
                        return studentrepo.findByEmail(value);
                    case CONTACT:
                        return studentrepo.findByContact(value);
                }
        }
        return null;
    }
    public ResponseEntity<?> create(CreateStudentRequest createStudentRequest) {
        try {
            studentmodel studentmodel = findStudent(studentFilterType.EMAIL, createStudentRequest.getStudentEmail(), operationType.EQUALS);
            if (studentmodel == null) {
                studentmodel = new studentmodel();
                studentmodel.setEmail(createStudentRequest.getStudentEmail());
                studentmodel.setContact(createStudentRequest.getStudentContact());
                studentmodel.setName(createStudentRequest.getStudentName());
                studentmodel.setAddress(createStudentRequest.getStudentAddress());
                studentmodel.setStudenttype(studenttype.ACTIVE);
                studentrepo.save(studentmodel);

                usermodel Usermodel = new usermodel();
                Usermodel.setStudentId(studentmodel.getId());
                Usermodel.setPassword(createStudentRequest.getStudentPassword());
                Usermodel.setUsername(createStudentRequest.getStudentEmail());
                userrepo.save(Usermodel);
                studentmodel.setUserid(Usermodel.getId());
                studentrepo.save(studentmodel);
                return new ResponseEntity<>(studentmodel, HttpStatus.CREATED);

            }
            return new ResponseEntity<>(studentmodel,HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
