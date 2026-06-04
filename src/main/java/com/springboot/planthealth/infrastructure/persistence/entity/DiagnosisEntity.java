package com.springboot.planthealth.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "diagnoses")
@Getter @Setter
public class DiagnosisEntity {

    @Id
    @UuidGenerator
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "scan_id", nullable = false, unique = true, columnDefinition = "uuid")
    private UUID scanId;

    @Column(name = "crop_key", nullable = false, length = 40)
    private String cropKey;

    @Column(name = "crop_confidence", nullable = false, precision = 5, scale = 2)
    private BigDecimal cropConfidence = BigDecimal.ZERO;

    @Column(name = "health_status", nullable = false, length = 20)
    private String healthStatus;

    @Column(name = "disease_name", length = 120)
    private String diseaseName;

    @Column(name = "disease_confidence", precision = 5, scale = 2)
    private BigDecimal diseaseConfidence;

    @Column(name = "recommended_treatment", columnDefinition = "TEXT")
    private String recommendedTreatment;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "raw_model_output", columnDefinition = "jsonb")
    private Map<String, Double> rawModelOutput;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
