package com.springboot.planthealth.infrastructure.seed;

import com.springboot.planthealth.infrastructure.persistence.entity.CropCatalogEntity;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaCropCatalogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CropCatalogSeeder implements ApplicationRunner {

    private final JpaCropCatalogRepository repo;

    @Override
    public void run(ApplicationArguments args) {
        if (repo.count() > 0) return;

        log.info("Seeding crop catalog with 13 crops...");
        repo.saveAll(List.of(
            crop("apple",       "Manzana",         "Apple",        180),
            crop("blueberry",   "Arándano",        "Blueberry",     90),
            crop("cherry",      "Cereza",          "Cherry",       120),
            crop("corn",        "Maíz",            "Corn",         100),
            crop("grape",       "Uva",             "Grape",        150),
            crop("orange",      "Naranja",         "Orange",       200),
            crop("peach",       "Melocotón",       "Peach",        130),
            crop("bell_pepper", "Pimiento morrón", "Bell Pepper",   90),
            crop("potato",      "Papa",            "Potato",       100),
            crop("squash",      "Calabaza",        "Squash",        85),
            crop("strawberry",  "Fresa",           "Strawberry",    60),
            crop("soybean",     "Soja",            "Soybean",      120),
            crop("tomato",      "Tomate",          "Tomato",        80)
        ));
        log.info("Crop catalog seeded successfully.");
    }

    private CropCatalogEntity crop(String key, String es, String en, int days) {
        CropCatalogEntity e = new CropCatalogEntity();
        e.setCropKey(key);
        e.setDisplayNameEs(es);
        e.setDisplayNameEn(en);
        e.setHarvestCycleDays(days);
        return e;
    }
}
