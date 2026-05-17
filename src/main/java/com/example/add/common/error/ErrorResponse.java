package com.example.add.common.error;

import java.time.Instant;

public record ErrorResponse(
        String code,
        String message,
        Instant timestamp
) {
    public static ErrorResponse badRequest(String message) {
        return new ErrorResponse("BAD_REQUEST", message, Instant.now());
    }
}
