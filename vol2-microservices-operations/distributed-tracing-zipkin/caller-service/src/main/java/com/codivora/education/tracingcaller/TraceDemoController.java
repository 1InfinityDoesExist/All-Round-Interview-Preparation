package com.codivora.education.tracingcaller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TraceDemoController {

  private final CallerService callerService;

  public TraceDemoController(CallerService callerService) {
    this.callerService = callerService;
  }

  @GetMapping("/trace-demo")
  public String traceDemo() {
    String downstreamResponse = callerService.callDownstream();
    return "caller-service (9976) -> " + downstreamResponse;
  }
}
