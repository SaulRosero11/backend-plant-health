package com.springboot.planthealth.infrastructure.email;

import com.springboot.planthealth.domain.service.INotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JavaMailNotificationService implements INotificationService {

    private final JavaMailSender mailSender;

    @Value("${app.base-url}")
    private String baseUrl;

    @Value("${spring.mail.username}")
    private String fromAddress;

    @Override
    public void sendVerificationEmail(String to, String token) {
        String link = baseUrl + "/api/v1/auth/verify-email?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(to);
        message.setSubject("Plant Health — Verifica tu correo electrónico");
        message.setText("Hola,\n\nVerifica tu cuenta haciendo clic en el siguiente enlace:\n\n"
                + link + "\n\nEl enlace expira en 24 horas.\n\nSi no creaste esta cuenta, ignora este correo.");
        mailSender.send(message);
    }

    @Override
    public void sendPasswordResetEmail(String to, String token) {
        String link = baseUrl + "/reset-password?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(to);
        message.setSubject("Plant Health — Recupera tu contraseña");
        message.setText("Hola,\n\nHaz clic en el siguiente enlace para restablecer tu contraseña:\n\n"
                + link + "\n\nEl enlace expira en 1 hora.\n\nSi no solicitaste esto, ignora este correo.");
        mailSender.send(message);
    }
}
