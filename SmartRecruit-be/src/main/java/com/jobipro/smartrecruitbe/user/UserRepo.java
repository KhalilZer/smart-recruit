package com.jobipro.smartrecruitbe.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepo extends JpaRepository<UserEntity,UUID> {

    boolean existsByEmail(String email);
    Optional<UserEntity> findByEmail(String email);

}
