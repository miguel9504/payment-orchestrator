package com.payment.orchestrator.infrastructure.adapter.in.web;

import com.payment.orchestrator.domain.exception.TransactionNotFoundException;
import com.payment.orchestrator.infrastructure.adapter.in.web.dto.response.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Global exception handler for the REST API.
 * Captures exceptions thrown from controllers and converts them into
 * standardized HTTP error responses.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles validation exceptions (@Valid annotation).
     * 
     * @param ex The caught exception.
     * @return A ResponseEntity with a 400 Bad Request status and a detailed error
     *         response.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<String> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .errorCode("400_BAD_REQUEST")
                .errorMessage("Validation Failed")
                .details(details)
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles the custom TransactionNotFoundException.
     * 
     * @param ex The caught exception.
     * @return A ResponseEntity with a 404 Not Found status and an error response.
     */
    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleTransactionNotFoundException(TransactionNotFoundException ex) {
        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .errorCode("404_NOT_FOUND")
                .errorMessage(ex.getMessage())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles database data integrity violations (e.g., duplicate unique keys).
     * 
     * @param ex The caught exception.
     * @return A ResponseEntity with a 409 Conflict status.
     */
    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleDataIntegrityViolationException(
            org.springframework.dao.DataIntegrityViolationException ex) {
        log.warn("Data integrity violation: ", ex);
        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .errorCode("409_CONFLICT")
                .errorMessage(
                        "Data integrity violation. A unique constraint might have been violated (e.g., duplicate Transaction ID).")
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    /**
     * Handles all other uncaught exceptions.
     * 
     * @param ex The caught exception.
     * @return A ResponseEntity with a 500 Internal Server Error status and a
     *         generic error message.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGlobalException(Exception ex, WebRequest request) {
        log.error("An unexpected error occurred: ", ex);

        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .errorCode("500_INTERNAL_ERROR")
                .errorMessage("An unexpected internal server error occurred. Please try again later.")
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
