package com.dorcas.demo_lms.application.port.out;

import com.dorcas.demo_lms.domain.model.Loan;

import java.util.Optional;

public interface LoanRepositoryPort {

  Loan save(Loan loan);

  Optional<Loan> findById(Long id);

}
