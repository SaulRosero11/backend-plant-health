package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

public interface IRefreshTokenRepository {
    RefreshToken save(RefreshToken token);
    Optional<RefreshToken> findByTokenHash(String tokenHash);
    void revokeAllByUserId(UUID userId);
    void revokeByTokenHash(String tokenHash);
}
