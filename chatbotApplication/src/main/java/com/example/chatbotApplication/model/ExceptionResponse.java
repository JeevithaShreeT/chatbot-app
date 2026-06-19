package com.example.chatbotApplication.model;

import java.time.LocalDateTime;

public class ExceptionResponse {

    private int status;
    private String message;
    private LocalDateTime timestamp;

    public ExceptionResponse(int status, String message){
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
