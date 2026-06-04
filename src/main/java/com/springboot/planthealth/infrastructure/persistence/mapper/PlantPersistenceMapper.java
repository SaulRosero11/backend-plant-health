package com.springboot.planthealth.infrastructure.persistence.mapper;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.infrastructure.persistence.entity.PlantEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlantPersistenceMapper {

    default Plant toDomain(PlantEntity entity) {
        if (entity == null) return null;
        Plant p = new Plant();
        p.setId(entity.getId());
        p.setUserId(entity.getUserId());
        p.setCropKey(entity.getCropKey());
        p.setNickname(entity.getNickname());
        p.setHealthStatus(entity.getHealthStatus() != null ? HealthStatus.valueOf(entity.getHealthStatus()) : null);
        p.setCurrentConfidence(entity.getCurrentConfidence());
        p.setCurrentDisease(entity.getCurrentDisease());
        p.setTreatmentProgress(entity.getTreatmentProgress());
        p.setNextTreatmentAt(entity.getNextTreatmentAt());
        p.setHarvestEstimateAt(entity.getHarvestEstimateAt());
        p.setCreatedAt(entity.getCreatedAt());
        p.setUpdatedAt(entity.getUpdatedAt());
        p.setDeletedAt(entity.getDeletedAt());
        return p;
    }

    default PlantEntity toEntity(Plant domain) {
        if (domain == null) return null;
        PlantEntity e = new PlantEntity();
        e.setId(domain.getId());
        e.setUserId(domain.getUserId());
        e.setCropKey(domain.getCropKey());
        e.setNickname(domain.getNickname());
        e.setHealthStatus(domain.getHealthStatus() != null ? domain.getHealthStatus().name() : null);
        e.setCurrentConfidence(domain.getCurrentConfidence());
        e.setCurrentDisease(domain.getCurrentDisease());
        e.setTreatmentProgress(domain.getTreatmentProgress());
        e.setNextTreatmentAt(domain.getNextTreatmentAt());
        e.setHarvestEstimateAt(domain.getHarvestEstimateAt());
        e.setCreatedAt(domain.getCreatedAt());
        e.setUpdatedAt(domain.getUpdatedAt());
        e.setDeletedAt(domain.getDeletedAt());
        return e;
    }
}
