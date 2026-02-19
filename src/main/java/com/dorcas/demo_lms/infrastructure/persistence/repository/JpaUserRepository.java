package com.dorcas.demo_lms.infrastructure.persistence.repository;

import com.dorcas.demo_lms.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {

}


