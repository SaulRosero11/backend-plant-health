package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.domain.exception.UserNotFoundException;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;
import com.springboot.planthealth.domain.repository.IUserProfileReader;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.presentation.dto.response.UserInfoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetMeUseCaseImpl {

    private final IUserReader userReader;
    private final IUserProfileReader profileReader;

    public UserInfoResponse execute(UUID userId) {
        User user = userReader.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
        UserProfile profile = profileReader.findByUserId(userId).orElse(null);
        String fullName = profile != null ? profile.getFullName() : "";

        return new UserInfoResponse(
                user.getId(), user.getEmail(), fullName,
                user.getUsageType() != null ? user.getUsageType().name() : null,
                user.isOnboardingCompleted(),
                user.getAccountStatus().name()
        );
    }
}
