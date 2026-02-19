package com.dorcas.demo_lms;

import org.springframework.boot.SpringApplication;

public class TestDemoLmsApplication {

  public static void main(String[] args) {
    SpringApplication
      .from(DemoLmsApplication::main)
      .with(TestcontainersConfiguration.class)
      .run(args);
  }

}
