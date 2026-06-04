package com.springboot.planthealth.application.usecase.scan;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.exception.CropNotSupportedException;
import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.exception.PlantNotFoundException;
import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.model.Diagnosis;
import com.springboot.planthealth.domain.model.Scan;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.domain.repository.IDiagnosisWriter;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.IScanWriter;
import com.springboot.planthealth.infrastructure.ai.TreatmentAIService;
import com.springboot.planthealth.presentation.dto.request.DiagnoseRequest;
import com.springboot.planthealth.presentation.dto.response.DiagnosisResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SaveDiagnosisUseCaseImpl {

    private final IScanWriter          scanWriter;
    private final IDiagnosisWriter     diagnosisWriter;
    private final IPlantReader         plantReader;
    private final ICropCatalogReader   cropCatalogReader;
    private final TreatmentAIService   treatmentAIService;

    private static final BigDecimal LOW_CONFIDENCE_THRESHOLD = new BigDecimal("60.0");

    @Transactional
    public DiagnosisResponse execute(UUID userId, DiagnoseRequest request) {
        // Validar propiedad del plantId si se provee
        UUID plantId = request.plantId();
        if (plantId != null) {
            var plant = plantReader.findById(plantId)
                    .orElseThrow(() -> new PlantNotFoundException("Planta no encontrada"));
            if (!plant.getUserId().equals(userId)) {
                throw new ForbiddenResourceException("No tienes acceso a esta planta");
            }
        }

        // Validar cultivo en catálogo
        String cropKey = request.cropKey() != null ? request.cropKey() : "tomato";
        if ("unknown".equals(cropKey)) {
            throw new CropNotSupportedException("Cultivo no soportado por el modelo");
        }

        CropCatalog crop = cropCatalogReader.findByCropKey(cropKey)
                .orElseThrow(() -> new CropNotSupportedException("Cultivo no encontrado: " + cropKey));

        String healthStatus = request.healthStatus() != null ? request.healthStatus() : "HEALTHY";
        boolean isSick = "SICK".equals(healthStatus);

        // Generar tratamiento con IA si la planta está enferma y no viene uno del frontend
        String treatment = request.recommendedTreatment();
        if (isSick && (treatment == null || treatment.isBlank()) && request.diseaseName() != null) {
            double conf = request.diseaseConfidence() != null
                    ? request.diseaseConfidence().doubleValue() : 0.0;
            treatment = treatmentAIService.generateTreatment(
                    crop.getDisplayNameEs(), request.diseaseName(), conf);
        }

        // Persistir scan
        Scan scan = new Scan();
        scan.setPlantId(plantId);
        scan.setUserId(userId);
        scan.setScanImageUrl(request.scanImageUrl());
        scan.setScannedAt(OffsetDateTime.now());
        scan.setCreatedAt(OffsetDateTime.now());
        Scan savedScan = scanWriter.save(scan);

        // Persistir diagnóstico
        Diagnosis diagnosis = new Diagnosis();
        diagnosis.setScanId(savedScan.getId());
        diagnosis.setCropKey(cropKey);
        diagnosis.setCropConfidence(request.cropConfidence() != null
                ? request.cropConfidence() : BigDecimal.valueOf(95.0));
        diagnosis.setHealthStatus(HealthStatus.valueOf(healthStatus));
        diagnosis.setDiseaseName(request.diseaseName());
        diagnosis.setDiseaseConfidence(request.diseaseConfidence());
        diagnosis.setRecommendedTreatment(treatment);
        diagnosis.setRawModelOutput(request.rawModelOutput());
        diagnosis.setCreatedAt(OffsetDateTime.now());
        diagnosisWriter.save(diagnosis);

        boolean lowConfidence = request.diseaseConfidence() != null
                && request.diseaseConfidence().compareTo(LOW_CONFIDENCE_THRESHOLD) < 0;

        return new DiagnosisResponse(
                savedScan.getId(),
                request.scanImageUrl(),
                cropKey,
                crop.getDisplayNameEs(),
                diagnosis.getCropConfidence(),
                crop.getAestheticImageUrl(),
                healthStatus,
                request.diseaseName(),
                request.diseaseConfidence(),
                treatment,
                lowConfidence
        );
    }
}
