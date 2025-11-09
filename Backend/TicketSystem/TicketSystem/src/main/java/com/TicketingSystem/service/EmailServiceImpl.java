package com.TicketingSystem.service;

import org.springframework.mail.SimpleMailMessage;


import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.TicketingSystem.serviceinterface.EmailService;

@Service
public class EmailServiceImpl implements EmailService{
	private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendTicketNotification(String to, String subject, String body) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);
            mailSender.send(msg);
        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
        }
    }

}
