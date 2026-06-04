package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.TreatmentLog;

import java.util.List;
import java.util.UUID;

public interface ITreatmentLogWriter {
    TreatmentLog save(TreatmentLog log);
    List<TreatmentLog> findAllByPlantId(UUID plantId);
}
