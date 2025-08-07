package com.klef.controller;


import com.klef.model.Payment;
import com.klef.model.PaymentMethod;
import com.klef.service.PaymentService;
import com.klef.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:5173/")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @Autowired
    private UserService userService;

    @PostMapping("/appointment/{appointmentId}")
    public ResponseEntity<?> processPayment(
            @PathVariable Long appointmentId,
            @RequestBody Map<String, String> paymentRequest,
            Authentication authentication) {
        try {
            PaymentMethod paymentMethod = PaymentMethod.valueOf(paymentRequest.get("paymentMethod").toUpperCase());
            String paymentDetails = paymentRequest.get("paymentDetails");

            Payment payment = paymentService.processPayment(appointmentId, paymentMethod, paymentDetails);
            return ResponseEntity.ok(payment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<?> getAppointmentPayments(
            @PathVariable Long appointmentId,
            Authentication authentication) {
        try {
            List<Payment> payments = paymentService.getAppointmentPayments(appointmentId);
            return ResponseEntity.ok(payments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{paymentId}/refund")
    public ResponseEntity<?> refundPayment(
            @PathVariable Long paymentId,
            Authentication authentication) {
        try {
            Payment refundedPayment = paymentService.refundPayment(paymentId);
            return ResponseEntity.ok(refundedPayment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/doctor/earnings")
    public ResponseEntity<?> getDoctorEarnings(
            @RequestParam(required = false) String period,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year,
            Authentication authentication
    ) {
        try {
            String email = authentication.getName();
            Map<String, Object> earnings = paymentService.getDoctorEarnings(email, period, month, year);
            return ResponseEntity.ok(earnings);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Failed to fetch earnings data: " + e.getMessage());
        }
    }
} 