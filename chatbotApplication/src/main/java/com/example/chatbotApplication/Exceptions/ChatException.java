package com.example.chatbotApplication.Exceptions;

public class ChatException extends RuntimeException{

    private final int status;
    private String message;

    public ChatException(int status, String message){
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}
