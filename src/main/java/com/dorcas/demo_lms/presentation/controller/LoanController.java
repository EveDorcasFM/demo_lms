package com.dorcas.demo_lms.presentation.controller;

import com.dorcas.demo_lms.application.port.in.loans.BorrowBookUseCase;
import com.dorcas.demo_lms.application.port.in.loans.ReturnBookUseCase;
import com.dorcas.demo_lms.application.port.in.loans.GetActiveLoansUseCase;
import com.dorcas.demo_lms.application.port.in.loans.GetOverdueLoansUseCase;
import com.dorcas.demo_lms.application.port.in.loans.GetReturnedLoansUseCase;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.presentation.dto.loans.LoanCreateRequest;
import com.dorcas.demo_lms.presentation.dto.loans.LoanResponse;
import com.dorcas.demo_lms.presentation.mapper.LoanDtoMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

  private final BorrowBookUseCase borrowBookUseCase;
  private final ReturnBookUseCase returnBookUseCase;
  private final GetActiveLoansUseCase getActiveLoansUseCase;
  private final GetReturnedLoansUseCase getReturnedLoansUseCase;
  private final GetOverdueLoansUseCase getOverdueLoansUseCase;
  private final LoanDtoMapper mapper;

  @PostMapping("/borrow")
  public ResponseEntity<LoanResponse> borrowBook(@Valid @RequestBody LoanCreateRequest request) {
    Loan loan = borrowBookUseCase.borrowBook(request.userId(), request.bookId());
    LoanResponse response = mapper.toResponse(loan);
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(response);
  }

  @PostMapping("/{id}/return")
  public ResponseEntity<LoanResponse> returnBook(@PathVariable Long id) {
    Loan loan = returnBookUseCase.returnBook(id);
    LoanResponse response = mapper.toResponse(loan);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @GetMapping("/active")
  public ResponseEntity<List<LoanResponse>> getActiveLoans() {
      List<Loan> loans = getActiveLoansUseCase.getActiveLoans();
      List<LoanResponse> response = loans.stream()
              .map(mapper::toResponse)
              .collect(Collectors.toList());
      return ResponseEntity.ok(response);
  }

  @GetMapping("/returned")
  public ResponseEntity<List<LoanResponse>> getReturnedLoans() {
      List<Loan> loans = getReturnedLoansUseCase.getReturnedLoans();
      List<LoanResponse> response = loans.stream()
              .map(mapper::toResponse)
              .collect(Collectors.toList());
      return ResponseEntity.ok(response);
  }

  @GetMapping("/overdue")
  public ResponseEntity<List<LoanResponse>> getOverdueLoans() {
      List<Loan> loans = getOverdueLoansUseCase.getOverdueLoans();
      List<LoanResponse> response = loans.stream()
              .map(mapper::toResponse)
              .collect(Collectors.toList());
      return ResponseEntity.ok(response);
  }

}
