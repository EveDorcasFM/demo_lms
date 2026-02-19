package com.dorcas.demo_lms.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dorcas.demo_lms.application.port.in.users.CreateUserUseCase;
import com.dorcas.demo_lms.application.port.in.users.DeleteUserUseCase;
import com.dorcas.demo_lms.application.port.in.users.GetUserUseCase;
import com.dorcas.demo_lms.application.port.in.users.UpdateUserUseCase;
import com.dorcas.demo_lms.application.port.out.UserRepositoryPort;
import com.dorcas.demo_lms.domain.exception.UserNotFoundException;
import com.dorcas.demo_lms.domain.model.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements CreateUserUseCase, UpdateUserUseCase, DeleteUserUseCase, GetUserUseCase {

  private final UserRepositoryPort userRepositoryPort;

  @Transactional
  @Override
  public User createUser(User user) {
    return userRepositoryPort.save(user);
  }

  @Transactional
  @Override
  public User updateUser(Long id, User user) {
    if (!userRepositoryPort.existsById(id)) {
      throw new UserNotFoundException(id);
    }
    user.setId(id);
    return userRepositoryPort.save(user);
  }

  @Transactional
  @Override
  public void deleteUser(Long id) {
    if (!userRepositoryPort.existsById(id)) {
      throw new UserNotFoundException(id);
    }
    userRepositoryPort.deleteById(id);
  }

  @Transactional(readOnly = true)
  @Override
  public User getUserById(Long id) {
    return userRepositoryPort.findById(id)
      .orElseThrow(() -> new UserNotFoundException(id));
  }

  @Transactional(readOnly = true)
  @Override
  public List<User> getAllUsers() {
    return userRepositoryPort.findAll();
  }

}
