package com.nguyentu.spring_boot_test;

import java.time.LocalDateTime;

public class ErrorResponse {
    private boolean success;
    private String errorCode;
    private String message;
    private LocalDateTime timestamp;

    public ErrorResponse(boolean success, String errorCode, String message) {
        this.success = success;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    // Bạn nhớ Generate Getters và Setters ở đây nhé (hoặc dùng @Data của Lombok)
    public boolean isSuccess() { return success; }
    public String getErrorCode() { return errorCode; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
}