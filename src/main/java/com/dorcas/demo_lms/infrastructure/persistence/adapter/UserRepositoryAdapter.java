package com.dorcas.demo_lms.infrastructure.persistence.adapter;

import com.dorcas.demo_lms.application.port.out.UserRepositoryPort;
import com.dorcas.demo_lms.domain.model.User;
import com.dorcas.demo_lms.infrastructure.persistence.entity.UserEntity;
import com.dorcas.demo_lms.infrastructure.persistence.mapper.UserEntityMapper;
import com.dorcas.demo_lms.infrastructure.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

  private final JpaUserRepository jpaUserRepository;
  private final UserEntityMapper mapper;

  @Override
  public User save(User user) {
    UserEntity userEntity = mapper.toEntity(user);
    UserEntity savedUserEntity = jpaUserRepository.save(userEntity);
    return mapper.toDomain(savedUserEntity);
  }

  @Override
  public Optional<User> findById(Long id) {
    return jpaUserRepository.findById(id)
      .map(mapper::toDomain);
  }

  @Override
  public List<User> findAll() {
    return jpaUserRepository.findAll().stream()
      .map(mapper::toDomain)
      .collect(Collectors.toList());
  }

  @Override
  public void deleteById(Long id) {
    jpaUserRepository.deleteById(id);
  }

  @Override
  public boolean existsById(Long id) {
    return jpaUserRepository.existsById(id);
  }

}
