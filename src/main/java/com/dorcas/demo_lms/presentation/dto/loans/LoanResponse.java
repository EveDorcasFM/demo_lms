package com.dorcas.demo_lms.presentation.dto.loans;

import java.time.LocalDate;

import lombok.Builder;

@Builder
public record LoanResponse(
  Long id,
  Long userId,
  Long bookId,
  LocalDate loanDate,
  LocalDate returnDate,
  LocalDate maxReturnDate,
  Double penalty
) {

}
