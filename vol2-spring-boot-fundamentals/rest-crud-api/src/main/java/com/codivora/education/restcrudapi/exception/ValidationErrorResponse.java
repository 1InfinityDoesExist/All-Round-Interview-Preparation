package com.codivora.education.restcrudapi.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidationErrorResponse(
    String errorCode, String message, LocalDateTime timestamp, Map<String, String> fieldErrors) {}
