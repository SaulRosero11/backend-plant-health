package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public record LogTreatmentRequest(
    @NotBlank String treatmentType,
    String notes,
    @NotNull OffsetDateTime appliedAt
) {}
