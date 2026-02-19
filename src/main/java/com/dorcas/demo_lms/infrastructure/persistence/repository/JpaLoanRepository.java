package com.dorcas.demo_lms.infrastructure.persistence.repository;

import com.dorcas.demo_lms.infrastructure.persistence.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface JpaLoanRepository extends JpaRepository<LoanEntity, Long> {
    long countByUserIdAndReturnDateIsNull(Long userId);

    List<LoanEntity> findByReturnDateIsNull();

    List<LoanEntity> findByReturnDateIsNotNull();

    @Query("SELECT l FROM LoanEntity l WHERE l.returnDate IS NULL AND l.loanDate < :dueDate")
    List<LoanEntity> findOverdue(@Param("dueDate") LocalDate dueDate);
}
