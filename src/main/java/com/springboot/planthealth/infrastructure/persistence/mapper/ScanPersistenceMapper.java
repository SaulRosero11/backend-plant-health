package com.springboot.planthealth.infrastructure.persistence.mapper;

import com.springboot.planthealth.domain.model.Scan;
import com.springboot.planthealth.infrastructure.persistence.entity.ScanEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ScanPersistenceMapper {

    default Scan toDomain(ScanEntity entity) {
        if (entity == null) return null;
        Scan s = new Scan();
        s.setId(entity.getId());
        s.setPlantId(entity.getPlantId());
        s.setUserId(entity.getUserId());
        s.setScanImageUrl(entity.getScanImageUrl());
        s.setScannedAt(entity.getScannedAt());
        s.setCreatedAt(entity.getCreatedAt());
        return s;
    }

    default ScanEntity toEntity(Scan domain) {
        if (domain == null) return null;
        ScanEntity e = new ScanEntity();
        e.setId(domain.getId());
        e.setPlantId(domain.getPlantId());
        e.setUserId(domain.getUserId());
        e.setScanImageUrl(domain.getScanImageUrl());
        e.setScannedAt(domain.getScannedAt());
        e.setCreatedAt(domain.getCreatedAt());
        return e;
    }
}
