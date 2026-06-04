package com.springboot.planthealth.presentation.dto.response;

public record AuthResponse(String accessToken, String refreshToken, UserInfoResponse user) {}
