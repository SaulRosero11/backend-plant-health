package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.CropCatalog;

import java.util.List;
import java.util.Optional;

public interface ICropCatalogReader {
    Optional<CropCatalog> findByCropKey(String cropKey);
    List<CropCatalog> findAll();
}
