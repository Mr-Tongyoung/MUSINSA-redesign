package org.example.courseregistraion.exception;

import org.example.courseregistraion.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException e) {
        ErrorResponse response = new ErrorResponse(
                e.getStatus().value(),
                e.getCode(),
                e.getMessage()
        );
        return ResponseEntity.status(e.getStatus()).body(response);
    }
}
