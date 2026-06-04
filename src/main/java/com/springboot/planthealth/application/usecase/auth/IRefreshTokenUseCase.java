package com.springboot.planthealth.application.usecase.auth;

public interface IRefreshTokenUseCase {
    record TokenPair(String accessToken, String refreshToken) {}
    TokenPair execute(String refreshToken);
}
