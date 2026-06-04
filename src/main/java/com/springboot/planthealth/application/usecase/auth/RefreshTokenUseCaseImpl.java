package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.exception.TokenExpiredException;
import com.springboot.planthealth.domain.exception.TokenInvalidException;
import com.springboot.planthealth.domain.exception.UserNotFoundException;
import com.springboot.planthealth.domain.model.RefreshToken;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.repository.IRefreshTokenRepository;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.OffsetDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class RefreshTokenUseCaseImpl implements IRefreshTokenUseCase {

    private final IRefreshTokenRepository tokenRepository;
    private final IUserReader userReader;
    private final JwtService jwtService;

    @Value("${app.jwt.refresh-expiration-ms}")
    private long refreshExpirationMs;

    @Override
    @Transactional
    public TokenPair execute(String rawRefreshToken) {
        String hash = sha256(rawRefreshToken);

        RefreshToken rt = tokenRepository.findByTokenHash(hash)
                .orElseThrow(() -> new TokenInvalidException("Refresh token inválido"));

        if (rt.isRevoked()) {
            throw new TokenInvalidException("Refresh token revocado");
        }
        if (rt.getExpiresAt().isBefore(OffsetDateTime.now())) {
            throw new TokenExpiredException("Refresh token expirado");
        }

        tokenRepository.revokeByTokenHash(hash);

        User user = userReader.findById(rt.getUserId())
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));

        String newAccessToken = jwtService.generateAccessToken(user);
        String newRawRefresh = jwtService.generateRefreshToken();

        RefreshToken newRt = new RefreshToken();
        newRt.setUserId(user.getId());
        newRt.setTokenHash(sha256(newRawRefresh));
        newRt.setExpiresAt(OffsetDateTime.now().plusSeconds(refreshExpirationMs / 1000));
        newRt.setRevoked(false);
        newRt.setCreatedAt(OffsetDateTime.now());
        tokenRepository.save(newRt);

        return new TokenPair(newAccessToken, newRawRefresh);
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
