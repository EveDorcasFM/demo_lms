package com.dorcas.demo_lms.domain.exception;

public class MaxLoanLimitExceededException extends RuntimeException {
    public MaxLoanLimitExceededException(Long userId) {
        super("User with ID " + userId + " has reached the maximum limit of active loans.");
    }
}
