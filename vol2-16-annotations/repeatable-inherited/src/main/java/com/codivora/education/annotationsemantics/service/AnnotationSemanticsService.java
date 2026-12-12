package com.codivora.education.annotationsemantics.service;

import com.codivora.education.annotationsemantics.annotation.Config;
import com.codivora.education.annotationsemantics.annotation.Schedule;
import com.codivora.education.annotationsemantics.annotation.Schedules;
import com.codivora.education.annotationsemantics.dto.AnnotationSemanticsView;
import com.codivora.education.annotationsemantics.entity.ChildConfiguration;
import com.codivora.education.annotationsemantics.entity.ContractImplementation;
import com.codivora.education.annotationsemantics.entity.OverridingTask;
import com.codivora.education.annotationsemantics.entity.ReportTask;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnnotationSemanticsService {
  public AnnotationSemanticsView inspect() {
    Config childConfig = ChildConfiguration.class.getAnnotation(Config.class);
    Method repeatedMethod = method(ReportTask.class, "generate");
    Method overriddenMethod = method(OverridingTask.class, "execute");
    List<String> schedules =
        Arrays.stream(repeatedMethod.getAnnotationsByType(Schedule.class))
            .map(Schedule::value)
            .toList();
    return new AnnotationSemanticsView(
        childConfig.value(),
        childConfig != null,
        ContractImplementation.class.isAnnotationPresent(Config.class),
        schedules,
        repeatedMethod.getAnnotation(Schedule.class) != null,
        repeatedMethod.isAnnotationPresent(Schedules.class),
        overriddenMethod.isAnnotationPresent(Schedule.class),
        List.of(
            "@Inherited applies to class inheritance only",
            "implemented interfaces do not transfer @Inherited metadata",
            "method overrides do not inherit method annotations",
            "getAnnotationsByType expands the repeatable container"));
  }

  private Method method(Class<?> type, String name) {
    try {
      return type.getDeclaredMethod(name);
    } catch (NoSuchMethodException exception) {
      throw new IllegalStateException(exception);
    }
  }
}
