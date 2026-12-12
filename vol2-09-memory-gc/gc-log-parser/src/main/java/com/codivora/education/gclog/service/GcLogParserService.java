package com.codivora.education.gclog.service;

import com.codivora.education.gclog.domain.MemoryAmount;
import com.codivora.education.gclog.dto.GcLogRequest;
import com.codivora.education.gclog.dto.GcLogView;
import com.codivora.education.gclog.exception.InvalidGcLogException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

@Service
public class GcLogParserService {
  private static final Pattern GC_LOG_PATTERN =
      Pattern.compile(
          "^\\[(?<uptime>\\d+(?:\\.\\d+)?)s]"
              + "\\[(?<level>[a-z]+)]"
              + "\\[gc] GC\\((?<id>\\d+)\\) "
              + "(?<event>.+?) "
              + "(?<before>\\d+)(?<beforeUnit>[KMGT])->"
              + "(?<after>\\d+)(?<afterUnit>[KMGT])"
              + "\\((?<capacity>\\d+)(?<capacityUnit>[KMGT])\\)"
              + "(?: (?<pause>\\d+(?:\\.\\d+)?)(?<pauseUnit>ms|s))?$");

  public GcLogView parse(GcLogRequest request) {
    if (request == null || request.line() == null || request.line().isBlank()) {
      throw new InvalidGcLogException("line must not be blank");
    }
    Matcher matcher = GC_LOG_PATTERN.matcher(request.line().trim());
    if (!matcher.matches()) {
      throw new InvalidGcLogException("line does not match the supported unified GC log format");
    }
    try {
      long before = amount(matcher, "before").bytes();
      long after = amount(matcher, "after").bytes();
      long capacity = amount(matcher, "capacity").bytes();
      return new GcLogView(
          Double.parseDouble(matcher.group("uptime")),
          matcher.group("level"),
          Long.parseLong(matcher.group("id")),
          matcher.group("event"),
          before,
          after,
          before - after,
          capacity,
          pauseMilliseconds(matcher),
          after < before);
    } catch (ArithmeticException | NumberFormatException exception) {
      throw new InvalidGcLogException("numeric value is outside the supported range");
    }
  }

  private MemoryAmount amount(Matcher matcher, String group) {
    return new MemoryAmount(Long.parseLong(matcher.group(group)), matcher.group(group + "Unit"));
  }

  private Double pauseMilliseconds(Matcher matcher) {
    String pause = matcher.group("pause");
    if (pause == null) {
      return null;
    }
    double value = Double.parseDouble(pause);
    return matcher.group("pauseUnit").equals("s") ? value * 1000 : value;
  }
}
