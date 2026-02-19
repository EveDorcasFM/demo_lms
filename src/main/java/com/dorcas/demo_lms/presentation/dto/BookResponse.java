package com.dorcas.demo_lms.presentation.dto;

import lombok.Builder;

@Builder
public record BookResponse(
  Long id,
  String title,
  String author,
  String isbn,
  boolean available
) {

}
