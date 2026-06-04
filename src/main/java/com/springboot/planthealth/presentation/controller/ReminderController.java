package com.springboot.planthealth.presentation.controller;

import com.springboot.planthealth.application.usecase.reminder.ReminderUseCasesImpl;
import com.springboot.planthealth.presentation.dto.request.CreateReminderRequest;
import com.springboot.planthealth.presentation.dto.request.UpdateReminderRequest;
import com.springboot.planthealth.presentation.dto.response.ReminderResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reminders")
@RequiredArgsConstructor
public class ReminderController {

    private final ReminderUseCasesImpl reminderUseCases;

    @GetMapping
    public ResponseEntity<List<ReminderResponse>> list(
            @AuthenticationPrincipal UUID userId,
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(reminderUseCases.list(userId, status));
    }

    @PostMapping
    public ResponseEntity<ReminderResponse> create(
            @AuthenticationPrincipal UUID userId,
            @Valid @RequestBody CreateReminderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reminderUseCases.create(userId, request.reminderType(),
                        request.plantId(), request.dueAt(), request.notes()));
    }

    @PatchMapping("/{reminderId}")
    public ResponseEntity<ReminderResponse> update(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID reminderId,
            @RequestBody UpdateReminderRequest request) {
        return ResponseEntity.ok(reminderUseCases.update(userId, reminderId,
                request.isDone(), request.dueAt(), request.notes()));
    }

    @DeleteMapping("/{reminderId}")
    public ResponseEntity<Void> delete(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID reminderId) {
        reminderUseCases.delete(userId, reminderId);
        return ResponseEntity.noContent().build();
    }
}
