package com.codivora.education.exceptionhierarchy.service;

import com.codivora.education.exceptionhierarchy.dto.ExceptionHierarchyView;
import com.codivora.education.exceptionhierarchy.exception.RecoverableInputException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ExceptionHierarchyService {
  public ExceptionHierarchyView demonstrate(String mode) {
    try {
      String result = execute(mode);
      return view(mode, result, "none", false, "continue");
    } catch (RecoverableInputException exception) {
      return view(
          mode,
          "fallback-selected",
          exception.getClass().getSimpleName(),
          true,
          "recover, retry, or declare");
    } catch (RuntimeException exception) {
      return view(
          mode,
          "contract-rejected",
          exception.getClass().getSimpleName(),
          false,
          "fix the caller contract");
    }
  }

  private String execute(String mode) throws RecoverableInputException {
    return switch (mode) {
      case "success" -> "completed";
      case "checked" -> throw new RecoverableInputException("alternate input is available");
      case "unchecked" -> throw new IllegalArgumentException("caller supplied invalid input");
      default -> throw new IllegalArgumentException("unknown mode: " + mode);
    };
  }

  private ExceptionHierarchyView view(
      String mode,
      String outcome,
      String exceptionType,
      boolean compilerEnforced,
      String callerAction) {
    return new ExceptionHierarchyView(
        mode,
        outcome,
        exceptionType,
        compilerEnforced,
        callerAction,
        List.of(
            "checked exceptions extend Exception outside RuntimeException",
            "checked exceptions must be caught or declared",
            "unchecked exceptions represent contract violations or programming defects",
            "Error represents JVM-level failure and should not be caught for recovery"));
  }
}
