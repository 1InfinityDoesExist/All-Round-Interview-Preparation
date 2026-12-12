package com.codivora.education.capture.service;

import com.codivora.education.capture.dto.CaptureRequest;
import com.codivora.education.capture.dto.CaptureView;
import com.codivora.education.capture.exception.InvalidCaptureRequestException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntSupplier;
import org.springframework.stereotype.Service;

@Service
public class CaptureService {
  public CaptureView demonstrate(CaptureRequest request) {
    validate(request);
    int snapshot = request.initialValue();
    IntSupplier lambdaReader = () -> snapshot;

    class LocalReader implements IntSupplier {
      @Override
      public int getAsInt() {
        return snapshot;
      }
    }

    IntSupplier localReader = new LocalReader();
    AtomicInteger mutableObject = new AtomicInteger(request.initialValue());
    IntSupplier objectReader = mutableObject::get;
    int beforeMutation = objectReader.getAsInt();
    mutableObject.set(request.mutatedObjectValue());
    int afterMutation = objectReader.getAsInt();

    return new CaptureView(
        lambdaReader.getAsInt(),
        localReader.getAsInt(),
        beforeMutation,
        afterMutation,
        "int n = 10; IntSupplier reader = () -> n;",
        "int n = 10; IntSupplier reader = () -> n; n = 20;",
        "the captured reference value is fixed, but state inside the referenced object may change");
  }

  private void validate(CaptureRequest request) {
    if (request == null) {
      throw new InvalidCaptureRequestException("request body is required");
    }
    if (request.initialValue() < 0 || request.mutatedObjectValue() < 0) {
      throw new InvalidCaptureRequestException("values must be zero or greater");
    }
  }
}
