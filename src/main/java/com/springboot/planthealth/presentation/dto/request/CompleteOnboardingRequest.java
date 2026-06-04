package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CompleteOnboardingRequest(
    @NotNull(message = "El tipo de uso es obligatorio")
    @Pattern(regexp = "PERSONAL|BUSINESS", message = "El tipo de uso debe ser PERSONAL o BUSINESS")
    String usageType
) {}
