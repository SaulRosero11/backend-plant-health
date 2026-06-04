package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.Diagnosis;

import java.util.Optional;
import java.util.UUID;

public interface IDiagnosisWriter {
    Diagnosis save(Diagnosis diagnosis);
    Optional<Diagnosis> findByScanId(UUID scanId);
}
