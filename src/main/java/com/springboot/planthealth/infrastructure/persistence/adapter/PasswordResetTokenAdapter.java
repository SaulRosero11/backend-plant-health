package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.PasswordResetToken;
import com.springboot.planthealth.domain.repository.IPasswordResetTokenRepository;
import com.springboot.planthealth.infrastructure.persistence.entity.PasswordResetTokenEntity;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaPasswordResetTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PasswordResetTokenAdapter implements IPasswordResetTokenRepository {

    private final JpaPasswordResetTokenRepository repo;

    @Override
    public PasswordResetToken save(PasswordResetToken token) {
        return toDomain(repo.save(toEntity(token)));
    }

    @Override
    public Optional<PasswordResetToken> findByTokenHash(String tokenHash) {
        return repo.findByTokenHash(tokenHash).map(this::toDomain);
    }

    private PasswordResetTokenEntity toEntity(PasswordResetToken t) {
        PasswordResetTokenEntity e = new PasswordResetTokenEntity();
        e.setId(t.getId());
        e.setUserId(t.getUserId());
        e.setTokenHash(t.getTokenHash());
        e.setExpiresAt(t.getExpiresAt());
        e.setUsed(t.isUsed());
        e.setCreatedAt(t.getCreatedAt());
        return e;
    }

    private PasswordResetToken toDomain(PasswordResetTokenEntity e) {
        PasswordResetToken t = new PasswordResetToken();
        t.setId(e.getId());
        t.setUserId(e.getUserId());
        t.setTokenHash(e.getTokenHash());
        t.setExpiresAt(e.getExpiresAt());
        t.setUsed(e.isUsed());
        t.setCreatedAt(e.getCreatedAt());
        return t;
    }
}
