package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.model.EmailVerificationToken;
import com.springboot.planthealth.domain.repository.IEmailVerificationTokenRepository;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.service.INotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.OffsetDateTime;
import java.util.HexFormat;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResendVerificationUseCaseImpl {

    private final IUserReader userReader;
    private final IEmailVerificationTokenRepository tokenRepository;
    private final INotificationService notificationService;

    @Transactional
    public void execute(String email) {
        userReader.findByEmail(email).ifPresent(user -> {
            if (!user.isEmailVerified()) {
                String rawToken = UUID.randomUUID().toString();
                EmailVerificationToken token = new EmailVerificationToken();
                token.setUserId(user.getId());
                token.setTokenHash(sha256(rawToken));
                token.setExpiresAt(OffsetDateTime.now().plusHours(24));
                token.setUsed(false);
                token.setCreatedAt(OffsetDateTime.now());
                tokenRepository.save(token);
                notificationService.sendVerificationEmail(email, rawToken);
            }
        });
    }

    private String sha256(String input) {
        try {
            return HexFormat.of().formatHex(
                    MessageDigest.getInstance("SHA-256").digest(input.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
