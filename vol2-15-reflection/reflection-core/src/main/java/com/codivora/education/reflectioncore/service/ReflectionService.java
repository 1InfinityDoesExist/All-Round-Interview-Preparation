package com.codivora.education.reflectioncore.service;

import com.codivora.education.reflectioncore.dto.ReflectionView;
import com.codivora.education.reflectioncore.entity.UserModel;
import com.codivora.education.reflectioncore.exception.ReflectionRequestException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReflectionService {
  public ReflectionView inspect(String fieldName) {
    try {
      Class<?> loaded = Class.forName(UserModel.class.getName());
      Object user = loaded.getDeclaredConstructor(String.class, int.class).newInstance("Asha", 30);
      Field field = loaded.getDeclaredField(fieldName);
      if (!field.getType().equals(String.class)) {
        throw new ReflectionRequestException("field must accept a String");
      }
      field.setAccessible(true);
      field.set(user, "Rina");
      Method greeting = loaded.getMethod("greeting");
      String result = (String) greeting.invoke(user);
      return new ReflectionView(
          loaded.getName(),
          loaded == UserModel.class && loaded == user.getClass(),
          names(loaded.getDeclaredFields()),
          names(loaded.getDeclaredMethods()),
          names(loaded.getMethods()),
          field.getName(),
          result,
          "getDeclared members include private state; public lookup includes inherited members");
    } catch (NoSuchFieldException exception) {
      throw new ReflectionRequestException("unknown declared field: " + fieldName);
    } catch (ReflectiveOperationException exception) {
      throw new ReflectionRequestException(exception.getClass().getSimpleName());
    }
  }

  private List<String> names(Field[] fields) {
    return Arrays.stream(fields).map(Field::getName).sorted().toList();
  }

  private List<String> names(Method[] methods) {
    return Arrays.stream(methods).map(Method::getName).distinct().sorted().toList();
  }
}
