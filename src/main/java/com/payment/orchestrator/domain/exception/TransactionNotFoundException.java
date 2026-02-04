package com.payment.orchestrator.domain.exception;

/**
 * A custom runtime exception thrown when a transaction is not found.
 */
public class TransactionNotFoundException extends RuntimeException {

    public TransactionNotFoundException(String message) {
        super(message);
    }
}
