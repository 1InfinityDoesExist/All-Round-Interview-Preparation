package com.codivora.education.retention.service;

import com.codivora.education.retention.dto.HandlerView;
import com.codivora.education.retention.dto.RegistryView;
import com.codivora.education.retention.entity.RegisteredHandler;
import com.codivora.education.retention.entity.Screen;
import com.codivora.education.retention.exception.HandlerNotFoundException;
import com.codivora.education.retention.exception.InvalidHandlerRequestException;
import com.codivora.education.retention.repository.HandlerRegistry;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HandlerService {
  private static final int MAX_KILOBYTES = 256;

  private final HandlerRegistry registry;

  public HandlerService(HandlerRegistry registry) {
    this.registry = registry;
  }

  public HandlerView registerUnsafe(String screenId, int kilobytes) {
    validate(screenId, kilobytes);
    Screen screen = new Screen(screenId, Math.multiplyExact(kilobytes, 1024));
    return toView(registry.save(screen.new ClickHandler()));
  }

  public HandlerView registerSafe(String screenId, int kilobytes) {
    validate(screenId, kilobytes);
    Screen screen = new Screen(screenId, Math.multiplyExact(kilobytes, 1024));
    RegisteredHandler handler = new Screen.SafeClickHandler(screenId);
    screen = null;
    return toView(registry.save(handler));
  }

  public HandlerView unregister(String screenId) {
    RegisteredHandler removed =
        registry.delete(screenId).orElseThrow(() -> new HandlerNotFoundException(screenId));
    return toView(removed);
  }

  public RegistryView status() {
    List<HandlerView> handlers =
        registry.findAll().stream()
            .map(this::toView)
            .sorted(Comparator.comparing(HandlerView::screenId))
            .toList();
    long retainedBytes = handlers.stream().mapToLong(HandlerView::retainedOuterBytes).sum();
    return new RegistryView(
        handlers,
        retainedBytes,
        "registry -> inner handler -> synthetic outer field -> Screen",
        "registry -> static nested handler -> copied screen identifier");
  }

  private HandlerView toView(RegisteredHandler handler) {
    Class<?> type = handler.getClass();
    List<Field> fields = Arrays.asList(type.getDeclaredFields());
    List<String> syntheticFields =
        fields.stream().filter(Field::isSynthetic).map(Field::getName).sorted().toList();
    boolean hasOuter =
        fields.stream()
            .anyMatch(field -> field.isSynthetic() && field.getType().equals(Screen.class));
    return new HandlerView(
        handler.screenId(),
        type.getName(),
        syntheticFields,
        hasOuter,
        handler.retainedOuterBytes(),
        handler.handle());
  }

  private void validate(String screenId, int kilobytes) {
    if (screenId == null || screenId.isBlank()) {
      throw new InvalidHandlerRequestException("screenId must not be blank");
    }
    if (kilobytes < 1 || kilobytes > MAX_KILOBYTES) {
      throw new InvalidHandlerRequestException("kilobytes must be between 1 and " + MAX_KILOBYTES);
    }
  }
}
