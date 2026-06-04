package com.springboot.planthealth.presentation.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ScanHistoryItemResponse(
    UUID scanId,
    String scanImageUrl,
    OffsetDateTime scannedAt,
    String healthStatus,
    String diseaseName,
    BigDecimal diseaseConfidence,
    String recommendedTreatment
) {}
