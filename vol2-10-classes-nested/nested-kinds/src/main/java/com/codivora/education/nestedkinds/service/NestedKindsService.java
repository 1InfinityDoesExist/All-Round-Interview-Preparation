package com.codivora.education.nestedkinds.service;

import com.codivora.education.nestedkinds.domain.NestedExample;
import com.codivora.education.nestedkinds.domain.OuterWorkshop;
import com.codivora.education.nestedkinds.dto.ImplicitStaticTypeView;
import com.codivora.education.nestedkinds.dto.NestedKindView;
import com.codivora.education.nestedkinds.dto.NestedKindsResponse;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NestedKindsService {
  public NestedKindsResponse inspect() {
    OuterWorkshop workshop = new OuterWorkshop("outer");
    List<NestedKindView> classKinds =
        workshop.examples("captured").stream().map(this::inspectExample).toList();
    List<ImplicitStaticTypeView> implicitTypes =
        List.of(
            inspectImplicitType(OuterWorkshop.Operation.class),
            inspectImplicitType(OuterWorkshop.Mode.class));
    return new NestedKindsResponse(classKinds, implicitTypes);
  }

  private NestedKindView inspectExample(NestedExample example) {
    Class<?> type = example.instance().getClass();
    List<String> syntheticFields =
        Arrays.stream(type.getDeclaredFields())
            .filter(Field::isSynthetic)
            .map(Field::getName)
            .sorted()
            .toList();
    boolean requiresOuter =
        Arrays.stream(type.getDeclaredFields())
            .anyMatch(field -> field.getType().equals(OuterWorkshop.class));
    return new NestedKindView(
        example.kind(),
        type.getName(),
        type.isMemberClass(),
        type.isLocalClass(),
        type.isAnonymousClass(),
        requiresOuter,
        syntheticFields,
        example.behavior());
  }

  private ImplicitStaticTypeView inspectImplicitType(Class<?> type) {
    return new ImplicitStaticTypeView(
        type.getSimpleName(),
        type.isInterface(),
        type.isEnum(),
        Modifier.isStatic(type.getModifiers()),
        "a nested interface or enum is implicitly static");
  }
}
