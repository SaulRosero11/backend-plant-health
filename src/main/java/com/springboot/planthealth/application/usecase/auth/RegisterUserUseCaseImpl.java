package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.enums.AccountStatus;
import com.springboot.planthealth.domain.exception.EmailAlreadyExistsException;
import com.springboot.planthealth.domain.model.EmailVerificationToken;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;
import com.springboot.planthealth.domain.repository.IEmailVerificationTokenRepository;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.repository.IUserWriter;
import com.springboot.planthealth.domain.service.INotificationService;
import com.springboot.planthealth.presentation.dto.response.RegisterResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.OffsetDateTime;
import java.util.HexFormat;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegisterUserUseCaseImpl implements IRegisterUserUseCase {

    private final IUserReader userReader;
    private final IUserWriter userWriter;
    private final IEmailVerificationTokenRepository tokenRepository;
    private final INotificationService notificationService;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public RegisterResponse execute(String fullName, String email, String password) {
        if (userReader.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("El correo ya está registrado");
        }

        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setAccountStatus(AccountStatus.PENDING_VERIFICATION);
        user.setEmailVerified(false);
        user.setOnboardingCompleted(false);
        user.setCreatedAt(OffsetDateTime.now());
        user.setUpdatedAt(OffsetDateTime.now());
        User saved = userWriter.save(user);

        UserProfile profile = new UserProfile();
        profile.setUserId(saved.getId());
        profile.setFullName(fullName);
        profile.setUpdatedAt(OffsetDateTime.now());
        userWriter.saveProfile(profile);

        String rawToken = UUID.randomUUID().toString();
        String tokenHash = sha256(rawToken);

        EmailVerificationToken verToken = new EmailVerificationToken();
        verToken.setUserId(saved.getId());
        verToken.setTokenHash(tokenHash);
        verToken.setExpiresAt(OffsetDateTime.now().plusHours(24));
        verToken.setUsed(false);
        verToken.setCreatedAt(OffsetDateTime.now());
        tokenRepository.save(verToken);

        notificationService.sendVerificationEmail(email, rawToken);

        return new RegisterResponse(saved.getId(), "PENDING_VERIFICATION");
    }

    private String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("SHA-256 not available", e);
        }
    }
}
