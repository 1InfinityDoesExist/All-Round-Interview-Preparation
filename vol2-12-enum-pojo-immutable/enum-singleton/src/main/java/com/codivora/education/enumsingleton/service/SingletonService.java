package com.codivora.education.enumsingleton.service;

import com.codivora.education.enumsingleton.dto.SingletonView;
import com.codivora.education.enumsingleton.entity.AppConfig;
import com.codivora.education.enumsingleton.entity.ClassSingleton;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import org.springframework.stereotype.Service;

@Service
public class SingletonService {
  public SingletonView inspect() {
    return new SingletonView(
        AppConfig.INSTANCE == roundTrip(AppConfig.INSTANCE),
        attemptEnumReflection(),
        breakClassSingleton(),
        "enum serialization stores the name and resolves it back to the existing constant",
        "a one-element enum delegates uniqueness to the JVM");
  }

  private AppConfig roundTrip(AppConfig value) {
    try {
      ByteArrayOutputStream bytes = new ByteArrayOutputStream();
      try (ObjectOutputStream output = new ObjectOutputStream(bytes)) {
        output.writeObject(value);
      }
      try (ObjectInputStream input =
          new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
        return (AppConfig) input.readObject();
      }
    } catch (IOException | ClassNotFoundException exception) {
      throw new IllegalStateException(exception);
    }
  }

  private String attemptEnumReflection() {
    try {
      Constructor<?> constructor = AppConfig.class.getDeclaredConstructors()[0];
      constructor.setAccessible(true);
      constructor.newInstance("FORGED", 1);
      return "unexpectedly created another enum";
    } catch (Exception exception) {
      return exception.getClass().getSimpleName() + ": " + exception.getMessage();
    }
  }

  private boolean breakClassSingleton() {
    try {
      Constructor<ClassSingleton> constructor = ClassSingleton.class.getDeclaredConstructor();
      constructor.setAccessible(true);
      ClassSingleton forged = constructor.newInstance();
      return forged != ClassSingleton.getInstance();
    } catch (ReflectiveOperationException exception) {
      throw new IllegalStateException(exception);
    }
  }
}
