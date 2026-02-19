package com.dorcas.demo_lms.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dorcas.demo_lms.infrastructure.persistence.entity.UserEntity;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {
}


