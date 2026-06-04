package com.springboot.planthealth.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public class TreatmentLog {
    private UUID id;
    private UUID plantId;
    private UUID diagnosisId;
    private String treatmentType;
    private String notes;
    private OffsetDateTime appliedAt;
    private OffsetDateTime createdAt;

    public TreatmentLog() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getPlantId() { return plantId; }
    public void setPlantId(UUID plantId) { this.plantId = plantId; }

    public UUID getDiagnosisId() { return diagnosisId; }
    public void setDiagnosisId(UUID diagnosisId) { this.diagnosisId = diagnosisId; }

    public String getTreatmentType() { return treatmentType; }
    public void setTreatmentType(String treatmentType) { this.treatmentType = treatmentType; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public OffsetDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(OffsetDateTime appliedAt) { this.appliedAt = appliedAt; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
