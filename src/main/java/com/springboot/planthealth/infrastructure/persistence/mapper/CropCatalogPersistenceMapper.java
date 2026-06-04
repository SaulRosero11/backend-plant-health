package com.springboot.planthealth.infrastructure.persistence.mapper;

import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.infrastructure.persistence.entity.CropCatalogEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CropCatalogPersistenceMapper {

    default CropCatalog toDomain(CropCatalogEntity entity) {
        if (entity == null) return null;
        CropCatalog c = new CropCatalog();
        c.setCropKey(entity.getCropKey());
        c.setDisplayNameEs(entity.getDisplayNameEs());
        c.setDisplayNameEn(entity.getDisplayNameEn());
        c.setAestheticImageUrl(entity.getAestheticImageUrl());
        c.setHarvestCycleDays(entity.getHarvestCycleDays());
        c.setCreatedAt(entity.getCreatedAt());
        return c;
    }
}
