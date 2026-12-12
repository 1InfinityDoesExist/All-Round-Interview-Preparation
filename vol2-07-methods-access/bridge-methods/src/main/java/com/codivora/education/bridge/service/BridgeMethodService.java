package com.codivora.education.bridge.service;

import com.codivora.education.bridge.domain.Box;
import com.codivora.education.bridge.domain.StringBox;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class BridgeMethodService {
  public Map<String, Object> inspect() {
    Box<String> polymorphic = new StringBox();
    polymorphic.set("  value  ");
    List<Map<String, Object>> methods =
        Arrays.stream(StringBox.class.getDeclaredMethods())
            .map(
                method ->
                    Map.<String, Object>of(
                        "name", method.getName(),
                        "parameterTypes",
                            Arrays.stream(method.getParameterTypes())
                                .map(Class::getTypeName)
                                .toList(),
                        "bridge", method.isBridge(),
                        "synthetic", method.isSynthetic(),
                        "returnType", method.getReturnType().getTypeName()))
            .toList();
    return Map.of(
        "polymorphicResult", polymorphic.get(),
        "declaredMethods", methods,
        "bridgeCount",
            methods.stream().filter(method -> Boolean.TRUE.equals(method.get("bridge"))).count());
  }
}
