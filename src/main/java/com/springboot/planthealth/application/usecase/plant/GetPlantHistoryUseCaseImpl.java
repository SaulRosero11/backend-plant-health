package com.springboot.planthealth.application.usecase.plant;

import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.model.Diagnosis;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.model.Scan;
import com.springboot.planthealth.domain.repository.IDiagnosisWriter;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.IScanWriter;
import com.springboot.planthealth.presentation.dto.response.ScanHistoryItemResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetPlantHistoryUseCaseImpl {

    private final IPlantReader plantReader;
    private final IScanWriter scanWriter;
    private final IDiagnosisWriter diagnosisWriter;

    public List<ScanHistoryItemResponse> execute(UUID userId, UUID plantId) {
        Plant plant = plantReader.findById(plantId)
                .orElseThrow(() -> new ForbiddenResourceException("No tienes acceso a esta planta"));

        if (!plant.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a esta planta");
        }

        List<Scan> scans = scanWriter.findAllByPlantIdOrderByScannedAtDesc(plantId);

        return scans.stream().map(scan -> {
            Diagnosis diag = diagnosisWriter.findByScanId(scan.getId()).orElse(null);
            return new ScanHistoryItemResponse(
                    scan.getId(),
                    scan.getScanImageUrl(),
                    scan.getScannedAt(),
                    diag != null ? diag.getHealthStatus().name() : null,
                    diag != null ? diag.getDiseaseName() : null,
                    diag != null ? diag.getDiseaseConfidence() : null,
                    diag != null ? diag.getRecommendedTreatment() : null
            );
        }).toList();
    }
}
