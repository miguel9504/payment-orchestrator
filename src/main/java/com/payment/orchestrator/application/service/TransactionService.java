package com.payment.orchestrator.application.service;

import com.payment.orchestrator.application.port.in.CreateTransactionUseCase;
import com.payment.orchestrator.application.port.in.FindTransactionUseCase;
import com.payment.orchestrator.application.port.out.PaymentGatewayPort;
import com.payment.orchestrator.application.port.out.TransactionRepositoryPort;
import com.payment.orchestrator.domain.exception.TransactionNotFoundException;
import com.payment.orchestrator.domain.model.PaymentGatewayResponse;
import com.payment.orchestrator.domain.model.Transaction;
import com.payment.orchestrator.domain.model.TransactionStatus;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service Implementation for transaction use cases.
 * This class orchestrates the logic for creating and finding transactions,
 * acting as the core of the application layer.
 */
public class TransactionService implements CreateTransactionUseCase, FindTransactionUseCase {

    private final TransactionRepositoryPort transactionRepositoryPort;
    private final PaymentGatewayPort paymentGatewayPort;

    /**
     * Constructs a TransactionService with its required dependencies (output ports).
     *
     * @param transactionRepositoryPort The port for transaction persistence.
     * @param paymentGatewayPort        The port for processing payments with an external provider.
     */
    public TransactionService(TransactionRepositoryPort transactionRepositoryPort, PaymentGatewayPort paymentGatewayPort) {
        this.transactionRepositoryPort = transactionRepositoryPort;
        this.paymentGatewayPort = paymentGatewayPort;
    }

    @Override
    public Transaction createTransaction(Transaction transaction) {
        // 1. Assign a unique ID, initial status, and processing date
        Transaction pendingTransaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .clientTransactionId(transaction.getClientTransactionId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .countryCode(transaction.getCountryCode())
                .paymentMethodId(transaction.getPaymentMethodId())
                .webhookUrl(transaction.getWebhookUrl())
                .redirectUrl(transaction.getRedirectUrl())
                .description(transaction.getDescription())
                .expirationTime(transaction.getExpirationTime())
                .customer(transaction.getCustomer())
                .processingDate(LocalDateTime.now())
                .status(TransactionStatus.PENDING)
                .build();

        // 2. Save the transaction in its initial PENDING state, as per requirements.
        Transaction savedTransaction = transactionRepositoryPort.save(pendingTransaction);

        // 3. Process the payment through the external gateway
        PaymentGatewayResponse gatewayResponse = paymentGatewayPort.processPayment(savedTransaction);

        // 4. Update the transaction status based on the gateway's response
        TransactionStatus finalStatus = gatewayResponse.isSuccess() ?
                TransactionStatus.APPROVED : TransactionStatus.REJECTED;

        Transaction finalTransaction = Transaction.builder()
                .transactionId(savedTransaction.getTransactionId())
                .clientTransactionId(savedTransaction.getClientTransactionId())
                .amount(savedTransaction.getAmount())
                .currency(savedTransaction.getCurrency())
                .countryCode(savedTransaction.getCountryCode())
                .paymentMethodId(savedTransaction.getPaymentMethodId())
                .webhookUrl(savedTransaction.getWebhookUrl())
                .redirectUrl(savedTransaction.getRedirectUrl())
                .description(savedTransaction.getDescription())
                .expirationTime(savedTransaction.getExpirationTime())
                .customer(savedTransaction.getCustomer())
                .processingDate(savedTransaction.getProcessingDate())
                .status(finalStatus)
                .build();

        // 5. Save the transaction with its final status
        return transactionRepositoryPort.save(finalTransaction);
    }

    @Override
    public Transaction findByTransactionId(String transactionId) {
        return transactionRepositoryPort.findByTransactionId(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException("Transaction not found with ID: " + transactionId));
    }
}
