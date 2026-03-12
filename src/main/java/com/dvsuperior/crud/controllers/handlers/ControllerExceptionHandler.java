package com.dvsuperior.crud.controllers.handlers;

import com.dvsuperior.crud.dto.CustomError;
import com.dvsuperior.crud.services.exceptions.ResourceNotFoundException;
import com.dvsuperior.crud.services.exceptions.ValidationError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<CustomError> resourceNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        final var status = HttpStatus.NOT_FOUND;
        final var error = new CustomError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> methodArgumentNotValid(MethodArgumentNotValidException e, HttpServletRequest request) {
        final var status = HttpStatus.UNPROCESSABLE_ENTITY;
        final var error = new ValidationError(Instant.now(), status.value(), "Dados inválidos", request.getRequestURI());

        e.getBindingResult().getFieldErrors()
                .forEach(
                        fieldError -> error.addError(fieldError.getField(), fieldError.getDefaultMessage()));

        return ResponseEntity.status(status).body(error);
    }
}
