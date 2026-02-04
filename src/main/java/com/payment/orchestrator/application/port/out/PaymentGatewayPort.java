package com.payment.orchestrator.application.port.out;

import com.payment.orchestrator.domain.model.PaymentGatewayResponse;
import com.payment.orchestrator.domain.model.Transaction;

/**
 * Output Port for payment gateway integrations.
 *
 * This interface defines the contract for communicating with external payment providers.
 * The application core uses this port to process transactions, and it is implemented
 * by one or more adapters in the infrastructure layer, each corresponding to a
 * specific payment gateway.
 */
public interface PaymentGatewayPort {

    /**
     * Processes a payment transaction through an external payment gateway.
     *
     * @param transaction The transaction to be processed.
     * @return A standardized {@link PaymentGatewayResponse} object that encapsulates the
     *         result from the external provider, indicating success or failure along
     *         with any relevant details.
     */
    PaymentGatewayResponse processPayment(Transaction transaction);

}
