package com.dorcas.demo_lms.domain.model;

import lombok.*;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

  private Long id;
  private String firstName;
  private String lastName;
  private String email;

}
