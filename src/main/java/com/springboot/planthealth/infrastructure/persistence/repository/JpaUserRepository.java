package com.springboot.planthealth.infrastructure.persistence.repository;

import com.springboot.planthealth.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmailAndDeletedAtIsNull(String email);
    boolean existsByEmailAndDeletedAtIsNull(String email);

    @Modifying
    @Query("UPDATE UserEntity u SET u.deletedAt = :now WHERE u.id = :id")
    void softDeleteById(UUID id, OffsetDateTime now);
}
