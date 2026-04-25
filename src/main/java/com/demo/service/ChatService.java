package com.demo.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String generateReply(String message) {

        if (message == null || message.trim().isEmpty()) {
            return "Invalid message";
        }

        switch (message.trim().toLowerCase()) {
            case "hi":
                return "Hello";
            case "bye":
                return "Goodbye";
            case "how are you":
                return "I'm fine!";
            default:
                return "I don't understand";
        }
    }
}