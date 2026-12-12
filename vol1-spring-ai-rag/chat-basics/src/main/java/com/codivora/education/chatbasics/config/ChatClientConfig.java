package com.codivora.education.chatbasics.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

  /**
   * Plain conversational client. The system prompt is a fixed Prompt Template applied to every
   * call: it is never re-typed per request, just filled in with whatever the user sends.
   */
  @Bean
  ChatClient conciseChatClient(ChatClient.Builder builder) {
    return builder.defaultSystem("You are a concise assistant. Answer in one sentence.").build();
  }

  /**
   * A separate client for structured-output extraction. It intentionally does not carry the "one
   * sentence" system prompt above, since that instruction actively fights against the model
   * producing clean, schema-shaped JSON.
   */
  @Bean
  ChatClient structuredChatClient(ChatClient.Builder builder) {
    return builder
        .defaultSystem(
            "You extract structured facts from the user's message. Respond with only the "
                + "requested fields in the requested format, no extra commentary.")
        .build();
  }
}
