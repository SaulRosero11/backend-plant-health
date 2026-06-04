package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.TreatmentLog;
import com.springboot.planthealth.domain.repository.ITreatmentLogWriter;
import com.springboot.planthealth.infrastructure.persistence.entity.TreatmentLogEntity;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaTreatmentLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TreatmentLogRepositoryAdapter implements ITreatmentLogWriter {

    private final JpaTreatmentLogRepository repo;

    @Override
    public TreatmentLog save(TreatmentLog log) {
        return toDomain(repo.save(toEntity(log)));
    }

    @Override
    public List<TreatmentLog> findAllByPlantId(UUID plantId) {
        return repo.findAllByPlantIdOrderByAppliedAtDesc(plantId)
                .stream().map(this::toDomain).toList();
    }

    private TreatmentLogEntity toEntity(TreatmentLog log) {
        TreatmentLogEntity e = new TreatmentLogEntity();
        e.setId(log.getId());
        e.setPlantId(log.getPlantId());
        e.setDiagnosisId(log.getDiagnosisId());
        e.setTreatmentType(log.getTreatmentType());
        e.setNotes(log.getNotes());
        e.setAppliedAt(log.getAppliedAt());
        e.setCreatedAt(log.getCreatedAt());
        return e;
    }

    private TreatmentLog toDomain(TreatmentLogEntity e) {
        TreatmentLog t = new TreatmentLog();
        t.setId(e.getId());
        t.setPlantId(e.getPlantId());
        t.setDiagnosisId(e.getDiagnosisId());
        t.setTreatmentType(e.getTreatmentType());
        t.setNotes(e.getNotes());
        t.setAppliedAt(e.getAppliedAt());
        t.setCreatedAt(e.getCreatedAt());
        return t;
    }
}
