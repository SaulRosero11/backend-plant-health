package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.enums.AccountStatus;
import com.springboot.planthealth.domain.exception.TokenExpiredException;
import com.springboot.planthealth.domain.exception.TokenInvalidException;
import com.springboot.planthealth.domain.exception.UserNotFoundException;
import com.springboot.planthealth.domain.model.EmailVerificationToken;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.repository.IEmailVerificationTokenRepository;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.repository.IUserWriter;
import com.springboot.planthealth.presentation.dto.response.VerifyEmailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.OffsetDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class VerifyEmailUseCaseImpl implements IVerifyEmailUseCase {

    private final IEmailVerificationTokenRepository tokenRepository;
    private final IUserReader userReader;
    private final IUserWriter userWriter;

    @Override
    @Transactional
    public VerifyEmailResponse execute(String token) {
        String hash = sha256(token);

        EmailVerificationToken verToken = tokenRepository.findByTokenHash(hash)
                .orElseThrow(() -> new TokenInvalidException("Token inválido o ya usado"));

        if (verToken.isUsed()) {
            throw new TokenInvalidException("Token ya utilizado");
        }
        if (verToken.getExpiresAt().isBefore(OffsetDateTime.now())) {
            throw new TokenExpiredException("El token de verificación ha expirado");
        }

        User user = userReader.findById(verToken.getUserId())
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));

        user.setEmailVerified(true);
        user.setAccountStatus(AccountStatus.ACTIVE);
        user.setUpdatedAt(OffsetDateTime.now());
        userWriter.save(user);

        verToken.setUsed(true);
        tokenRepository.save(verToken);

        return new VerifyEmailResponse(true);
    }

    private String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(md.digest(input.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
