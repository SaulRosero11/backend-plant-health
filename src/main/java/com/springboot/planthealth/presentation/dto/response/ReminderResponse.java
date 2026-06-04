package com.springboot.planthealth.presentation.dto.response;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ReminderResponse(
    UUID id,
    String reminderType,
    UUID plantId,
    OffsetDateTime dueAt,
    boolean isDone,
    String notes
) {}
