package com.payment.orchestrator.application.port.in;

import com.payment.orchestrator.domain.model.Transaction;

/**
 * Input Port for the use case of creating a new transaction.
 * This interface defines the contract for the primary action of the orchestrator.
 */
public interface CreateTransactionUseCase {

    /**
     * Creates a new payment transaction.
     *
     * @param transaction The transaction object containing all necessary data for creation.
     * @return The transaction after it has been processed by the creation logic,
     *         including its assigned unique ID and initial status.
     */
    Transaction createTransaction(Transaction transaction);

}
