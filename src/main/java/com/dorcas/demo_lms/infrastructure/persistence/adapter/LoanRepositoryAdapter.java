package com.dorcas.demo_lms.infrastructure.persistence.adapter;

import com.dorcas.demo_lms.application.port.out.LoanRepositoryPort;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.infrastructure.persistence.entity.LoanEntity;
import com.dorcas.demo_lms.infrastructure.persistence.mapper.LoanEntityMapper;
import com.dorcas.demo_lms.infrastructure.persistence.repository.JpaLoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class LoanRepositoryAdapter implements LoanRepositoryPort {

  private final JpaLoanRepository jpaLoanRepository;
  private final LoanEntityMapper mapper;

  @Override
  public Loan save(Loan loan) {
    LoanEntity loanEntity = mapper.toEntity(loan);
    LoanEntity savedLoanEntity = jpaLoanRepository.save(loanEntity);
    return mapper.toDomain(savedLoanEntity);
  }

  @Override
  public Optional<Loan> findById(Long id) {
    return jpaLoanRepository.findById(id).map(mapper::toDomain);
  }

  @Override
  public long countActiveLoans(Long userId) {
    return jpaLoanRepository.countByUserIdAndReturnDateIsNull(userId);
  }

  @Override
  public List<Loan> findActiveLoans() {
    return jpaLoanRepository.findByReturnDateIsNull().stream()
      .map(mapper::toDomain)
      .collect(Collectors.toList());
  }

  @Override
  public List<Loan> findReturnedLoans() {
    return jpaLoanRepository.findByReturnDateIsNotNull().stream()
      .map(mapper::toDomain)
      .collect(Collectors.toList());
  }

  @Override
  public List<Loan> findOverdueLoans(LocalDate dueDate) {
    return jpaLoanRepository.findOverdue(dueDate).stream()
      .map(mapper::toDomain)
      .collect(Collectors.toList());
  }

}
