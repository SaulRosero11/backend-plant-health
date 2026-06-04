package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.enums.AccountStatus;
import com.springboot.planthealth.domain.exception.EmailNotVerifiedException;
import com.springboot.planthealth.domain.exception.InvalidCredentialsException;
import com.springboot.planthealth.domain.model.RefreshToken;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;
import com.springboot.planthealth.domain.repository.IRefreshTokenRepository;
import com.springboot.planthealth.domain.repository.IUserProfileReader;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.infrastructure.security.JwtService;
import com.springboot.planthealth.presentation.dto.response.AuthResponse;
import com.springboot.planthealth.presentation.dto.response.UserInfoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.OffsetDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class LoginUseCaseImpl implements ILoginUseCase {

    private final IUserReader userReader;
    private final IUserProfileReader profileReader;
    private final IRefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.jwt.refresh-expiration-ms}")
    private long refreshExpirationMs;

    @Override
    @Transactional
    public AuthResponse execute(String email, String password) {
        User user = userReader.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Credenciales incorrectas"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new InvalidCredentialsException("Credenciales incorrectas");
        }
        if (!user.isEmailVerified() || user.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new EmailNotVerifiedException("El correo no ha sido verificado");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String rawRefreshToken = jwtService.generateRefreshToken();

        RefreshToken rt = new RefreshToken();
        rt.setUserId(user.getId());
        rt.setTokenHash(sha256(rawRefreshToken));
        rt.setExpiresAt(OffsetDateTime.now().plusSeconds(refreshExpirationMs / 1000));
        rt.setRevoked(false);
        rt.setCreatedAt(OffsetDateTime.now());
        refreshTokenRepository.save(rt);

        UserProfile profile = profileReader.findByUserId(user.getId()).orElse(null);
        String fullName = profile != null ? profile.getFullName() : "";

        UserInfoResponse userInfo = new UserInfoResponse(
                user.getId(), user.getEmail(), fullName,
                user.getUsageType() != null ? user.getUsageType().name() : null,
                user.isOnboardingCompleted(),
                user.getAccountStatus().name()
        );

        return new AuthResponse(accessToken, rawRefreshToken, userInfo);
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
