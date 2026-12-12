package com.codivora.education.compiletime;

import java.io.IOException;
import java.io.Writer;
import java.util.Set;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.JavaFileObject;

public class GreetingProcessor extends AbstractProcessor {
  @Override
  public Set<String> getSupportedAnnotationTypes() {
    return Set.of(GenerateGreeting.class.getCanonicalName());
  }

  @Override
  public SourceVersion getSupportedSourceVersion() {
    return SourceVersion.latestSupported();
  }

  @Override
  public boolean process(
      Set<? extends TypeElement> annotations, RoundEnvironment roundEnvironment) {
    for (Element element : roundEnvironment.getElementsAnnotatedWith(GenerateGreeting.class)) {
      generate((TypeElement) element);
    }
    return true;
  }

  private void generate(TypeElement sourceType) {
    GenerateGreeting annotation = sourceType.getAnnotation(GenerateGreeting.class);
    String packageName =
        processingEnv.getElementUtils().getPackageOf(sourceType).getQualifiedName().toString();
    String generatedSimpleName = sourceType.getSimpleName() + "Generated";
    String generatedName = packageName + "." + generatedSimpleName;
    String message = "Hello, " + annotation.value() + " from generated code";
    try {
      JavaFileObject source = processingEnv.getFiler().createSourceFile(generatedName, sourceType);
      try (Writer writer = source.openWriter()) {
        writer.write(
            "package "
                + packageName
                + ";\n\npublic final class "
                + generatedSimpleName
                + " {\n  private "
                + generatedSimpleName
                + "() {}\n\n  public static String message() {\n    return \""
                + escape(message)
                + "\";\n  }\n}\n");
      }
    } catch (IOException exception) {
      throw new IllegalStateException("cannot generate " + generatedName, exception);
    }
  }

  private String escape(String value) {
    return value.replace("\\", "\\\\").replace("\"", "\\\"");
  }
}
