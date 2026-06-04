package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.UserProfile;

import java.util.Optional;
import java.util.UUID;

public interface IUserProfileReader {
    Optional<UserProfile> findByUserId(UUID userId);
}
