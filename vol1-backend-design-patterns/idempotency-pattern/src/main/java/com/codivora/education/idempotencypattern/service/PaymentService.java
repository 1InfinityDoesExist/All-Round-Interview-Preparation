package com.codivora.education.idempotencypattern.service;

import com.codivora.education.idempotencypattern.dto.ChargeRequest;
import com.codivora.education.idempotencypattern.dto.ChargeResponse;
import com.codivora.education.idempotencypattern.entity.IdempotencyRecord;
import com.codivora.education.idempotencypattern.entity.Payment;
import com.codivora.education.idempotencypattern.repository.IdempotencyRecordRepository;
import com.codivora.education.idempotencypattern.repository.PaymentRepository;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

  private final PaymentRepository paymentRepository;
  private final IdempotencyRecordRepository idempotencyRecordRepository;

  public PaymentService(
      PaymentRepository paymentRepository,
      IdempotencyRecordRepository idempotencyRecordRepository) {
    this.paymentRepository = paymentRepository;
    this.idempotencyRecordRepository = idempotencyRecordRepository;
  }

  /**
   * The dedup check and the actual charge happen inside ONE local transaction. If a crash happened
   * between "checked, not seen yet" and "recorded the key", a retry would see no record and charge
   * again — that's exactly the race this single transaction closes. This mirrors the consumer-side
   * Inbox pattern used for deduplicating at-least-once message delivery; here the "message" is an
   * HTTP request that a flaky network made the client retry.
   */
  @Transactional
  public ChargeResponse charge(String idempotencyKey, ChargeRequest request) {
    Optional<IdempotencyRecord> existing = idempotencyRecordRepository.findById(idempotencyKey);
    if (existing.isPresent()) {
      Payment previous =
          paymentRepository
              .findById(existing.get().getPaymentId())
              .orElseThrow(() -> new NoSuchElementException("payment record missing"));
      return new ChargeResponse(
          previous.getId(), previous.getCustomerId(), previous.getAmount(), true);
    }

    Payment payment = paymentRepository.save(new Payment(request.customerId(), request.amount()));
    idempotencyRecordRepository.save(new IdempotencyRecord(idempotencyKey, payment.getId()));
    return new ChargeResponse(payment.getId(), payment.getCustomerId(), payment.getAmount(), false);
  }
}
