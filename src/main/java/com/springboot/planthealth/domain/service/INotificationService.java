package com.springboot.planthealth.domain.service;

public interface INotificationService {
    void sendVerificationEmail(String to, String token);
    void sendPasswordResetEmail(String to, String token);
}
