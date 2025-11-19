package com.example.parking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String fname;
    private String mname;
    private String lname;

    @Column(unique = true)
    private String email;

    private String password;
    private int age;
}
