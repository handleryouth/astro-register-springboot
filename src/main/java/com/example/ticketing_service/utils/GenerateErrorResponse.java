package com.example.ticketing_service.utils;

import com.example.ticketing_service.interfaces.ErrorResponse;
import com.example.ticketing_service.interfaces.ErrorValidationFields;

import java.util.ArrayList;
import java.util.List;


public class GenerateErrorResponse {
    private final List<ErrorValidationFields> errors = new ArrayList<ErrorValidationFields>();

    public void addError(ErrorValidationFields errorValidationFieldsList) {
        this.errors.add(errorValidationFieldsList);
    }

    public ErrorResponse getErrorValidationFieldsList() {
        String message = "Bad Request";
        long status = 400;
        return new ErrorResponse(status, message, errors);
    }

    public ErrorResponse getSystemErrorResponse() {
        String message = "Internal Server Error";
        long status = 500;
        return new ErrorResponse(status, message, errors);
    }
}
