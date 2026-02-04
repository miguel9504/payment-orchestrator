package com.payment.orchestrator.application.port.out;

import com.payment.orchestrator.domain.model.Transaction;

import java.util.Optional;

/**
 * Output Port for transaction persistence.
 *
 * This interface defines the contract for storing and retrieving transaction data,
 * abstracting the underlying data storage mechanism from the application's core logic.
 * It is implemented by an adapter in the infrastructure layer.
 */
public interface TransactionRepositoryPort {

    /**
     * Saves a transaction to the persistence layer.
     * This can be a new transaction or an update to an existing one.
     *
     * @param transaction The transaction object to be saved.
     * @return The saved transaction object, which may include updates from the persistence layer
     *         (e.g., a generated ID or updated timestamps).
     */
    Transaction save(Transaction transaction);

    /**
     * Finds a transaction by its unique identifier.
     *
     * @param transactionId The unique identifier of the transaction to find.
     * @return An {@link Optional} containing the found transaction, or an empty Optional if no
     *         transaction with the given ID exists.
     */
    Optional<Transaction> findByTransactionId(String transactionId);

}
