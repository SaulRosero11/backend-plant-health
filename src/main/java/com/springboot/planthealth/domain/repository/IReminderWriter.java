package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.Reminder;

import java.util.UUID;

public interface IReminderWriter {
    Reminder save(Reminder reminder);
    void deleteById(UUID id);
}
