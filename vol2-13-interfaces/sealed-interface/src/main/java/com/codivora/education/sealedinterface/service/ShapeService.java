package com.codivora.education.sealedinterface.service;

import com.codivora.education.sealedinterface.dto.ShapeRequest;
import com.codivora.education.sealedinterface.dto.ShapeView;
import com.codivora.education.sealedinterface.entity.Circle;
import com.codivora.education.sealedinterface.entity.Shape;
import com.codivora.education.sealedinterface.entity.Square;
import com.codivora.education.sealedinterface.entity.Triangle;
import com.codivora.education.sealedinterface.exception.InvalidShapeException;
import java.util.Arrays;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class ShapeService {
  public ShapeView area(ShapeRequest request) {
    Shape shape = create(request);
    double area =
        switch (shape) {
          case Circle circle -> Math.PI * circle.radius() * circle.radius();
          case Square square -> square.side() * square.side();
          case Triangle triangle -> 0.5 * triangle.base() * triangle.height();
        };
    return new ShapeView(
        shape.getClass().getSimpleName(),
        area,
        Arrays.stream(Shape.class.getPermittedSubclasses())
            .map(Class::getSimpleName)
            .sorted()
            .toList(),
        "closed implementer set lets the pattern switch omit a default");
  }

  private Shape create(ShapeRequest request) {
    if (request == null || request.type() == null || request.first() <= 0) {
      throw new InvalidShapeException("type and a positive first dimension are required");
    }
    return switch (request.type().toLowerCase(Locale.ROOT)) {
      case "circle" -> new Circle(request.first());
      case "square" -> new Square(request.first());
      case "triangle" -> new Triangle(request.first(), positiveSecond(request.second()));
      default -> throw new InvalidShapeException("type must be circle, square, or triangle");
    };
  }

  private double positiveSecond(Double value) {
    if (value == null || value <= 0) {
      throw new InvalidShapeException("triangle requires a positive second dimension");
    }
    return value;
  }
}
