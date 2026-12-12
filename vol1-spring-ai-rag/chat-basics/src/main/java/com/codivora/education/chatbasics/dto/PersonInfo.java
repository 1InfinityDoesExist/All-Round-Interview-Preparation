package com.codivora.education.chatbasics.dto;

/**
 * Target type for structured-output extraction. Spring AI generates a JSON Schema from this
 * record's field names, instructs the model to conform to it, and deserializes the reply back into
 * a {@code PersonInfo} automatically via {@code ChatClient.CallResponseSpec#entity}.
 */
public record PersonInfo(String name, Integer age) {}
