package com.springboot.planthealth.application.usecase.profile;

import com.springboot.planthealth.domain.enums.UsageType;
import com.springboot.planthealth.domain.exception.UserNotFoundException;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;
import com.springboot.planthealth.domain.repository.IRefreshTokenRepository;
import com.springboot.planthealth.domain.repository.IUserProfileReader;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.repository.IUserWriter;
import com.springboot.planthealth.presentation.dto.response.ProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileUseCasesImpl {

    private final IUserReader userReader;
    private final IUserWriter userWriter;
    private final IUserProfileReader profileReader;
    private final IRefreshTokenRepository refreshTokenRepository;

    public ProfileResponse get(UUID userId) {
        User user = userReader.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        UserProfile profile = profileReader.findByUserId(userId).orElse(null);
        return new ProfileResponse(
                profile != null ? profile.getFullName() : null,
                profile != null ? profile.getAvatarUrl() : null,
                user.getUsageType() != null ? user.getUsageType().name() : null,
                profile != null ? profile.getNotificationPrefs() : null
        );
    }

    @Transactional
    public ProfileResponse update(UUID userId, String fullName, String avatarUrl,
                                   String usageType, Map<String, Boolean> notificationPrefs) {
        User user = userReader.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        UserProfile profile = profileReader.findByUserId(userId).orElse(new UserProfile());

        if (usageType != null) {
            user.setUsageType(UsageType.valueOf(usageType));
            user.setUpdatedAt(OffsetDateTime.now());
            userWriter.save(user);
        }

        profile.setUserId(userId);
        if (fullName != null) profile.setFullName(fullName);
        if (avatarUrl != null) profile.setAvatarUrl(avatarUrl);
        if (notificationPrefs != null) profile.setNotificationPrefs(notificationPrefs);
        profile.setUpdatedAt(OffsetDateTime.now());
        userWriter.updateProfile(profile);

        return get(userId);
    }

    @Transactional
    public void deleteAccount(UUID userId) {
        userWriter.softDeleteById(userId);
        refreshTokenRepository.revokeAllByUserId(userId);
    }
}
