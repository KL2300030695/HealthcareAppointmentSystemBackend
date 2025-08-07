package com.klef.controller;


import com.klef.model.Appointment;
import com.klef.model.AppointmentStatus;
import com.klef.model.User;
import com.klef.service.AppointmentService;
import com.klef.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:5173/")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<?> createAppointment(@RequestBody Appointment appointment, Authentication authentication) {
        try {
            User currentUser = userService.getCurrentUser(authentication);
            appointment.setPatient(currentUser);
            Appointment createdAppointment = appointmentService.createAppointment(appointment);
            return ResponseEntity.ok(createdAppointment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateAppointmentStatus(
            @PathVariable Long id,
            @RequestParam AppointmentStatus status,
            Authentication authentication) {
        try {
            User currentUser = userService.getCurrentUser(authentication);
            Appointment updatedAppointment = appointmentService.updateAppointmentStatus(id, status);
            return ResponseEntity.ok(updatedAppointment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/patient")
    public ResponseEntity<?> getPatientAppointments(Authentication authentication) {
        try {
            User currentUser = userService.getCurrentUser(authentication);
            List<Appointment> appointments = appointmentService.getPatientAppointments(currentUser);
            return ResponseEntity.ok(appointments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/doctor")
    public ResponseEntity<?> getDoctorAppointments(Authentication authentication) {
        try {
            User currentUser = userService.getCurrentUser(authentication);
            List<Appointment> appointments = appointmentService.getDoctorAppointments(currentUser);
            return ResponseEntity.ok(appointments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/upcoming")
    public ResponseEntity<?> getUpcomingAppointments(Authentication authentication) {
        try {
            User currentUser = userService.getCurrentUser(authentication);
            List<Appointment> appointments = appointmentService.getUpcomingAppointments(currentUser);
            return ResponseEntity.ok(appointments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
} 