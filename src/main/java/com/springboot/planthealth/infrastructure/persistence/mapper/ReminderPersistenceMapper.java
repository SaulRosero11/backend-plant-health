package com.springboot.planthealth.infrastructure.persistence.mapper;

import com.springboot.planthealth.domain.enums.ReminderType;
import com.springboot.planthealth.domain.model.Reminder;
import com.springboot.planthealth.infrastructure.persistence.entity.ReminderEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReminderPersistenceMapper {

    default Reminder toDomain(ReminderEntity entity) {
        if (entity == null) return null;
        Reminder r = new Reminder();
        r.setId(entity.getId());
        r.setUserId(entity.getUserId());
        r.setPlantId(entity.getPlantId());
        r.setReminderType(entity.getReminderType() != null ? ReminderType.valueOf(entity.getReminderType()) : null);
        r.setDueAt(entity.getDueAt());
        r.setDone(entity.isDone());
        r.setNotes(entity.getNotes());
        r.setCreatedAt(entity.getCreatedAt());
        r.setUpdatedAt(entity.getUpdatedAt());
        return r;
    }

    default ReminderEntity toEntity(Reminder domain) {
        if (domain == null) return null;
        ReminderEntity e = new ReminderEntity();
        e.setId(domain.getId());
        e.setUserId(domain.getUserId());
        e.setPlantId(domain.getPlantId());
        e.setReminderType(domain.getReminderType() != null ? domain.getReminderType().name() : null);
        e.setDueAt(domain.getDueAt());
        e.setDone(domain.isDone());
        e.setNotes(domain.getNotes());
        e.setCreatedAt(domain.getCreatedAt());
        e.setUpdatedAt(domain.getUpdatedAt());
        return e;
    }
}
