package com.dorcas.demo_lms.application.service;

import com.dorcas.demo_lms.application.port.in.users.CreateUserUseCase;
import com.dorcas.demo_lms.application.port.in.users.DeleteUserUseCase;
import com.dorcas.demo_lms.application.port.in.users.GetUserUseCase;
import com.dorcas.demo_lms.application.port.in.users.UpdateUserUseCase;
import com.dorcas.demo_lms.application.port.out.UserRepositoryPort;
import com.dorcas.demo_lms.domain.exception.UserNotFoundException;
import com.dorcas.demo_lms.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements CreateUserUseCase, UpdateUserUseCase, DeleteUserUseCase, GetUserUseCase {

  private final UserRepositoryPort userRepositoryPort;

  @Override
  public User createUser(User user) {
    return userRepositoryPort.save(user);
  }

  @Override
  public User updateUser(Long id, User user) {
    if (!userRepositoryPort.existsById(id)) {
      throw new UserNotFoundException(id);
    }
    user.setId(id);
    return userRepositoryPort.save(user);
  }

  @Override
  public void deleteUser(Long id) {
    if (!userRepositoryPort.existsById(id)) {
      throw new UserNotFoundException(id);
    }
    userRepositoryPort.deleteById(id);
  }

  @Override
  public User getUserById(Long id) {
    return userRepositoryPort.findById(id)
      .orElseThrow(() -> new UserNotFoundException(id));
  }

  @Override
  public List<User> getAllUsers() {
    return userRepositoryPort.findAll();
  }

}
