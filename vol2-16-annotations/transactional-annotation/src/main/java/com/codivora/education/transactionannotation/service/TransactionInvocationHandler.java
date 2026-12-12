package com.codivora.education.transactionannotation.service;

import com.codivora.education.transactionannotation.annotation.TransactionalAction;
import com.codivora.education.transactionannotation.entity.OrderOperations;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

public class TransactionInvocationHandler implements InvocationHandler {
  private final OrderOperations target;
  private final List<String> events;

  public TransactionInvocationHandler(OrderOperations target, List<String> events) {
    this.target = target;
    this.events = events;
  }

  @Override
  public Object invoke(Object proxy, Method method, Object[] arguments) throws Throwable {
    Method implementationMethod =
        target.getClass().getMethod(method.getName(), method.getParameterTypes());
    boolean transactional = implementationMethod.isAnnotationPresent(TransactionalAction.class);
    if (transactional) {
      events.add("begin:" + method.getName());
    }
    try {
      Object result = implementationMethod.invoke(target, arguments);
      if (transactional) {
        events.add("commit:" + method.getName());
      }
      return result;
    } catch (InvocationTargetException exception) {
      if (transactional) {
        events.add("rollback:" + method.getName());
      }
      throw exception.getCause();
    }
  }
}
