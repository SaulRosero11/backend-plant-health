package com.springboot.planthealth.application.usecase.scan;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.exception.DiagnosisNotFoundException;
import com.springboot.planthealth.domain.model.Diagnosis;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.domain.repository.IDiagnosisWriter;
import com.springboot.planthealth.infrastructure.ai.TreatmentAIService;
import com.springboot.planthealth.presentation.dto.response.TreatmentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetTreatmentUseCaseImpl {

    private final IDiagnosisWriter  diagnosisWriter;
    private final ICropCatalogReader cropCatalogReader;
    private final TreatmentAIService treatmentAIService;

    public TreatmentResponse execute(UUID scanId) {
        Diagnosis diagnosis = diagnosisWriter.findByScanId(scanId)
                .orElseThrow(() -> new DiagnosisNotFoundException("Diagnóstico no encontrado"));

        // Si ya tiene tratamiento guardado, devolverlo sin llamar a OpenAI
        if (diagnosis.getRecommendedTreatment() != null
                && !diagnosis.getRecommendedTreatment().isBlank()) {
            return new TreatmentResponse(diagnosis.getRecommendedTreatment());
        }

        // Solo plantas enfermas con nombre de enfermedad reciben tratamiento
        if (diagnosis.getHealthStatus() != HealthStatus.SICK
                || diagnosis.getDiseaseName() == null
                || diagnosis.getDiseaseName().isBlank()) {
            return new TreatmentResponse(null);
        }

        String displayName = cropCatalogReader.findByCropKey(diagnosis.getCropKey())
                .map(c -> c.getDisplayNameEs())
                .orElse(diagnosis.getCropKey());

        double conf = diagnosis.getDiseaseConfidence() != null
                ? diagnosis.getDiseaseConfidence().doubleValue() : 0.0;

        String treatment = treatmentAIService.generateTreatment(
                displayName, diagnosis.getDiseaseName(), conf);

        return new TreatmentResponse(treatment);
    }
}
