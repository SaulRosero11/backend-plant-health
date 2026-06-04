package com.springboot.planthealth.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "crop_catalog")
@Getter @Setter
public class CropCatalogEntity {

    @Id
    @Column(name = "crop_key", length = 40)
    private String cropKey;

    @Column(name = "display_name_es", nullable = false, length = 80)
    private String displayNameEs;

    @Column(name = "display_name_en", nullable = false, length = 80)
    private String displayNameEn;

    @Column(name = "aesthetic_image_url", columnDefinition = "TEXT")
    private String aestheticImageUrl;

    @Column(name = "harvest_cycle_days")
    private Integer harvestCycleDays;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
