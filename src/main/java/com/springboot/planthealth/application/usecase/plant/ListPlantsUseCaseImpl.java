package com.springboot.planthealth.application.usecase.plant;

import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.presentation.dto.response.PlantCardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ListPlantsUseCaseImpl {

    private final IPlantReader plantReader;
    private final ICropCatalogReader cropCatalogReader;

    public List<PlantCardResponse> execute(UUID userId) {
        Map<String, CropCatalog> catalog = cropCatalogReader.findAll()
                .stream().collect(Collectors.toMap(CropCatalog::getCropKey, c -> c));

        return plantReader.findAllByUserId(userId).stream()
                .map(p -> toCard(p, catalog.get(p.getCropKey())))
                .toList();
    }

    private PlantCardResponse toCard(Plant p, CropCatalog crop) {
        return new PlantCardResponse(
                p.getId(), p.getCropKey(),
                crop != null ? crop.getDisplayNameEs() : p.getCropKey(),
                p.getNickname(),
                crop != null ? crop.getAestheticImageUrl() : null,
                p.getHealthStatus().name(),
                p.getCurrentDisease(),
                p.getCurrentConfidence(),
                p.getTreatmentProgress(),
                p.getNextTreatmentAt()
        );
    }
}
