package com.springboot.planthealth.application.usecase.reminder;

import com.springboot.planthealth.domain.enums.ReminderType;
import com.springboot.planthealth.domain.exception.ForbiddenResourceException;
import com.springboot.planthealth.domain.exception.PlantNotFoundException;
import com.springboot.planthealth.domain.model.Plant;
import com.springboot.planthealth.domain.model.Reminder;
import com.springboot.planthealth.domain.repository.IPlantReader;
import com.springboot.planthealth.domain.repository.IReminderReader;
import com.springboot.planthealth.domain.repository.IReminderWriter;
import com.springboot.planthealth.presentation.dto.response.ReminderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReminderUseCasesImpl {

    private final IReminderReader reminderReader;
    private final IReminderWriter reminderWriter;
    private final IPlantReader plantReader;

    public List<ReminderResponse> list(UUID userId, String status) {
        List<Reminder> reminders = switch (status != null ? status.toLowerCase() : "all") {
            case "pending" -> reminderReader.findPendingByUserId(userId);
            case "done" -> reminderReader.findDoneByUserId(userId);
            default -> reminderReader.findAllByUserId(userId);
        };
        return reminders.stream().map(this::toResponse).toList();
    }

    @Transactional
    public ReminderResponse create(UUID userId, String reminderType, UUID plantId,
                                    OffsetDateTime dueAt, String notes) {
        if (plantId != null) {
            Plant plant = plantReader.findById(plantId)
                    .orElseThrow(() -> new PlantNotFoundException("Planta no encontrada"));
            if (!plant.getUserId().equals(userId)) {
                throw new ForbiddenResourceException("No tienes acceso a esta planta");
            }
        }

        Reminder reminder = new Reminder();
        reminder.setUserId(userId);
        reminder.setPlantId(plantId);
        reminder.setReminderType(ReminderType.valueOf(reminderType));
        reminder.setDueAt(dueAt);
        reminder.setDone(false);
        reminder.setNotes(notes);
        reminder.setCreatedAt(OffsetDateTime.now());
        reminder.setUpdatedAt(OffsetDateTime.now());
        return toResponse(reminderWriter.save(reminder));
    }

    @Transactional
    public ReminderResponse update(UUID userId, UUID reminderId, Boolean isDone,
                                    OffsetDateTime dueAt, String notes) {
        Reminder reminder = reminderReader.findById(reminderId)
                .orElseThrow(() -> new ForbiddenResourceException("Recordatorio no encontrado"));

        if (!reminder.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a este recordatorio");
        }

        if (isDone != null) reminder.setDone(isDone);
        if (dueAt != null) reminder.setDueAt(dueAt);
        if (notes != null) reminder.setNotes(notes);
        reminder.setUpdatedAt(OffsetDateTime.now());
        return toResponse(reminderWriter.save(reminder));
    }

    @Transactional
    public void delete(UUID userId, UUID reminderId) {
        Reminder reminder = reminderReader.findById(reminderId)
                .orElseThrow(() -> new ForbiddenResourceException("Recordatorio no encontrado"));

        if (!reminder.getUserId().equals(userId)) {
            throw new ForbiddenResourceException("No tienes acceso a este recordatorio");
        }
        reminderWriter.deleteById(reminderId);
    }

    private ReminderResponse toResponse(Reminder r) {
        return new ReminderResponse(r.getId(),
                r.getReminderType() != null ? r.getReminderType().name() : null,
                r.getPlantId(), r.getDueAt(), r.isDone(), r.getNotes());
    }
}
