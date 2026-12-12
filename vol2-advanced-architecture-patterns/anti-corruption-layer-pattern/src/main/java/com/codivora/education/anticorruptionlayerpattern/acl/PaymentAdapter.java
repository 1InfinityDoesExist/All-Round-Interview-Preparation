package com.codivora.education.anticorruptionlayerpattern.acl;

import com.codivora.education.anticorruptionlayerpattern.domain.PaymentGatewayClient;
import com.codivora.education.anticorruptionlayerpattern.domain.PaymentResult;
import com.codivora.education.anticorruptionlayerpattern.exception.PaymentNotFoundException;
import com.codivora.education.anticorruptionlayerpattern.exception.PaymentTranslationException;
import com.codivora.education.anticorruptionlayerpattern.legacy.LegacyPaymentGateway;
import com.codivora.education.anticorruptionlayerpattern.legacy.LegacyPaymentNotFoundException;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.stereotype.Component;

/**
 * The Anti-Corruption Layer itself — the ONLY class in this module allowed to know {@link
 * LegacyPaymentGateway} exists. It has three jobs, matching the pattern exactly:
 *
 * <ol>
 *   <li><b>Protocol Adapter</b> — call the legacy gateway in its own terms (here, a plain method
 *       call standing in for a real SOAP/legacy-protocol client).
 *   <li><b>Validation &amp; Rules</b> — defend the domain against a system that offers no
 *       guarantees about the data it returns.
 *   <li><b>Data Mapper</b> — translate the legacy shape into the clean {@link PaymentResult} domain
 *       model, including translating the legacy system's own failure type into our own domain
 *       exception.
 * </ol>
 *
 * Everything else in this application — the controller included — depends only on {@link
 * PaymentGatewayClient} and only ever sees a {@link PaymentResult}.
 */
@Component
public class PaymentAdapter implements PaymentGatewayClient {

  private final LegacyPaymentGateway legacyGateway;

  public PaymentAdapter(LegacyPaymentGateway legacyGateway) {
    this.legacyGateway = legacyGateway;
  }

  @Override
  public PaymentResult getPayment(String paymentId) {
    Map<String, Object> legacyResponse;
    try {
      legacyResponse = legacyGateway.lookupPayment(paymentId);
    } catch (LegacyPaymentNotFoundException legacyFailure) {
      // Translate the FAILURE too -- a raw legacy exception type must never reach
      // application code, exactly like a raw legacy DTO field must not.
      throw new PaymentNotFoundException(paymentId);
    }

    // Validation & Rules: don't trust the legacy shape blindly.
    Object customerNameRaw = legacyResponse.get("cust_nm");
    Object amountCentsRaw = legacyResponse.get("amt_cents");
    Object statusCodeRaw = legacyResponse.get("stat");
    if (!(customerNameRaw instanceof String customerName)
        || !(amountCentsRaw instanceof String amountCentsString)
        || !(statusCodeRaw instanceof String statusCode)) {
      throw new PaymentTranslationException(
          "legacy gateway returned an incomplete/malformed record for " + paymentId);
    }

    // Data Mapper: cents-as-a-string -> BigDecimal dollars; "Y"/"N" -> real boolean.
    BigDecimal amountInDollars = new BigDecimal(amountCentsString).movePointLeft(2);
    boolean successful = "Y".equals(statusCode);

    return new PaymentResult(customerName, amountInDollars, successful);
  }
}
