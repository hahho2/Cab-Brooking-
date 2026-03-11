package com.cabbooking.controller;

import com.cabbooking.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create-intent/{rideId}")
    public ResponseEntity<String> createPaymentIntent(@PathVariable Long rideId) throws Exception {
        return ResponseEntity.ok(paymentService.createPaymentIntent(rideId));
    }
}
