package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.Scan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IScanWriter {
    Scan save(Scan scan);
    Optional<Scan> findById(UUID id);
    List<Scan> findAllByPlantIdOrderByScannedAtDesc(UUID plantId);
}
