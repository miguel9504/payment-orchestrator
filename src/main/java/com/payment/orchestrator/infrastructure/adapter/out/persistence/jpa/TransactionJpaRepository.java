package com.payment.orchestrator.infrastructure.adapter.out.persistence.jpa;

import com.payment.orchestrator.infrastructure.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the {@link TransactionEntity}.
 * This interface provides the standard CRUD operations for transactions.
 */
@Repository
public interface TransactionJpaRepository extends JpaRepository<TransactionEntity, String> {
}
