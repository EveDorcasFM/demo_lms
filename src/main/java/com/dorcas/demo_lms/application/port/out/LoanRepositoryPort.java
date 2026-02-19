package com.dorcas.demo_lms.application.port.out;

import com.dorcas.demo_lms.domain.model.Loan;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanRepositoryPort {

  Loan save(Loan loan);

  Optional<Loan> findById(Long id);
    
  long countActiveLoans(Long userId);

  List<Loan> findActiveLoans();

  List<Loan> findReturnedLoans();

  List<Loan> findOverdueLoans(LocalDate dueDate);
}
