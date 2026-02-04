package com.payment.orchestrator.application.port.in;

import com.payment.orchestrator.domain.model.Transaction;
import com.payment.orchestrator.domain.exception.TransactionNotFoundException;

/**
 * Input Port for the use case of finding a transaction.
 * This interface defines the contract for querying a transaction by its ID.
 */
public interface FindTransactionUseCase {

    /**
     * Finds a transaction by its unique identifier.
     *
     * @param transactionId The unique identifier of the transaction.
     * @return The transaction if found.
     * @throws TransactionNotFoundException if no transaction with the given ID exists.
     */
    Transaction findByTransactionId(String transactionId);
}
