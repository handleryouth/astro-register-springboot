package com.example.ticketing_service.configuration;

import com.example.ticketing_service.interfaces.ErrorResponse;
import com.example.ticketing_service.interfaces.ErrorValidationFields;
import com.example.ticketing_service.utils.GenerateErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        GenerateErrorResponse errorResponse = new GenerateErrorResponse();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            var errorFields = new ErrorValidationFields(fieldError.getField(), fieldError.getDefaultMessage());
            errorResponse.addError(errorFields);
        }

        return ResponseEntity.badRequest().body(errorResponse.getErrorValidationFieldsList());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAllExceptions(Exception ex) {
        GenerateErrorResponse errorResponse = new GenerateErrorResponse();
        return ResponseEntity.internalServerError()
                .body(errorResponse.getSystemErrorResponse());
    }
}