package com.example.entity;

import com.example.request.CreatStudentRequest;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
@Entity
@Table(name = "student")
public class Student {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @OneToOne
    @JoinColumn(name ="address_id")
    private Address address;

    @OneToMany(mappedBy = "student")
    private List<Subject> LearningSubjects;

    @Transient
    private String fullName;

    public Student(CreatStudentRequest creatStudentRequest) {
        this.firstName = creatStudentRequest.getFirstName();
        this.lastName = creatStudentRequest.getLastName();
        this.email = creatStudentRequest.getEmail();
//        this.fullName = creatStudentRequest.getFirstName() + " " + creatStudentRequest.getLastName();
    }
}
