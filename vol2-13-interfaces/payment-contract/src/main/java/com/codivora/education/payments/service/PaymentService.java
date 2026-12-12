package com.codivora.education.payments.service;

import com.codivora.education.payments.dto.PaymentView;
import com.codivora.education.payments.entity.Payment;
import com.codivora.education.payments.entity.PaymentReceipt;
import com.codivora.education.payments.exception.InvalidPaymentException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
  private final Map<String, Payment> payments;

  public PaymentService(List<Payment> payments) {
    this.payments =
        payments.stream().collect(Collectors.toUnmodifiableMap(Payment::type, Function.identity()));
  }

  public PaymentView pay(String requestedType, BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new InvalidPaymentException("amount must be greater than zero");
    }
    Payment payment = payments.get(requestedType.toLowerCase(Locale.ROOT));
    if (payment == null) {
      throw new InvalidPaymentException("unsupported payment type: " + requestedType);
    }
    PaymentReceipt receipt = payment.pay(amount);
    return new PaymentView(
        payment.getClass().getSimpleName(),
        receipt.provider(),
        receipt.amount(),
        receipt.status(),
        payments.keySet().stream().sorted().toList(),
        "controller and service depend on Payment, not a concrete provider");
  }
}
