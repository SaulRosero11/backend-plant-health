package com.springboot.planthealth.presentation.dto.response;

import java.time.OffsetDateTime;
import java.util.UUID;

public record TreatmentLogItemResponse(
    UUID id,
    String treatmentType,
    String notes,
    OffsetDateTime appliedAt
) {}
