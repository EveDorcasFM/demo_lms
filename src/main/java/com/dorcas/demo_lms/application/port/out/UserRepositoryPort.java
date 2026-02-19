package com.dorcas.demo_lms.application.port.out;

import java.util.List;
import java.util.Optional;

import com.dorcas.demo_lms.domain.model.User;

public interface UserRepositoryPort {
    User save(User user);
    Optional<User> findById(Long id);
    List<User> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
