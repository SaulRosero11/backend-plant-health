package com.springboot.planthealth.domain.model;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

public class UserProfile {
    private UUID userId;
    private String fullName;
    private String avatarUrl;
    private Map<String, Boolean> notificationPrefs;
    private OffsetDateTime updatedAt;

    public UserProfile() {}

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public Map<String, Boolean> getNotificationPrefs() { return notificationPrefs; }
    public void setNotificationPrefs(Map<String, Boolean> notificationPrefs) { this.notificationPrefs = notificationPrefs; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
