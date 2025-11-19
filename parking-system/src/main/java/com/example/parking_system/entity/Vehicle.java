package com.example.parking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    @Column(nullable = false, unique = true)
    private String plateNo;

    private String model;
    private String type;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
