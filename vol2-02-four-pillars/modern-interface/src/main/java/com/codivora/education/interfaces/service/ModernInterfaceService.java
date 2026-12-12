package com.codivora.education.interfaces.service;

import com.codivora.education.interfaces.domain.Circle;
import com.codivora.education.interfaces.domain.ExplicitGreeting;
import com.codivora.education.interfaces.domain.Shape;
import com.codivora.education.interfaces.domain.Square;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ModernInterfaceService {
  public Map<String, Object> demonstrate() {
    Shape circle = new Circle(2);
    return Map.of(
        "defaultMethod", circle.describe(),
        "staticFactory", Shape.unit().describe(),
        "privateHelper", "used by describe without becoming public API",
        "sealedImplementations",
            new String[] {Circle.class.getSimpleName(), Square.class.getSimpleName()},
        "defaultConflict", new ExplicitGreeting().greet());
  }
}
