package com.springboot.planthealth.domain.model;

import com.springboot.planthealth.domain.enums.HealthStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public class Plant {
    private UUID id;
    private UUID userId;
    private String cropKey;
    private String nickname;
    private HealthStatus healthStatus;
    private BigDecimal currentConfidence;
    private String currentDisease;
    private BigDecimal treatmentProgress;
    private OffsetDateTime nextTreatmentAt;
    private OffsetDateTime harvestEstimateAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private OffsetDateTime deletedAt;

    public Plant() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getCropKey() { return cropKey; }
    public void setCropKey(String cropKey) { this.cropKey = cropKey; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public HealthStatus getHealthStatus() { return healthStatus; }
    public void setHealthStatus(HealthStatus healthStatus) { this.healthStatus = healthStatus; }

    public BigDecimal getCurrentConfidence() { return currentConfidence; }
    public void setCurrentConfidence(BigDecimal currentConfidence) { this.currentConfidence = currentConfidence; }

    public String getCurrentDisease() { return currentDisease; }
    public void setCurrentDisease(String currentDisease) { this.currentDisease = currentDisease; }

    public BigDecimal getTreatmentProgress() { return treatmentProgress; }
    public void setTreatmentProgress(BigDecimal treatmentProgress) { this.treatmentProgress = treatmentProgress; }

    public OffsetDateTime getNextTreatmentAt() { return nextTreatmentAt; }
    public void setNextTreatmentAt(OffsetDateTime nextTreatmentAt) { this.nextTreatmentAt = nextTreatmentAt; }

    public OffsetDateTime getHarvestEstimateAt() { return harvestEstimateAt; }
    public void setHarvestEstimateAt(OffsetDateTime harvestEstimateAt) { this.harvestEstimateAt = harvestEstimateAt; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }

    public OffsetDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(OffsetDateTime deletedAt) { this.deletedAt = deletedAt; }
}
