package com.codivora.education.chatbasics.controller;

import com.codivora.education.chatbasics.dto.ChatRequest;
import com.codivora.education.chatbasics.dto.ChatResponse;
import com.codivora.education.chatbasics.dto.PersonInfo;
import com.codivora.education.chatbasics.service.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

  private final ChatService chatService;

  public ChatController(ChatService chatService) {
    this.chatService = chatService;
  }

  @PostMapping("/chat")
  public ChatResponse chat(@RequestBody ChatRequest request) {
    return new ChatResponse(chatService.reply(request.message()));
  }

  @PostMapping("/chat/structured")
  public PersonInfo structured(@RequestBody ChatRequest request) {
    return chatService.extractPerson(request.message());
  }
}
