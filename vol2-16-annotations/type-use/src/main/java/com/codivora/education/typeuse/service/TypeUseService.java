package com.codivora.education.typeuse.service;

import com.codivora.education.typeuse.annotation.NonNull;
import com.codivora.education.typeuse.dto.TypeUseView;
import com.codivora.education.typeuse.entity.MemberDirectory;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Field;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TypeUseService {
  public TypeUseView inspect() {
    Field field = field();
    AnnotatedType container = field.getAnnotatedType();
    AnnotatedType element =
        ((AnnotatedParameterizedType) container).getAnnotatedActualTypeArguments()[0];
    return new TypeUseView(
        field.getName(),
        field.getGenericType().getTypeName(),
        field.isAnnotationPresent(NonNull.class),
        container.isAnnotationPresent(NonNull.class),
        element.isAnnotationPresent(NonNull.class),
        container.getType().getTypeName(),
        element.getType().getTypeName(),
        new MemberDirectory().names(),
        List.of(
            "TYPE_USE describes each location where a type appears",
            "the List type and its String argument are separate annotated locations",
            "a type-use annotation does not become a field declaration annotation"));
  }

  private Field field() {
    try {
      return MemberDirectory.class.getDeclaredField("names");
    } catch (NoSuchFieldException exception) {
      throw new IllegalStateException(exception);
    }
  }
}
