package com.springboot.planthealth.application.usecase.inventory;

import com.springboot.planthealth.domain.enums.HealthStatus;
import com.springboot.planthealth.domain.model.CropCatalog;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.repository.ICropCatalogReader;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.presentation.dto.response.InventorySummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GetInventorySummaryUseCaseImpl {

    private final IPlantReader plantReader;
    private final ICropCatalogReader cropCatalogReader;

    public InventorySummaryResponse execute(UUID userId) {
        List<Plant> plants = plantReader.findAllByUserId(userId);
        Map<String, CropCatalog> catalog = cropCatalogReader.findAll()
                .stream().collect(Collectors.toMap(CropCatalog::getCropKey, c -> c));

        long healthy = plants.stream().filter(p -> p.getHealthStatus() == HealthStatus.HEALTHY).count();
        long treating = plants.stream().filter(p -> p.getHealthStatus() == HealthStatus.TREATING).count();
        long sick = plants.stream().filter(p -> p.getHealthStatus() == HealthStatus.SICK).count();

        Map<String, List<Plant>> byCrop = plants.stream().collect(Collectors.groupingBy(Plant::getCropKey));

        List<InventorySummaryResponse.CropSummary> cropSummaries = byCrop.entrySet().stream()
                .map(entry -> {
                    String cropKey = entry.getKey();
                    List<Plant> cropPlants = entry.getValue();
                    CropCatalog crop = catalog.get(cropKey);
                    long h = cropPlants.stream().filter(p -> p.getHealthStatus() == HealthStatus.HEALTHY).count();
                    long t = cropPlants.stream().filter(p -> p.getHealthStatus() == HealthStatus.TREATING).count();
                    long s = cropPlants.stream().filter(p -> p.getHealthStatus() == HealthStatus.SICK).count();
                    return new InventorySummaryResponse.CropSummary(
                            cropKey,
                            crop != null ? crop.getDisplayNameEs() : cropKey,
                            crop != null ? crop.getAestheticImageUrl() : null,
                            cropPlants.size(), h, t, s
                    );
                }).toList();

        return new InventorySummaryResponse(
                new InventorySummaryResponse.Totals(healthy, treating, sick),
                cropSummaries
        );
    }
}
