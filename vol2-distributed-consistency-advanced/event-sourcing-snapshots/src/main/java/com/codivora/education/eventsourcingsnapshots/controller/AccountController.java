package com.codivora.education.eventsourcingsnapshots.controller;

import com.codivora.education.eventsourcingsnapshots.dto.AppendEventRequest;
import com.codivora.education.eventsourcingsnapshots.dto.BalanceFastResponse;
import com.codivora.education.eventsourcingsnapshots.dto.BalanceResponse;
import com.codivora.education.eventsourcingsnapshots.entity.AccountEvent;
import com.codivora.education.eventsourcingsnapshots.entity.AccountSnapshot;
import com.codivora.education.eventsourcingsnapshots.service.AccountService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts/{id}")
public class AccountController {

  private final AccountService accountService;

  public AccountController(AccountService accountService) {
    this.accountService = accountService;
  }

  @PostMapping("/events")
  public ResponseEntity<AccountEvent> appendEvent(
      @PathVariable("id") String accountId, @RequestBody AppendEventRequest request) {
    AccountEvent event =
        accountService.appendEvent(accountId, request.eventType(), request.amount());
    return ResponseEntity.status(HttpStatus.CREATED).body(event);
  }

  /** The naive/traditional read: replays every event this account has ever recorded. */
  @GetMapping("/balance")
  public BalanceResponse balance(@PathVariable("id") String accountId) {
    var result = accountService.getBalance(accountId);
    return new BalanceResponse(accountId, result.balance(), result.eventsReplayed());
  }

  /** The optimized read: snapshot + only the events recorded after it. */
  @GetMapping("/balance-fast")
  public BalanceFastResponse balanceFast(@PathVariable("id") String accountId) {
    var result = accountService.getBalanceFast(accountId);
    return new BalanceFastResponse(
        accountId, result.balance(), result.usedSnapshot(), result.eventsReplayedSinceSnapshot());
  }

  /**
   * Proof that events, not a mutable column, are the source of truth: this is the complete,
   * ordered, append-only history a balance is derived from.
   */
  @GetMapping("/events")
  public List<AccountEvent> events(@PathVariable("id") String accountId) {
    return accountService.getEvents(accountId);
  }

  /**
   * Debug endpoint: shows every snapshot saved for this account, so you can see one actually got
   * created after the configured N-th event.
   */
  @GetMapping("/snapshots")
  public List<AccountSnapshot> snapshots(@PathVariable("id") String accountId) {
    return accountService.getSnapshots(accountId);
  }
}
