package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.ReminderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaReminderRepository extends JpaRepository<ReminderEntity, UUID> {
    List<ReminderEntity> findAllByUserIdOrderByDueAtAsc(UUID userId);
    List<ReminderEntity> findAllByUserIdAndDoneIsFalseOrderByDueAtAsc(UUID userId);
    List<ReminderEntity> findAllByUserIdAndDoneIsTrueOrderByDueAtAsc(UUID userId);
}
