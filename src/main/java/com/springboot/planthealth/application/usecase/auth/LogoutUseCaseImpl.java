package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.repository.IRefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LogoutUseCaseImpl implements ILogoutUseCase {

    private final IRefreshTokenRepository refreshTokenRepository;

    @Override
    @Transactional
    public void execute(UUID userId) {
        refreshTokenRepository.revokeAllByUserId(userId);
    }
}
