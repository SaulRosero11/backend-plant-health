package com.springboot.planthealth.presentation.dto.request;

import java.time.OffsetDateTime;

public record UpdateReminderRequest(Boolean isDone, OffsetDateTime dueAt, String notes) {}
