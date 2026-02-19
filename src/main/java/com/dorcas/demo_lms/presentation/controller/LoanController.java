package com.dorcas.demo_lms.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dorcas.demo_lms.application.port.in.BorrowBookUseCase;
import com.dorcas.demo_lms.application.port.in.ReturnBookUseCase;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.presentation.dto.LoanCreateRequest;
import com.dorcas.demo_lms.presentation.dto.LoanResponse;
import com.dorcas.demo_lms.presentation.mapper.LoanDtoMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final BorrowBookUseCase borrowBookUseCase;
    private final ReturnBookUseCase returnBookUseCase;
    private final LoanDtoMapper mapper;

    @PostMapping("/borrow")
    public ResponseEntity<LoanResponse> borrowBook(@RequestBody LoanCreateRequest request) {
        Loan loan = borrowBookUseCase.borrowBook(request.getUserId(), request.getBookId());
        return new ResponseEntity<>(mapper.toResponse(loan), HttpStatus.CREATED);
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<LoanResponse> returnBook(@PathVariable Long id) {
        Loan loan = returnBookUseCase.returnBook(id);
        return ResponseEntity.ok(mapper.toResponse(loan));
    }
}
