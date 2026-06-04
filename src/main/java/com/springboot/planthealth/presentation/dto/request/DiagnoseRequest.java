package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public record DiagnoseRequest(
    @NotBlank String scanImageUrl,
    UUID plantId,
    String cropKey,
    BigDecimal cropConfidence,
    String healthStatus,
    String diseaseName,
    BigDecimal diseaseConfidence,
    String recommendedTreatment,
    Map<String, Double> rawModelOutput
) {}
