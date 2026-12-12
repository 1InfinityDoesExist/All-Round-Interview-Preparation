package com.codivora.education.targettyping.service;

import com.codivora.education.targettyping.dto.TargetTypingView;
import com.codivora.education.targettyping.entity.BoxedRenderer;
import com.codivora.education.targettyping.entity.PrimitiveRenderer;
import org.springframework.stereotype.Service;

@Service
public class TargetTypingService {
  public TargetTypingView demonstrate(int input) {
    String primitive = select((PrimitiveRenderer) value -> "primitive:" + value, input);
    String boxed = select((BoxedRenderer) value -> "boxed:" + value, input);
    return new TargetTypingView(
        primitive,
        boxed,
        "select(value -> value.toString())",
        "select((PrimitiveRenderer) value -> \"primitive:\" + value)",
        "select((BoxedRenderer) value -> \"boxed:\" + value)",
        "a lambda has no standalone type; its target functional interface supplies parameter"
            + " types");
  }

  private String select(PrimitiveRenderer renderer, int value) {
    return renderer.render(value);
  }

  private String select(BoxedRenderer renderer, Integer value) {
    return renderer.render(value);
  }
}
