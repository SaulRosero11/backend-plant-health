package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.inventory.GetInventorySummaryUseCaseImpl;
import com.springboot.planthealth.presentation.dto.response.InventorySummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final GetInventorySummaryUseCaseImpl getInventorySummaryUseCase;

    @GetMapping("/summary")
    public ResponseEntity<InventorySummaryResponse> summary(@AuthenticationPrincipal UUID userId) {
        return ResponseEntity.ok(getInventorySummaryUseCase.execute(userId));
    }
}
