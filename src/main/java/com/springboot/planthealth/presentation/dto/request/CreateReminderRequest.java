package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CreateReminderRequest(
    @NotBlank
    @Pattern(regexp = "TREATMENT|HARVEST|WATERING", message = "reminderType debe ser TREATMENT, HARVEST o WATERING")
    String reminderType,
    UUID plantId,
    @NotNull OffsetDateTime dueAt,
    String notes
) {}
