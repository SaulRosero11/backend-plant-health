package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.Diagnosis;
import com.springboot.planthealth.domain.repository.IDiagnosisWriter;
import com.springboot.planthealth.infrastructure.persistence.mapper.DiagnosisPersistenceMapper;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaDiagnosisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DiagnosisRepositoryAdapter implements IDiagnosisWriter {

    private final JpaDiagnosisRepository jpaDiagnosisRepository;
    private final DiagnosisPersistenceMapper mapper;

    @Override
    public Diagnosis save(Diagnosis diagnosis) {
        return mapper.toDomain(jpaDiagnosisRepository.save(mapper.toEntity(diagnosis)));
    }

    @Override
    public Optional<Diagnosis> findByScanId(UUID scanId) {
        return jpaDiagnosisRepository.findByScanId(scanId).map(mapper::toDomain);
    }
}
