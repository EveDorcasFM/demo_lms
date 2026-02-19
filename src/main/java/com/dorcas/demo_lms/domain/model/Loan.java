package com.dorcas.demo_lms.domain.model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Loan {

  private Long id;
  private User user;
  private Book book;
  private LocalDate loanDate;
  private LocalDate returnDate;
  private Double penalty;

}
