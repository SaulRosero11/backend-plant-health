package com.springboot.planthealth.presentation.dto.response;

import java.util.UUID;

public record UserInfoResponse(
    UUID id,
    String email,
    String fullName,
    String usageType,
    boolean onboardingCompleted,
    String accountStatus
) {}
