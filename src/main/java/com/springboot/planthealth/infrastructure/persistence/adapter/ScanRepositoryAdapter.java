package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.Scan;
import com.springboot.planthealth.domain.repository.IScanWriter;
import com.springboot.planthealth.infrastructure.persistence.mapper.ScanPersistenceMapper;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaScanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ScanRepositoryAdapter implements IScanWriter {

    private final JpaScanRepository jpaScanRepository;
    private final ScanPersistenceMapper mapper;

    @Override
    public Scan save(Scan scan) {
        return mapper.toDomain(jpaScanRepository.save(mapper.toEntity(scan)));
    }

    @Override
    public Optional<Scan> findById(UUID id) {
        return jpaScanRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Scan> findAllByPlantIdOrderByScannedAtDesc(UUID plantId) {
        return jpaScanRepository.findAllByPlantIdOrderByScannedAtDesc(plantId)
                .stream().map(mapper::toDomain).toList();
    }
}
