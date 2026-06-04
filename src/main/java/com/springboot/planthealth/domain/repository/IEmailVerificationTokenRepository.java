package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.EmailVerificationToken;

import java.util.Optional;

public interface IEmailVerificationTokenRepository {
    EmailVerificationToken save(EmailVerificationToken token);
    Optional<EmailVerificationToken> findByTokenHash(String tokenHash);
}
