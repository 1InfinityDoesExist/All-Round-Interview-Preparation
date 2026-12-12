package com.codivora.education.tracingcaller;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CallerService {

  private final RestTemplate restTemplate;
  private final Tracer tracer;
  private final String downstreamUrl;

  public CallerService(
      RestTemplate restTemplate,
      Tracer tracer,
      @Value("${downstream-service.url}") String downstreamUrl) {
    this.restTemplate = restTemplate;
    this.tracer = tracer;
    this.downstreamUrl = downstreamUrl;
  }

  public String callDownstream() {
    // A custom span with business-context tags, nested under the auto-created
    // web request span -- mirrors the "adding business context to a trace"
    // pattern (order ID, user ID, etc.) from the book.
    Span span = tracer.nextSpan().name("call-downstream-work").start();
    try (Tracer.SpanInScope ignored = tracer.withSpan(span)) {
      span.tag("downstream.url", downstreamUrl);
      // Trace context propagates automatically across this RestTemplate call.
      String response = restTemplate.getForObject(downstreamUrl + "/downstream-work", String.class);
      span.tag("downstream.response", String.valueOf(response));
      return response;
    } catch (Exception ex) {
      span.error(ex);
      throw ex;
    } finally {
      span.end();
    }
  }
}
