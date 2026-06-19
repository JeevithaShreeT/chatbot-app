package com.example.chatbotApplication.service;


import com.example.chatbotApplication.Exceptions.ChatException;
import com.example.chatbotApplication.config.GroqConfig;
import com.example.chatbotApplication.model.*;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {

    private final WebClient webClient;
    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;


    public ChatService(WebClient groqwebClient, RedisTemplate<String, String> redisTemplate, ObjectMapper objectMapper){
        this.webClient = groqwebClient;
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;

    }

      /*use of this when there is no database as the chats are stored in the application
      private final Map<String, List<Message>> sessionHistories = new ConcurrentHashMap<>();*/


    public String chat(String sessionId, String userMessage){


        /* //getting the history, if history not present create a new arraylist for the new chat as in no database
        List<Message> history = sessionHistories.computeIfAbsent(sessionId, k -> new ArrayList<>());*/


        //with using database Redis
        List<Message> history = loadHistory(sessionId);

        //adding the user message to the history
        history.add(new Message("user", userMessage));

        //building the request object
        GroqRequest request = new GroqRequest("llama-3.3-70b-versatile", history);

        GroqResponse response;

        try {
            //calling groq api and get the response
             response = webClient.post()
                    .uri("/openai/v1/chat/completions")
                    .contentType(org.springframework.http.MediaType.APPLICATION_JSON) // add this
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(GroqResponse.class)
                    .block();
        }
        catch(Exception e){
            System.out.println("REAL ERROR: " + e.getMessage());
            e.printStackTrace();
            throw new ChatException(503,"failed to get response from AI:"+e.getMessage());
        }

        if(response == null || response.getChoices()==null){
            throw new ChatException(502, "Empty response from AI");
        }

        /* for checking the errors and error handling this code is used if not proper exception is coded
        *  .onStatus(status -> status.is4xxClientError(), clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .doOnNext(errorBody -> System.out.println("GROQ ERROR BODY: " + errorBody))
                                .flatMap(errorBody -> reactor.core.publisher.Mono.error(new RuntimeException(errorBody)))
                )*/


        //extract reply from the response
        String reply = response.getChoices().get(0)
                .getMessage().getContent();

        //add the gemini reply to the history
        history.add(new Message("assistant", reply));

        //save the history in the database
        saveHistory(sessionId, history);

        //returning the reply
        return reply;

    }

    private List<Message> loadHistory(String sessionId){

        try {
            String key = "chat:history:" + sessionId;
            String json = redisTemplate.opsForValue().get(key);

            if (json == null) {
                return new ArrayList<>();
            }

            //this will convert the string jason to list of messages(java object)
            return objectMapper.readValue(json, new TypeReference<List<Message>>() {
            });
        }
        catch(Exception e){
            System.out.println("REAL ERROR: " + e.getMessage());
            e.printStackTrace();
            throw new ChatException(500, "Failed to load history");
        }
    }

    private void saveHistory(String sessionId, List<Message> history){

        try {
            String key = "chat:history:" + sessionId;

            String json = objectMapper.writeValueAsString(history);

            redisTemplate.opsForValue().set(key, json);
        }
        catch(Exception e){
            throw new ChatException(500, "Failed to save chat history");
        }
    }
}
