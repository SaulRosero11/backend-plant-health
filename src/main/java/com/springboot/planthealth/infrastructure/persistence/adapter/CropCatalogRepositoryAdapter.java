package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.infrastructure.persistence.mapper.CropCatalogPersistenceMapper;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaCropCatalogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CropCatalogRepositoryAdapter implements ICropCatalogReader {

    private final JpaCropCatalogRepository jpaCropCatalogRepository;
    private final CropCatalogPersistenceMapper mapper;

    @Override
    public Optional<CropCatalog> findByCropKey(String cropKey) {
        return jpaCropCatalogRepository.findById(cropKey).map(mapper::toDomain);
    }

    @Override
    public List<CropCatalog> findAll() {
        return jpaCropCatalogRepository.findAll().stream().map(mapper::toDomain).toList();
    }
}
