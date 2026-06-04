package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.plant.*;
import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.ITreatmentLogWriter;
import com.springboot.planthealth.presentation.dto.request.AddPlantRequest;
import com.springboot.planthealth.presentation.dto.request.LogTreatmentRequest;
import com.springboot.planthealth.presentation.dto.response.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/plants")
@RequiredArgsConstructor
public class PlantController {

    private final AddPlantUseCaseImpl       addPlantUseCase;
    private final ListPlantsUseCaseImpl     listPlantsUseCase;
    private final GetPlantUseCaseImpl       getPlantUseCase;
    private final GetPlantHistoryUseCaseImpl getPlantHistoryUseCase;
    private final DeletePlantUseCaseImpl    deletePlantUseCase;
    private final LogTreatmentUseCaseImpl   logTreatmentUseCase;
    private final ITreatmentLogWriter       treatmentLogWriter;
    private final IPlantReader              plantReader;

    @GetMapping
    public ResponseEntity<List<PlantCardResponse>> list(@AuthenticationPrincipal UUID userId) {
        return ResponseEntity.ok(listPlantsUseCase.execute(userId));
    }

    @PostMapping
    public ResponseEntity<PlantDetailResponse> add(
            @AuthenticationPrincipal UUID userId,
            @Valid @RequestBody AddPlantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(addPlantUseCase.execute(userId, request.scanId(), request.nickname()));
    }

    @GetMapping("/{plantId}")
    public ResponseEntity<PlantDetailResponse> get(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID plantId) {
        return ResponseEntity.ok(getPlantUseCase.execute(userId, plantId));
    }

    @GetMapping("/{plantId}/history")
    public ResponseEntity<List<ScanHistoryItemResponse>> history(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID plantId) {
        return ResponseEntity.ok(getPlantHistoryUseCase.execute(userId, plantId));
    }

    @GetMapping("/{plantId}/treatments")
    public ResponseEntity<List<TreatmentLogItemResponse>> treatments(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID plantId) {
        var plant = plantReader.findById(plantId)
                .orElseThrow(() -> new ForbiddenResourceException("Planta no encontrada"));
        if (!plant.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a esta planta");
        }
        var logs = treatmentLogWriter.findAllByPlantId(plantId).stream()
                .map(t -> new TreatmentLogItemResponse(t.getId(), t.getTreatmentType(), t.getNotes(), t.getAppliedAt()))
                .toList();
        return ResponseEntity.ok(logs);
    }

    @DeleteMapping("/{plantId}")
    public ResponseEntity<Void> delete(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID plantId) {
        deletePlantUseCase.execute(userId, plantId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{plantId}/treatments")
    public ResponseEntity<TreatmentLogResponse> logTreatment(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID plantId,
            @Valid @RequestBody LogTreatmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(logTreatmentUseCase.execute(userId, plantId,
                        request.treatmentType(), request.notes(), request.appliedAt()));
    }
}
