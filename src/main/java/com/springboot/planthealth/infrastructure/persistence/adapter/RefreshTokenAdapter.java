package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.RefreshToken;
import com.springboot.planthealth.domain.repository.IRefreshTokenRepository;
import com.springboot.planthealth.infrastructure.persistence.entity.RefreshTokenEntity;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaRefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RefreshTokenAdapter implements IRefreshTokenRepository {

    private final JpaRefreshTokenRepository repo;

    @Override
    public RefreshToken save(RefreshToken token) {
        return toDomain(repo.save(toEntity(token)));
    }

    @Override
    public Optional<RefreshToken> findByTokenHash(String tokenHash) {
        return repo.findByTokenHash(tokenHash).map(this::toDomain);
    }

    @Override
    public void revokeAllByUserId(UUID userId) {
        repo.revokeAllByUserId(userId);
    }

    @Override
    public void revokeByTokenHash(String tokenHash) {
        repo.revokeByTokenHash(tokenHash);
    }

    private RefreshTokenEntity toEntity(RefreshToken t) {
        RefreshTokenEntity e = new RefreshTokenEntity();
        e.setId(t.getId());
        e.setUserId(t.getUserId());
        e.setTokenHash(t.getTokenHash());
        e.setExpiresAt(t.getExpiresAt());
        e.setRevoked(t.isRevoked());
        e.setCreatedAt(t.getCreatedAt());
        return e;
    }

    private RefreshToken toDomain(RefreshTokenEntity e) {
        RefreshToken t = new RefreshToken();
        t.setId(e.getId());
        t.setUserId(e.getUserId());
        t.setTokenHash(e.getTokenHash());
        t.setExpiresAt(e.getExpiresAt());
        t.setRevoked(e.isRevoked());
        t.setCreatedAt(e.getCreatedAt());
        return t;
    }
}
