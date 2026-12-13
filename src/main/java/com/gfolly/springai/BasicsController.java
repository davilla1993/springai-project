package com.gfolly.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicsController {

    private final ChatClient chatClient;

    public BasicsController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/api/orders")
    public String orders (@RequestParam String message) {
        return chatClient.prompt()
                .system("You help customers with their orders. Never guess")
                .user(message)
                .call()
                .content();
    }
}
