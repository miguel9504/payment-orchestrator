package com.payment.orchestrator.domain.model;

import java.time.LocalDateTime;

/**
 * Represents a payment transaction.
 * This is a pure domain model, part of the core business logic,
 * and is completely independent of any framework.
 */
public class Transaction {

    private final String transactionId;
    private final String clientTransactionId;
    private final Long amount; // Stored in cents
    private final String currency;
    private final String countryCode;
    private final String paymentMethodId;
    private final String webhookUrl;
    private final String redirectUrl;
    private final String description;
    private final LocalDateTime expirationTime;
    private final LocalDateTime processingDate;
    private final TransactionStatus status;
    private final Customer customer;

    private Transaction(Builder builder) {
        this.transactionId = builder.transactionId;
        this.clientTransactionId = builder.clientTransactionId;
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.countryCode = builder.countryCode;
        this.paymentMethodId = builder.paymentMethodId;
        this.webhookUrl = builder.webhookUrl;
        this.redirectUrl = builder.redirectUrl;
        this.description = builder.description;
        this.expirationTime = builder.expirationTime;
        this.processingDate = builder.processingDate;
        this.status = builder.status;
        this.customer = builder.customer;
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public String getClientTransactionId() {
        return clientTransactionId;
    }

    public Long getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getPaymentMethodId() {
        return paymentMethodId;
    }

    public String getWebhookUrl() {
        return webhookUrl;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getExpirationTime() {
        return expirationTime;
    }

    public LocalDateTime getProcessingDate() {
        return processingDate;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder class for Transaction.
     */
    public static class Builder {
        private String transactionId;
        private String clientTransactionId;
        private Long amount;
        private String currency;
        private String countryCode;
        private String paymentMethodId;
        private String webhookUrl;
        private String redirectUrl;
        private String description;
        private LocalDateTime expirationTime;
        private LocalDateTime processingDate;
        private TransactionStatus status;
        private Customer customer;

        public Builder transactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public Builder clientTransactionId(String clientTransactionId) {
            this.clientTransactionId = clientTransactionId;
            return this;
        }

        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public Builder countryCode(String countryCode) {
            this.countryCode = countryCode;
            return this;
        }

        public Builder paymentMethodId(String paymentMethodId) {
            this.paymentMethodId = paymentMethodId;
            return this;
        }

        public Builder webhookUrl(String webhookUrl) {
            this.webhookUrl = webhookUrl;
            return this;
        }

        public Builder redirectUrl(String redirectUrl) {
            this.redirectUrl = redirectUrl;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder expirationTime(LocalDateTime expirationTime) {
            this.expirationTime = expirationTime;
            return this;
        }

        public Builder processingDate(LocalDateTime processingDate) {
            this.processingDate = processingDate;
            return this;
        }

        public Builder status(TransactionStatus status) {
            this.status = status;
            return this;
        }

        public Builder customer(Customer customer) {
            this.customer = customer;
            return this;
        }

        public Transaction build() {
            return new Transaction(this);
        }
    }
}
