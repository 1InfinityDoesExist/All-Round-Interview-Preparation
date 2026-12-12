package com.codivora.education.restcrudapi.exception;

import java.time.LocalDateTime;

public record ErrorResponse(String errorCode, String message, LocalDateTime timestamp) {}
