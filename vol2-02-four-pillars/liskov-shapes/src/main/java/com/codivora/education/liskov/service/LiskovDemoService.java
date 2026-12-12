package com.codivora.education.liskov.service;

import com.codivora.education.liskov.domain.MutableRectangle;
import com.codivora.education.liskov.domain.MutableSquare;
import com.codivora.education.liskov.domain.RectangleShape;
import com.codivora.education.liskov.domain.Shape;
import com.codivora.education.liskov.domain.SquareShape;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class LiskovDemoService {
  public Map<String, Object> demonstrate() {
    MutableRectangle rectangle = new MutableRectangle();
    MutableRectangle squareAsRectangle = new MutableSquare();
    int rectangleArea = resize(rectangle);
    int squareArea = resize(squareAsRectangle);
    Shape correctedRectangle = new RectangleShape(5, 4);
    Shape correctedSquare = new SquareShape(4);
    return Map.of(
        "inheritanceScenario",
        Map.of(
            "rectangleArea",
            rectangleArea,
            "expectedArea",
            20,
            "squareAsRectangleArea",
            squareArea,
            "substitutionSucceeded",
            squareArea == 20),
        "correctedScenario",
        Map.of(
            "rectangleArea", correctedRectangle.area(),
            "squareArea", correctedSquare.area(),
            "model", "separate immutable Shape implementations"));
  }

  private int resize(MutableRectangle rectangle) {
    rectangle.setWidth(5);
    rectangle.setHeight(4);
    return rectangle.area();
  }
}
