package com.springboot.planthealth.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "treatment_logs")
@Getter @Setter
public class TreatmentLogEntity {

    @Id
    @UuidGenerator
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "plant_id", nullable = false, columnDefinition = "uuid")
    private UUID plantId;

    @Column(name = "diagnosis_id", columnDefinition = "uuid")
    private UUID diagnosisId;

    @Column(name = "treatment_type", nullable = false, length = 100)
    private String treatmentType;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "applied_at", nullable = false)
    private OffsetDateTime appliedAt;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
