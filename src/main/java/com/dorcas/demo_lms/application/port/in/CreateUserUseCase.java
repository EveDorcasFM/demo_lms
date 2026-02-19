package com.dorcas.demo_lms.application.port.in;

import com.dorcas.demo_lms.domain.model.User;

public interface CreateUserUseCase {
    User createUser(User user);
}
