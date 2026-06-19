package com.example.chatbotApplication.Exceptions;

public class ResourceNotFound extends RuntimeException{

    private String message;

    public ResourceNotFound(String message){
        super(message);
    }
}
