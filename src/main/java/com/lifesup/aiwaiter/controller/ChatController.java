package com.lifesup.aiwaiter.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {
    @MessageMapping("/send") // client gửi đến /app/send
    @SendTo("/topic/messages") // broadcast đến /topic/messages
    public String send(String message) {
        System.out.println("Received: " + message);
        return message.toUpperCase();
    }
}
