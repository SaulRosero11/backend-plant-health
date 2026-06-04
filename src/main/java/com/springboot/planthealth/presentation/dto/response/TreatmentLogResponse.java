package com.springboot.planthealth.presentation.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TreatmentLogResponse(
    BigDecimal treatmentProgress,
    String healthStatus,
    OffsetDateTime nextTreatmentAt
) {}
