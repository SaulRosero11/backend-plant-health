package com.springboot.planthealth.infrastructure.persistence.mapper;

import com.springboot.planthealth.domain.enums.AccountStatus;
import com.springboot.planthealth.domain.enums.UsageType;
import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;
import com.springboot.planthealth.infrastructure.persistence.entity.UserEntity;
import com.springboot.planthealth.infrastructure.persistence.entity.UserProfileEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    default User toDomain(UserEntity entity) {
        if (entity == null) return null;
        User u = new User();
        u.setId(entity.getId());
        u.setEmail(entity.getEmail());
        u.setPasswordHash(entity.getPasswordHash());
        u.setAccountStatus(entity.getAccountStatus() != null ? AccountStatus.valueOf(entity.getAccountStatus()) : null);
        u.setEmailVerified(entity.isEmailVerified());
        u.setUsageType(entity.getUsageType() != null ? UsageType.valueOf(entity.getUsageType()) : null);
        u.setOnboardingCompleted(entity.isOnboardingCompleted());
        u.setCreatedAt(entity.getCreatedAt());
        u.setUpdatedAt(entity.getUpdatedAt());
        u.setDeletedAt(entity.getDeletedAt());
        return u;
    }

    default UserEntity toEntity(User domain) {
        if (domain == null) return null;
        UserEntity e = new UserEntity();
        e.setId(domain.getId());
        e.setEmail(domain.getEmail());
        e.setPasswordHash(domain.getPasswordHash());
        e.setAccountStatus(domain.getAccountStatus() != null ? domain.getAccountStatus().name() : null);
        e.setEmailVerified(domain.isEmailVerified());
        e.setUsageType(domain.getUsageType() != null ? domain.getUsageType().name() : null);
        e.setOnboardingCompleted(domain.isOnboardingCompleted());
        e.setCreatedAt(domain.getCreatedAt());
        e.setUpdatedAt(domain.getUpdatedAt());
        e.setDeletedAt(domain.getDeletedAt());
        return e;
    }

    default UserProfile profileToDomain(UserProfileEntity entity) {
        if (entity == null) return null;
        UserProfile p = new UserProfile();
        p.setUserId(entity.getUserId());
        p.setFullName(entity.getFullName());
        p.setAvatarUrl(entity.getAvatarUrl());
        p.setNotificationPrefs(entity.getNotificationPrefs());
        p.setUpdatedAt(entity.getUpdatedAt());
        return p;
    }

    default UserProfileEntity profileToEntity(UserProfile domain) {
        if (domain == null) return null;
        UserProfileEntity e = new UserProfileEntity();
        e.setUserId(domain.getUserId());
        e.setFullName(domain.getFullName());
        e.setAvatarUrl(domain.getAvatarUrl());
        e.setNotificationPrefs(domain.getNotificationPrefs());
        e.setUpdatedAt(domain.getUpdatedAt());
        return e;
    }
}
