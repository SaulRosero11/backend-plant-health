package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.auth.*;
import com.springboot.planthealth.presentation.dto.request.*;
import com.springboot.planthealth.presentation.dto.response.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IRegisterUserUseCase registerUseCase;
    private final IVerifyEmailUseCase verifyEmailUseCase;
    private final ILoginUseCase loginUseCase;
    private final IRefreshTokenUseCase refreshTokenUseCase;
    private final ILogoutUseCase logoutUseCase;
    private final ForgotPasswordUseCaseImpl forgotPasswordUseCase;
    private final ResetPasswordUseCaseImpl resetPasswordUseCase;
    private final GetMeUseCaseImpl getMeUseCase;
    private final ResendVerificationUseCaseImpl resendVerificationUseCase;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registerUseCase.execute(request.fullName(), request.email(), request.password()));
    }

    @GetMapping("/verify-email")
    public ResponseEntity<VerifyEmailResponse> verifyEmail(@RequestParam String token) {
        return ResponseEntity.ok(verifyEmailUseCase.execute(token));
    }

    @PostMapping("/verify-email/resend")
    public ResponseEntity<Void> resendVerification(@RequestBody Map<String, String> body) {
        resendVerificationUseCase.execute(body.get("email"));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(loginUseCase.execute(request.email(), request.password()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        var pair = refreshTokenUseCase.execute(request.refreshToken());
        return ResponseEntity.ok(Map.of("accessToken", pair.accessToken(), "refreshToken", pair.refreshToken()));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@AuthenticationPrincipal UUID userId) {
        logoutUseCase.execute(userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Void> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        forgotPasswordUseCase.execute(request.email());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Void> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        resetPasswordUseCase.execute(request.token(), request.newPassword());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserInfoResponse> me(@AuthenticationPrincipal UUID userId) {
        return ResponseEntity.ok(getMeUseCase.execute(userId));
    }
}
