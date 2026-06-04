package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.IPlantWriter;
import com.springboot.planthealth.infrastructure.persistence.mapper.PlantPersistenceMapper;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaPlantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PlantRepositoryAdapter implements IPlantReader, IPlantWriter {

    private final JpaPlantRepository jpaPlantRepository;
    private final PlantPersistenceMapper mapper;

    @Override
    public Optional<Plant> findById(UUID id) {
        return jpaPlantRepository.findByIdAndDeletedAtIsNull(id).map(mapper::toDomain);
    }

    @Override
    public List<Plant> findAllByUserId(UUID userId) {
        return jpaPlantRepository.findAllByUserIdAndDeletedAtIsNullOrderByCreatedAtDesc(userId)
                .stream().map(mapper::toDomain).toList();
    }

    @Override
    public Plant save(Plant plant) {
        return mapper.toDomain(jpaPlantRepository.save(mapper.toEntity(plant)));
    }

    @Override
    public void softDeleteById(UUID id) {
        jpaPlantRepository.softDeleteById(id, OffsetDateTime.now());
    }
}
