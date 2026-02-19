package com.dorcas.demo_lms.domain.model;

import lombok.*;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {

  private Long id;
  private String title;
  private String author;
  private String isbn;
  private boolean available;

}
