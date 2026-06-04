package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.exception.TokenExpiredException;
import com.springboot.planthealth.domain.exception.TokenInvalidException;
import com.springboot.planthealth.domain.exception.UserNotFoundException;
import com.springboot.planthealth.domain.model.PasswordResetToken;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.repository.IPasswordResetTokenRepository;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.repository.IUserWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.OffsetDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class ResetPasswordUseCaseImpl {

    private final IPasswordResetTokenRepository tokenRepository;
    private final IUserReader userReader;
    private final IUserWriter userWriter;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void execute(String rawToken, String newPassword) {
        String hash = sha256(rawToken);
        PasswordResetToken token = tokenRepository.findByTokenHash(hash)
                .orElseThrow(() -> new TokenInvalidException("Token inválido"));

        if (token.isUsed()) throw new TokenInvalidException("Token ya utilizado");
        if (token.getExpiresAt().isBefore(OffsetDateTime.now())) throw new TokenExpiredException("Token expirado");

        User user = userReader.findById(token.getUserId())
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(OffsetDateTime.now());
        userWriter.save(user);

        token.setUsed(true);
        tokenRepository.save(token);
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
