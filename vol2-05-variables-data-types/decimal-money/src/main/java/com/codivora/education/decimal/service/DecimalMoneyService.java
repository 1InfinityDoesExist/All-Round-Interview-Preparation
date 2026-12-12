package com.codivora.education.decimal.service;

import com.codivora.education.decimal.dto.MoneyAdditionRequest;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class DecimalMoneyService {
  public Map<String, Object> add(MoneyAdditionRequest request) {
    double binaryResult = Double.parseDouble(request.left()) + Double.parseDouble(request.right());
    BigDecimal decimalResult = new BigDecimal(request.left()).add(new BigDecimal(request.right()));
    return Map.of(
        "doubleScenario",
        Map.of("result", binaryResult, "exactlyPointThree", binaryResult == 0.3),
        "bigDecimalScenario",
        Map.of(
            "result",
            decimalResult,
            "exactlyPointThree",
            decimalResult.equals(new BigDecimal("0.3"))),
        "constructionRule",
        "construct BigDecimal from decimal text, not from double");
  }
}
