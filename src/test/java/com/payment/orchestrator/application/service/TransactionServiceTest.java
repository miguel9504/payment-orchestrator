package com.payment.orchestrator.application.service;

import com.payment.orchestrator.application.port.out.PaymentGatewayPort;
import com.payment.orchestrator.application.port.out.TransactionRepositoryPort;
import com.payment.orchestrator.domain.exception.TransactionNotFoundException;
import com.payment.orchestrator.domain.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepositoryPort transactionRepositoryPort;

    @Mock
    private PaymentGatewayPort paymentGatewayPort;

    @InjectMocks
    private TransactionService transactionService;

    private Transaction sampleTransaction;
    private Customer sampleCustomer;

    @BeforeEach
    void setUp() {
        sampleCustomer = Customer.builder().email("test@example.com").build();
        sampleTransaction = Transaction.builder()
                .clientTransactionId("client-123")
                .amount(1000L)
                .currency("USD")
                .customer(sampleCustomer)
                .build();
    }

    @Test
    @DisplayName("Should create transaction successfully")
    void createTransaction_success() {
        // Given
        when(paymentGatewayPort.processPayment(any(Transaction.class)))
                .thenReturn(PaymentGatewayResponse.builder().success(true).build());

        // Mock repository to return the transaction it receives
        when(transactionRepositoryPort.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Transaction result = transactionService.createTransaction(sampleTransaction);

        // Then
        assertNotNull(result);
        assertNotNull(result.getTransactionId());
        assertEquals(TransactionStatus.APPROVED, result.getStatus());
        assertEquals("client-123", result.getClientTransactionId());

        // Verify that save was called twice (PENDING and final status)
        verify(transactionRepositoryPort, times(2)).save(any(Transaction.class));
        verify(paymentGatewayPort, times(1)).processPayment(any(Transaction.class));
    }

    @Test
    @DisplayName("Should update status to REJECTED when payment gateway fails")
    void createTransaction_gatewayFailure() {
        // Given
        when(paymentGatewayPort.processPayment(any(Transaction.class)))
                .thenReturn(PaymentGatewayResponse.builder().success(false).build());
        when(transactionRepositoryPort.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Transaction result = transactionService.createTransaction(sampleTransaction);

        // Then
        assertNotNull(result);
        assertEquals(TransactionStatus.REJECTED, result.getStatus());
        verify(transactionRepositoryPort, times(2)).save(any(Transaction.class));
        verify(paymentGatewayPort, times(1)).processPayment(any(Transaction.class));
    }

    @Test
    @DisplayName("Should find transaction by ID successfully")
    void findByTransactionId_success() {
        // Given
        String transactionId = "tx-123";
        Transaction foundTransaction = Transaction.builder().transactionId(transactionId).build();
        when(transactionRepositoryPort.findByTransactionId(transactionId))
                .thenReturn(Optional.of(foundTransaction));

        // When
        Transaction result = transactionService.findByTransactionId(transactionId);

        // Then
        assertNotNull(result);
        assertEquals(transactionId, result.getTransactionId());
        verify(transactionRepositoryPort, times(1)).findByTransactionId(transactionId);
    }

    @Test
    @DisplayName("Should throw TransactionNotFoundException when transaction is not found")
    void findByTransactionId_notFound() {
        // Given
        String transactionId = "tx-not-found";
        when(transactionRepositoryPort.findByTransactionId(transactionId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(TransactionNotFoundException.class, () -> {
            transactionService.findByTransactionId(transactionId);
        });
        verify(transactionRepositoryPort, times(1)).findByTransactionId(transactionId);
    }
}
