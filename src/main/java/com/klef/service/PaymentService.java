package com.klef.service;

import com.klef.model.*;
import com.klef.repository.PaymentRepository;
import com.klef.repository.AppointmentRepository;
import com.klef.repository.UserRepository;
import com.klef.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private EmailService emailService;

    @Transactional
    public Payment processPayment(Long appointmentId, PaymentMethod paymentMethod, String paymentDetails) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
            .orElseThrow(() -> new RuntimeException("Appointment not found"));

        // Create payment record
        Payment payment = new Payment();
        payment.setAppointment(appointment);
        payment.setAmount(appointment.getDoctor().getFees());
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentDetails(paymentDetails);
        payment.setStatus(PaymentStatus.PENDING);

        // Process payment based on method
        try {
            switch (paymentMethod) {
                case CREDIT_CARD:
                    processCreditCardPayment(payment);
                    break;
                case UPI:
                    processUPIPayment(payment);
                    break;
                case NET_BANKING:
                    processNetBankingPayment(payment);
                    break;
                default:
                    throw new RuntimeException("Unsupported payment method");
            }

            // Update appointment status
            appointment.setStatus(AppointmentStatus.CONFIRMED);
            appointmentRepository.save(appointment);

            // Send confirmation email
            emailService.sendAppointmentConfirmation(
                appointment.getPatient().getEmail(),
                appointment.getPatient().getName(),
                appointment.getDoctor().getName(),
                appointment.getAppointmentDateTime().toString()
            );

            return paymentRepository.save(payment);
        } catch (Exception e) {
            payment.setStatus(PaymentStatus.FAILED);
            paymentRepository.save(payment);
            throw new RuntimeException("Payment processing failed: " + e.getMessage());
        }
    }

    private void processCreditCardPayment(Payment payment) {
        // TODO: Integrate with actual credit card payment gateway
        // For now, simulate successful payment
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setTransactionId("CC-" + System.currentTimeMillis());
    }

    private void processUPIPayment(Payment payment) {
        // TODO: Integrate with UPI payment gateway
        // For now, simulate successful payment
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setTransactionId("UPI-" + System.currentTimeMillis());
    }

    private void processNetBankingPayment(Payment payment) {
        // TODO: Integrate with net banking payment gateway
        // For now, simulate successful payment
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setTransactionId("NB-" + System.currentTimeMillis());
    }

    public List<Payment> getAppointmentPayments(Appointment appointment) {
        return paymentRepository.findByAppointmentOrderByCreatedAtDesc(appointment);
    }

    @Transactional
    public Payment refundPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() != PaymentStatus.COMPLETED) {
            throw new RuntimeException("Only completed payments can be refunded");
        }

        // TODO: Integrate with actual refund processing
        // For now, simulate successful refund
        payment.setStatus(PaymentStatus.REFUNDED);
        return paymentRepository.save(payment);
    }
} 
