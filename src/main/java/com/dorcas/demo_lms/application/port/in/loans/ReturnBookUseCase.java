package com.dorcas.demo_lms.application.port.in.loans;

import com.dorcas.demo_lms.domain.model.Loan;

public interface ReturnBookUseCase {

  Loan returnBook(Long loanId);

}
