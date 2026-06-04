package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.scan.GetTreatmentUseCaseImpl;
import com.springboot.planthealth.application.usecase.scan.SaveDiagnosisUseCaseImpl;
import com.springboot.planthealth.domain.exception.CropNotSupportedException;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.infrastructure.ai.TreatmentAIService;
import com.springboot.planthealth.presentation.dto.request.DiagnoseRequest;
import com.springboot.planthealth.presentation.dto.request.GenerateTreatmentRequest;
import com.springboot.planthealth.presentation.dto.response.DiagnosisResponse;
import com.springboot.planthealth.presentation.dto.response.TreatmentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/scan")
@RequiredArgsConstructor
public class ScanController {

    private final SaveDiagnosisUseCaseImpl saveDiagnosisUseCase;
    private final GetTreatmentUseCaseImpl  getTreatmentUseCase;
    private final ICropCatalogReader       cropCatalogReader;
    private final TreatmentAIService       treatmentAIService;

    @PostMapping("/diagnose")
    public ResponseEntity<DiagnosisResponse> diagnose(
            @AuthenticationPrincipal UUID userId,
            @Valid @RequestBody DiagnoseRequest request) {
        return ResponseEntity.ok(saveDiagnosisUseCase.execute(userId, request));
    }

    /** Recupera (o genera si no existe) el tratamiento de un diagnóstico guardado. */
    @GetMapping("/{scanId}/treatment")
    public ResponseEntity<TreatmentResponse> treatment(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID scanId) {
        return ResponseEntity.ok(getTreatmentUseCase.execute(scanId));
    }

    /**
     * Genera un tratamiento NUEVO con IA, sin usar caché.
     * Usa el cropKey + diseaseName actuales + progreso del tratamiento para
     * dar una recomendación fresca al registrar un nuevo tratamiento.
     */
    @PostMapping("/treatment/generate")
    public ResponseEntity<TreatmentResponse> generateFresh(
            @AuthenticationPrincipal UUID userId,
            @Valid @RequestBody GenerateTreatmentRequest request) {

        String displayName = cropCatalogReader.findByCropKey(request.cropKey())
                .map(c -> c.getDisplayNameEs())
                .orElseThrow(() -> new CropNotSupportedException(
                        "Cultivo no encontrado: " + request.cropKey()));

        double conf = 0.0;
        String treatment = treatmentAIService.generateTreatment(
                displayName, request.diseaseName(), conf, request.treatmentProgress());

        return ResponseEntity.ok(new TreatmentResponse(treatment));
    }
}
