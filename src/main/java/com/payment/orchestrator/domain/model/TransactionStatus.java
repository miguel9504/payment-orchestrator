package com.payment.orchestrator.domain.model;

/**
 * Represents the status of a transaction within the system.
 */
public enum TransactionStatus {
    /**
     * The transaction has been received and is pending processing.
     */
    PENDING,

    /**
     * The transaction is currently being processed by a payment provider.
     */
    PROCESSING,

    /**
     * The transaction was successfully completed.
     */
    SUCCESSFUL,

    /**
     * The transaction failed due to a processing error, validation error, or rejection.
     */
    FAILED,

    /**
     * The transaction was approved by the payment provider.
     */
    APPROVED,

    /**
     * The transaction was rejected by the payment provider.
     */
    REJECTED
}
