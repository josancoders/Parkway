package com.example.parking_system.service;

import com.example.parking_system.entity.ModeOfPayment;
import com.example.parking_system.repository.ModeOfPaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeOfPaymentService {

    private final ModeOfPaymentRepository modeOfPaymentRepository;

    public ModeOfPaymentService(ModeOfPaymentRepository modeOfPaymentRepository) {
        this.modeOfPaymentRepository = modeOfPaymentRepository;
    }

    public ModeOfPayment createPayment(ModeOfPayment payment) {
        return modeOfPaymentRepository.save(payment);
    }

    public List<ModeOfPayment> getAllPayments() {
        return modeOfPaymentRepository.findAll();
    }

    public ModeOfPayment getPaymentById(Long id) {
        return modeOfPaymentRepository.findById(id).orElse(null);
    }
}
