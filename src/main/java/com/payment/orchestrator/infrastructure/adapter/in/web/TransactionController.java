package com.payment.orchestrator.infrastructure.adapter.in.web;

import com.payment.orchestrator.application.port.in.CreateTransactionUseCase;
import com.payment.orchestrator.application.port.in.FindTransactionUseCase;
import com.payment.orchestrator.domain.model.Transaction;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.request.TransactionRequestDto;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.response.GenericResponseDto;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.response.TransactionResponseDto;
import com.payment.orchestrator.infrastructure.mapper.TransactionHttpMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final CreateTransactionUseCase createTransactionUseCase;
    private final FindTransactionUseCase findTransactionUseCase;
    private final TransactionHttpMapper transactionHttpMapper;

    @PostMapping
    public ResponseEntity<GenericResponseDto<TransactionResponseDto>> createTransaction(
            @Valid @RequestBody TransactionRequestDto requestDto) {

        // 1. Map from DTO to Domain model
        Transaction transactionToCreate = transactionHttpMapper.toDomain(requestDto);

        // 2. Execute the use case
        Transaction createdTransaction = createTransactionUseCase.createTransaction(transactionToCreate);

        // 3. Map from Domain model to Response DTO
        TransactionResponseDto responseDto = transactionHttpMapper.toDto(createdTransaction);

        // 4. Wrap in standard response and return
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(GenericResponseDto.ofSuccess(responseDto));
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<GenericResponseDto<TransactionResponseDto>> findTransactionById(
            @PathVariable String transactionId) {

        // The use case will throw an exception if not found, which is handled by GlobalExceptionHandler
        Transaction transaction = findTransactionUseCase.findByTransactionId(transactionId);
        TransactionResponseDto responseDto = transactionHttpMapper.toDto(transaction);
        return ResponseEntity.ok(GenericResponseDto.ofSuccess(responseDto));
    }
}
