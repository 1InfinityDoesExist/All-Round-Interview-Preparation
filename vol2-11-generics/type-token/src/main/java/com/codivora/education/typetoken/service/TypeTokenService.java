package com.codivora.education.typetoken.service;

import com.codivora.education.typetoken.domain.TypeReference;
import com.codivora.education.typetoken.dto.TypeTokenView;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TypeTokenService {
  public TypeTokenView inspect() {
    TypeReference<List<String>> reference = new TypeReference<>() {};
    Type recovered = reference.getType();
    ParameterizedType parameterized = (ParameterizedType) recovered;
    List<String> arguments =
        Arrays.stream(parameterized.getActualTypeArguments()).map(Type::getTypeName).toList();
    return new TypeTokenView(
        String.class.getTypeName(),
        recovered.getTypeName(),
        parameterized.getRawType().getTypeName(),
        arguments,
        reference.getClass().isAnonymousClass(),
        "anonymous superclass Signature metadata preserves List<String>");
  }
}
