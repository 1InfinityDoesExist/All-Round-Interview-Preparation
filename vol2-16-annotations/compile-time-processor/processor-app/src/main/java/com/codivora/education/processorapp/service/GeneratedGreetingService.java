package com.codivora.education.processorapp.service;

import com.codivora.education.compiletime.GenerateGreeting;
import com.codivora.education.processorapp.dto.GeneratedGreetingView;
import com.codivora.education.processorapp.entity.GreetingSpec;
import com.codivora.education.processorapp.entity.GreetingSpecGenerated;
import org.springframework.stereotype.Service;

@Service
public class GeneratedGreetingService {
  public GeneratedGreetingView greeting() {
    return new GeneratedGreetingView(
        GreetingSpecGenerated.message(),
        GreetingSpecGenerated.class.getName(),
        GreetingSpec.class.isAnnotationPresent(GenerateGreeting.class),
        "the compiler processor consumes SOURCE metadata and creates Java before runtime");
  }
}
