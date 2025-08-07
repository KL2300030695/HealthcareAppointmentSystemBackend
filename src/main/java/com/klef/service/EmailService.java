package com.klef.service;


import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public void sendPasswordResetEmail(String to, String resetLink) throws MessagingException {
        Context context = new Context();
        context.setVariable("resetLink", resetLink);
        String emailContent = templateEngine.process("password-reset", context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setTo(to);
        helper.setSubject("Password Reset Request");
        helper.setText(emailContent, true);
        mailSender.send(message);
    }

    public void sendAppointmentConfirmation(String to, String patientName, String doctorName, 
                                          String appointmentDateTime) throws MessagingException {
        Context context = new Context();
        context.setVariable("patientName", patientName);
        context.setVariable("doctorName", doctorName);
        context.setVariable("appointmentDateTime", appointmentDateTime);
        String emailContent = templateEngine.process("appointment-confirmation", context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setTo(to);
        helper.setSubject("Appointment Confirmation");
        helper.setText(emailContent, true);
        mailSender.send(message);
    }

    public void sendAppointmentReminder(String to, String patientName, String doctorName, 
                                      String appointmentDateTime) throws MessagingException {
        Context context = new Context();
        context.setVariable("patientName", patientName);
        context.setVariable("doctorName", doctorName);
        context.setVariable("appointmentDateTime", appointmentDateTime);
        String emailContent = templateEngine.process("appointment-reminder", context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setTo(to);
        helper.setSubject("Appointment Reminder");
        helper.setText(emailContent, true);
        mailSender.send(message);
    }
} 