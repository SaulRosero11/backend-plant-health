package com.springboot.planthealth.application.usecase.plant;

import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.IPlantWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeletePlantUseCaseImpl {

    private final IPlantReader plantReader;
    private final IPlantWriter plantWriter;

    @Transactional
    public void execute(UUID userId, UUID plantId) {
        Plant plant = plantReader.findById(plantId)
                .orElseThrow(() -> new ForbiddenResourceException("No tienes acceso a esta planta"));

        if (!plant.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a esta planta");
        }

        plantWriter.softDeleteById(plantId);
    }
}
