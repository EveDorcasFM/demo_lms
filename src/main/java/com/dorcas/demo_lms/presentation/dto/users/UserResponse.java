package com.dorcas.demo_lms.presentation.dto.users;

import lombok.Builder;

@Builder
public record UserResponse(
  Long id,
  String firstName,
  String lastName,
  String email
) {

}
