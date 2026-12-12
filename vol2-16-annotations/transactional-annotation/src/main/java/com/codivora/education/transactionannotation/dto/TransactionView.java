package com.codivora.education.transactionannotation.dto;

import java.util.List;

public record TransactionView(
    String mode,
    boolean success,
    String result,
    boolean jdkProxy,
    List<String> transactionEvents,
    String rule) {}
