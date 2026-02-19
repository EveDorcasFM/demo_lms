package com.dorcas.demo_lms.domain.exception;

public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(Long id) {
        super("Book with id " + id + " is not available");
    }
}
