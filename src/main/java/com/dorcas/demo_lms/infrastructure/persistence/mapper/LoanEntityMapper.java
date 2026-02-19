package com.dorcas.demo_lms.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.infrastructure.persistence.entity.LoanEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {UserEntityMapper.class, BookEntityMapper.class})
public interface LoanEntityMapper {

    Loan toDomain(LoanEntity entity);

    LoanEntity toEntity(Loan domain);
}
