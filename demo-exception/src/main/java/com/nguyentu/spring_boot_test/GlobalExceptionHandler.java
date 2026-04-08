package com.nguyentu.spring_boot_test;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponse> handleBalanceError(InsufficientBalanceException ex) {
        // Đóng gói JSON
        ErrorResponse error = new ErrorResponse(
                false,
                "ERR_INSUFFICIENT_BALANCE",
                ex.getMessage()
        );
        // Trả về Frontend kèm mã lỗi 400 Bad Request
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
