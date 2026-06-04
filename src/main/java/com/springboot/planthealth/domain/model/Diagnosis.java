package com.springboot.planthealth.domain.model;

import com.springboot.planthealth.domain.enums.HealthStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

public class Diagnosis {
    private UUID id;
    private UUID scanId;
    private String cropKey;
    private BigDecimal cropConfidence;
    private HealthStatus healthStatus;
    private String diseaseName;
    private BigDecimal diseaseConfidence;
    private String recommendedTreatment;
    private Map<String, Double> rawModelOutput;
    private OffsetDateTime createdAt;

    public Diagnosis() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getScanId() { return scanId; }
    public void setScanId(UUID scanId) { this.scanId = scanId; }

    public String getCropKey() { return cropKey; }
    public void setCropKey(String cropKey) { this.cropKey = cropKey; }

    public BigDecimal getCropConfidence() { return cropConfidence; }
    public void setCropConfidence(BigDecimal cropConfidence) { this.cropConfidence = cropConfidence; }

    public HealthStatus getHealthStatus() { return healthStatus; }
    public void setHealthStatus(HealthStatus healthStatus) { this.healthStatus = healthStatus; }

    public String getDiseaseName() { return diseaseName; }
    public void setDiseaseName(String diseaseName) { this.diseaseName = diseaseName; }

    public BigDecimal getDiseaseConfidence() { return diseaseConfidence; }
    public void setDiseaseConfidence(BigDecimal diseaseConfidence) { this.diseaseConfidence = diseaseConfidence; }

    public String getRecommendedTreatment() { return recommendedTreatment; }
    public void setRecommendedTreatment(String recommendedTreatment) { this.recommendedTreatment = recommendedTreatment; }

    public Map<String, Double> getRawModelOutput() { return rawModelOutput; }
    public void setRawModelOutput(Map<String, Double> rawModelOutput) { this.rawModelOutput = rawModelOutput; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
