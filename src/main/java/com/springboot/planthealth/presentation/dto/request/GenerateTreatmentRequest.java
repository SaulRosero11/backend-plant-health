package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

public record GenerateTreatmentRequest(
        @NotBlank String cropKey,
        @NotBlank String diseaseName,
        Double treatmentProgress
) {}
