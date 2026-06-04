package com.springboot.planthealth.presentation.mapper;

import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.presentation.dto.response.PlantCardResponse;
import com.springboot.planthealth.presentation.dto.response.PlantDetailResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlantPresentationMapper {

    default PlantCardResponse toCard(Plant plant, CropCatalog crop) {
        return new PlantCardResponse(
                plant.getId(), plant.getCropKey(),
                crop != null ? crop.getDisplayNameEs() : plant.getCropKey(),
                plant.getNickname(),
                crop != null ? crop.getAestheticImageUrl() : null,
                plant.getHealthStatus().name(), plant.getCurrentDisease(),
                plant.getCurrentConfidence(), plant.getTreatmentProgress(), plant.getNextTreatmentAt()
        );
    }

    default PlantDetailResponse toDetail(Plant plant, CropCatalog crop) {
        return new PlantDetailResponse(
                plant.getId(), plant.getCropKey(),
                crop != null ? crop.getDisplayNameEs() : plant.getCropKey(),
                plant.getNickname(),
                crop != null ? crop.getAestheticImageUrl() : null,
                plant.getHealthStatus().name(), plant.getCurrentDisease(),
                plant.getCurrentConfidence(), plant.getTreatmentProgress(),
                plant.getNextTreatmentAt(), plant.getHarvestEstimateAt(), plant.getCreatedAt()
        );
    }
}
