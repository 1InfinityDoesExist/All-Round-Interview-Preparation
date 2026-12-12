package com.codivora.education.methoddispatch.service;

import com.codivora.education.methoddispatch.domain.FancyPrinter;
import com.codivora.education.methoddispatch.domain.Printer;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class MethodDispatchService {
  public Map<String, Object> demonstrate() {
    Printer printer = new FancyPrinter();
    int primitive = 5;
    Integer boxed = 5;
    return Map.of(
        "overloadPrimitive", printer.show(primitive),
        "overloadBoxed", printer.show(boxed),
        "overloadWidened", printer.show((long) primitive),
        "override", printer.make(),
        "staticHiding", Printer.kind(),
        "actualType", printer.getClass().getSimpleName());
  }
}
