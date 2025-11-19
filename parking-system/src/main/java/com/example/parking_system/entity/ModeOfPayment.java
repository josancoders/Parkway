package com.example.parking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "mode_of_payment")
public class ModeOfPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private String paymentType;
    private String details;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
