package com.codivora.education.resolution.service;

import com.codivora.education.resolution.domain.ResolutionExamples.ClassWinner;
import com.codivora.education.resolution.domain.ResolutionExamples.ExplicitWinner;
import com.codivora.education.resolution.domain.ResolutionExamples.SpecificWinner;
import com.codivora.education.resolution.dto.ResolutionView;
import org.springframework.stereotype.Service;

@Service
public class ResolutionService {
  public ResolutionView resolve() {
    return new ResolutionView(
        new ClassWinner().greet(),
        new SpecificWinner().greet(),
        new ExplicitWinner().greet(),
        "class beats default; child interface beats parent; unrelated defaults require a choice");
  }
}
