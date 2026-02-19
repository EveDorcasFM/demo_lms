package com.dorcas.demo_lms.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.infrastructure.persistence.entity.BookEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookEntityMapper {

    Book toDomain(BookEntity entity);

    BookEntity toEntity(Book domain);
}
