package com.payment.orchestrator.infrastructure.adapter.out.persistence;

import com.payment.orchestrator.application.port.out.TransactionRepositoryPort;
import com.payment.orchestrator.domain.model.Transaction;
import com.payment.orchestrator.infrastructure.adapter.out.persistence.jpa.TransactionJpaRepository;
import com.payment.orchestrator.infrastructure.entity.TransactionEntity;
import com.payment.orchestrator.infrastructure.mapper.TransactionPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Persistence Adapter that implements the output port for transaction persistence.
 * This adapter connects the application core to the Spring Data JPA implementation.
 */
@Component
@RequiredArgsConstructor
public class TransactionPersistenceAdapter implements TransactionRepositoryPort {

    private final TransactionJpaRepository transactionJpaRepository;
    private final TransactionPersistenceMapper persistenceMapper;

    @Override
    public Transaction save(Transaction transaction) {
        // Map domain model to JPA entity
        TransactionEntity transactionEntity = persistenceMapper.toEntity(transaction);
        // Save entity using Spring Data JPA repository
        TransactionEntity savedEntity = transactionJpaRepository.save(transactionEntity);
        // Map saved entity back to domain model and return
        return persistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Transaction> findByTransactionId(String transactionId) {
        // Find entity by ID using Spring Data JPA repository
        return transactionJpaRepository.findById(transactionId)
                // Map the found entity (if present) back to a domain model
                .map(persistenceMapper::toDomain);
    }
}
