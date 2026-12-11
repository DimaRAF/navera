package com.navera.navera_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Value("${backend.origin}")
    private String ORIGIN;

    @Value("${spring.mail.username}")
    private String from;

    public void sendAccountCreationEmail(String to, String token) {
        String link = ORIGIN + "/auth/verify-email?token=" + token;
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("Welcome to Navera!");
        message.setText("Hi there,\n" +
                "Welcome to Navera!\n" +
                "\n" +
                "Your account has been successfully created, and you're now ready to explore learning roadmaps, track your progress, and discover the skills that align with your career goals.\n" +
                "\n" +
                "Your first step toward a clearer career path starts today. Let Navera help you discover the skills, knowledge, and experiences that bring you closer to your goals.\n" +
                "\n" +
                "Click the button below to get started:\n" +
                "\n" +
                link +
                "\n" +
                "If you did not create this account, please ignore this email or contact our support team.\n" +
                "\n" +
                "We’re excited to be part of your journey.\n" +
                "\n" +
                "Best regards,\n" +
                "The Navera Team");
        mailSender.send(message);
    }


    public void sendResetPasswordEmail(String to, String token) {
        String link = ORIGIN + "/auth/reset-password?token=" + token;
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("Rest Your Password!");
        message.setText("Hi there,\n" +
                "Please Rest your password using this link\n" +
                link +
                "\n" +
                "If you did not request to reset your password, please ignore this email or contact our support team.\n" +
                "\n" +
                "\n" +
                "Best regards,\n" +
                "The Navera Team");
        mailSender.send(message);
    }
}
