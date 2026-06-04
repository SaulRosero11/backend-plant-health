package com.springboot.planthealth.application.usecase.plant;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.model.TreatmentLog;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.IPlantWriter;
import com.springboot.planthealth.domain.repository.ITreatmentLogWriter;
import com.springboot.planthealth.presentation.dto.response.TreatmentLogResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LogTreatmentUseCaseImpl {

    private final IPlantReader plantReader;
    private final IPlantWriter plantWriter;
    private final ITreatmentLogWriter treatmentLogWriter;

    private static final BigDecimal PROGRESS_INCREMENT = new BigDecimal("20.00");
    private static final BigDecimal MAX_PROGRESS = new BigDecimal("100.00");

    @Transactional
    public TreatmentLogResponse execute(UUID userId, UUID plantId, String treatmentType,
                                         String notes, OffsetDateTime appliedAt) {
        Plant plant = plantReader.findById(plantId)
                .orElseThrow(() -> new ForbiddenResourceException("No tienes acceso a esta planta"));

        if (!plant.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a esta planta");
        }

        TreatmentLog log = new TreatmentLog();
        log.setPlantId(plantId);
        log.setTreatmentType(treatmentType);
        log.setNotes(notes);
        log.setAppliedAt(appliedAt);
        log.setCreatedAt(OffsetDateTime.now());
        treatmentLogWriter.save(log);

        BigDecimal newProgress = plant.getTreatmentProgress().add(PROGRESS_INCREMENT)
                .min(MAX_PROGRESS).setScale(2, RoundingMode.HALF_UP);

        if (plant.getHealthStatus() == HealthStatus.SICK) {
            plant.setHealthStatus(HealthStatus.TREATING);
        }

        plant.setTreatmentProgress(newProgress);
        OffsetDateTime nextTreatment = OffsetDateTime.now().plusDays(7);
        plant.setNextTreatmentAt(nextTreatment);
        plant.setUpdatedAt(OffsetDateTime.now());
        plantWriter.save(plant);

        return new TreatmentLogResponse(newProgress, plant.getHealthStatus().name(), nextTreatment);
    }
}
