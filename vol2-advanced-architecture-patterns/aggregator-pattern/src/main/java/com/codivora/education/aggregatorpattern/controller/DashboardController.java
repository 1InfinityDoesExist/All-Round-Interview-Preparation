package com.codivora.education.aggregatorpattern.controller;

import com.codivora.education.aggregatorpattern.dto.DashboardResponse;
import com.codivora.education.aggregatorpattern.service.DashboardAggregatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

  private final DashboardAggregatorService aggregatorService;

  public DashboardController(DashboardAggregatorService aggregatorService) {
    this.aggregatorService = aggregatorService;
  }

  @GetMapping("/{userId}")
  public DashboardResponse getDashboard(@PathVariable Long userId) {
    return aggregatorService.buildDashboard(userId);
  }
}
