package com.example.chatbotApplication.controller;

import com.example.chatbotApplication.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService){
        this.chatService = chatService;
    }

    @PostMapping("/{sessionId}")
    public ResponseEntity<Map<String, String>> chat(@PathVariable String sessionId, @RequestBody Map<String, String> body){

        String userMessage = body.get("message");
        String reply = chatService.chat(sessionId, userMessage);

        return ResponseEntity.ok(Map.of("reply", reply));

    }
}
