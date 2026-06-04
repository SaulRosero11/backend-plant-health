package com.springboot.planthealth.presentation.handler;

import com.springboot.planthealth.domain.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handle(EmailAlreadyExistsException ex) {
        return build(HttpStatus.CONFLICT, "EMAIL_ALREADY_EXISTS", ex.getMessage());
    }

    @ExceptionHandler(EmailNotVerifiedException.class)
    public ResponseEntity<ErrorResponse> handle(EmailNotVerifiedException ex) {
        return build(HttpStatus.FORBIDDEN, "EMAIL_NOT_VERIFIED", ex.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handle(InvalidCredentialsException ex) {
        return build(HttpStatus.UNAUTHORIZED, "INVALID_CREDENTIALS", ex.getMessage());
    }

    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ErrorResponse> handle(TokenExpiredException ex) {
        return build(HttpStatus.GONE, "TOKEN_EXPIRED", ex.getMessage());
    }

    @ExceptionHandler(TokenInvalidException.class)
    public ResponseEntity<ErrorResponse> handle(TokenInvalidException ex) {
        return build(HttpStatus.BAD_REQUEST, "TOKEN_INVALID", ex.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handle(UserNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, "USER_NOT_FOUND", ex.getMessage());
    }

    @ExceptionHandler(PlantNotFoundException.class)
    public ResponseEntity<ErrorResponse> handle(PlantNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, "PLANT_NOT_FOUND", ex.getMessage());
    }

    @ExceptionHandler(DiagnosisNotFoundException.class)
    public ResponseEntity<ErrorResponse> handle(DiagnosisNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, "DIAGNOSIS_NOT_FOUND", ex.getMessage());
    }

    @ExceptionHandler(ForbiddenResourceException.class)
    public ResponseEntity<ErrorResponse> handle(ForbiddenResourceException ex) {
        return build(HttpStatus.FORBIDDEN, "FORBIDDEN_RESOURCE", ex.getMessage());
    }

    @ExceptionHandler(CropNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handle(CropNotSupportedException ex) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, "CROP_NOT_SUPPORTED", ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handle(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        return build(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", msg);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "An unexpected error occurred");
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String code, String message) {
        return ResponseEntity.status(status)
                .body(new ErrorResponse(status.value(), code, message, Instant.now()));
    }
}
