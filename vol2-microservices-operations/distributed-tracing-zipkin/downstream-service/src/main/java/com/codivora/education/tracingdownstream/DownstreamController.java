package com.codivora.education.tracingdownstream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DownstreamController {

  /**
   * Micrometer Tracing auto-instruments the embedded servlet container, so the inbound trace/span
   * headers from caller-service's RestTemplate call are read automatically and a child span is
   * created under them -- no manual header handling required here.
   */
  @GetMapping("/downstream-work")
  public String doWork() throws InterruptedException {
    Thread.sleep(50); // simulate real work, shows up as span duration in Zipkin
    return "downstream-service finished work on port 9977";
  }
}
