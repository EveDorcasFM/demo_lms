package com.dorcas.demo_lms.application.port.in;

import java.util.List;

import com.dorcas.demo_lms.domain.model.User;

public interface GetUserUseCase {
    User getUserById(Long id);
    List<User> getAllUsers();
}
