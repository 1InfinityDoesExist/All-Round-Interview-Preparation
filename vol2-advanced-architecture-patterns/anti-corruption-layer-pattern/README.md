# Anti-Corruption Layer (ACL) Pattern

`LegacyPaymentGateway` simulates an "ugly" external/legacy payment processor: it returns
a raw `Map<String,Object>` with cryptic keys, an amount expressed as a **string, in
cents**, and a `"Y"`/`"N"` status code instead of a real boolean. For payment `PMT-1001`
the raw legacy response looks like this:

```json
{"cust_nm": "Alice Johnson", "amt_cents": "14999", "stat": "Y"}
```

`PaymentAdapter` is the Anti-Corruption Layer — the **only** class in this module allowed
to import `LegacyPaymentGateway`. It calls the legacy gateway, validates the shape it got
back (defending the domain against a system that guarantees nothing), and translates it
into the application's own clean, well-typed `PaymentResult` record:

```json
{"customerName": "Alice Johnson", "amountInDollars": 149.99, "successful": true}
```

`PaymentController` depends only on the `PaymentGatewayClient` interface and never
imports anything from the `legacy` package — it (and every other class in this module)
only ever sees `PaymentResult`. Even the legacy gateway's own failure type
(`LegacyPaymentNotFoundException`, thrown for an unknown payment id) is caught inside the
ACL and re-thrown as the application's own `PaymentNotFoundException`, so a raw legacy
exception type never leaks past the boundary either — `GET /payments/{id}` for an unknown
id returns a normal, clean `404` with a domain-shaped error body, not a legacy stack
trace.

Run:

```bash
mvn spring-boot:run
```
