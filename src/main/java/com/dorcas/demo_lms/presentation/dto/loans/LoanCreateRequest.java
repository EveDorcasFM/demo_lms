package com.dorcas.demo_lms.presentation.dto.loans;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record LoanCreateRequest(
  @NotNull(message = "User ID is required")
  Long userId,

  @NotNull(message = "Book ID is required")
  Long bookId
) {

}
