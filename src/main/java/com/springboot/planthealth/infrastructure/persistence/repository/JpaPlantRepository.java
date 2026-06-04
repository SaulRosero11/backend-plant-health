package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.PlantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaPlantRepository extends JpaRepository<PlantEntity, UUID> {
    Optional<PlantEntity> findByIdAndDeletedAtIsNull(UUID id);
    List<PlantEntity> findAllByUserIdAndDeletedAtIsNullOrderByCreatedAtDesc(UUID userId);

    @Modifying
    @Query("UPDATE PlantEntity p SET p.deletedAt = :now WHERE p.id = :id")
    void softDeleteById(UUID id, OffsetDateTime now);

    @Query("SELECT p FROM PlantEntity p WHERE p.userId = :userId AND p.deletedAt IS NULL")
    List<PlantEntity> findAllActiveByUserId(UUID userId);
}
