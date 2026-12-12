package com.codivora.education.modernlogger.service;

import com.codivora.education.modernlogger.dto.InterfaceMethodView;
import com.codivora.education.modernlogger.dto.LoggerView;
import com.codivora.education.modernlogger.entity.EducationalLogger;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LoggerService {
  public LoggerView demonstrate() {
    EducationalLogger.CapturingLogger logger = EducationalLogger.capturing();
    logger.info(" ready ");
    logger.error(null);
    List<InterfaceMethodView> methods =
        Arrays.stream(EducationalLogger.class.getDeclaredMethods())
            .map(this::view)
            .sorted(Comparator.comparing(InterfaceMethodView::name))
            .toList();
    List<String> publicMethods =
        Arrays.stream(EducationalLogger.class.getMethods())
            .map(Method::getName)
            .distinct()
            .sorted()
            .toList();
    return new LoggerView(
        logger.lines(),
        methods,
        publicMethods,
        "default methods add behavior without imposing a new abstract obligation");
  }

  private InterfaceMethodView view(Method method) {
    int modifiers = method.getModifiers();
    String visibility = Modifier.isPrivate(modifiers) ? "private" : "public";
    return new InterfaceMethodView(
        method.getName(),
        visibility,
        Modifier.isAbstract(modifiers),
        method.isDefault(),
        Modifier.isStatic(modifiers));
  }
}
