package com.codivora.education.datashapes.service;

import com.codivora.education.datashapes.dto.DataShapeView;
import com.codivora.education.datashapes.entity.UserBean;
import com.codivora.education.datashapes.entity.UserPojo;
import com.codivora.education.datashapes.entity.UserRecord;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DataShapeService {
  public List<DataShapeView> inspect() {
    UserPojo firstPojo = new UserPojo("Asha");
    UserPojo secondPojo = new UserPojo("Asha");
    UserBean firstBean = bean("Asha");
    UserBean secondBean = bean("Asha");
    UserRecord firstRecord = new UserRecord("Asha");
    UserRecord secondRecord = new UserRecord("Asha");
    return List.of(
        view(
            "POJO",
            UserPojo.class,
            true,
            firstPojo.equals(secondPojo),
            "plain class with no mandatory framework contract"),
        view(
            "JavaBean",
            UserBean.class,
            true,
            firstBean.equals(secondBean),
            "POJO plus no-arg constructor, bean accessors, and Serializable"),
        view(
            "record",
            UserRecord.class,
            false,
            firstRecord.equals(secondRecord),
            "final value carrier with generated constructor, accessors, equality, hash, and text"));
  }

  private UserBean bean(String name) {
    UserBean bean = new UserBean();
    bean.setName(name);
    return bean;
  }

  private DataShapeView view(
      String kind, Class<?> type, boolean mutable, boolean valueEquality, String convention) {
    List<String> methods =
        Arrays.stream(type.getDeclaredMethods())
            .filter(method -> Modifier.isPublic(method.getModifiers()))
            .map(Method::getName)
            .distinct()
            .sorted()
            .toList();
    boolean noArgumentConstructor =
        Arrays.stream(type.getConstructors())
            .anyMatch(constructor -> constructor.getParameterCount() == 0);
    return new DataShapeView(
        kind,
        type.getName(),
        type.isRecord(),
        Serializable.class.isAssignableFrom(type),
        noArgumentConstructor,
        methods,
        mutable,
        valueEquality,
        convention);
  }
}
