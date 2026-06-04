package com.springboot.planthealth.infrastructure.persistence.adapter;

import com.springboot.planthealth.domain.model.User;
import com.springboot.planthealth.domain.model.UserProfile;
import com.springboot.planthealth.domain.repository.IUserProfileReader;
import com.springboot.planthealth.domain.repository.IUserReader;
import com.springboot.planthealth.domain.repository.IUserWriter;
import com.springboot.planthealth.infrastructure.persistence.mapper.UserPersistenceMapper;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaUserProfileRepository;
import com.springboot.planthealth.infrastructure.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements IUserReader, IUserWriter, IUserProfileReader {

    private final JpaUserRepository jpaUserRepository;
    private final JpaUserProfileRepository jpaUserProfileRepository;
    private final UserPersistenceMapper mapper;

    @Override
    public Optional<User> findById(UUID id) {
        return jpaUserRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmailAndDeletedAtIsNull(email).map(mapper::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmailAndDeletedAtIsNull(email);
    }

    @Override
    public User save(User user) {
        var entity = mapper.toEntity(user);
        return mapper.toDomain(jpaUserRepository.save(entity));
    }

    @Override
    public UserProfile saveProfile(UserProfile profile) {
        var entity = mapper.profileToEntity(profile);
        return mapper.profileToDomain(jpaUserProfileRepository.save(entity));
    }

    @Override
    public void softDeleteById(UUID id) {
        jpaUserRepository.softDeleteById(id, OffsetDateTime.now());
    }

    @Override
    public void updateProfile(UserProfile profile) {
        var entity = mapper.profileToEntity(profile);
        jpaUserProfileRepository.save(entity);
    }

    @Override
    public Optional<UserProfile> findByUserId(UUID userId) {
        return jpaUserProfileRepository.findByUserId(userId).map(mapper::profileToDomain);
    }
}
