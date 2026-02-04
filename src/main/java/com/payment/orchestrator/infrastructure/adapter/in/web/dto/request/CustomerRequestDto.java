package com.payment.orchestrator.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for customer information within a transaction request.
 * Includes validation constraints for incoming data.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequestDto {

    @NotBlank(message = "Document type is required.")
    @Size(max = 20, message = "Document type must not exceed 20 characters.")
    private String documentType;

    @NotBlank(message = "Document number is required.")
    @Size(max = 20, message = "Document number must not exceed 20 characters.")
    private String documentNumber;

    @NotBlank(message = "Country calling code is required.")
    @Size(max = 4, message = "Country calling code must not exceed 4 characters.")
    private String countryCallingCode;

    @NotBlank(message = "Phone number is required.")
    @Size(max = 20, message = "Phone number must not exceed 20 characters.")
    private String phoneNumber;

    @NotBlank(message = "Email is required.")
    @Email(message = "Email should be valid.")
    @Size(max = 100, message = "Email must not exceed 100 characters.")
    private String email;

    @NotBlank(message = "First name is required.")
    @Size(max = 50, message = "First name must not exceed 50 characters.")
    private String firstName;

    @Size(max = 50, message = "Middle name must not exceed 50 characters.")
    private String middleName;

    @NotBlank(message = "First last name is required.")
    @Size(max = 50, message = "First last name must not exceed 50 characters.")
    private String firstLastName;

    @Size(max = 50, message = "Second last name must not exceed 50 characters.")
    private String secondLastName;
}
