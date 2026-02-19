package com.dorcas.demo_lms.application.port.in.users;

import com.dorcas.demo_lms.domain.model.User;

public interface CreateUserUseCase {

  User createUser(User user);

}
