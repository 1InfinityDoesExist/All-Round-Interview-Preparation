package com.codivora.education.eventsourcingsnapshots.service;

import com.codivora.education.eventsourcingsnapshots.entity.AccountEvent;
import com.codivora.education.eventsourcingsnapshots.entity.AccountSnapshot;
import com.codivora.education.eventsourcingsnapshots.repository.AccountEventRepository;
import com.codivora.education.eventsourcingsnapshots.repository.AccountSnapshotRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Events are the source of truth; the account's current state is never stored, only derived. There
 * is no {@code current_balance} column anywhere in this module — every balance shown to a caller is
 * computed, on demand, from {@code account_event} rows.
 *
 * <p>This class deliberately exposes TWO ways to compute the same balance so a reader can compare
 * them directly:
 *
 * <ul>
 *   <li>{@link #getBalance(String)} — the naive/traditional path: load and replay every event this
 *       account has ever recorded, from sequence 1.
 *   <li>{@link #getBalanceFast(String)} — the optimized path: load the latest snapshot (if one
 *       exists), start from its precomputed balance, and replay only the events with a higher
 *       sequence number than the snapshot. Both paths must always agree.
 * </ul>
 */
@Service
public class AccountService {

  private static final Logger log = LoggerFactory.getLogger(AccountService.class);

  private final AccountEventRepository eventRepository;
  private final AccountSnapshotRepository snapshotRepository;
  private final int snapshotInterval;

  public AccountService(
      AccountEventRepository eventRepository,
      AccountSnapshotRepository snapshotRepository,
      @Value("${app.snapshot-interval:3}") int snapshotInterval) {
    this.eventRepository = eventRepository;
    this.snapshotRepository = snapshotRepository;
    this.snapshotInterval = snapshotInterval;
  }

  /**
   * Appends one immutable fact to the account's history. Nothing here mutates any "current balance"
   * — the only write is a brand-new {@code AccountEvent} row. After every {@code
   * snapshotInterval}-th event, a snapshot is saved as a read-side performance shortcut (see {@link
   * #saveSnapshot}); the event itself is never touched.
   */
  @Transactional
  public AccountEvent appendEvent(String accountId, String eventType, BigDecimal amount) {
    long nextSequence = eventRepository.findMaxSequenceNumber(accountId).orElse(0L) + 1;
    AccountEvent event =
        eventRepository.save(new AccountEvent(accountId, eventType, amount, nextSequence));
    log.info(
        "[event-sourcing] appended event #{} {} {} for account {}",
        nextSequence,
        eventType,
        amount,
        accountId);

    long totalEvents = eventRepository.countByAccountId(accountId);
    if (totalEvents % snapshotInterval == 0) {
      saveSnapshot(accountId, nextSequence);
    }
    return event;
  }

  private void saveSnapshot(String accountId, long sequenceNumber) {
    List<AccountEvent> allEvents =
        eventRepository.findByAccountIdOrderBySequenceNumberAsc(accountId);
    BigDecimal balance = replay(allEvents);
    snapshotRepository.save(new AccountSnapshot(accountId, balance, sequenceNumber));
    log.info(
        "[event-sourcing] SNAPSHOT saved for account {} at sequence {} (balance {})",
        accountId,
        sequenceNumber,
        balance);
  }

  /** The naive/traditional path: full replay from the very first event, every time. */
  public BalanceResult getBalance(String accountId) {
    List<AccountEvent> events = eventRepository.findByAccountIdOrderBySequenceNumberAsc(accountId);
    log.info("[event-sourcing] full replay: {} events for account {}", events.size(), accountId);
    return new BalanceResult(replay(events), events.size());
  }

  /** The optimized path: snapshot balance + only the events strictly after it. */
  public BalanceFastResult getBalanceFast(String accountId) {
    Optional<AccountSnapshot> snapshot =
        snapshotRepository.findTopByAccountIdOrderBySequenceNumberAtSnapshotDesc(accountId);
    BigDecimal baseBalance =
        snapshot.map(AccountSnapshot::getBalanceAtSnapshot).orElse(BigDecimal.ZERO);
    long fromSequence = snapshot.map(AccountSnapshot::getSequenceNumberAtSnapshot).orElse(0L);

    List<AccountEvent> eventsSinceSnapshot =
        eventRepository.findByAccountIdAndSequenceNumberGreaterThanOrderBySequenceNumberAsc(
            accountId, fromSequence);
    log.info(
        "[event-sourcing] replayed {} events since snapshot for account {}",
        eventsSinceSnapshot.size(),
        accountId);

    BigDecimal balance = baseBalance.add(replay(eventsSinceSnapshot));
    return new BalanceFastResult(balance, snapshot.isPresent(), eventsSinceSnapshot.size());
  }

  public List<AccountEvent> getEvents(String accountId) {
    return eventRepository.findByAccountIdOrderBySequenceNumberAsc(accountId);
  }

  public List<AccountSnapshot> getSnapshots(String accountId) {
    return snapshotRepository.findByAccountIdOrderBySequenceNumberAtSnapshotAsc(accountId);
  }

  private BigDecimal replay(List<AccountEvent> events) {
    BigDecimal balance = BigDecimal.ZERO;
    for (AccountEvent event : events) {
      balance = balance.add(event.getAmount());
    }
    return balance;
  }
}
