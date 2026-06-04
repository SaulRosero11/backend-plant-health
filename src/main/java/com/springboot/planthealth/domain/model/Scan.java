package com.springboot.planthealth.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public class Scan {
    private UUID id;
    private UUID plantId;
    private UUID userId;
    private String scanImageUrl;
    private OffsetDateTime scannedAt;
    private OffsetDateTime createdAt;

    public Scan() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getPlantId() { return plantId; }
    public void setPlantId(UUID plantId) { this.plantId = plantId; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getScanImageUrl() { return scanImageUrl; }
    public void setScanImageUrl(String scanImageUrl) { this.scanImageUrl = scanImageUrl; }

    public OffsetDateTime getScannedAt() { return scannedAt; }
    public void setScannedAt(OffsetDateTime scannedAt) { this.scannedAt = scannedAt; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
