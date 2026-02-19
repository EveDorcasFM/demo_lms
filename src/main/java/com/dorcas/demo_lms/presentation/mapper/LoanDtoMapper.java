package com.dorcas.demo_lms.presentation.mapper;

import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.presentation.dto.LoanResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LoanDtoMapper {

  @Mapping(source = "user.id", target = "userId")
  @Mapping(source = "book.id", target = "bookId")
  LoanResponse toResponse(Loan domain);

}
