package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface IUserReader {
    Optional<User> findById(UUID id);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
