package com.dorcas.demo_lms.application.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dorcas.demo_lms.application.port.in.loans.BorrowBookUseCase;
import com.dorcas.demo_lms.application.port.in.loans.GetActiveLoansUseCase;
import com.dorcas.demo_lms.application.port.in.loans.GetOverdueLoansUseCase;
import com.dorcas.demo_lms.application.port.in.loans.GetReturnedLoansUseCase;
import com.dorcas.demo_lms.application.port.in.loans.ReturnBookUseCase;
import com.dorcas.demo_lms.application.port.out.BookRepositoryPort;
import com.dorcas.demo_lms.application.port.out.LoanRepositoryPort;
import com.dorcas.demo_lms.application.port.out.UserRepositoryPort;
import com.dorcas.demo_lms.domain.exception.BookNotAvailableException;
import com.dorcas.demo_lms.domain.exception.BookNotFoundException;
import com.dorcas.demo_lms.domain.exception.LoanNotFoundException;
import com.dorcas.demo_lms.domain.exception.MaxLoanLimitExceededException;
import com.dorcas.demo_lms.domain.exception.UserNotFoundException;
import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.domain.model.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanService implements BorrowBookUseCase, ReturnBookUseCase, GetActiveLoansUseCase, GetReturnedLoansUseCase, GetOverdueLoansUseCase {

  private final LoanRepositoryPort loanRepositoryPort;
  private final BookRepositoryPort bookRepositoryPort;
  private final UserRepositoryPort userRepositoryPort;
  
  private static final int MAX_LOANS = 3;
  private static final int LOAN_DURATION_DAYS = 14;
  private static final double DAILY_PENALTY_AMOUNT = 5.0;

  @Override
  @Transactional
  public Loan borrowBook(Long userId, Long bookId) {
    User user = userRepositoryPort.findById(userId)
      .orElseThrow(() -> new UserNotFoundException(userId));
      
    long activeLoans = loanRepositoryPort.countActiveLoans(userId);
    if (activeLoans >= MAX_LOANS) {
        throw new MaxLoanLimitExceededException(userId);
    }
    
    Book book = bookRepositoryPort.findById(bookId)
      .orElseThrow(() -> new BookNotFoundException(bookId));

    if (!book.isAvailable()) {
      throw new BookNotAvailableException(bookId);
    }

    book.setAvailable(false);
    bookRepositoryPort.save(book);

    Loan loan = Loan.builder()
      .user(user)
      .book(book)
      .loanDate(LocalDate.now())
      .build();
    return loanRepositoryPort.save(loan);
  }

  @Override
  @Transactional
  public Loan returnBook(Long loanId) {
    Loan loan = loanRepositoryPort.findById(loanId)
      .orElseThrow(() -> new LoanNotFoundException(loanId));

    Book book = loan.getBook();
    book.setAvailable(true);
    bookRepositoryPort.save(book);

    LocalDate returnDate = LocalDate.now();
    loan.setReturnDate(returnDate);
    
    LocalDate dueDate = loan.getLoanDate().plusDays(LOAN_DURATION_DAYS);
    if (returnDate.isAfter(dueDate)) {
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        double penalty = overdueDays * DAILY_PENALTY_AMOUNT;
        loan.setPenalty(penalty);
    } else {
        loan.setPenalty(0.0);
    }
    
    return loanRepositoryPort.save(loan);
  }

  @Transactional(readOnly = true)
  @Override
  public List<Loan> getActiveLoans() {
    return loanRepositoryPort.findActiveLoans();
  }

  @Transactional(readOnly = true)
  @Override
  public List<Loan> getReturnedLoans() {
    return loanRepositoryPort.findReturnedLoans();
  }

  @Transactional(readOnly = true)
  @Override
  public List<Loan> getOverdueLoans() {
    return loanRepositoryPort.findOverdueLoans(LocalDate.now().minusDays(LOAN_DURATION_DAYS));
  }

}
