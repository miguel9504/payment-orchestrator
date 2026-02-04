package com.payment.orchestrator.domain.model;

/**
 * Represents the customer information related to a transaction.
 * This is a pure domain model, independent of any framework.
 */
public class Customer {

    private final String documentType;
    private final String documentNumber;
    private final String countryCallingCode;
    private final String phoneNumber;
    private final String email;
    private final String firstName;
    private final String middleName;
    private final String firstLastName;
    private final String secondLastName;

    private Customer(Builder builder) {
        this.documentType = builder.documentType;
        this.documentNumber = builder.documentNumber;
        this.countryCallingCode = builder.countryCallingCode;
        this.phoneNumber = builder.phoneNumber;
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.middleName = builder.middleName;
        this.firstLastName = builder.firstLastName;
        this.secondLastName = builder.secondLastName;
    }

    // Getters
    public String getDocumentType() {
        return documentType;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public String getCountryCallingCode() {
        return countryCallingCode;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getFirstLastName() {
        return firstLastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder class for Customer.
     */
    public static class Builder {
        private String documentType;
        private String documentNumber;
        private String countryCallingCode;
        private String phoneNumber;
        private String email;
        private String firstName;
        private String middleName;
        private String firstLastName;
        private String secondLastName;

        public Builder documentType(String documentType) {
            this.documentType = documentType;
            return this;
        }

        public Builder documentNumber(String documentNumber) {
            this.documentNumber = documentNumber;
            return this;
        }

        public Builder countryCallingCode(String countryCallingCode) {
            this.countryCallingCode = countryCallingCode;
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder middleName(String middleName) {
            this.middleName = middleName;
            return this;
        }

        public Builder firstLastName(String firstLastName) {
            this.firstLastName = firstLastName;
            return this;
        }

        public Builder secondLastName(String secondLastName) {
            this.secondLastName = secondLastName;
            return this;
        }

        public Customer build() {
            return new Customer(this);
        }
    }
}
