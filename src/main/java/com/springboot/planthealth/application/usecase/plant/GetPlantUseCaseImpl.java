package com.springboot.planthealth.application.usecase.plant;

import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.presentation.dto.response.PlantDetailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetPlantUseCaseImpl {

    private final IPlantReader plantReader;
    private final ICropCatalogReader cropCatalogReader;

    public PlantDetailResponse execute(UUID userId, UUID plantId) {
        Plant plant = plantReader.findById(plantId)
                .orElseThrow(() -> new ForbiddenResourceException("No tienes acceso a esta planta"));

        if (!plant.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a esta planta");
        }

        CropCatalog crop = cropCatalogReader.findByCropKey(plant.getCropKey()).orElse(null);
        String displayName = crop != null ? crop.getDisplayNameEs() : plant.getCropKey();
        String aestheticUrl = crop != null ? crop.getAestheticImageUrl() : null;

        return new PlantDetailResponse(
                plant.getId(), plant.getCropKey(), displayName, plant.getNickname(), aestheticUrl,
                plant.getHealthStatus().name(), plant.getCurrentDisease(), plant.getCurrentConfidence(),
                plant.getTreatmentProgress(), plant.getNextTreatmentAt(), plant.getHarvestEstimateAt(), plant.getCreatedAt()
        );
    }
}
