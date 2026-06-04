package com.springboot.planthealth.presentation.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record PlantCardResponse(
    UUID id,
    String cropKey,
    String displayName,
    String nickname,
    String aestheticImageUrl,
    String healthStatus,
    String currentDisease,
    BigDecimal currentConfidence,
    BigDecimal treatmentProgress,
    OffsetDateTime nextTreatmentAt
) {}
