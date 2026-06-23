/*package com.example.registration_demo.email_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailService {
@Autowired
    private JavaMailSender mailSender;

    public void sendRegistrationEmail(String toEmail, String userName) {
        SimpleMailMessage message = new SimpleMailMessage();
        
        message.setFrom("your-email@gmail.com");
        message.setTo(toEmail); // The email address the user typed in the form
        message.setSubject("Welcome to The Cool Bar!");
        message.setText("Hi " + userName + ",\n\nThank you for registering with us. " +
                        "We are excited to serve you the best Faloodas in town!");

        mailSender.send(message);
    }*/
   

