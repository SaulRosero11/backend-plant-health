package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.CropCatalogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaCropCatalogRepository extends JpaRepository<CropCatalogEntity, String> {
}
