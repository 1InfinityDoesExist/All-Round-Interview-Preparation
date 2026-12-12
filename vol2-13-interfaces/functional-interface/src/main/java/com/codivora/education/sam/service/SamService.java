package com.codivora.education.sam.service;

import com.codivora.education.sam.dto.SamView;
import com.codivora.education.sam.entity.Operation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SamService {
  public SamView demonstrate(int left, int right) {
    Operation operation = (first, second) -> first + second;
    List<Method> abstractMethods =
        Arrays.stream(Operation.class.getDeclaredMethods())
            .filter(method -> Modifier.isAbstract(method.getModifiers()))
            .toList();
    List<String> excluded =
        abstractMethods.stream()
            .filter(this::matchesPublicObjectMethod)
            .map(Method::getName)
            .toList();
    List<String> real =
        abstractMethods.stream()
            .filter(method -> !matchesPublicObjectMethod(method))
            .map(Method::getName)
            .toList();
    return new SamView(
        operation.apply(left, right),
        real.size(),
        abstractMethods.stream().map(Method::getName).sorted().toList(),
        excluded,
        operation.getClass().getName(),
        "default, static, and public Object methods do not count toward the SAM");
  }

  private boolean matchesPublicObjectMethod(Method method) {
    try {
      Object.class.getMethod(method.getName(), method.getParameterTypes());
      return true;
    } catch (NoSuchMethodException exception) {
      return false;
    }
  }
}
