package com.example.parking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffId;

    private Double rate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
