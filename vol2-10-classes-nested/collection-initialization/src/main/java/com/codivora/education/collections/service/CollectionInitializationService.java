package com.codivora.education.collections.service;

import com.codivora.education.collections.domain.CollectionFactory;
import com.codivora.education.collections.dto.CollectionView;
import com.codivora.education.collections.dto.MutationView;
import com.codivora.education.collections.exception.UnknownCollectionStyleException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CollectionInitializationService {
  public List<CollectionView> compare() {
    CollectionFactory factory = new CollectionFactory("workshop");
    return List.of(
        inspect("double-brace", factory.doubleBrace()),
        inspect("standard", factory.standard()),
        inspect("immutable", factory.immutable()));
  }

  public MutationView mutate(String style, String key) {
    Map<String, String> map = create(style);
    try {
      map.put(key, "added");
      return new MutationView(style, true, "put succeeded", Map.copyOf(map));
    } catch (UnsupportedOperationException exception) {
      return new MutationView(style, false, "immutable factory rejects put", Map.copyOf(map));
    }
  }

  private CollectionView inspect(String style, Map<String, String> map) {
    Class<?> type = map.getClass();
    List<Field> fields = Arrays.asList(type.getDeclaredFields());
    List<String> syntheticFields =
        fields.stream().filter(Field::isSynthetic).map(Field::getName).sorted().toList();
    boolean capturesFactory =
        fields.stream()
            .anyMatch(
                field -> field.isSynthetic() && field.getType().equals(CollectionFactory.class));
    return new CollectionView(
        style,
        type.getName(),
        type.getSuperclass().getName(),
        type.isAnonymousClass(),
        syntheticFields,
        capturesFactory,
        isMutable(map),
        Map.copyOf(map));
  }

  private Map<String, String> create(String requestedStyle) {
    CollectionFactory factory = new CollectionFactory("workshop");
    String style = requestedStyle.trim().toLowerCase(Locale.ROOT);
    return switch (style) {
      case "double-brace" -> factory.doubleBrace();
      case "standard" -> factory.standard();
      case "immutable" -> factory.immutable();
      default -> throw new UnknownCollectionStyleException(requestedStyle);
    };
  }

  private boolean isMutable(Map<String, String> map) {
    try {
      map.put("probe", "value");
      map.remove("probe");
      return true;
    } catch (UnsupportedOperationException exception) {
      return false;
    }
  }
}
