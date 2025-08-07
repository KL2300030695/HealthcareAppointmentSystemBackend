package com.klef.repository;

import com.klef.model.Payment;
import com.klef.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByAppointment(Appointment appointment);
    List<Payment> findByAppointmentOrderByCreatedAtDesc(Appointment appointment);
} 