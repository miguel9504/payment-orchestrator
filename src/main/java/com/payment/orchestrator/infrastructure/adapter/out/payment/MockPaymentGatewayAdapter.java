package com.payment.orchestrator.infrastructure.adapter.out.payment;

import com.payment.orchestrator.application.port.out.PaymentGatewayPort;
import com.payment.orchestrator.domain.model.PaymentGatewayResponse;
import com.payment.orchestrator.domain.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * A mock implementation of the PaymentGatewayPort.
 * This adapter simulates the interaction with an external payment provider.
 * In a real-world scenario, this class would use HTTP clients (like WebClient or RestTemplate)
 * to communicate with a third-party payment API.
 */
@Component
public class MockPaymentGatewayAdapter implements PaymentGatewayPort {

    private static final Logger log = LoggerFactory.getLogger(MockPaymentGatewayAdapter.class);

    @Override
    public PaymentGatewayResponse processPayment(Transaction transaction) {
        log.info("[Payment Gateway] Simulating payment processing for transaction ID: {}", transaction.getTransactionId());
        log.info("[Payment Gateway] Amount: {} {}", transaction.getAmount() / 100.0, transaction.getCurrency());
        log.info("[Payment Gateway] Payment Method: {}", transaction.getPaymentMethodId());

        // Simulate a delay as if calling an external service
        try {
            Thread.sleep(500); // 500ms delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("[Payment Gateway] Simulation interrupted", e);
            return PaymentGatewayResponse.builder()
                    .success(false)
                    .responseCode("500_INTERNAL_ERROR")
                    .responseMessage("Payment simulation was interrupted.")
                    .build();
        }

        // Simulate a successful response from the payment gateway
        log.info("[Payment Gateway] Payment processed successfully for transaction ID: {}", transaction.getTransactionId());
        return PaymentGatewayResponse.builder()
                .success(true)
                .providerTransactionId("gw_" + System.currentTimeMillis())
                .responseCode("200_OK")
                .responseMessage("Payment processed successfully by mock gateway.")
                .build();
    }
}
