package com.springboot.planthealth.application.usecase.onboarding;

import com.springboot.planthealth.domain.enums.UsageType;
import com.springboot.planthealth.domain.exception.UserNotFoundException;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.repository.IUserWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompleteOnboardingUseCaseImpl {

    private final IUserReader userReader;
    private final IUserWriter userWriter;

    @Transactional
    public Map<String, Object> execute(UUID userId, String usageType) {
        User user = userReader.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));

        user.setUsageType(UsageType.valueOf(usageType));
        user.setOnboardingCompleted(true);
        user.setUpdatedAt(OffsetDateTime.now());
        userWriter.save(user);

        return Map.of("onboardingCompleted", true, "usageType", usageType);
    }
}
