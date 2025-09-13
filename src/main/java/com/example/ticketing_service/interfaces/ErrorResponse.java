package com.example.ticketing_service.interfaces;

import java.util.List;

public record ErrorResponse(long status, String message, List<ErrorValidationFields> errorFields) {
}
