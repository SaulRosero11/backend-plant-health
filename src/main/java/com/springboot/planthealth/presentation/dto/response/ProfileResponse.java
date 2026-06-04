package com.springboot.planthealth.presentation.dto.response;

import java.util.Map;

public record ProfileResponse(
    String fullName,
    String avatarUrl,
    String usageType,
    Map<String, Boolean> notificationPrefs
) {}
