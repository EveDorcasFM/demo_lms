package com.dorcas.demo_lms.infrastructure.persistence.adapter;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.dorcas.demo_lms.application.port.out.LoanRepositoryPort;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.infrastructure.persistence.entity.LoanEntity;
import com.dorcas.demo_lms.infrastructure.persistence.mapper.LoanEntityMapper;
import com.dorcas.demo_lms.infrastructure.persistence.repository.JpaLoanRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoanAdapter implements LoanRepositoryPort {

    private final JpaLoanRepository jpaLoanRepository;
    private final LoanEntityMapper mapper;

    @Override
    public Loan save(Loan loan) {
        LoanEntity entity = mapper.toEntity(loan);
        LoanEntity savedEntity = jpaLoanRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return jpaLoanRepository.findById(id).map(mapper::toDomain);
    }
}
