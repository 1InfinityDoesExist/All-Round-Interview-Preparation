package com.codivora.education.hashmapkeys.dto;

import java.util.List;

public record HashMapKeyView(
    String mode,
    String lookupBeforeChange,
    String lookupAfterChange,
    int equalKeyMapSize,
    String equalKeyValue,
    boolean collidingUnequalKeysCoexist,
    boolean hashMapAcceptsNullKey,
    String concurrentHashMapNullFailure,
    List<String> rules) {}
