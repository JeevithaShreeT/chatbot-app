package com.example.chatbotApplication.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class GroqRequest {

    @JsonProperty("model")
    private String model;

    @JsonProperty("messages")
    private List<Message> messages;

    public GroqRequest(){

    }

    public GroqRequest(String model, List<Message> messages){
        this.model=model;
        this.messages = messages;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<Message> getMessages(){
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}
