package com.learn.springsecurity.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    @Column
    private String name;

    @Column
    private String personalEmail;

    @Column
    private String officialEmail;

    @Column
    private String mobileNumber;

    @Column
    private String username;  // Impt for jwt token

    @Column
    private String password;  // Impt for jwt token

    // Note : Will take it as comma separated string
    @Column
    private String roles;  // Impt for jwt token


    @Column
    private String DOB; // Date of Birth

    @Column
    private String DOJ; // Date of Joining

    @Column
    private String LWD; // Date of Resignation  or Last Working Day


    // audit columns
    @Column
    private String comments;
    @Column
    private String internalComments;
    @Column
    private String lastModified;
    @Column
    private String lastUpdatedBy;


    /*
    emergency person name & contact number
    Emp Id -- just used empid with some prefix
    Reporting manager
    Designation of the emp

     */

}
