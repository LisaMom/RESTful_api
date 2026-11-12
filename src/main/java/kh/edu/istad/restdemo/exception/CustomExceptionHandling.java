package kh.edu.istad.restdemo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class CustomExceptionHandling {

    // 1. Handles @Valid validation errors (e.g., @PastOrPresent, @NotBlank, @Email)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleApiValidation(MethodArgumentNotValidException e) {

        List<FieldErrorResponse> errors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> FieldErrorResponse.builder()
                        .field(error.getField())
                        .message(error.getDefaultMessage())
                        .build())
                .toList();

        return ErrorResponse.builder()
                .status(false)
                .code(HttpStatus.BAD_REQUEST.value())
                .message("Validation failed")
                .errors(errors)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // 2. Handles unparseable date formats or invalid JSON
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleHttpMessageNotReadable(HttpMessageNotReadableException e) {

        String errorDetail = e.getMostSpecificCause() != null
                ? e.getMostSpecificCause().getMessage()
                : e.getMessage();

        return ErrorResponse.builder()
                .status(false)
                .code(HttpStatus.BAD_REQUEST.value())
                .message("Malformed JSON request or invalid date format")
                .errors(List.of(
                        FieldErrorResponse.builder()
                                .field("requestBody")
                                .message(errorDetail)
                                .build()
                ))
                .timestamp(LocalDateTime.now())
                .build();
    }

    // 3. Handles ResponseStatusException (e.g., 409 CONFLICT "Email already exists")
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleServiceException(ResponseStatusException e) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(false)
                .code(e.getStatusCode().value())
                .message(e.getReason() != null ? e.getReason() : "Request failed")
                .errors(null)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(errorResponse, e.getStatusCode());
    }
}