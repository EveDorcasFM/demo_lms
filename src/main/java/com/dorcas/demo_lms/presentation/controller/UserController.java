package com.dorcas.demo_lms.presentation.controller;

import com.dorcas.demo_lms.application.port.in.CreateUserUseCase;
import com.dorcas.demo_lms.application.port.in.DeleteUserUseCase;
import com.dorcas.demo_lms.application.port.in.GetUserUseCase;
import com.dorcas.demo_lms.application.port.in.UpdateUserUseCase;
import com.dorcas.demo_lms.domain.model.User;
import com.dorcas.demo_lms.presentation.dto.UserCreateRequest;
import com.dorcas.demo_lms.presentation.dto.UserResponse;
import com.dorcas.demo_lms.presentation.dto.UserUpdateRequest;
import com.dorcas.demo_lms.presentation.mapper.UserDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

  private final CreateUserUseCase createUserUseCase;
  private final UpdateUserUseCase updateUserUseCase;
  private final DeleteUserUseCase deleteUserUseCase;
  private final GetUserUseCase getUserUseCase;
  private final UserDtoMapper mapper;

  @PostMapping
  public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request) {
    User user = mapper.toDomain(request);
    User createdUser = createUserUseCase.createUser(user);
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(mapper.toResponse(createdUser));
  }

  @PutMapping("/{id}")
  public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
    User user = mapper.toDomain(request);
    User updatedUser = updateUserUseCase.updateUser(id, user);
    return ResponseEntity
      .status(HttpStatus.OK)
      .body(mapper.toResponse(updatedUser));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
    deleteUserUseCase.deleteUser(id);
    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
    User user = getUserUseCase.getUserById(id);
    return ResponseEntity.status(HttpStatus.OK).body(mapper.toResponse(user));
  }

  @GetMapping
  public ResponseEntity<List<UserResponse>> getAllUsers() {
    List<User> users = getUserUseCase.getAllUsers();
    List<UserResponse> response = users.stream()
      .map(mapper::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

}
