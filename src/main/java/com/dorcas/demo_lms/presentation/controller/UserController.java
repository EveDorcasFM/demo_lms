package com.dorcas.demo_lms.presentation.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dorcas.demo_lms.application.port.in.CreateUserUseCase;
import com.dorcas.demo_lms.application.port.in.DeleteUserUseCase;
import com.dorcas.demo_lms.application.port.in.GetUserUseCase;
import com.dorcas.demo_lms.application.port.in.UpdateUserUseCase;
import com.dorcas.demo_lms.domain.model.User;
import com.dorcas.demo_lms.presentation.dto.UserCreateRequest;
import com.dorcas.demo_lms.presentation.dto.UserResponse;
import com.dorcas.demo_lms.presentation.dto.UserUpdateRequest;
import com.dorcas.demo_lms.presentation.mapper.UserDtoMapper;

import lombok.RequiredArgsConstructor;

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
    public ResponseEntity<UserResponse> createUser(@RequestBody UserCreateRequest request) {
        User user = mapper.toDomain(request);
        User createdUser = createUserUseCase.createUser(user);
        return new ResponseEntity<>(mapper.toResponse(createdUser), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @RequestBody UserUpdateRequest request) {
        User user = mapper.toDomain(request);
        User updatedUser = updateUserUseCase.updateUser(id, user);
        return ResponseEntity.ok(mapper.toResponse(updatedUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        deleteUserUseCase.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        User user = getUserUseCase.getUserById(id);
        return ResponseEntity.ok(mapper.toResponse(user));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<User> users = getUserUseCase.getAllUsers();
        List<UserResponse> response = users.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
}
