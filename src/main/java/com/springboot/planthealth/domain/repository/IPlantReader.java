package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.Plant;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IPlantReader {
    Optional<Plant> findById(UUID id);
    List<Plant> findAllByUserId(UUID userId);
}
