package com.dorcas.demo_lms.application.port.out;

import java.util.Optional;

import com.dorcas.demo_lms.domain.model.Loan;

public interface LoanRepositoryPort {
    Loan save(Loan loan);
    Optional<Loan> findById(Long id);
}
