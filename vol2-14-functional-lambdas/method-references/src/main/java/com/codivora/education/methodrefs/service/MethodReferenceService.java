package com.codivora.education.methodrefs.service;

import com.codivora.education.methodrefs.dto.MethodReferenceView;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import org.springframework.stereotype.Service;

@Service
public class MethodReferenceService {
  public List<MethodReferenceView> demonstrate() {
    Function<String, Integer> staticReference = Integer::parseInt;
    String prefix = "item-";
    Function<String, String> boundReference = prefix::concat;
    Function<String, String> unboundReference = String::toUpperCase;
    Supplier<List<String>> constructorReference = ArrayList::new;
    return List.of(
        new MethodReferenceView(
            "static",
            "Integer::parseInt",
            "text -> Integer.parseInt(text)",
            staticReference.apply("42").toString(),
            "no receiver is needed"),
        new MethodReferenceView(
            "bound instance",
            "prefix::concat",
            "text -> prefix.concat(text)",
            boundReference.apply("7"),
            "the receiver is fixed before invocation"),
        new MethodReferenceView(
            "unbound instance",
            "String::toUpperCase",
            "text -> text.toUpperCase()",
            unboundReference.apply("java"),
            "the first functional argument becomes the receiver"),
        new MethodReferenceView(
            "constructor",
            "ArrayList::new",
            "() -> new ArrayList<>()",
            constructorReference.get().getClass().getName(),
            "the result is the newly constructed object"));
  }
}
