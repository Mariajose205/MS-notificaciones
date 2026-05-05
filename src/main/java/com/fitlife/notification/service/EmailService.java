package com.fitlife.notification.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    private final JavaMailSender mailSender;
    
    @Autowired
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    
    public void enviarEmail(String destinatario, String asunto, String mensaje) {
        logger.info("Enviando email a: {} con asunto: {}", destinatario, asunto);
        
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(destinatario);
            mailMessage.setSubject(asunto);
            mailMessage.setText(mensaje);
            mailMessage.setFrom("noreply@fitlife.com");
            
            mailSender.send(mailMessage);
            
            logger.info("Email enviado exitosamente a: {}", destinatario);
        } catch (Exception e) {
            logger.error("Error al enviar email a: {}", destinatario, e);
            throw new RuntimeException("Error al enviar email: " + e.getMessage(), e);
        }
    }
}
