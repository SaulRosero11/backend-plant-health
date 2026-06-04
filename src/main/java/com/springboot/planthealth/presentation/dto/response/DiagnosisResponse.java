package com.springboot.planthealth.presentation.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record DiagnosisResponse(
    UUID scanId,
    String scanImageUrl,
    String cropKey,
    String cropDisplayName,
    BigDecimal cropConfidence,
    String aestheticImageUrl,
    String healthStatus,
    String diseaseName,
    BigDecimal diseaseConfidence,
    String recommendedTreatment,
    boolean lowConfidence
) {}
