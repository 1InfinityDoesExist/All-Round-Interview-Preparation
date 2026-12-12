package com.codivora.education.callables.service;

import com.codivora.education.callables.domain.CallableWorkshop;
import com.codivora.education.callables.dto.CallableComparison;
import com.codivora.education.callables.dto.ImplementationView;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import org.springframework.stereotype.Service;

@Service
public class CallableComparisonService {
  public CallableComparison compare() {
    Runnable firstLambda = CallableWorkshop.nonCapturingLambda();
    Runnable secondLambda = CallableWorkshop.nonCapturingLambda();
    Runnable firstAnonymous = CallableWorkshop.anonymousRunnable();
    Runnable secondAnonymous = CallableWorkshop.anonymousRunnable();
    CallableWorkshop workshop = new CallableWorkshop();
    Supplier<String> lambdaThis = workshop.lambdaThis();
    Supplier<String> anonymousThis = workshop.anonymousThis();

    ImplementationView lambda =
        inspect(
            "lambda",
            firstLambda,
            lambdaThis.get(),
            firstLambda == secondLambda,
            "non-capturing instances may be reused; source code must not depend on identity");
    ImplementationView anonymous =
        inspect(
            "anonymous class",
            firstAnonymous,
            anonymousThis.get(),
            firstAnonymous == secondAnonymous,
            "each new anonymous-class expression creates a new instance");
    return new CallableComparison(
        lambda,
        anonymous,
        "lambda uses invokedynamic and LambdaMetafactory; anonymous class emits a class file",
        "similar functional behavior does not imply the same runtime mechanism");
  }

  private ImplementationView inspect(
      String mechanism,
      Object instance,
      String thisResolution,
      boolean sameInstance,
      String identityRule) {
    Class<?> type = instance.getClass();
    List<String> fields =
        Arrays.stream(type.getDeclaredFields()).map(Field::getName).sorted().toList();
    return new ImplementationView(
        mechanism,
        type.getName(),
        type.isHidden(),
        type.isSynthetic(),
        type.isAnonymousClass(),
        fields,
        thisResolution,
        sameInstance,
        identityRule);
  }
}
