package com.codivora.education.chatbasics.service;

import com.codivora.education.chatbasics.dto.PersonInfo;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

  private final ChatClient conciseChatClient;
  private final ChatClient structuredChatClient;

  public ChatService(
      @Qualifier("conciseChatClient") ChatClient conciseChatClient,
      @Qualifier("structuredChatClient") ChatClient structuredChatClient) {
    this.conciseChatClient = conciseChatClient;
    this.structuredChatClient = structuredChatClient;
  }

  public String reply(String message) {
    return conciseChatClient.prompt().user(message).call().content();
  }

  public PersonInfo extractPerson(String message) {
    return structuredChatClient.prompt().user(message).call().entity(PersonInfo.class);
  }
}
