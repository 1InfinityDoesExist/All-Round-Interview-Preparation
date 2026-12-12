package com.codivora.education.collections.controller;

import com.codivora.education.collections.dto.CollectionView;
import com.codivora.education.collections.dto.MutationView;
import com.codivora.education.collections.service.CollectionInitializationService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/collections")
public class CollectionInitializationController {
  private final CollectionInitializationService service;

  public CollectionInitializationController(CollectionInitializationService service) {
    this.service = service;
  }

  @GetMapping
  public List<CollectionView> compare() {
    return service.compare();
  }

  @PostMapping("/{style}/entries/{key}")
  public MutationView mutate(@PathVariable String style, @PathVariable String key) {
    return service.mutate(style, key);
  }
}
