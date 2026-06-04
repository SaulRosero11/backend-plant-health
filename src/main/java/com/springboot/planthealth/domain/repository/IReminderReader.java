package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.Reminder;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IReminderReader {
    Optional<Reminder> findById(UUID id);
    List<Reminder> findAllByUserId(UUID userId);
    List<Reminder> findPendingByUserId(UUID userId);
    List<Reminder> findDoneByUserId(UUID userId);
}
