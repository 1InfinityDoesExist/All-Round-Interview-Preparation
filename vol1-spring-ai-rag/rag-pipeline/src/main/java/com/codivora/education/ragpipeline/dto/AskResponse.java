package com.codivora.education.ragpipeline.dto;

import java.util.List;

/**
 * {@code retrievedContext} is returned alongside the answer purely so a caller (or a curious reader
 * of a curl response) can see exactly which stored documents the vector store judged most similar
 * to the question, and confirm the model's answer is actually grounded in them.
 */
public record AskResponse(String answer, List<String> retrievedContext) {}
