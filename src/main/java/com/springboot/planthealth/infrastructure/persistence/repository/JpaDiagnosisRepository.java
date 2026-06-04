package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.DiagnosisEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaDiagnosisRepository extends JpaRepository<DiagnosisEntity, UUID> {
    Optional<DiagnosisEntity> findByScanId(UUID scanId);
}
