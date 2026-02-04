package com.payment.orchestrator.infrastructure.adapter.in.web.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A generic response wrapper for all API endpoints.
 * It standardizes the response structure across the application.
 *
 * @param <T> The type of the data payload.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GenericResponseDto<T> {

    /**
     * The response code. "000" indicates success. Other values indicate specific errors.
     */
    private String responseCode;

    /**
     * A descriptive message about the result of the operation.
     */
    private String responseMessage;

    /**
     * The actual data payload of the response. This field is variable.
     */
    private T data;

    /**
     * Factory method for creating a standardized success response.
     * @param data The payload to be included in the response.
     * @return A GenericResponseDto configured for success.
     * @param <T> The type of the payload data.
     */
    public static <T> GenericResponseDto<T> ofSuccess(T data) {
        return GenericResponseDto.<T>builder()
                .responseCode("000")
                .responseMessage("Successful operation")
                .data(data)
                .build();
    }
}
