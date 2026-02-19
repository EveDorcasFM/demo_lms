package com.dorcas.demo_lms.presentation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.presentation.dto.loans.LoanResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LoanDtoMapper {

  @Mapping(source = "user.id", target = "userId")
  @Mapping(source = "book.id", target = "bookId")
  @Mapping(target = "maxReturnDate", expression = "java(domain.getLoanDate().plusDays(com.dorcas.demo_lms.domain.model.Loan.LOAN_DURATION_DAYS))")
  LoanResponse toResponse(Loan domain);

}
