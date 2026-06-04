package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.onboarding.CompleteOnboardingUseCaseImpl;
import com.springboot.planthealth.presentation.dto.request.CompleteOnboardingRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/onboarding")
@RequiredArgsConstructor
public class OnboardingController {

    private final CompleteOnboardingUseCaseImpl completeOnboardingUseCase;

    @PostMapping("/complete")
    public ResponseEntity<Map<String, Object>> complete(
            @AuthenticationPrincipal UUID userId,
            @Valid @RequestBody CompleteOnboardingRequest request) {
        return ResponseEntity.ok(completeOnboardingUseCase.execute(userId, request.usageType()));
    }
}
