package com.dorcas.demo_lms.application.port.in.loans;

import com.dorcas.demo_lms.domain.model.Loan;
import java.util.List;

public interface GetOverdueLoansUseCase {
    List<Loan> getOverdueLoans();
}
