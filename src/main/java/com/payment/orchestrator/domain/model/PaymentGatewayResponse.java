package com.payment.orchestrator.domain.model;

/**
 * Represents a standardized response from a payment gateway adapter.
 * This ensures the application core receives a consistent response format
 * regardless of which external payment provider was called.
 */
public class PaymentGatewayResponse {

    private final boolean success;
    private final String providerTransactionId;
    private final String responseCode;
    private final String responseMessage;

    private PaymentGatewayResponse(Builder builder) {
        this.success = builder.success;
        this.providerTransactionId = builder.providerTransactionId;
        this.responseCode = builder.responseCode;
        this.responseMessage = builder.responseMessage;
    }

    // Getters
    public boolean isSuccess() {
        return success;
    }

    public String getProviderTransactionId() {
        return providerTransactionId;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for PaymentGatewayResponse.
     */
    public static class Builder {
        private boolean success;
        private String providerTransactionId;
        private String responseCode;
        private String responseMessage;

        public Builder success(boolean success) {
            this.success = success;
            return this;
        }

        public Builder providerTransactionId(String providerTransactionId) {
            this.providerTransactionId = providerTransactionId;
            return this;
        }

        public Builder responseCode(String responseCode) {
            this.responseCode = responseCode;
            return this;
        }

        public Builder responseMessage(String responseMessage) {
            this.responseMessage = responseMessage;
            return this;
        }

        public PaymentGatewayResponse build() {
            return new PaymentGatewayResponse(this);
        }
    }
}
