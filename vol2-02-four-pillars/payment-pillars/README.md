# Payment Pillars

One payment flow demonstrates all four OOP pillars. The controller uses the `Payment` abstraction, credentials are encapsulated, implementations inherit secure behavior, and the same `pay` call dispatches to UPI or card behavior.

Run:

```bash
mvn spring-boot:run
```
