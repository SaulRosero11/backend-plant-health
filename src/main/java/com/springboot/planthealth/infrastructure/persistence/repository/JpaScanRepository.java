package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.ScanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaScanRepository extends JpaRepository<ScanEntity, UUID> {
    List<ScanEntity> findAllByPlantIdOrderByScannedAtDesc(UUID plantId);
}
