package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.TreatmentLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaTreatmentLogRepository extends JpaRepository<TreatmentLogEntity, UUID> {
    List<TreatmentLogEntity> findAllByPlantIdOrderByAppliedAtDesc(UUID plantId);
}
