package com.springboot.planthealth.infrastructure.persistence.mapper;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.model.Diagnosis;
import com.springboot.planthealth.infrastructure.persistence.entity.DiagnosisEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DiagnosisPersistenceMapper {

    default Diagnosis toDomain(DiagnosisEntity entity) {
        if (entity == null) return null;
        Diagnosis d = new Diagnosis();
        d.setId(entity.getId());
        d.setScanId(entity.getScanId());
        d.setCropKey(entity.getCropKey());
        d.setCropConfidence(entity.getCropConfidence());
        d.setHealthStatus(entity.getHealthStatus() != null ? HealthStatus.valueOf(entity.getHealthStatus()) : null);
        d.setDiseaseName(entity.getDiseaseName());
        d.setDiseaseConfidence(entity.getDiseaseConfidence());
        d.setRecommendedTreatment(entity.getRecommendedTreatment());
        d.setRawModelOutput(entity.getRawModelOutput());
        d.setCreatedAt(entity.getCreatedAt());
        return d;
    }

    default DiagnosisEntity toEntity(Diagnosis domain) {
        if (domain == null) return null;
        DiagnosisEntity e = new DiagnosisEntity();
        e.setId(domain.getId());
        e.setScanId(domain.getScanId());
        e.setCropKey(domain.getCropKey());
        e.setCropConfidence(domain.getCropConfidence());
        e.setHealthStatus(domain.getHealthStatus() != null ? domain.getHealthStatus().name() : null);
        e.setDiseaseName(domain.getDiseaseName());
        e.setDiseaseConfidence(domain.getDiseaseConfidence());
        e.setRecommendedTreatment(domain.getRecommendedTreatment());
        e.setRawModelOutput(domain.getRawModelOutput());
        e.setCreatedAt(domain.getCreatedAt());
        return e;
    }
}
