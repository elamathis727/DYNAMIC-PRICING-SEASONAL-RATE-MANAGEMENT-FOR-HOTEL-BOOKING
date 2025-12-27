package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Payment;
import com.examly.springapp.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Payment> create(
            @RequestBody(required = false) Payment payment) {

        if (payment == null) {
            return ResponseEntity.badRequest().build();
        }

        return new ResponseEntity<>(
                paymentService.createPayment(payment),
                HttpStatus.CREATED);
    }
}
