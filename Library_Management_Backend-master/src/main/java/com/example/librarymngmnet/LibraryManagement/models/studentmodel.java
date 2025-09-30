package com.example.librarymngmnet.LibraryManagement.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class studentmodel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;
    private String contact;
    @Column(unique = true,nullable = false)
    private String email;
    @CreationTimestamp
    private LocalDate creationDate;
    @UpdateTimestamp
    private LocalDate updateDate;
    @OneToMany
    private List<bookmodel> books;
    private studenttype studenttype;
//    @OneToOne
//    @JoinColumn
//    private usermodel usermodel;
    private Integer userid;
}
