package com.example.parking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String membershipStatus;
    private String address;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
