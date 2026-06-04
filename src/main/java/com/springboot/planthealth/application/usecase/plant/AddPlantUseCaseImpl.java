package com.springboot.planthealth.application.usecase.plant;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.exception.CropNotSupportedException;
import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.exception.PlantNotFoundException;
import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.model.Diagnosis;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.model.Scan;
import com.springboot.planthealth.domain.repository.*;
import com.springboot.planthealth.presentation.dto.response.PlantDetailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddPlantUseCaseImpl {

    private final IScanWriter scanWriter;
    private final IDiagnosisWriter diagnosisWriter;
    private final IPlantWriter plantWriter;
    private final ICropCatalogReader cropCatalogReader;

    @Transactional
    public PlantDetailResponse execute(UUID userId, UUID scanId, String nickname) {
        Scan scan = scanWriter.findById(scanId)
                .orElseThrow(() -> new PlantNotFoundException("Escaneo no encontrado"));

        if (!scan.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a este escaneo");
        }

        Diagnosis diagnosis = diagnosisWriter.findByScanId(scanId)
                .orElseThrow(() -> new PlantNotFoundException("Diagnóstico no encontrado"));

        String cropKey = diagnosis.getCropKey();
        if ("unknown".equals(cropKey)) {
            throw new CropNotSupportedException("No se puede agregar un cultivo no soportado");
        }

        CropCatalog crop = cropCatalogReader.findByCropKey(cropKey)
                .orElseThrow(() -> new CropNotSupportedException("Cultivo no encontrado"));

        HealthStatus initialStatus = diagnosis.getHealthStatus() == HealthStatus.HEALTHY
                ? HealthStatus.HEALTHY : HealthStatus.SICK;

        Plant plant = new Plant();
        plant.setUserId(userId);
        plant.setCropKey(cropKey);
        plant.setNickname(nickname);
        plant.setHealthStatus(initialStatus);
        plant.setCurrentConfidence(diagnosis.getCropConfidence());
        plant.setCurrentDisease(diagnosis.getDiseaseName());
        plant.setTreatmentProgress(BigDecimal.ZERO);
        plant.setCreatedAt(OffsetDateTime.now());
        plant.setUpdatedAt(OffsetDateTime.now());
        Plant savedPlant = plantWriter.save(plant);

        // Link scan to plant
        scan.setPlantId(savedPlant.getId());
        scanWriter.save(scan);

        return toDetailResponse(savedPlant, crop.getDisplayNameEs(), crop.getAestheticImageUrl());
    }

    private PlantDetailResponse toDetailResponse(Plant p, String displayName, String aestheticUrl) {
        return new PlantDetailResponse(
                p.getId(), p.getCropKey(), displayName, p.getNickname(), aestheticUrl,
                p.getHealthStatus().name(), p.getCurrentDisease(), p.getCurrentConfidence(),
                p.getTreatmentProgress(), p.getNextTreatmentAt(), p.getHarvestEstimateAt(), p.getCreatedAt()
        );
    }
}
