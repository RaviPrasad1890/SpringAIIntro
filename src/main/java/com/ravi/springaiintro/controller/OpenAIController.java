package com.ravi.springaiintro.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class OpenAIController {


    private OpenAiChatModel chatModel;

    private ChatClient chatClient;

    public OpenAIController(OpenAiChatModel chatModel) {
        this.chatModel = chatModel;
        this.chatClient=ChatClient.create(chatModel);
    }

    @GetMapping("{message}")
    public String getAnswer(@PathVariable String message){
        return chatModel
                .call(message);
    }

    @GetMapping("v1/{message}")
    public ResponseEntity<String> getAnswerChatClient1(@PathVariable String message){
        String response= chatClient
                .prompt(message)
                .call()
                .content();
        return ResponseEntity.ok(response);
    }

    @GetMapping("v2/{message}")
    public ResponseEntity<String> getAnswerChatClient2(@PathVariable String message){
        ChatResponse chatResponse= chatClient
                .prompt(message)
                .call()
                .chatResponse();

        System.out.println( chatResponse.getMetadata().getModel());

        String response=chatResponse
                .getResult()
                .getOutput()
                .getText();

        return ResponseEntity.ok(response);
    }
}
