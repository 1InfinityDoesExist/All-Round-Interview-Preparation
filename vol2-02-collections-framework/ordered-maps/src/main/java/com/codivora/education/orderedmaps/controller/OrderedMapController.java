package com.codivora.education.orderedmaps.controller;

import com.codivora.education.orderedmaps.dto.OrderedMapView;
import com.codivora.education.orderedmaps.service.OrderedMapService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ordered-maps")
public class OrderedMapController {
  private final OrderedMapService service;

  public OrderedMapController(OrderedMapService service) {
    this.service = service;
  }

  @GetMapping
  public OrderedMapView demonstrate(@RequestParam int requestedHour) {
    return service.demonstrate(requestedHour);
  }
}
