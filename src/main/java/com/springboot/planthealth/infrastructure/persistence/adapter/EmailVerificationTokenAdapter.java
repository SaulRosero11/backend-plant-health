package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.EmailVerificationToken;
import com.springboot.planthealth.domain.repository.IEmailVerificationTokenRepository;
import com.springboot.planthealth.infrastructure.persistence.entity.EmailVerificationTokenEntity;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaEmailVerificationTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class EmailVerificationTokenAdapter implements IEmailVerificationTokenRepository {

    private final JpaEmailVerificationTokenRepository repo;

    @Override
    public EmailVerificationToken save(EmailVerificationToken token) {
        EmailVerificationTokenEntity e = toEntity(token);
        return toDomain(repo.save(e));
    }

    @Override
    public Optional<EmailVerificationToken> findByTokenHash(String tokenHash) {
        return repo.findByTokenHash(tokenHash).map(this::toDomain);
    }

    private EmailVerificationTokenEntity toEntity(EmailVerificationToken t) {
        EmailVerificationTokenEntity e = new EmailVerificationTokenEntity();
        e.setId(t.getId());
        e.setUserId(t.getUserId());
        e.setTokenHash(t.getTokenHash());
        e.setExpiresAt(t.getExpiresAt());
        e.setUsed(t.isUsed());
        e.setCreatedAt(t.getCreatedAt());
        return e;
    }

    private EmailVerificationToken toDomain(EmailVerificationTokenEntity e) {
        EmailVerificationToken t = new EmailVerificationToken();
        t.setId(e.getId());
        t.setUserId(e.getUserId());
        t.setTokenHash(e.getTokenHash());
        t.setExpiresAt(e.getExpiresAt());
        t.setUsed(e.isUsed());
        t.setCreatedAt(e.getCreatedAt());
        return t;
    }
}
