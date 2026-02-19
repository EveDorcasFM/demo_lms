package com.dorcas.demo_lms.domain.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Loan {

  public static final int LOAN_DURATION_DAYS = 14;

  private Long id;
  private User user;
  private Book book;
  private LocalDate loanDate;
  private LocalDate returnDate;
  private Double penalty;

}
