package com.example.parking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "parking_lot")
public class ParkingLot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lotId;

    private String location;
    private Integer capacity;
    private String status;

    @ManyToOne
    @JoinColumn(name = "staff_id")
    private Staff staff;
}
