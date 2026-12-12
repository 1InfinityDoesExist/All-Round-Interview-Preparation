package com.codivora.education.timing.service;

import com.codivora.education.timing.annotation.Timed;
import com.codivora.education.timing.dto.TimedInvocationView;
import com.codivora.education.timing.entity.Workload;
import com.codivora.education.timing.exception.UnknownTimedActionException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.springframework.stereotype.Service;

@Service
public class TimingService {
  public TimedInvocationView invoke(String action) {
    Method method =
        Arrays.stream(Workload.class.getDeclaredMethods())
            .filter(candidate -> candidate.getName().equals(action))
            .filter(candidate -> candidate.isAnnotationPresent(Timed.class))
            .findFirst()
            .orElseThrow(() -> new UnknownTimedActionException(action));
    Timed annotation = method.getAnnotation(Timed.class);
    try {
      long started = System.nanoTime();
      Object result = method.invoke(new Workload());
      long elapsed = System.nanoTime() - started;
      return new TimedInvocationView(
          method.getName(),
          annotation.value(),
          result,
          elapsed,
          true,
          "metadata remains inert until reflection finds it and invokes the method");
    } catch (IllegalAccessException | InvocationTargetException exception) {
      throw new IllegalStateException(exception);
    }
  }
}
