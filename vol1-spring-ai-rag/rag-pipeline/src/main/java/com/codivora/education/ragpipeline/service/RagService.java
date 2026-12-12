package com.codivora.education.ragpipeline.service;

import com.codivora.education.ragpipeline.dto.AskResponse;
import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class RagService {

  private static final String SYSTEM_PROMPT =
      "You are a support assistant for Aurora Peak Outfitters. Answer the user's question "
          + "using ONLY the context provided below. Do not use any outside knowledge. If the "
          + "answer is not contained in the context, respond exactly with: \"I don't know based "
          + "on the provided context.\"";

  private static final int TOP_K = 2;

  private final ChatClient chatClient;
  private final VectorStore vectorStore;

  public RagService(ChatClient chatClient, VectorStore vectorStore) {
    this.chatClient = chatClient;
    this.vectorStore = vectorStore;
  }

  public AskResponse ask(String question) {
    List<Document> matches =
        vectorStore.similaritySearch(SearchRequest.builder().query(question).topK(TOP_K).build());

    List<String> context = matches.stream().map(Document::getText).toList();

    String userPrompt =
        """
        Context:
        %s

        Question: %s
        """
            .formatted(String.join("\n---\n", context), question);

    String answer = chatClient.prompt().system(SYSTEM_PROMPT).user(userPrompt).call().content();

    return new AskResponse(answer, context);
  }
}
