package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.Reminder;
import com.springboot.planthealth.domain.repository.IReminderReader;
import com.springboot.planthealth.domain.repository.IReminderWriter;
import com.springboot.planthealth.infrastructure.persistence.mapper.ReminderPersistenceMapper;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaReminderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ReminderRepositoryAdapter implements IReminderReader, IReminderWriter {

    private final JpaReminderRepository jpaReminderRepository;
    private final ReminderPersistenceMapper mapper;

    @Override
    public Optional<Reminder> findById(UUID id) {
        return jpaReminderRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Reminder> findAllByUserId(UUID userId) {
        return jpaReminderRepository.findAllByUserIdOrderByDueAtAsc(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Reminder> findPendingByUserId(UUID userId) {
        return jpaReminderRepository.findAllByUserIdAndDoneIsFalseOrderByDueAtAsc(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Reminder> findDoneByUserId(UUID userId) {
        return jpaReminderRepository.findAllByUserIdAndDoneIsTrueOrderByDueAtAsc(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public Reminder save(Reminder reminder) {
        return mapper.toDomain(jpaReminderRepository.save(mapper.toEntity(reminder)));
    }

    @Override
    public void deleteById(UUID id) {
        jpaReminderRepository.deleteById(id);
    }
}
