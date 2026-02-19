package com.dorcas.demo_lms.application.port.in;

import com.dorcas.demo_lms.domain.model.Loan;

public interface BorrowBookUseCase {

  Loan borrowBook(Long userId, Long bookId);

}
