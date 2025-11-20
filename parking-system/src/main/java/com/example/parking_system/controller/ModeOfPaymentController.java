package com.example.parking_system.controller;

import com.example.parking_system.entity.ModeOfPayment;
import com.example.parking_system.service.ModeOfPaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class ModeOfPaymentController {

    private final ModeOfPaymentService modeOfPaymentService;

    public ModeOfPaymentController(ModeOfPaymentService modeOfPaymentService) {
        this.modeOfPaymentService = modeOfPaymentService;
    }

    @PostMapping
    public ModeOfPayment createPayment(@RequestBody ModeOfPayment payment) {
        return modeOfPaymentService.createPayment(payment);
    }

    @GetMapping
    public List<ModeOfPayment> getAllPayments() {
        return modeOfPaymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public ModeOfPayment getPaymentById(@PathVariable Long id) {
        return modeOfPaymentService.getPaymentById(id);
    }
}
