package com.payment.orchestrator.infrastructure.adapter.in.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.payment.orchestrator.application.port.in.CreateTransactionUseCase;
import com.payment.orchestrator.application.port.in.FindTransactionUseCase;
import com.payment.orchestrator.domain.exception.TransactionNotFoundException;
import com.payment.orchestrator.domain.model.Transaction;
import com.payment.orchestrator.domain.model.TransactionStatus;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.request.CustomerRequestDto;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.request.TransactionRequestDto;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.response.TransactionResponseDto;
import com.payment.orchestrator.infrastructure.mapper.TransactionHttpMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransactionController.class)
@Import(GlobalExceptionHandler.class) // Ensure our exception handler is active for the test
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CreateTransactionUseCase createTransactionUseCase;

    @MockBean
    private FindTransactionUseCase findTransactionUseCase;

    @MockBean
    private TransactionHttpMapper transactionHttpMapper; // Also mocked as we test the controller in isolation

    @Test
    @DisplayName("POST /api/v1/transactions - Should return 201 Created on valid request")
    void createTransaction_validRequest_shouldReturn201() throws Exception {
        // Given
        CustomerRequestDto customerDto = CustomerRequestDto.builder()
                .documentType("CC")
                .documentNumber("123456789")
                .countryCallingCode("+1")
                .phoneNumber("5551234567")
                .email("test@test.com")
                .firstName("John")
                .firstLastName("Doe")
                .build();
        TransactionRequestDto requestDto = TransactionRequestDto.builder()
                .clientTransactionId("client-id-123")
                .amount(1000L)
                .currency("USD")
                .countryCode("US")
                .paymentMethodId("card")
                .webhookUrl("https://test.com/hook")
                .redirectUrl("https://test.com/redirect")
                .customer(customerDto)
                .build();

        Transaction createdTransaction = Transaction.builder()
                .transactionId("server-id-456")
                .status(TransactionStatus.APPROVED)
                .processingDate(LocalDateTime.now())
                .build();
        
        TransactionResponseDto responseDto = TransactionResponseDto.builder()
                .transactionId("server-id-456")
                .status(TransactionStatus.APPROVED.name())
                .build();

        // When
        when(transactionHttpMapper.toDomain(any(TransactionRequestDto.class))).thenReturn(Transaction.builder().build());
        when(createTransactionUseCase.createTransaction(any(Transaction.class))).thenReturn(createdTransaction);
        when(transactionHttpMapper.toDto(any(Transaction.class))).thenReturn(responseDto);


        // Then
        mockMvc.perform(post("/api/v1/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.response_code").value("000"))
                .andExpect(jsonPath("$.response_message").value("Successful operation"))
                .andExpect(jsonPath("$.data.transaction_id").value("server-id-456"));
    }

    @Test
    @DisplayName("POST /api/v1/transactions - Should return 400 Bad Request on invalid request")
    void createTransaction_invalidRequest_shouldReturn400() throws Exception {
        // Given an invalid DTO (e.g., missing amount)
        TransactionRequestDto requestDto = TransactionRequestDto.builder().clientTransactionId("client-id-123").build();

        // Then
        mockMvc.perform(post("/api/v1/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error_code").value("400_BAD_REQUEST"))
                .andExpect(jsonPath("$.error_message").value("Validation Failed"));
    }

    @Test
    @DisplayName("GET /api/v1/transactions/{id} - Should return 200 OK when transaction found")
    void findTransactionById_found_shouldReturn200() throws Exception {
        // Given
        String transactionId = "tx-exists";
        Transaction foundTransaction = Transaction.builder().transactionId(transactionId).build();
        TransactionResponseDto responseDto = TransactionResponseDto.builder().transactionId(transactionId).build();

        when(findTransactionUseCase.findByTransactionId(transactionId)).thenReturn(foundTransaction);
        when(transactionHttpMapper.toDto(any(Transaction.class))).thenReturn(responseDto);

        // Then
        mockMvc.perform(get("/api/v1/transactions/{transactionId}", transactionId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.response_code").value("000"))
                .andExpect(jsonPath("$.data.transaction_id").value(transactionId));
    }

    @Test
    @DisplayName("GET /api/v1/transactions/{id} - Should return 404 Not Found when transaction not found")
    void findTransactionById_notFound_shouldReturn404() throws Exception {
        // Given
        String transactionId = "tx-not-found";
        when(findTransactionUseCase.findByTransactionId(transactionId))
                .thenThrow(new TransactionNotFoundException("Transaction not found"));

        // Then
        mockMvc.perform(get("/api/v1/transactions/{transactionId}", transactionId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error_code").value("404_NOT_FOUND"))
                .andExpect(jsonPath("$.error_message").value("Transaction not found"));
    }
}
