package com.codivora.education.sealedshapes.service;

import com.codivora.education.sealedshapes.dto.ShapeAreaView;
import com.codivora.education.sealedshapes.dto.ShapeRequest;
import com.codivora.education.sealedshapes.entity.Circle;
import com.codivora.education.sealedshapes.entity.Rectangle;
import com.codivora.education.sealedshapes.entity.Shape;
import com.codivora.education.sealedshapes.exception.InvalidShapeException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class ShapeService {
  public ShapeAreaView area(ShapeRequest request) {
    Shape shape = create(request);
    double area =
        switch (shape) {
          case Circle circle -> Math.PI * circle.radius() * circle.radius();
          case Rectangle rectangle -> rectangle.width() * rectangle.height();
        };
    List<String> permitted =
        Arrays.stream(Shape.class.getPermittedSubclasses())
            .map(Class::getSimpleName)
            .sorted()
            .toList();
    return new ShapeAreaView(
        shape.getClass().getSimpleName(),
        area,
        permitted,
        "exhaustive pattern switch has no default branch",
        "a direct subtype outside the permits list is rejected by javac");
  }

  private Shape create(ShapeRequest request) {
    if (request == null || request.type() == null) {
      throw new InvalidShapeException("type is required");
    }
    if (!Double.isFinite(request.firstDimension()) || request.firstDimension() <= 0) {
      throw new InvalidShapeException("firstDimension must be a positive finite number");
    }
    return switch (request.type().trim().toLowerCase(Locale.ROOT)) {
      case "circle" -> new Circle(request.firstDimension());
      case "rectangle" ->
          new Rectangle(
              request.firstDimension(), positiveSecondDimension(request.secondDimension()));
      default -> throw new InvalidShapeException("type must be circle or rectangle");
    };
  }

  private double positiveSecondDimension(Double value) {
    if (value == null || !Double.isFinite(value) || value <= 0) {
      throw new InvalidShapeException(
          "secondDimension must be a positive finite number for a rectangle");
    }
    return value;
  }
}
