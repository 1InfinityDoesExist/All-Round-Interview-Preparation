package com.codivora.education.ranges.service;

import com.codivora.education.ranges.dto.RangeRequest;
import com.codivora.education.ranges.dto.RangeView;
import com.codivora.education.ranges.entity.Range;
import java.lang.reflect.Modifier;
import org.springframework.stereotype.Service;

@Service
public class RangeService {
  public RangeView create(RangeRequest request) {
    Range range = new Range(request.lower(), request.upper());
    return new RangeView(
        range.lower(),
        range.upper(),
        range.width(),
        range.toString(),
        Range.class.isRecord(),
        Modifier.isFinal(Range.class.getModifiers()),
        "compact constructor validates before generated component assignments finish");
  }
}
