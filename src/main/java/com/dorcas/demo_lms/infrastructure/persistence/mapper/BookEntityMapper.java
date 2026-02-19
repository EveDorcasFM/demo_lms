package com.dorcas.demo_lms.infrastructure.persistence.mapper;

import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.infrastructure.persistence.entity.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookEntityMapper {

  Book toDomain(BookEntity entity);

  BookEntity toEntity(Book domain);

}
