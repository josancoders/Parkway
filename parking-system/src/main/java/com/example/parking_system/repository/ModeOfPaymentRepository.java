package com.example.parking_system.repository;

import com.example.parking_system.entity.ModeOfPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModeOfPaymentRepository extends JpaRepository<ModeOfPayment, Long> {
}
