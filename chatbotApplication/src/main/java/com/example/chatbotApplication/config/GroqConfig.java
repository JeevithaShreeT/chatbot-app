package com.example.chatbotApplication.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class GroqConfig {

    @Value("${groq.api.key}") //property injection
    private String apiKey;

    @Bean
    public WebClient geminiWebClient(){

        //System.out.println("GROQ KEY IS: " + apiKey);

        return WebClient.builder()
                .baseUrl("https://api.groq.com")
                .defaultHeader("Content-Type","application/json")
                .defaultHeader("Authorization", "Bearer "+ apiKey)
                .build();

        /* for debugging purposes, called as the interceptor pattern
         .filter((request, next) -> {
                    // prints every request before sending
                    System.out.println("REQUEST URL: " + request.url());
                    System.out.println("REQUEST HEADERS: " + request.headers());
                    return next.exchange(request);
                })*/
    }

    @Bean
    public ObjectMapper objectMapper(){
        return new ObjectMapper();
    }

    public String getApiKey(){
        return apiKey;
    }
}
