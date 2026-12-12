package com.codivora.education.anticorruptionlayerpattern.legacy;

import java.util.Map;
import org.springframework.stereotype.Component;

/**
 * Stands in for a legacy/external payment processor's native API — the kind of system an
 * Anti-Corruption Layer exists to defend a codebase against: cryptic abbreviated field names, an
 * amount expressed as a STRING in CENTS instead of a numeric dollar value, and a "Y"/"N" status
 * code instead of a real boolean. Nothing in this class is meant to be pleasant to use directly —
 * that's the point. Only {@code PaymentAdapter} (the ACL) is allowed to see this shape; every other
 * class in this module works exclusively with the clean {@code PaymentResult} record.
 *
 * <p>Example raw response for payment "PMT-1001", for contrast with the translated output {@code
 * PaymentAdapter} produces from it:
 *
 * <pre>{@code
 * {"cust_nm": "Alice Johnson", "amt_cents": "14999", "stat": "Y"}
 * }</pre>
 *
 * translates to:
 *
 * <pre>{@code
 * {"customerName": "Alice Johnson", "amountInDollars": 149.99, "successful": true}
 * }</pre>
 */
@Component
public class LegacyPaymentGateway {

  // A tiny fixed "legacy mainframe" dataset, standing in for a real remote call.
  private final Map<String, Map<String, Object>> legacyRecords =
      Map.of(
          "PMT-1001", Map.of("cust_nm", "Alice Johnson", "amt_cents", "14999", "stat", "Y"),
          "PMT-1002", Map.of("cust_nm", "Bob Martinez", "amt_cents", "7500", "stat", "N"),
          "PMT-1003", Map.of("cust_nm", "Priya Natarajan", "amt_cents", "250000", "stat", "Y"));

  /**
   * Returns the legacy system's own ugly shape, or throws its own legacy-flavored failure — both of
   * which {@code PaymentAdapter} must translate before anything else in the application is allowed
   * to see them.
   */
  public Map<String, Object> lookupPayment(String paymentId) {
    Map<String, Object> record = legacyRecords.get(paymentId);
    if (record == null) {
      throw new LegacyPaymentNotFoundException("no legacy record for pay_id=" + paymentId);
    }
    return record;
  }
}
