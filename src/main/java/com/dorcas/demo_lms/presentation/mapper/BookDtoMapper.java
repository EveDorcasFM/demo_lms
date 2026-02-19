package com.dorcas.demo_lms.presentation.mapper;

import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.presentation.dto.books.BookCreateRequest;
import com.dorcas.demo_lms.presentation.dto.books.BookResponse;
import com.dorcas.demo_lms.presentation.dto.books.BookUpdateRequest;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookDtoMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "available", constant = "true")
  Book toDomain(BookCreateRequest request);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "available", ignore = true)
  Book toDomain(BookUpdateRequest request);

  BookResponse toResponse(Book domain);

}
