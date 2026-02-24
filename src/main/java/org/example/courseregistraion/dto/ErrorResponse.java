package org.example.courseregistraion.dto;

public record ErrorResponse(
        int status,
        String code,
        String message
) {
}
