package com.klef.service;


import com.klef.model.Appointment;
import com.klef.model.AppointmentStatus;
import com.klef.model.User;
import com.klef.repository.AppointmentRepository;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private EmailService emailService;

    @Transactional
    public Appointment createAppointment(Appointment appointment) throws MessagingException {
        appointment.setStatus(AppointmentStatus.PENDING);
        Appointment savedAppointment = appointmentRepository.save(appointment);

        // Send confirmation email
        emailService.sendAppointmentConfirmation(
            appointment.getPatient().getEmail(),
            appointment.getPatient().getName(),
            appointment.getDoctor().getName(),
            appointment.getAppointmentDateTime().toString()
        );

        return savedAppointment;
    }

    @Transactional
    public Appointment updateAppointmentStatus(Long appointmentId, AppointmentStatus status) throws MessagingException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
            .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(status);
        Appointment updatedAppointment = appointmentRepository.save(appointment);

        // Send status update email
        emailService.sendAppointmentConfirmation(
            appointment.getPatient().getEmail(),
            appointment.getPatient().getName(),
            appointment.getDoctor().getName(),
            appointment.getAppointmentDateTime().toString()
        );

        return updatedAppointment;
    }

    public List<Appointment> getPatientAppointments(User patient) {
        return appointmentRepository.findByPatientOrderByAppointmentDateTimeDesc(patient);
    }

    public List<Appointment> getDoctorAppointments(User doctor) {
        return appointmentRepository.findByDoctorOrderByAppointmentDateTimeDesc(doctor);
    }

    public List<Appointment> getUpcomingAppointments(User user) {
        LocalDateTime now = LocalDateTime.now();
        if (user.getType().equals("DOCTOR")) {
            return appointmentRepository.findByDoctorAndAppointmentDateTimeAfterOrderByAppointmentDateTimeAsc(
                user, now);
        } else {
            return appointmentRepository.findByPatientAndAppointmentDateTimeAfterOrderByAppointmentDateTimeAsc(
                user, now);
        }
    }
} 