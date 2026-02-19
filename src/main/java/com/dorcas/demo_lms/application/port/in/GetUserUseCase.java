package com.dorcas.demo_lms.application.port.in;

import com.dorcas.demo_lms.domain.model.User;

import java.util.List;

public interface GetUserUseCase {

  User getUserById(Long id);

  List<User> getAllUsers();

}
