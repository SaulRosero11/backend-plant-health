package com.springboot.planthealth.presentation.dto.response;

import java.util.List;

public record InventorySummaryResponse(Totals totals, List<CropSummary> byCrop) {

    public record Totals(long healthy, long treating, long sick) {}

    public record CropSummary(
        String cropKey,
        String displayName,
        String aestheticImageUrl,
        long count,
        long healthy,
        long treating,
        long sick
    ) {}
}
