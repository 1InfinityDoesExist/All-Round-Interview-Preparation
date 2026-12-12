package com.codivora.education.bridges.service;

import com.codivora.education.bridges.dto.BridgeView;
import com.codivora.education.bridges.dto.MethodView;
import com.codivora.education.bridges.entity.Setter;
import com.codivora.education.bridges.entity.StringSetter;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BridgeService {
  public BridgeView inspect() {
    StringSetter implementation = new StringSetter();
    Setter<String> typed = implementation;
    typed.set("accepted");
    List<MethodView> methods =
        Arrays.stream(StringSetter.class.getDeclaredMethods())
            .filter(method -> method.getName().equals("set"))
            .map(this::toView)
            .sorted(Comparator.comparing(MethodView::signature))
            .toList();
    return new BridgeView(
        methods,
        implementation.getLastValue(),
        invokeThroughRawType(implementation),
        "erased set(Object) bridge casts to String and delegates to authored set(String)");
  }

  private MethodView toView(Method method) {
    String parameter = method.getParameterTypes()[0].getTypeName();
    return new MethodView(
        "set(" + parameter + ")",
        method.isBridge(),
        method.isSynthetic(),
        method.isBridge() ? "compiler-generated erased override" : "authored implementation");
  }

  @SuppressWarnings({"rawtypes", "unchecked"})
  private String invokeThroughRawType(Setter setter) {
    try {
      setter.set(42);
      return "unexpectedly accepted";
    } catch (ClassCastException exception) {
      return exception.getClass().getSimpleName() + ": bridge rejected Integer before delegation";
    }
  }
}
