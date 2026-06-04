package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ResetPasswordRequest(
    @NotBlank String token,
    @NotBlank @Size(min = 8, message = "La contraseña debe tener mínimo 8 caracteres") String newPassword
) {}
