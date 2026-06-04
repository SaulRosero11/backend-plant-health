package com.springboot.planthealth.domain.repository;

import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;

import java.util.UUID;

public interface IUserWriter {
    User save(User user);
    UserProfile saveProfile(UserProfile profile);
    void softDeleteById(UUID id);
    void updateProfile(UserProfile profile);
}
