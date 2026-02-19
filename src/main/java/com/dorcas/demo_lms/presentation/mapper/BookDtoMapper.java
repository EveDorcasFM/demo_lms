package com.dorcas.demo_lms.presentation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.presentation.dto.BookCreateRequest;
import com.dorcas.demo_lms.presentation.dto.BookResponse;
import com.dorcas.demo_lms.presentation.dto.BookUpdateRequest;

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
