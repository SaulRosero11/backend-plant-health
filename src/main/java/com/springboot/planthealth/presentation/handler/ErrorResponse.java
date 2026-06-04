package com.springboot.planthealth.presentation.handler;

import java.time.Instant;

public record ErrorResponse(int status, String code, String message, Instant timestamp) {
}
