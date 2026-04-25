package com.demo.controller;

import com.demo.dto.MessageRequest;
import com.demo.dto.MessageResponse;
import com.demo.service.ChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public MessageResponse receiveMessage(@RequestBody MessageRequest request) {

        String incoming = request.getMessage();
        logger.info("Incoming message: {}", incoming);

        String reply = chatService.generateReply(incoming);

        return new MessageResponse(reply);
    }
}