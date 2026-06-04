package com.springboot.planthealth.presentation.dto.request;

import java.util.Map;

public record UpdateProfileRequest(
    String fullName,
    String avatarUrl,
    String usageType,
    Map<String, Boolean> notificationPrefs
) {}
