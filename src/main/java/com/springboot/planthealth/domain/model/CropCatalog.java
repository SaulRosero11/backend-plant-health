package com.springboot.planthealth.domain.model;

import java.time.OffsetDateTime;

public class CropCatalog {
    private String cropKey;
    private String displayNameEs;
    private String displayNameEn;
    private String aestheticImageUrl;
    private Integer harvestCycleDays;
    private OffsetDateTime createdAt;

    public CropCatalog() {}

    public String getCropKey() { return cropKey; }
    public void setCropKey(String cropKey) { this.cropKey = cropKey; }

    public String getDisplayNameEs() { return displayNameEs; }
    public void setDisplayNameEs(String displayNameEs) { this.displayNameEs = displayNameEs; }

    public String getDisplayNameEn() { return displayNameEn; }
    public void setDisplayNameEn(String displayNameEn) { this.displayNameEn = displayNameEn; }

    public String getAestheticImageUrl() { return aestheticImageUrl; }
    public void setAestheticImageUrl(String aestheticImageUrl) { this.aestheticImageUrl = aestheticImageUrl; }

    public Integer getHarvestCycleDays() { return harvestCycleDays; }
    public void setHarvestCycleDays(Integer harvestCycleDays) { this.harvestCycleDays = harvestCycleDays; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
