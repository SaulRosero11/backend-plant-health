package com.springboot.planthealth.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "plants")
@Getter @Setter
public class PlantEntity {

    @Id
    @UuidGenerator
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "user_id", nullable = false, columnDefinition = "uuid")
    private UUID userId;

    @Column(name = "crop_key", nullable = false, length = 40)
    private String cropKey;

    @Column(name = "nickname", length = 100)
    private String nickname;

    @Column(name = "health_status", nullable = false, length = 20)
    private String healthStatus;

    @Column(name = "current_confidence", nullable = false, precision = 5, scale = 2)
    private BigDecimal currentConfidence = BigDecimal.ZERO;

    @Column(name = "current_disease", length = 120)
    private String currentDisease;

    @Column(name = "treatment_progress", nullable = false, precision = 5, scale = 2)
    private BigDecimal treatmentProgress = BigDecimal.ZERO;

    @Column(name = "next_treatment_at")
    private OffsetDateTime nextTreatmentAt;

    @Column(name = "harvest_estimate_at")
    private OffsetDateTime harvestEstimateAt;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt = OffsetDateTime.now();

    @Column(name = "deleted_at")
    private OffsetDateTime deletedAt;
}
