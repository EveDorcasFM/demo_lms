package com.dorcas.demo_lms.presentation.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record LoanResponse(
  Long id,
  Long userId,
  Long bookId,
  LocalDate loanDate,
  LocalDate returnDate,
  Double penalty
) {

}
