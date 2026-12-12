package com.codivora.education.proxies.service;

import com.codivora.education.proxies.dto.ProxyView;
import com.codivora.education.proxies.entity.DefaultOrderService;
import com.codivora.education.proxies.entity.OrderService;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProxyService {
  public ProxyView invoke(String orderId) {
    List<String> events = new ArrayList<>();
    OrderService target = new DefaultOrderService();
    OrderService proxy =
        (OrderService)
            Proxy.newProxyInstance(
                OrderService.class.getClassLoader(),
                new Class<?>[] {OrderService.class},
                (instance, method, arguments) -> {
                  events.add("begin");
                  try {
                    Object result = method.invoke(target, arguments);
                    events.add("commit");
                    return result;
                  } catch (InvocationTargetException exception) {
                    events.add("rollback");
                    throw exception.getCause();
                  }
                });
    String result = null;
    String failure = null;
    try {
      result = proxy.place(orderId);
    } catch (RuntimeException exception) {
      failure = exception.getMessage();
    }
    return new ProxyView(
        proxy.getClass().getName(),
        Proxy.isProxyClass(proxy.getClass()),
        List.copyOf(events),
        result,
        failure,
        "InvocationHandler surrounds Method.invoke with transaction events");
  }
}
