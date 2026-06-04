package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.Plant;

import java.util.UUID;

public interface IPlantWriter {
    Plant save(Plant plant);
    void softDeleteById(UUID id);
}
