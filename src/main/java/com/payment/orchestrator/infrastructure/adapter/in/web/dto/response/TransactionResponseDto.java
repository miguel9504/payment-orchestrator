package com.payment.orchestrator.infrastructure.adapter.in.web.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO representing the transaction data returned by the API.
 * This is the payload within the GenericResponseDto.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionResponseDto {

    private String transactionId;
    private LocalDateTime processingDate;
    private String clientTransactionId;
    private String paymentMethodId;
    private String currency;
    private String countryCode;
    private String description;
    private String status;

}
