package com.codivora.education.consistenthashing.controller;

import com.codivora.education.consistenthashing.dto.LookupResponse;
import com.codivora.education.consistenthashing.dto.NodeChangeResponse;
import com.codivora.education.consistenthashing.service.HashRingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ring")
public class RingController {
  private final HashRingService hashRingService;

  public RingController(HashRingService hashRingService) {
    this.hashRingService = hashRingService;
  }

  @PostMapping("/nodes/{nodeId}")
  public ResponseEntity<NodeChangeResponse> addNode(@PathVariable String nodeId) {
    if (!hashRingService.addNode(nodeId)) {
      return ResponseEntity.status(HttpStatus.CONFLICT)
          .body(new NodeChangeResponse(nodeId, "node already exists on the ring"));
    }
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(new NodeChangeResponse(nodeId, "node added to the ring"));
  }

  @DeleteMapping("/nodes/{nodeId}")
  public ResponseEntity<NodeChangeResponse> removeNode(@PathVariable String nodeId) {
    if (!hashRingService.removeNode(nodeId)) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(new NodeChangeResponse(nodeId, "node not found on the ring"));
    }
    return ResponseEntity.ok(new NodeChangeResponse(nodeId, "node removed from the ring"));
  }

  @GetMapping("/lookup/{key}")
  public ResponseEntity<LookupResponse> lookup(@PathVariable String key) {
    String owningNode = hashRingService.lookup(key);
    if (owningNode == null) {
      return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
          .body(new LookupResponse(key, null));
    }
    return ResponseEntity.ok(new LookupResponse(key, owningNode));
  }
}
