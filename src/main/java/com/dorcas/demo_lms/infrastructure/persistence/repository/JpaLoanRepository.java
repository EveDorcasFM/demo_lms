package com.dorcas.demo_lms.infrastructure.persistence.repository;

import com.dorcas.demo_lms.infrastructure.persistence.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaLoanRepository extends JpaRepository<LoanEntity, Long> {

}
