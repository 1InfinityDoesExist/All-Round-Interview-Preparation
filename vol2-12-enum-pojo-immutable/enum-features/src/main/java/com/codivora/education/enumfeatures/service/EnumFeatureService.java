package com.codivora.education.enumfeatures.service;

import com.codivora.education.enumfeatures.dto.EnumFeatureView;
import com.codivora.education.enumfeatures.dto.EnumRequest;
import com.codivora.education.enumfeatures.entity.Operation;
import com.codivora.education.enumfeatures.entity.Status;
import com.codivora.education.enumfeatures.exception.InvalidEnumRequestException;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EnumFeatureService {
  private static final Map<Status, String> ACTIONS = new EnumMap<>(Status.class);

  static {
    ACTIONS.put(Status.ACTIVE, "start");
    ACTIONS.put(Status.PAUSED, "hold");
    ACTIONS.put(Status.CLOSED, "stop");
  }

  public EnumFeatureView evaluate(EnumRequest request) {
    if (request == null || request.status() == null || request.operation() == null) {
      throw new InvalidEnumRequestException("status and operation are required");
    }
    try {
      Status status = Status.valueOf(request.status());
      Operation operation = Operation.valueOf(request.operation());
      EnumMap<Status, String> labels = new EnumMap<>(Status.class);
      labels.put(Status.ACTIVE, "accepting work");
      labels.put(Status.PAUSED, "temporarily stopped");
      labels.put(Status.CLOSED, "permanently stopped");
      EnumSet<Status> open = EnumSet.of(Status.ACTIVE, Status.PAUSED);
      Status[] firstValues = Status.values();
      Status[] secondValues = Status.values();
      Map<String, String> labelView =
          labels.entrySet().stream()
              .collect(
                  java.util.stream.Collectors.toMap(
                      entry -> entry.getKey().name(), Map.Entry::getValue));
      List<String> openNames = open.stream().map(Status::name).toList();
      return new EnumFeatureView(
          status.name(),
          status.toString(),
          status.getCode(),
          action(status),
          operation.apply(request.left(), request.right()),
          operation.getClass().getName(),
          labelView,
          openNames,
          status == Status.valueOf(status.name()) && status.equals(Status.valueOf(status.name())),
          firstValues != secondValues,
          "persist explicit code or name, never ordinal or display text");
    } catch (IllegalArgumentException exception) {
      throw new InvalidEnumRequestException("status and operation are case-sensitive enum names");
    }
  }

  private String action(Status status) {
    return ACTIONS.get(status);
  }
}
