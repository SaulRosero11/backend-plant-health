package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.profile.ProfileUseCasesImpl;
import com.springboot.planthealth.presentation.dto.request.UpdateProfileRequest;
import com.springboot.planthealth.presentation.dto.response.ProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileUseCasesImpl profileUseCases;

    @GetMapping
    public ResponseEntity<ProfileResponse> get(@AuthenticationPrincipal UUID userId) {
        return ResponseEntity.ok(profileUseCases.get(userId));
    }

    @PutMapping
    public ResponseEntity<ProfileResponse> update(
            @AuthenticationPrincipal UUID userId,
            @RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(profileUseCases.update(userId,
                request.fullName(), request.avatarUrl(),
                request.usageType(), request.notificationPrefs()));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@AuthenticationPrincipal UUID userId) {
        profileUseCases.deleteAccount(userId);
        return ResponseEntity.noContent().build();
    }
}
