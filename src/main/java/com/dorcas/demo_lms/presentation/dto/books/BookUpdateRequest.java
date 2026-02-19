package com.dorcas.demo_lms.presentation.dto.books;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record BookUpdateRequest(
  @NotBlank(message = "Title is required")
  @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
  String title,

  @NotBlank(message = "Author is required")
  @Size(min = 2, max = 100, message = "Author must be between 2 and 100 characters")
  String author,

  @NotBlank(message = "ISBN is required")
  @Size(min = 13, max = 13, message = "ISBN must be 13 characters long")
  String isbn
) {

}
