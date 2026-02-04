package com.payment.orchestrator.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

/**
 * DTO for the incoming transaction creation request.
 * Includes validation constraints for all required fields.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequestDto {

    @NotBlank(message = "Client transaction ID is required.")
    @Size(max = 255, message = "Client transaction ID must not exceed 255 characters.")
    private String clientTransactionId;

    @NotNull(message = "Amount is required.")
    @Positive(message = "Amount must be a positive number.")
    private Long amount;

    @NotBlank(message = "Currency code is required.")
    @Size(min = 3, max = 3, message = "Currency code must be 3 characters long (ISO 4217).")
    private String currency;

    @NotBlank(message = "Country code is required.")
    @Size(min = 2, max = 2, message = "Country code must be 2 characters long (ISO 3166-1 Alpha-2).")
    private String countryCode;

    @NotBlank(message = "Payment method ID is required.")
    @Size(max = 50, message = "Payment method ID must not exceed 50 characters.")
    private String paymentMethodId;

    @NotBlank(message = "Webhook URL is required.")
    @URL(message = "Webhook URL must be a valid URL.")
    private String webhookUrl;

    @NotBlank(message = "Redirect URL is required.")
    @URL(message = "Redirect URL must be a valid URL.")
    private String redirectUrl;

    @Size(max = 255, message = "Description must not exceed 255 characters.")
    private String description;

    // ISO-8601 format, e.g., "2023-01-01T12:00:00"
    private String expirationTime;

    @NotNull(message = "Customer information is required.")
    @Valid // This annotation triggers validation on the nested CustomerRequestDto object
    private CustomerRequestDto customer;
}
