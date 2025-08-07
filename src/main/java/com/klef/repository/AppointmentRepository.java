package com.klef.repository;

import com.klef.model.Appointment;
import com.klef.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatientOrderByAppointmentDateTimeDesc(User patient);
    List<Appointment> findByDoctorOrderByAppointmentDateTimeDesc(User doctor);
    List<Appointment> findByPatientAndAppointmentDateTimeAfterOrderByAppointmentDateTimeAsc(User patient, LocalDateTime dateTime);
    List<Appointment> findByDoctorAndAppointmentDateTimeAfterOrderByAppointmentDateTimeAsc(User doctor, LocalDateTime dateTime);
} 