package com.springboot.planthealth.presentation.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AddPlantRequest(@NotNull UUID scanId, String nickname) {}
