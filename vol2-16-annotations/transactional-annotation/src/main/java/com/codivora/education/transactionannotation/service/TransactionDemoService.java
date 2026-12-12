package com.codivora.education.transactionannotation.service;

import com.codivora.education.transactionannotation.dto.TransactionView;
import com.codivora.education.transactionannotation.entity.OrderOperations;
import com.codivora.education.transactionannotation.entity.OrderOperationsImpl;
import com.codivora.education.transactionannotation.exception.UnknownTransactionModeException;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class TransactionDemoService {
  private static final Set<String> MODES = Set.of("success", "failure", "self");

  public TransactionView execute(String mode) {
    if (!MODES.contains(mode)) {
      throw new UnknownTransactionModeException(mode);
    }
    List<String> events = new ArrayList<>();
    OrderOperations operations = proxy(events);
    try {
      String result = "self".equals(mode) ? operations.selfInvoke() : operations.execute(mode);
      return view(mode, true, result, operations, events);
    } catch (RuntimeException exception) {
      return view(mode, false, exception.getMessage(), operations, events);
    }
  }

  private OrderOperations proxy(List<String> events) {
    return (OrderOperations)
        Proxy.newProxyInstance(
            OrderOperations.class.getClassLoader(),
            new Class<?>[] {OrderOperations.class},
            new TransactionInvocationHandler(new OrderOperationsImpl(), events));
  }

  private TransactionView view(
      String mode,
      boolean success,
      String result,
      OrderOperations operations,
      List<String> events) {
    String rule =
        "self".equals(mode)
            ? "the internal call does not cross the proxy, so no transaction events are added"
            : "the proxy reads the runtime method annotation and surrounds the invocation";
    return new TransactionView(
        mode,
        success,
        result,
        Proxy.isProxyClass(operations.getClass()),
        List.copyOf(events),
        rule);
  }
}
