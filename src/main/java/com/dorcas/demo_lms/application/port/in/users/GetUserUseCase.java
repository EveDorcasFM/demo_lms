package com.dorcas.demo_lms.application.port.in.users;

import com.dorcas.demo_lms.domain.model.User;

import java.util.List;

public interface GetUserUseCase {

  User getUserById(Long id);

  List<User> getAllUsers();

}
