package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.PasswordResetToken;

import java.util.Optional;

public interface IPasswordResetTokenRepository {
    PasswordResetToken save(PasswordResetToken token);
    Optional<PasswordResetToken> findByTokenHash(String tokenHash);
}
