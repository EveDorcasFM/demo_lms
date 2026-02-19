package com.dorcas.demo_lms.presentation.controller;

import com.dorcas.demo_lms.application.port.in.BorrowBookUseCase;
import com.dorcas.demo_lms.application.port.in.ReturnBookUseCase;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.presentation.dto.LoanCreateRequest;
import com.dorcas.demo_lms.presentation.dto.LoanResponse;
import com.dorcas.demo_lms.presentation.mapper.LoanDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

  private final BorrowBookUseCase borrowBookUseCase;
  private final ReturnBookUseCase returnBookUseCase;
  private final LoanDtoMapper mapper;

  @PostMapping("/borrow")
  public ResponseEntity<LoanResponse> borrowBook(@Valid @RequestBody LoanCreateRequest request) {
    Loan loan = borrowBookUseCase.borrowBook(request.userId(), request.bookId());
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(mapper.toResponse(loan));
  }

  @PostMapping("/{id}/return")
  public ResponseEntity<LoanResponse> returnBook(@PathVariable Long id) {
    Loan loan = returnBookUseCase.returnBook(id);
    return ResponseEntity.status(HttpStatus.OK).body(mapper.toResponse(loan));
  }

}
