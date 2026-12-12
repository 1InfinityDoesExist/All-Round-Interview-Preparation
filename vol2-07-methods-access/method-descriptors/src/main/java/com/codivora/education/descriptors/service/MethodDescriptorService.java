package com.codivora.education.descriptors.service;

import com.codivora.education.descriptors.domain.MethodSamples;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class MethodDescriptorService {
  public List<Map<String, Object>> inspect() {
    return Arrays.stream(MethodSamples.class.getDeclaredMethods())
        .sorted(java.util.Comparator.comparing(Method::getName))
        .map(
            method ->
                Map.<String, Object>of(
                    "name",
                    method.getName(),
                    "sourceSignatureParameters",
                    Arrays.stream(method.getParameterTypes()).map(Class::getTypeName).toList(),
                    "returnType",
                    method.getReturnType().getTypeName(),
                    "jvmDescriptor",
                    MethodType.methodType(method.getReturnType(), method.getParameterTypes())
                        .toMethodDescriptorString()))
        .toList();
  }
}
