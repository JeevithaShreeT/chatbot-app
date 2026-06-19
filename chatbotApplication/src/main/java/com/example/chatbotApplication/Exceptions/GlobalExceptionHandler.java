package com.example.chatbotApplication.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import com.example.chatbotApplication.model.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ChatException.class)
    public ResponseEntity<ExceptionResponse> handleChatException(ChatException e){

        ExceptionResponse error = new ExceptionResponse(e.getStatus(), e.getMessage());

        return ResponseEntity.status(e.getStatus()).body(error);
    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ExceptionResponse> handleResourceNotFoundException(ResourceNotFound e){

        ExceptionResponse error = new ExceptionResponse(
                HttpStatus.NOT_FOUND.value(), //404 not found
                e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> allExceptions(Exception e){

        ExceptionResponse error = new ExceptionResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),//500
                "Something went wrong, please try again!"
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}

